package jcifs.spnego;

import java.io.IOException;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f92124a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f92125b;

    public byte[] a() {
        return this.f92125b;
    }

    public byte[] b() {
        return this.f92124a;
    }

    /* access modifiers changed from: protected */
    public abstract void c(byte[] bArr) throws IOException;

    public void d(byte[] bArr) {
        this.f92125b = bArr;
    }

    public void e(byte[] bArr) {
        this.f92124a = bArr;
    }

    public abstract byte[] f();
}
