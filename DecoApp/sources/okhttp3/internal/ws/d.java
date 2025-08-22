package okhttp3.internal.ws;

import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.IOException;
import java.util.Random;
import okio.ByteString;
import okio.c;
import okio.x;
import okio.z;

final class d {

    /* renamed from: a  reason: collision with root package name */
    final boolean f94058a;

    /* renamed from: b  reason: collision with root package name */
    final Random f94059b;

    /* renamed from: c  reason: collision with root package name */
    final okio.d f94060c;

    /* renamed from: d  reason: collision with root package name */
    final c f94061d;

    /* renamed from: e  reason: collision with root package name */
    boolean f94062e;

    /* renamed from: f  reason: collision with root package name */
    final c f94063f = new c();

    /* renamed from: g  reason: collision with root package name */
    final a f94064g = new a();

    /* renamed from: h  reason: collision with root package name */
    boolean f94065h;

    /* renamed from: i  reason: collision with root package name */
    private final byte[] f94066i;

    /* renamed from: j  reason: collision with root package name */
    private final c.C0602c f94067j;

    final class a implements x {

        /* renamed from: a  reason: collision with root package name */
        int f94068a;

        /* renamed from: b  reason: collision with root package name */
        long f94069b;

        /* renamed from: c  reason: collision with root package name */
        boolean f94070c;

        /* renamed from: d  reason: collision with root package name */
        boolean f94071d;

        a() {
        }

        public void R0(c cVar, long j10) throws IOException {
            if (!this.f94071d) {
                d.this.f94063f.R0(cVar, j10);
                boolean z10 = this.f94070c && this.f94069b != -1 && d.this.f94063f.x1() > this.f94069b - 8192;
                long g10 = d.this.f94063f.g();
                if (g10 > 0 && !z10) {
                    d.this.d(this.f94068a, g10, this.f94070c, false);
                    this.f94070c = false;
                    return;
                }
                return;
            }
            throw new IOException(l.f58357d);
        }

        public void close() throws IOException {
            if (!this.f94071d) {
                d dVar = d.this;
                dVar.d(this.f94068a, dVar.f94063f.x1(), this.f94070c, true);
                this.f94071d = true;
                d.this.f94065h = false;
                return;
            }
            throw new IOException(l.f58357d);
        }

        public void flush() throws IOException {
            if (!this.f94071d) {
                d dVar = d.this;
                dVar.d(this.f94068a, dVar.f94063f.x1(), this.f94070c, false);
                this.f94070c = false;
                return;
            }
            throw new IOException(l.f58357d);
        }

        public z timeout() {
            return d.this.f94060c.timeout();
        }
    }

    d(boolean z10, okio.d dVar, Random random) {
        if (dVar == null) {
            throw new NullPointerException("sink == null");
        } else if (random != null) {
            this.f94058a = z10;
            this.f94060c = dVar;
            this.f94061d = dVar.buffer();
            this.f94059b = random;
            c.C0602c cVar = null;
            this.f94066i = z10 ? new byte[4] : null;
            this.f94067j = z10 ? new c.C0602c() : cVar;
        } else {
            throw new NullPointerException("random == null");
        }
    }

    private void c(int i10, ByteString byteString) throws IOException {
        if (!this.f94062e) {
            int size = byteString.size();
            if (((long) size) <= 125) {
                this.f94061d.writeByte(i10 | 128);
                if (this.f94058a) {
                    this.f94061d.writeByte(size | 128);
                    this.f94059b.nextBytes(this.f94066i);
                    this.f94061d.write(this.f94066i);
                    if (size > 0) {
                        long x12 = this.f94061d.x1();
                        this.f94061d.D3(byteString);
                        this.f94061d.I(this.f94067j);
                        this.f94067j.g(x12);
                        b.c(this.f94067j, this.f94066i);
                        this.f94067j.close();
                    }
                } else {
                    this.f94061d.writeByte(size);
                    this.f94061d.D3(byteString);
                }
                this.f94060c.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException(l.f58357d);
    }

    /* access modifiers changed from: package-private */
    public x a(int i10, long j10) {
        if (!this.f94065h) {
            this.f94065h = true;
            a aVar = this.f94064g;
            aVar.f94068a = i10;
            aVar.f94069b = j10;
            aVar.f94070c = true;
            aVar.f94071d = false;
            return aVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    /* access modifiers changed from: package-private */
    public void b(int i10, ByteString byteString) throws IOException {
        ByteString byteString2 = ByteString.EMPTY;
        if (!(i10 == 0 && byteString == null)) {
            if (i10 != 0) {
                b.d(i10);
            }
            c cVar = new c();
            cVar.writeShort(i10);
            if (byteString != null) {
                cVar.D3(byteString);
            }
            byteString2 = cVar.a3();
        }
        try {
            c(8, byteString2);
        } finally {
            this.f94062e = true;
        }
    }

    /* access modifiers changed from: package-private */
    public void d(int i10, long j10, boolean z10, boolean z11) throws IOException {
        if (!this.f94062e) {
            int i11 = 0;
            if (!z10) {
                i10 = 0;
            }
            if (z11) {
                i10 |= 128;
            }
            this.f94061d.writeByte(i10);
            if (this.f94058a) {
                i11 = 128;
            }
            if (j10 <= 125) {
                this.f94061d.writeByte(((int) j10) | i11);
            } else if (j10 <= 65535) {
                this.f94061d.writeByte(i11 | 126);
                this.f94061d.writeShort((int) j10);
            } else {
                this.f94061d.writeByte(i11 | 127);
                this.f94061d.writeLong(j10);
            }
            if (this.f94058a) {
                this.f94059b.nextBytes(this.f94066i);
                this.f94061d.write(this.f94066i);
                if (j10 > 0) {
                    long x12 = this.f94061d.x1();
                    this.f94061d.R0(this.f94063f, j10);
                    this.f94061d.I(this.f94067j);
                    this.f94067j.g(x12);
                    b.c(this.f94067j, this.f94066i);
                    this.f94067j.close();
                }
            } else {
                this.f94061d.R0(this.f94063f, j10);
            }
            this.f94060c.c0();
            return;
        }
        throw new IOException(l.f58357d);
    }

    /* access modifiers changed from: package-private */
    public void e(ByteString byteString) throws IOException {
        c(9, byteString);
    }

    /* access modifiers changed from: package-private */
    public void f(ByteString byteString) throws IOException {
        c(10, byteString);
    }
}
