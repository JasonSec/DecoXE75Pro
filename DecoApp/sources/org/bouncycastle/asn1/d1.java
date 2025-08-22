package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public abstract class d1 extends p {

    /* renamed from: b  reason: collision with root package name */
    private boolean f96088b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f96089c;

    /* renamed from: d  reason: collision with root package name */
    private int f96090d;

    protected d1(OutputStream outputStream) {
        super(outputStream);
    }

    protected d1(OutputStream outputStream, int i10, boolean z10) {
        super(outputStream);
        this.f96089c = z10;
        this.f96090d = i10;
    }

    private void d(int i10) throws IOException {
        this.f96704a.write(i10);
        this.f96704a.write(128);
    }

    public OutputStream a() {
        return this.f96704a;
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        this.f96704a.write(0);
        this.f96704a.write(0);
        if (this.f96088b && this.f96089c) {
            this.f96704a.write(0);
            this.f96704a.write(0);
        }
    }

    /* access modifiers changed from: protected */
    public void c(int i10) throws IOException {
        if (this.f96088b) {
            int i11 = this.f96090d | 128;
            if (this.f96089c) {
                d(i11 | 32);
            } else if ((i10 & 32) != 0) {
                i10 = i11 | 32;
            } else {
                d(i11);
                return;
            }
        }
        d(i10);
    }
}
