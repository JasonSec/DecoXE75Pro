package org.bouncycastle.crypto.digests;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.s;

public class w implements s {

    /* renamed from: a  reason: collision with root package name */
    private b f34578a = new b();

    private static class b extends ByteArrayOutputStream {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public void a(byte[] bArr, int i10) {
            System.arraycopy(this.buf, 0, bArr, i10, size());
        }

        public void reset() {
            super.reset();
            org.bouncycastle.util.a.n(this.buf);
        }
    }

    public String b() {
        return "NULL";
    }

    public int doFinal(byte[] bArr, int i10) {
        int size = this.f34578a.size();
        this.f34578a.a(bArr, i10);
        reset();
        return size;
    }

    public int e() {
        return this.f34578a.size();
    }

    public void reset() {
        this.f34578a.reset();
    }

    public void update(byte b10) {
        this.f34578a.write(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f34578a.write(bArr, i10, i11);
    }
}
