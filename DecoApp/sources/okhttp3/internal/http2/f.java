package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.z0;
import okhttp3.internal.http2.b;
import okio.ByteString;
import okio.c;
import okio.e;
import okio.y;
import okio.z;
import org.xbill.DNS.TTL;

final class f implements Closeable {

    /* renamed from: e  reason: collision with root package name */
    static final Logger f93867e = Logger.getLogger(c.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final e f93868a;

    /* renamed from: b  reason: collision with root package name */
    private final a f93869b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f93870c;

    /* renamed from: d  reason: collision with root package name */
    final b.a f93871d;

    static final class a implements y {

        /* renamed from: a  reason: collision with root package name */
        private final e f93872a;

        /* renamed from: b  reason: collision with root package name */
        int f93873b;

        /* renamed from: c  reason: collision with root package name */
        byte f93874c;

        /* renamed from: d  reason: collision with root package name */
        int f93875d;

        /* renamed from: e  reason: collision with root package name */
        int f93876e;

        /* renamed from: f  reason: collision with root package name */
        short f93877f;

        a(e eVar) {
            this.f93872a = eVar;
        }

        private void a() throws IOException {
            int i10 = this.f93875d;
            int m10 = f.m(this.f93872a);
            this.f93876e = m10;
            this.f93873b = m10;
            byte readByte = (byte) (this.f93872a.readByte() & 255);
            this.f93874c = (byte) (this.f93872a.readByte() & 255);
            Logger logger = f.f93867e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(c.b(true, this.f93875d, this.f93873b, readByte, this.f93874c));
            }
            int readInt = this.f93872a.readInt() & Integer.MAX_VALUE;
            this.f93875d = readInt;
            if (readByte != 9) {
                throw c.d("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
            } else if (readInt != i10) {
                throw c.d("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        public long J3(c cVar, long j10) throws IOException {
            while (true) {
                int i10 = this.f93876e;
                if (i10 == 0) {
                    this.f93872a.skip((long) this.f93877f);
                    this.f93877f = 0;
                    if ((this.f93874c & 4) != 0) {
                        return -1;
                    }
                    a();
                } else {
                    long J3 = this.f93872a.J3(cVar, Math.min(j10, (long) i10));
                    if (J3 == -1) {
                        return -1;
                    }
                    this.f93876e = (int) (((long) this.f93876e) - J3);
                    return J3;
                }
            }
        }

        public void close() throws IOException {
        }

        public z timeout() {
            return this.f93872a.timeout();
        }
    }

    interface b {
        void a(boolean z10, k kVar);

        void b(boolean z10, int i10, int i11, List<a> list);

        void c(int i10, long j10);

        void d(int i10, String str, ByteString byteString, String str2, int i11, long j10);

        void e(int i10, int i11, List<a> list) throws IOException;

        void f();

        void g(boolean z10, int i10, e eVar, int i11) throws IOException;

        void h(boolean z10, int i10, int i11);

        void i(int i10, int i11, int i12, boolean z10);

        void j(int i10, ErrorCode errorCode);

        void k(int i10, ErrorCode errorCode, ByteString byteString);
    }

    f(e eVar, boolean z10) {
        this.f93868a = eVar;
        this.f93870c = z10;
        a aVar = new a(eVar);
        this.f93869b = aVar;
        this.f93871d = new b.a(4096, aVar);
    }

    private void A(b bVar, int i10, byte b10, int i11) throws IOException {
        if (i11 != 0) {
            throw c.d("TYPE_SETTINGS streamId != 0", new Object[0]);
        } else if ((b10 & 1) != 0) {
            if (i10 == 0) {
                bVar.f();
                return;
            }
            throw c.d("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        } else if (i10 % 6 == 0) {
            k kVar = new k();
            for (int i12 = 0; i12 < i10; i12 += 6) {
                short readShort = this.f93868a.readShort() & z0.f92958d;
                int readInt = this.f93868a.readInt();
                if (readShort != 2) {
                    if (readShort == 3) {
                        readShort = 4;
                    } else if (readShort != 4) {
                        if (readShort == 5 && (readInt < 16384 || readInt > 16777215)) {
                            throw c.d("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                        }
                    } else if (readInt >= 0) {
                        readShort = 7;
                    } else {
                        throw c.d("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    }
                } else if (!(readInt == 0 || readInt == 1)) {
                    throw c.d("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
                kVar.k(readShort, readInt);
            }
            bVar.a(false, kVar);
        } else {
            throw c.d("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i10));
        }
    }

    private void B(b bVar, int i10, byte b10, int i11) throws IOException {
        if (i10 == 4) {
            long readInt = ((long) this.f93868a.readInt()) & TTL.MAX_VALUE;
            if (readInt != 0) {
                bVar.c(i11, readInt);
            } else {
                throw c.d("windowSizeIncrement was 0", Long.valueOf(readInt));
            }
        } else {
            throw c.d("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i10));
        }
    }

    static int a(int i10, byte b10, short s10) throws IOException {
        if ((b10 & 8) != 0) {
            i10--;
        }
        if (s10 <= i10) {
            return (short) (i10 - s10);
        }
        throw c.d("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s10), Integer.valueOf(i10));
    }

    private void g(b bVar, int i10, byte b10, int i11) throws IOException {
        short s10 = 0;
        if (i11 != 0) {
            boolean z10 = true;
            boolean z11 = (b10 & 1) != 0;
            if ((b10 & 32) == 0) {
                z10 = false;
            }
            if (!z10) {
                if ((b10 & 8) != 0) {
                    s10 = (short) (this.f93868a.readByte() & 255);
                }
                bVar.g(z11, i11, this.f93868a, a(i10, b10, s10));
                this.f93868a.skip((long) s10);
                return;
            }
            throw c.d("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        throw c.d("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
    }

    private void h(b bVar, int i10, byte b10, int i11) throws IOException {
        if (i10 < 8) {
            throw c.d("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i10));
        } else if (i11 == 0) {
            int readInt = this.f93868a.readInt();
            int readInt2 = this.f93868a.readInt();
            int i12 = i10 - 8;
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt2);
            if (fromHttp2 != null) {
                ByteString byteString = ByteString.EMPTY;
                if (i12 > 0) {
                    byteString = this.f93868a.a2((long) i12);
                }
                bVar.k(readInt, fromHttp2, byteString);
                return;
            }
            throw c.d("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
        } else {
            throw c.d("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
    }

    private List<a> j(int i10, short s10, byte b10, int i11) throws IOException {
        a aVar = this.f93869b;
        aVar.f93876e = i10;
        aVar.f93873b = i10;
        aVar.f93877f = s10;
        aVar.f93874c = b10;
        aVar.f93875d = i11;
        this.f93871d.l();
        return this.f93871d.e();
    }

    private void l(b bVar, int i10, byte b10, int i11) throws IOException {
        short s10 = 0;
        if (i11 != 0) {
            boolean z10 = (b10 & 1) != 0;
            if ((b10 & 8) != 0) {
                s10 = (short) (this.f93868a.readByte() & 255);
            }
            if ((b10 & 32) != 0) {
                r(bVar, i11);
                i10 -= 5;
            }
            bVar.b(z10, i11, -1, j(a(i10, b10, s10), s10, b10, i11));
            return;
        }
        throw c.d("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    static int m(e eVar) throws IOException {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    private void q(b bVar, int i10, byte b10, int i11) throws IOException {
        boolean z10 = false;
        if (i10 != 8) {
            throw c.d("TYPE_PING length != 8: %s", Integer.valueOf(i10));
        } else if (i11 == 0) {
            int readInt = this.f93868a.readInt();
            int readInt2 = this.f93868a.readInt();
            if ((b10 & 1) != 0) {
                z10 = true;
            }
            bVar.h(z10, readInt, readInt2);
        } else {
            throw c.d("TYPE_PING streamId != 0", new Object[0]);
        }
    }

    private void r(b bVar, int i10) throws IOException {
        int readInt = this.f93868a.readInt();
        bVar.i(i10, readInt & Integer.MAX_VALUE, (this.f93868a.readByte() & 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    private void x(b bVar, int i10, byte b10, int i11) throws IOException {
        if (i10 != 5) {
            throw c.d("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i10));
        } else if (i11 != 0) {
            r(bVar, i11);
        } else {
            throw c.d("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
    }

    private void y(b bVar, int i10, byte b10, int i11) throws IOException {
        short s10 = 0;
        if (i11 != 0) {
            if ((b10 & 8) != 0) {
                s10 = (short) (this.f93868a.readByte() & 255);
            }
            bVar.e(i11, this.f93868a.readInt() & Integer.MAX_VALUE, j(a(i10 - 4, b10, s10), s10, b10, i11));
            return;
        }
        throw c.d("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    private void z(b bVar, int i10, byte b10, int i11) throws IOException {
        if (i10 != 4) {
            throw c.d("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i10));
        } else if (i11 != 0) {
            int readInt = this.f93868a.readInt();
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt);
            if (fromHttp2 != null) {
                bVar.j(i11, fromHttp2);
            } else {
                throw c.d("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
            }
        } else {
            throw c.d("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
    }

    public boolean c(boolean z10, b bVar) throws IOException {
        try {
            this.f93868a.J1(9);
            int m10 = m(this.f93868a);
            if (m10 < 0 || m10 > 16384) {
                throw c.d("FRAME_SIZE_ERROR: %s", Integer.valueOf(m10));
            }
            byte readByte = (byte) (this.f93868a.readByte() & 255);
            if (!z10 || readByte == 4) {
                byte readByte2 = (byte) (this.f93868a.readByte() & 255);
                int readInt = this.f93868a.readInt() & Integer.MAX_VALUE;
                Logger logger = f93867e;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(c.b(true, readInt, m10, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        g(bVar, m10, readByte2, readInt);
                        break;
                    case 1:
                        l(bVar, m10, readByte2, readInt);
                        break;
                    case 2:
                        x(bVar, m10, readByte2, readInt);
                        break;
                    case 3:
                        z(bVar, m10, readByte2, readInt);
                        break;
                    case 4:
                        A(bVar, m10, readByte2, readInt);
                        break;
                    case 5:
                        y(bVar, m10, readByte2, readInt);
                        break;
                    case 6:
                        q(bVar, m10, readByte2, readInt);
                        break;
                    case 7:
                        h(bVar, m10, readByte2, readInt);
                        break;
                    case 8:
                        B(bVar, m10, readByte2, readInt);
                        break;
                    default:
                        this.f93868a.skip((long) m10);
                        break;
                }
                return true;
            }
            throw c.d("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
        } catch (IOException unused) {
            return false;
        }
    }

    public void close() throws IOException {
        this.f93868a.close();
    }

    public void e(b bVar) throws IOException {
        if (!this.f93870c) {
            e eVar = this.f93868a;
            ByteString byteString = c.f93756a;
            ByteString a22 = eVar.a2((long) byteString.size());
            Logger logger = f93867e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(okhttp3.internal.c.s("<< CONNECTION %s", a22.hex()));
            }
            if (!byteString.equals(a22)) {
                throw c.d("Expected a connection header but was %s", a22.utf8());
            }
        } else if (!c(true, bVar)) {
            throw c.d("Required SETTINGS preface not received", new Object[0]);
        }
    }
}
