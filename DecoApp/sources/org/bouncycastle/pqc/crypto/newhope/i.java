package org.bouncycastle.pqc.crypto.newhope;

import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.y;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f101627a;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final org.bouncycastle.crypto.c f101628a;

        /* renamed from: b  reason: collision with root package name */
        private final c f101629b;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f101630c = null;

        /* renamed from: d  reason: collision with root package name */
        private boolean f101631d = false;

        public b(SecureRandom secureRandom) {
            c cVar = new c();
            this.f101629b = cVar;
            e eVar = new e();
            eVar.a(new y(secureRandom, 2048));
            org.bouncycastle.crypto.c b10 = eVar.b();
            this.f101628a = b10;
            cVar.b(b10.a());
        }

        public i a(byte[] bArr) {
            if (!this.f101631d) {
                this.f101631d = true;
                return new i(this.f101629b.a(new h(bArr)), this.f101630c);
            }
            throw new IllegalStateException("builder already used");
        }

        public byte[] b() {
            return ((h) this.f101628a.b()).f();
        }

        public b c(byte[] bArr) {
            this.f101630c = org.bouncycastle.util.a.p(bArr);
            return this;
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        protected final SecureRandom f101632a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f101633b = null;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f101634c = null;

        /* renamed from: d  reason: collision with root package name */
        private boolean f101635d = false;

        public c(SecureRandom secureRandom) {
            this.f101632a = secureRandom;
        }

        public i a() {
            if (!this.f101635d) {
                this.f101635d = true;
                return new i(this.f101634c, this.f101633b);
            }
            throw new IllegalStateException("builder already used");
        }

        public byte[] b(byte[] bArr) {
            zo.c a10 = new d(this.f101632a).a(new h(bArr));
            this.f101634c = a10.b();
            return ((h) a10.a()).f();
        }

        public c c(byte[] bArr) {
            this.f101633b = org.bouncycastle.util.a.p(bArr);
            return this;
        }
    }

    private i(byte[] bArr, byte[] bArr2) {
        j0 j0Var = new j0(256);
        this.f101627a = j0Var;
        j0Var.update(bArr, 0, bArr.length);
        if (bArr2 != null) {
            j0Var.update(bArr2, 0, bArr2.length);
        }
        org.bouncycastle.util.a.d0(bArr, (byte) 0);
    }

    private static void b(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    public byte[] a(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        this.f101627a.g(bArr2, 0, length);
        b(bArr, bArr2);
        org.bouncycastle.util.a.d0(bArr2, (byte) 0);
        return bArr;
    }
}
