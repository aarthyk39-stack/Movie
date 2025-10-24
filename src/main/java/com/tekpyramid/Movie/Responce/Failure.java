package com.tekpyramid.Movie.Responce;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class Failure {

    private String message;
    private boolean error;
    private HttpStatus httpStatus;
    private Object data;
}
