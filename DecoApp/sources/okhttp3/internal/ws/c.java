package okhttp3.internal.ws;

import com.tplink.tpm5.component.account.cooperation.view.l;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.n;
import okio.ByteString;
import okio.c;
import okio.e;
import pe.h;

final class c {

    /* renamed from: a  reason: collision with root package name */
    final boolean f94046a;

    /* renamed from: b  reason: collision with root package name */
    final e f94047b;

    /* renamed from: c  reason: collision with root package name */
    final a f94048c;

    /* renamed from: d  reason: collision with root package name */
    boolean f94049d;

    /* renamed from: e  reason: collision with root package name */
    int f94050e;

    /* renamed from: f  reason: collision with root package name */
    long f94051f;

    /* renamed from: g  reason: collision with root package name */
    boolean f94052g;

    /* renamed from: h  reason: collision with root package name */
    boolean f94053h;

    /* renamed from: i  reason: collision with root package name */
    private final okio.c f94054i = new okio.c();

    /* renamed from: j  reason: collision with root package name */
    private final okio.c f94055j = new okio.c();

    /* renamed from: k  reason: collision with root package name */
    private final byte[] f94056k;

    /* renamed from: l  reason: collision with root package name */
    private final c.C0602c f94057l;

    public interface a {
        void c(ByteString byteString) throws IOException;

        void d(String str) throws IOException;

        void e(ByteString byteString);

        void g(ByteString byteString);

        void i(int i10, String str);
    }

    c(boolean z10, e eVar, a aVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        } else if (aVar != null) {
            this.f94046a = z10;
            this.f94047b = eVar;
            this.f94048c = aVar;
            c.C0602c cVar = null;
            this.f94056k = z10 ? null : new byte[4];
            this.f94057l = !z10 ? new c.C0602c() : cVar;
        } else {
            throw new NullPointerException("frameCallback == null");
        }
    }

    private void b() throws IOException {
        String str;
        short s10;
        long j10 = this.f94051f;
        if (j10 > 0) {
            this.f94047b.u0(this.f94054i, j10);
            if (!this.f94046a) {
                this.f94054i.I(this.f94057l);
                this.f94057l.g(0);
                b.c(this.f94057l, this.f94056k);
                this.f94057l.close();
            }
        }
        switch (this.f94050e) {
            case 8:
                long x12 = this.f94054i.x1();
                if (x12 != 1) {
                    if (x12 != 0) {
                        s10 = this.f94054i.readShort();
                        str = this.f94054i.x3();
                        String b10 = b.b(s10);
                        if (b10 != null) {
                            throw new ProtocolException(b10);
                        }
                    } else {
                        s10 = 1005;
                        str = "";
                    }
                    this.f94048c.i(s10, str);
                    this.f94049d = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.f94048c.e(this.f94054i.a3());
                return;
            case 10:
                this.f94048c.g(this.f94054i.a3());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f94050e));
        }
    }

    /* JADX INFO: finally extract failed */
    private void c() throws IOException {
        if (!this.f94049d) {
            long j10 = this.f94047b.timeout().j();
            this.f94047b.timeout().b();
            try {
                byte readByte = this.f94047b.readByte() & 255;
                this.f94047b.timeout().i(j10, TimeUnit.NANOSECONDS);
                this.f94050e = readByte & BinaryMemcacheOpcodes.PREPEND;
                boolean z10 = true;
                boolean z11 = (readByte & 128) != 0;
                this.f94052g = z11;
                boolean z12 = (readByte & 8) != 0;
                this.f94053h = z12;
                if (!z12 || z11) {
                    boolean z13 = (readByte & h.J) != 0;
                    boolean z14 = (readByte & 32) != 0;
                    boolean z15 = (readByte & 16) != 0;
                    if (z13 || z14 || z15) {
                        throw new ProtocolException("Reserved flags are unsupported.");
                    }
                    byte readByte2 = this.f94047b.readByte() & 255;
                    if ((readByte2 & 128) == 0) {
                        z10 = false;
                    }
                    if (z10 == this.f94046a) {
                        throw new ProtocolException(this.f94046a ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                    }
                    long j11 = (long) (readByte2 & n.f92537c);
                    this.f94051f = j11;
                    if (j11 == 126) {
                        this.f94051f = ((long) this.f94047b.readShort()) & 65535;
                    } else if (j11 == 127) {
                        long readLong = this.f94047b.readLong();
                        this.f94051f = readLong;
                        if (readLong < 0) {
                            throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f94051f) + " > 0x7FFFFFFFFFFFFFFF");
                        }
                    }
                    if (this.f94053h && this.f94051f > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    } else if (z10) {
                        this.f94047b.readFully(this.f94056k);
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th2) {
                this.f94047b.timeout().i(j10, TimeUnit.NANOSECONDS);
                throw th2;
            }
        } else {
            throw new IOException(l.f58357d);
        }
    }

    private void d() throws IOException {
        while (!this.f94049d) {
            long j10 = this.f94051f;
            if (j10 > 0) {
                this.f94047b.u0(this.f94055j, j10);
                if (!this.f94046a) {
                    this.f94055j.I(this.f94057l);
                    this.f94057l.g(this.f94055j.x1() - this.f94051f);
                    b.c(this.f94057l, this.f94056k);
                    this.f94057l.close();
                }
            }
            if (!this.f94052g) {
                f();
                if (this.f94050e != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f94050e));
                }
            } else {
                return;
            }
        }
        throw new IOException(l.f58357d);
    }

    private void e() throws IOException {
        int i10 = this.f94050e;
        if (i10 == 1 || i10 == 2) {
            d();
            if (i10 == 1) {
                this.f94048c.d(this.f94055j.x3());
            } else {
                this.f94048c.c(this.f94055j.a3());
            }
        } else {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i10));
        }
    }

    private void f() throws IOException {
        while (!this.f94049d) {
            c();
            if (this.f94053h) {
                b();
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void a() throws IOException {
        c();
        if (this.f94053h) {
            b();
        } else {
            e();
        }
    }
}
