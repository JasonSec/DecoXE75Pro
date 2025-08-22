package org.bouncycastle.cert.crmf;

public class CRMFException extends Exception {
    private Throwable cause;

    public CRMFException(String str) {
        this(str, (Throwable) null);
    }

    public CRMFException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
