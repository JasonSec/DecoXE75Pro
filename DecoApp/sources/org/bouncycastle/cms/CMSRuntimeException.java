package org.bouncycastle.cms;

public class CMSRuntimeException extends RuntimeException {

    /* renamed from: e  reason: collision with root package name */
    Exception f21707e;

    public CMSRuntimeException(String str) {
        super(str);
    }

    public CMSRuntimeException(String str, Exception exc) {
        super(str);
        this.f21707e = exc;
    }

    public Throwable getCause() {
        return this.f21707e;
    }

    public Exception getUnderlyingException() {
        return this.f21707e;
    }
}
