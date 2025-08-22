package org.bouncycastle.cmc;

public class CMCException extends Exception {
    private final Throwable cause;

    public CMCException(String str) {
        this(str, (Throwable) null);
    }

    public CMCException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
