package org.bouncycastle.cms;

public class CMSException extends Exception {

    /* renamed from: e  reason: collision with root package name */
    Exception f21706e;

    public CMSException(String str) {
        super(str);
    }

    public CMSException(String str, Exception exc) {
        super(str);
        this.f21706e = exc;
    }

    public Throwable getCause() {
        return this.f21706e;
    }

    public Exception getUnderlyingException() {
        return this.f21706e;
    }
}
