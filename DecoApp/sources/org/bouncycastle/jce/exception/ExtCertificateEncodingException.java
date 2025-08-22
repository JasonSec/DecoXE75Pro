package org.bouncycastle.jce.exception;

import java.security.cert.CertificateEncodingException;
import so.a;

public class ExtCertificateEncodingException extends CertificateEncodingException implements a {
    private Throwable cause;

    public ExtCertificateEncodingException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
