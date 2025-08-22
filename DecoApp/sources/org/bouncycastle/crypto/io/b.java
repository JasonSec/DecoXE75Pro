package org.bouncycastle.crypto.io;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.modes.a;

public class b extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    private h f50478a;

    /* renamed from: b  reason: collision with root package name */
    private k0 f50479b;

    /* renamed from: c  reason: collision with root package name */
    private a f50480c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f50481d = new byte[1];

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50482e;

    public b(OutputStream outputStream, h hVar) {
        super(outputStream);
        this.f50478a = hVar;
    }

    public b(OutputStream outputStream, k0 k0Var) {
        super(outputStream);
        this.f50479b = k0Var;
    }

    public b(OutputStream outputStream, a aVar) {
        super(outputStream);
        this.f50480c = aVar;
    }

    private void a(int i10, boolean z10) {
        if (z10) {
            h hVar = this.f50478a;
            if (hVar != null) {
                i10 = hVar.c(i10);
            } else {
                a aVar = this.f50480c;
                if (aVar != null) {
                    i10 = aVar.e(i10);
                }
            }
        } else {
            h hVar2 = this.f50478a;
            if (hVar2 != null) {
                i10 = hVar2.e(i10);
            } else {
                a aVar2 = this.f50480c;
                if (aVar2 != null) {
                    i10 = aVar2.d(i10);
                }
            }
        }
        byte[] bArr = this.f50482e;
        if (bArr == null || bArr.length < i10) {
            this.f50482e = new byte[i10];
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0057 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void close() throws java.io.IOException {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            r4.a(r1, r0)
            org.bouncycastle.crypto.h r0 = r4.f50478a     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            if (r0 == 0) goto L_0x0019
            byte[] r2 = r4.f50482e     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            int r0 = r0.a(r2, r1)     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            if (r0 == 0) goto L_0x0034
            java.io.OutputStream r2 = r4.out     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            byte[] r3 = r4.f50482e     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            r2.write(r3, r1, r0)     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            goto L_0x0034
        L_0x0019:
            org.bouncycastle.crypto.modes.a r0 = r4.f50480c     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            if (r0 == 0) goto L_0x002d
            byte[] r2 = r4.f50482e     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            int r0 = r0.doFinal(r2, r1)     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            if (r0 == 0) goto L_0x0034
            java.io.OutputStream r2 = r4.out     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            byte[] r3 = r4.f50482e     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            r2.write(r3, r1, r0)     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            goto L_0x0034
        L_0x002d:
            org.bouncycastle.crypto.k0 r0 = r4.f50479b     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
            if (r0 == 0) goto L_0x0034
            r0.reset()     // Catch:{ InvalidCipherTextException -> 0x003f, Exception -> 0x0036 }
        L_0x0034:
            r0 = 0
            goto L_0x0048
        L_0x0036:
            r0 = move-exception
            org.bouncycastle.crypto.io.CipherIOException r1 = new org.bouncycastle.crypto.io.CipherIOException
            java.lang.String r2 = "Error closing stream: "
            r1.<init>(r2, r0)
            goto L_0x0047
        L_0x003f:
            r0 = move-exception
            org.bouncycastle.crypto.io.InvalidCipherTextIOException r1 = new org.bouncycastle.crypto.io.InvalidCipherTextIOException
            java.lang.String r2 = "Error finalising cipher data"
            r1.<init>(r2, r0)
        L_0x0047:
            r0 = r1
        L_0x0048:
            r4.flush()     // Catch:{ IOException -> 0x0051 }
            java.io.OutputStream r1 = r4.out     // Catch:{ IOException -> 0x0051 }
            r1.close()     // Catch:{ IOException -> 0x0051 }
            goto L_0x0055
        L_0x0051:
            r1 = move-exception
            if (r0 != 0) goto L_0x0055
            r0 = r1
        L_0x0055:
            if (r0 != 0) goto L_0x0058
            return
        L_0x0058:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.io.b.close():void");
    }

    public void flush() throws IOException {
        this.out.flush();
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f50481d;
        byte b10 = (byte) i10;
        bArr[0] = b10;
        k0 k0Var = this.f50479b;
        if (k0Var != null) {
            this.out.write(k0Var.e(b10));
        } else {
            write(bArr, 0, 1);
        }
    }

    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        a(i11, false);
        h hVar = this.f50478a;
        if (hVar != null) {
            int h10 = hVar.h(bArr, i10, i11, this.f50482e, 0);
            if (h10 != 0) {
                this.out.write(this.f50482e, 0, h10);
                return;
            }
            return;
        }
        a aVar = this.f50480c;
        if (aVar != null) {
            int c10 = aVar.c(bArr, i10, i11, this.f50482e, 0);
            if (c10 != 0) {
                this.out.write(this.f50482e, 0, c10);
                return;
            }
            return;
        }
        this.f50479b.c(bArr, i10, i11, this.f50482e, 0);
        this.out.write(this.f50482e, 0, i11);
    }
}
