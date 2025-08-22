package okio;

import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public final class n implements y {

    /* renamed from: a  reason: collision with root package name */
    private final e f94315a;

    /* renamed from: b  reason: collision with root package name */
    private final Inflater f94316b;

    /* renamed from: c  reason: collision with root package name */
    private int f94317c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f94318d;

    n(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f94315a = eVar;
            this.f94316b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    public n(y yVar, Inflater inflater) {
        this(o.d(yVar), inflater);
    }

    private void c() throws IOException {
        int i10 = this.f94317c;
        if (i10 != 0) {
            int remaining = i10 - this.f94316b.getRemaining();
            this.f94317c -= remaining;
            this.f94315a.skip((long) remaining);
        }
    }

    public long J3(c cVar, long j10) throws IOException {
        v o22;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        } else if (this.f94318d) {
            throw new IllegalStateException(l.f58357d);
        } else if (i10 == 0) {
            return 0;
        } else {
            while (true) {
                boolean a10 = a();
                try {
                    o22 = cVar.o2(1);
                    int inflate = this.f94316b.inflate(o22.f94358a, o22.f94360c, (int) Math.min(j10, (long) (8192 - o22.f94360c)));
                    if (inflate > 0) {
                        o22.f94360c += inflate;
                        long j11 = (long) inflate;
                        cVar.f94277b += j11;
                        return j11;
                    } else if (this.f94316b.finished()) {
                        break;
                    } else if (this.f94316b.needsDictionary()) {
                        break;
                    } else if (a10) {
                        throw new EOFException("source exhausted prematurely");
                    }
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            }
            c();
            if (o22.f94359b != o22.f94360c) {
                return -1;
            }
            cVar.f94276a = o22.b();
            w.a(o22);
            return -1;
        }
    }

    public final boolean a() throws IOException {
        if (!this.f94316b.needsInput()) {
            return false;
        }
        c();
        if (this.f94316b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.f94315a.v2()) {
            return true;
        } else {
            v vVar = this.f94315a.buffer().f94276a;
            int i10 = vVar.f94360c;
            int i11 = vVar.f94359b;
            int i12 = i10 - i11;
            this.f94317c = i12;
            this.f94316b.setInput(vVar.f94358a, i11, i12);
            return false;
        }
    }

    public void close() throws IOException {
        if (!this.f94318d) {
            this.f94316b.end();
            this.f94318d = true;
            this.f94315a.close();
        }
    }

    public z timeout() {
        return this.f94315a.timeout();
    }
}
