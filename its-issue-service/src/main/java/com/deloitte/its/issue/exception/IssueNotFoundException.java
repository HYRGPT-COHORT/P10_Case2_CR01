package com.deloitte.its.issue.exception;

/**
 * Custom exception thrown when an Issue is not found
 */
public class IssueNotFoundException extends RuntimeException {

    public IssueNotFoundException(String message) {
        super(message);
    }

    public IssueNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
