package org.bouncycastle.cms.jcajce;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;
import org.bouncycastle.operator.u;
import org.bouncycastle.operator.v;

public class q0 implements v {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final long f22041a;

    class a implements u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f22042a;

        a(org.bouncycastle.asn1.x509.b bVar) {
            this.f22042a = bVar;
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f22042a;
        }

        public InputStream b(InputStream inputStream) {
            InflaterInputStream inflaterInputStream = new InflaterInputStream(inputStream);
            return q0.this.f22041a >= 0 ? new b(inflaterInputStream, q0.this.f22041a) : inflaterInputStream;
        }
    }

    private static class b extends FilterInputStream {

        /* renamed from: a  reason: collision with root package name */
        private long f22044a;

        public b(InputStream inputStream, long j10) {
            super(inputStream);
            this.f22044a = j10;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
            if (r4 >= 0) goto L_0x001b;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int read() throws java.io.IOException {
            /*
                r8 = this;
                long r0 = r8.f22044a
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 < 0) goto L_0x001c
                java.io.InputStream r0 = r8.in
                int r0 = r0.read()
                if (r0 < 0) goto L_0x001b
                long r4 = r8.f22044a
                r6 = 1
                long r4 = r4 - r6
                r8.f22044a = r4
                int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r1 < 0) goto L_0x001c
            L_0x001b:
                return r0
            L_0x001c:
                org.bouncycastle.util.io.StreamOverflowException r0 = new org.bouncycastle.util.io.StreamOverflowException
                java.lang.String r1 = "expanded byte limit exceeded"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.q0.b.read():int");
        }

        public int read(byte[] bArr, int i10, int i11) throws IOException {
            if (i11 < 1) {
                return super.read(bArr, i10, i11);
            }
            long j10 = this.f22044a;
            if (j10 < 1) {
                read();
                return -1;
            }
            if (j10 <= ((long) i11)) {
                i11 = (int) j10;
            }
            int read = this.in.read(bArr, i10, i11);
            if (read > 0) {
                this.f22044a -= (long) read;
            }
            return read;
        }
    }

    public q0() {
        this.f22041a = -1;
    }

    public q0(long j10) {
        this.f22041a = j10;
    }

    public u a(org.bouncycastle.asn1.x509.b bVar) {
        return new a(bVar);
    }
}
