package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

public final class f implements x {

    /* renamed from: a  reason: collision with root package name */
    private final d f94287a;

    /* renamed from: b  reason: collision with root package name */
    private final Deflater f94288b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f94289c;

    f(d dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (deflater != null) {
            this.f94287a = dVar;
            this.f94288b = deflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    public f(x xVar, Deflater deflater) {
        this(o.c(xVar), deflater);
    }

    @IgnoreJRERequirement
    private void a(boolean z10) throws IOException {
        v o22;
        c buffer = this.f94287a.buffer();
        while (true) {
            o22 = buffer.o2(1);
            Deflater deflater = this.f94288b;
            byte[] bArr = o22.f94358a;
            int i10 = o22.f94360c;
            int i11 = 8192 - i10;
            int deflate = z10 ? deflater.deflate(bArr, i10, i11, 2) : deflater.deflate(bArr, i10, i11);
            if (deflate > 0) {
                o22.f94360c += deflate;
                buffer.f94277b += (long) deflate;
                this.f94287a.z0();
            } else if (this.f94288b.needsInput()) {
                break;
            }
        }
        if (o22.f94359b == o22.f94360c) {
            buffer.f94276a = o22.b();
            w.a(o22);
        }
    }

    public void R0(c cVar, long j10) throws IOException {
        b0.b(cVar.f94277b, 0, j10);
        while (j10 > 0) {
            v vVar = cVar.f94276a;
            int min = (int) Math.min(j10, (long) (vVar.f94360c - vVar.f94359b));
            this.f94288b.setInput(vVar.f94358a, vVar.f94359b, min);
            a(false);
            long j11 = (long) min;
            cVar.f94277b -= j11;
            int i10 = vVar.f94359b + min;
            vVar.f94359b = i10;
            if (i10 == vVar.f94360c) {
                cVar.f94276a = vVar.b();
                w.a(vVar);
            }
            j10 -= j11;
        }
    }

    /* access modifiers changed from: package-private */
    public void c() throws IOException {
        this.f94288b.finish();
        a(false);
    }

    public void close() throws IOException {
        if (!this.f94289c) {
            try {
                c();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f94288b.end();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            try {
                this.f94287a.close();
            } catch (Throwable th4) {
                if (th == null) {
                    th = th4;
                }
            }
            this.f94289c = true;
            if (th != null) {
                b0.f(th);
            }
        }
    }

    public void flush() throws IOException {
        a(true);
        this.f94287a.flush();
    }

    public z timeout() {
        return this.f94287a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f94287a + ")";
    }
}
