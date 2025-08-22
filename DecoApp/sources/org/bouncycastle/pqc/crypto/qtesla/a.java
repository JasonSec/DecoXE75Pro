package org.bouncycastle.pqc.crypto.qtesla;

import org.bouncycastle.crypto.digests.e;
import org.bouncycastle.crypto.digests.j0;

class a {

    /* renamed from: a  reason: collision with root package name */
    static final int f101655a = 168;

    /* renamed from: b  reason: collision with root package name */
    static final int f101656b = 136;

    a() {
    }

    static void a(byte[] bArr, int i10, int i11, short s10, byte[] bArr2, int i12, int i13) {
        e eVar = new e(128, (byte[]) null, new byte[]{(byte) s10, (byte) (s10 >> 8)});
        eVar.update(bArr2, i12, i13);
        eVar.g(bArr, i10, i11);
    }

    static void b(byte[] bArr, int i10, int i11, short s10, byte[] bArr2, int i12, int i13) {
        e eVar = new e(256, (byte[]) null, new byte[]{(byte) s10, (byte) (s10 >> 8)});
        eVar.update(bArr2, i12, i13);
        eVar.g(bArr, i10, i11);
    }

    static void c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        j0 j0Var = new j0(128);
        j0Var.update(bArr2, i12, i13);
        j0Var.g(bArr, i10, i11);
    }

    static void d(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        j0 j0Var = new j0(256);
        j0Var.update(bArr2, i12, i13);
        j0Var.g(bArr, i10, i11);
    }
}
