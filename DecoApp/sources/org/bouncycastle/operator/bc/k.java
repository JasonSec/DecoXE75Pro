package org.bouncycastle.operator.bc;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.s;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;

public class k implements p {

    /* renamed from: a  reason: collision with root package name */
    private l f101037a = j.f101034b;

    class a implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f101038a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f101039b;

        a(org.bouncycastle.asn1.x509.b bVar, b bVar2) {
            this.f101038a = bVar;
            this.f101039b = bVar2;
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f101038a;
        }

        public byte[] c() {
            return this.f101039b.a();
        }

        public OutputStream getOutputStream() {
            return this.f101039b;
        }
    }

    private class b extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private s f101041a;

        b(s sVar) {
            this.f101041a = sVar;
        }

        /* access modifiers changed from: package-private */
        public byte[] a() {
            byte[] bArr = new byte[this.f101041a.e()];
            this.f101041a.doFinal(bArr, 0);
            return bArr;
        }

        public void write(int i10) throws IOException {
            this.f101041a.update((byte) i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f101041a.update(bArr, 0, bArr.length);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f101041a.update(bArr, i10, i11);
        }
    }

    public o a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
        return new a(bVar, new b(this.f101037a.a(bVar)));
    }
}
