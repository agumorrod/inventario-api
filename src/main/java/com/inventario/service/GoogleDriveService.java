package com.inventario.service;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.InputStreamContent;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.UserCredentials;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;

@Service
public class GoogleDriveService {

    @Value("${google.drive.folder.id}")
    private String folderId;

    @Value("${google.drive.client.id}")
    private String clientId;

    @Value("${google.drive.client.secret}")
    private String clientSecret;

    @Value("${google.drive.refresh.token}")
    private String refreshToken;

    private Drive driveService;

    @PostConstruct
    public void init() throws GeneralSecurityException, IOException {
        UserCredentials credentials = UserCredentials.newBuilder()
                .setClientId(clientId)
                .setClientSecret(clientSecret)
                .setRefreshToken(refreshToken)
                .build();

        this.driveService = new Drive.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials))
                .setApplicationName("InventarioAPI")
                .build();
    }

    public String uploadFile(MultipartFile multipartFile, Long itemId) throws IOException {
        String itemFolderId = getOrCreateItemFolder(itemId);

        File fileMetadata = new File();
        fileMetadata.setName(System.currentTimeMillis() + "_" + multipartFile.getOriginalFilename());
        fileMetadata.setParents(Collections.singletonList(itemFolderId));

        InputStreamContent mediaContent = new InputStreamContent(
                multipartFile.getContentType(),
                multipartFile.getInputStream()
        );

        File uploadedFile = driveService.files().create(fileMetadata, mediaContent)
                .setFields("id")
                .execute();

        return uploadedFile.getId();
    }

    private String getOrCreateItemFolder(Long itemId) throws IOException {
        String existingFolderId = findItemFolderId(itemId);
        if (existingFolderId != null) {
            return existingFolderId;
        }

        File folderMetadata = new File();
        folderMetadata.setName("Item_" + itemId);
        folderMetadata.setMimeType("application/vnd.google-apps.folder");
        folderMetadata.setParents(Collections.singletonList(folderId));

        File createdFolder = driveService.files().create(folderMetadata)
                .setFields("id")
                .execute();

        return createdFolder.getId();
    }

    private String findItemFolderId(Long itemId) throws IOException {
        String folderName = "Item_" + itemId;
        String query = String.format(
                "mimeType='application/vnd.google-apps.folder' and name='%s' and '%s' in parents and trashed=false",
                folderName, folderId
        );

        FileList result = driveService.files().list()
                .setQ(query)
                .setSpaces("drive")
                .setFields("files(id)")
                .execute();

        return result.getFiles().isEmpty() ? null : result.getFiles().get(0).getId();
    }

    public byte[] downloadFile(String fileId) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        driveService.files().get(fileId).executeMediaAndDownloadTo(outputStream);
        return outputStream.toByteArray();
    }

    public void deleteFile(String fileId) throws IOException {
        driveService.files().delete(fileId).execute();
    }

    public void deleteItemFolder(Long itemId) throws IOException {
        String itemFolderId = findItemFolderId(itemId);
        if (itemFolderId != null) {
            driveService.files().delete(itemFolderId).execute();
        }
    }
}