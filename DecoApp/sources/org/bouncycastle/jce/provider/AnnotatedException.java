package org.bouncycastle.jce.provider;

import so.a;

public class AnnotatedException extends Exception implements a {
    private Throwable _underlyingException;

    public AnnotatedException(String str) {
        this(str, (Throwable) null);
    }

    public AnnotatedException(String str, Throwable th2) {
        super(str);
        this._underlyingException = th2;
    }

    public Throwable getCause() {
        return this._underlyingException;
    }

    /* access modifiers changed from: package-private */
    public Throwable getUnderlyingException() {
        return this._underlyingException;
    }
}
