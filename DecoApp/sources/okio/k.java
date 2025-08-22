package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

public final class k implements y {

    /* renamed from: f  reason: collision with root package name */
    private static final byte f94298f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f94299g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final byte f94300h = 3;

    /* renamed from: i  reason: collision with root package name */
    private static final byte f94301i = 4;

    /* renamed from: j  reason: collision with root package name */
    private static final byte f94302j = 0;

    /* renamed from: k  reason: collision with root package name */
    private static final byte f94303k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final byte f94304l = 2;

    /* renamed from: m  reason: collision with root package name */
    private static final byte f94305m = 3;

    /* renamed from: a  reason: collision with root package name */
    private int f94306a = 0;

    /* renamed from: b  reason: collision with root package name */
    private final e f94307b;

    /* renamed from: c  reason: collision with root package name */
    private final Inflater f94308c;

    /* renamed from: d  reason: collision with root package name */
    private final n f94309d;

    /* renamed from: e  reason: collision with root package name */
    private final CRC32 f94310e = new CRC32();

    public k(y yVar) {
        if (yVar != null) {
            Inflater inflater = new Inflater(true);
            this.f94308c = inflater;
            e d10 = o.d(yVar);
            this.f94307b = d10;
            this.f94309d = new n(d10, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    private void a(String str, int i10, int i11) throws IOException {
        if (i11 != i10) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}));
        }
    }

    private void c() throws IOException {
        this.f94307b.J1(10);
        byte x10 = this.f94307b.buffer().x(3);
        boolean z10 = ((x10 >> 1) & 1) == 1;
        if (z10) {
            g(this.f94307b.buffer(), 0, 10);
        }
        a("ID1ID2", 8075, this.f94307b.readShort());
        this.f94307b.skip(8);
        if (((x10 >> 2) & 1) == 1) {
            this.f94307b.J1(2);
            if (z10) {
                g(this.f94307b.buffer(), 0, 2);
            }
            long o12 = (long) this.f94307b.buffer().o1();
            this.f94307b.J1(o12);
            if (z10) {
                g(this.f94307b.buffer(), 0, o12);
            }
            this.f94307b.skip(o12);
        }
        if (((x10 >> 3) & 1) == 1) {
            long P1 = this.f94307b.P1((byte) 0);
            if (P1 != -1) {
                if (z10) {
                    g(this.f94307b.buffer(), 0, P1 + 1);
                }
                this.f94307b.skip(P1 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((x10 >> 4) & 1) == 1) {
            long P12 = this.f94307b.P1((byte) 0);
            if (P12 != -1) {
                if (z10) {
                    g(this.f94307b.buffer(), 0, P12 + 1);
                }
                this.f94307b.skip(P12 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z10) {
            a("FHCRC", this.f94307b.o1(), (short) ((int) this.f94310e.getValue()));
            this.f94310e.reset();
        }
    }

    private void e() throws IOException {
        a("CRC", this.f94307b.s3(), (int) this.f94310e.getValue());
        a("ISIZE", this.f94307b.s3(), (int) this.f94308c.getBytesWritten());
    }

    private void g(c cVar, long j10, long j11) {
        v vVar = cVar.f94276a;
        while (true) {
            int i10 = vVar.f94360c;
            int i11 = vVar.f94359b;
            if (j10 < ((long) (i10 - i11))) {
                break;
            }
            j10 -= (long) (i10 - i11);
            vVar = vVar.f94363f;
        }
        while (j11 > 0) {
            int i12 = (int) (((long) vVar.f94359b) + j10);
            int min = (int) Math.min((long) (vVar.f94360c - i12), j11);
            this.f94310e.update(vVar.f94358a, i12, min);
            j11 -= (long) min;
            vVar = vVar.f94363f;
            j10 = 0;
        }
    }

    public long J3(c cVar, long j10) throws IOException {
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        } else if (i10 == 0) {
            return 0;
        } else {
            if (this.f94306a == 0) {
                c();
                this.f94306a = 1;
            }
            if (this.f94306a == 1) {
                long j11 = cVar.f94277b;
                long J3 = this.f94309d.J3(cVar, j10);
                if (J3 != -1) {
                    g(cVar, j11, J3);
                    return J3;
                }
                this.f94306a = 2;
            }
            if (this.f94306a == 2) {
                e();
                this.f94306a = 3;
                if (!this.f94307b.v2()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1;
        }
    }

    public void close() throws IOException {
        this.f94309d.close();
    }

    public z timeout() {
        return this.f94307b.timeout();
    }
}
