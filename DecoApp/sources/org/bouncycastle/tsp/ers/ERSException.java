package org.bouncycastle.tsp.ers;

public class ERSException extends Exception {
    private final Throwable cause;

    public ERSException(String str) {
        this(str, (Throwable) null);
    }

    public ERSException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
