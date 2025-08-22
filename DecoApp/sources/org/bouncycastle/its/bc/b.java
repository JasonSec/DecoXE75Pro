package org.bouncycastle.its.bc;

import java.io.IOException;
import java.io.OutputStream;
import oo.c;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.signers.f;
import org.bouncycastle.crypto.v;
import org.bouncycastle.oer.its.e1;
import org.bouncycastle.oer.its.k2;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.j;
import org.bouncycastle.operator.g;

public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.its.a f16372a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f16373b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final org.bouncycastle.asn1.x509.b f16374c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final m0 f16375d;

    /* renamed from: e  reason: collision with root package name */
    private final int f16376e;

    class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f16377a;

        a(s sVar) {
            this.f16377a = sVar;
        }

        public void write(int i10) throws IOException {
            this.f16377a.update((byte) i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f16377a.update(bArr, 0, bArr.length);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f16377a.update(bArr, i10, i11);
        }
    }

    /* renamed from: org.bouncycastle.its.bc.b$b  reason: collision with other inner class name */
    class C0174b implements g {

        /* renamed from: a  reason: collision with root package name */
        final org.bouncycastle.crypto.signers.a f16379a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OutputStream f16380b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ s f16381c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ byte[] f16382d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ byte[] f16383e;

        C0174b(OutputStream outputStream, s sVar, byte[] bArr, byte[] bArr2) throws OperatorCreationException {
            this.f16380b = outputStream;
            this.f16381c = sVar;
            this.f16382d = bArr;
            this.f16383e = bArr2;
            this.f16379a = new org.bouncycastle.crypto.signers.a(new f(), j.f101034b.a(b.this.f16374c));
        }

        public org.bouncycastle.asn1.x509.b a() {
            return null;
        }

        public OutputStream getOutputStream() {
            return this.f16380b;
        }

        public boolean verify(byte[] bArr) {
            int e10 = this.f16381c.e();
            byte[] bArr2 = new byte[e10];
            this.f16381c.doFinal(bArr2, 0);
            this.f16379a.a(false, b.this.f16375d);
            this.f16379a.update(bArr2, 0, e10);
            byte[] bArr3 = this.f16382d;
            if (bArr3 == null || !org.bouncycastle.util.a.g(bArr2, bArr3)) {
                org.bouncycastle.crypto.signers.a aVar = this.f16379a;
                byte[] bArr4 = this.f16383e;
                aVar.update(bArr4, 0, bArr4.length);
            } else {
                int e11 = this.f16381c.e();
                byte[] bArr5 = new byte[e11];
                this.f16381c.doFinal(bArr5, 0);
                this.f16379a.update(bArr5, 0, e11);
            }
            return this.f16379a.b(bArr);
        }
    }

    public b(org.bouncycastle.its.a aVar) throws IOException {
        org.bouncycastle.asn1.x509.b bVar;
        this.f16372a = aVar;
        this.f16373b = aVar.getEncoded();
        k2 n02 = aVar.e().b().S().n0();
        if (n02.Q() instanceof e1) {
            e1 Q = e1.Q(n02.Q());
            this.f16376e = Q.K();
            int K = Q.K();
            if (K == 0) {
                bVar = new org.bouncycastle.asn1.x509.b(d.f96586c);
            } else if (K == 1) {
                bVar = new org.bouncycastle.asn1.x509.b(d.f96586c);
            } else if (K == 3) {
                bVar = new org.bouncycastle.asn1.x509.b(d.f96588d);
            } else {
                throw new IllegalStateException("unknown key type");
            }
            this.f16374c = bVar;
            this.f16375d = (m0) new f(Q).c();
            return;
        }
        throw new IllegalStateException("not public verification key");
    }

    public org.bouncycastle.its.a b() {
        return this.f16372a;
    }

    public boolean c() {
        return this.f16372a != null;
    }

    public g get(int i10) throws OperatorCreationException {
        if (this.f16376e == i10) {
            v a10 = j.f101034b.a(this.f16374c);
            byte[] bArr = new byte[a10.e()];
            byte[] bArr2 = this.f16373b;
            a10.update(bArr2, 0, bArr2.length);
            a10.doFinal(bArr, 0);
            byte[] bArr3 = this.f16372a.a().S() ? new byte[a10.e()] : null;
            if (bArr3 != null) {
                byte[] a11 = org.bouncycastle.oer.b.a(this.f16372a.e().b().S(), wo.a.L);
                a10.update(a11, 0, a11.length);
                a10.doFinal(bArr3, 0);
            }
            return new C0174b(new a(a10), a10, bArr3, bArr);
        }
        throw new OperatorCreationException("wrong verifier for algorithm: " + i10);
    }
}
