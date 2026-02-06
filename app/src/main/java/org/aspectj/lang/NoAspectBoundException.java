package org.aspectj.lang;

public class NoAspectBoundException extends RuntimeException {
    Throwable cause;

    public NoAspectBoundException() {
    }

    public NoAspectBoundException(String str, Throwable th) {
        if (th != null) {
            str = "Exception while initializing " + str + ": " + th;
        }
        super(str);
        this.cause = th;
    }

    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
