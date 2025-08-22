package org.bouncycastle.cms;

public class CMSAttributeTableGenerationException extends CMSRuntimeException {

    /* renamed from: e  reason: collision with root package name */
    Exception f21705e;

    public CMSAttributeTableGenerationException(String str) {
        super(str);
    }

    public CMSAttributeTableGenerationException(String str, Exception exc) {
        super(str);
        this.f21705e = exc;
    }

    public Throwable getCause() {
        return this.f21705e;
    }

    public Exception getUnderlyingException() {
        return this.f21705e;
    }
}
