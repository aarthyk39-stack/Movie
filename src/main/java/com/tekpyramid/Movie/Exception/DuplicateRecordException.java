package com.tekpyramid.Movie.Exception;

public class DuplicateRecordException extends RuntimeException {
    public DuplicateRecordException(String message) {
        super(message);
    }

    public DuplicateRecordException() {
        super("Duplicate Record Already Exist");
    }
}
