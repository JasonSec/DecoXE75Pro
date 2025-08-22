package org.bouncycastle.asn1;

import java.io.InputStream;

abstract class l3 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    protected final InputStream f96512a;

    /* renamed from: b  reason: collision with root package name */
    private int f96513b;

    l3(InputStream inputStream, int i10) {
        this.f96512a = inputStream;
        this.f96513b = i10;
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f96513b;
    }

    /* access modifiers changed from: protected */
    public void c(boolean z10) {
        InputStream inputStream = this.f96512a;
        if (inputStream instanceof i3) {
            ((i3) inputStream).g(z10);
        }
    }
}
