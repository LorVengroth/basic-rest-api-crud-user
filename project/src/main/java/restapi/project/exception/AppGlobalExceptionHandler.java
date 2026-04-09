package restapi.project.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;


@RestControllerAdvice
public class AppGlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public RestErrorResponse handleValidation(MethodArgumentNotValidException e){

        List<FieldResponse> fields = new ArrayList<>();
        e.getFieldErrors()
                .forEach(
                        fieldError -> {
                            fields.add(new FieldResponse(fieldError.getField() , fieldError.getDefaultMessage()));
                        }
                );

        return RestErrorResponse.builder()
                .message("Request data is invalid")
                .code(HttpStatus.BAD_REQUEST.value())
                .status(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .timestamp(Instant.now())
                .errorDetail(fields )
                .build();
    }
}
