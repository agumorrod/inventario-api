package com.inventario.exception;

import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Errores de integridad en PostgreSQL (FK no existe, Unique duplicado, Not Null)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataIntegrityViolation(DataIntegrityViolationException ex, HttpServletRequest request) {
        String detalle = ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage() : ex.getMessage();
        String mensajeAmigable = "Error de integridad en la base de datos.";

        if (detalle != null) {
            if (detalle.contains("fk_id_marca")) {
                mensajeAmigable = "La marca indicada (idMarca) no existe en la base de datos.";
            } else if (detalle.contains("fk_tipo_item")) {
                mensajeAmigable = "El tipo de artículo indicado no es válido o no existe en tipo_item.";
            } else if (detalle.contains("guitarra_numero_serie_key")) {
                mensajeAmigable = "Ya existe una guitarra registrada con ese número de serie.";
            } else if (detalle.contains("marca_nombre_key")) {
                mensajeAmigable = "Ya existe una marca registrada con ese nombre.";
            } else if (detalle.contains("null value in column")) {
                mensajeAmigable = "Falta un campo obligatorio en la base de datos: " + extraerDetalleColumna(detalle);
            } else if (detalle.contains("duplicate key")) {
                mensajeAmigable = "Ya existe un registro con ese identificador o valor único.";
            }
        }

        return buildResponse(HttpStatus.BAD_REQUEST, "Error de Base de Datos", mensajeAmigable, request.getRequestURI(), null);
    }

    // 2. Errores de validación de campos (@Valid en DTOs/Entidades)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationErrors(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<ApiError.CampoError> campos = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> ApiError.CampoError.builder()
                        .campo(err.getField())
                        .mensaje(err.getDefaultMessage())
                        .build())
                .toList();

        return buildResponse(HttpStatus.BAD_REQUEST, "Error de Validación", "Hay campos inválidos o incompletos en la petición.", request.getRequestURI(), campos);
    }

    // 3. Recurso no encontrado (ej. Item o Foto con ID inexistente)
    @ExceptionHandler({EntityNotFoundException.class, IllegalArgumentException.class})
    public ResponseEntity<ApiError> handleNotFound(RuntimeException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, "Recurso no encontrado", ex.getMessage(), request.getRequestURI(), null);
    }

    // 4. Errores específicos de Google Drive API (Cuota, permisos de carpeta, archivo no encontrado)
    @ExceptionHandler(GoogleJsonResponseException.class)
    public ResponseEntity<ApiError> handleGoogleDriveError(GoogleJsonResponseException ex, HttpServletRequest request) {
        String mensajeGoogle = ex.getDetails() != null ? ex.getDetails().getMessage() : ex.getMessage();
        return buildResponse(HttpStatus.BAD_GATEWAY, "Error en Google Drive", "Google Drive rechazó la operación: " + mensajeGoogle, request.getRequestURI(), null);
    }

    // 5. Archivo demasiado pesado (supera el límite configurado en application.properties)
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ApiError> handleMaxSizeException(MaxUploadSizeExceededException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.PAYLOAD_TOO_LARGE, "Archivo demasiado grande", "La imagen supera el tamaño máximo permitido (15 MB).", request.getRequestURI(), null);
    }

    // 6. Falta la parte 'archivo' en el form-data o JSON mal formado
    @ExceptionHandler({MissingServletRequestPartException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<ApiError> handleBadRequestFormat(Exception ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Formato de petición incorrecto", ex.getMessage(), request.getRequestURI(), null);
    }

    // 7. Credenciales incorrectas en el Login
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiError> handleBadCredentials(BadCredentialsException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.UNAUTHORIZED, "No autorizado", "Usuario o contraseña incorrectos.", request.getRequestURI(), null);
    }

    // 8. Cualquier otro error inesperado (RuntimeException, IOException, etc.)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(Exception ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Error Interno del Servidor", ex.getMessage(), request.getRequestURI(), null);
    }

    private ResponseEntity<ApiError> buildResponse(HttpStatus status, String error, String message, String path, List<ApiError.CampoError> campos) {
        ApiError apiError = ApiError.builder()
                .timestamp(OffsetDateTime.now(Clock.system(ZoneId.of("Europe/Madrid"))))
                .status(status.value())
                .error(error)
                .message(message)
                .path(path)
                .erroresCampos(campos)
                .build();
        return ResponseEntity.status(status).body(apiError);
    }

    private String extraerDetalleColumna(String detalle) {
        int inicio = detalle.indexOf("\"");
        int fin = detalle.indexOf("\"", inicio + 1);
        if (inicio != -1 && fin != -1) {
            return detalle.substring(inicio + 1, fin);
        }
        return detalle;
    }
}