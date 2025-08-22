package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

class i1 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private Iterator<ByteBuffer> f10626a;

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f10627b;

    /* renamed from: c  reason: collision with root package name */
    private int f10628c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f10629d;

    /* renamed from: e  reason: collision with root package name */
    private int f10630e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10631f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f10632g;

    /* renamed from: h  reason: collision with root package name */
    private int f10633h;

    /* renamed from: i  reason: collision with root package name */
    private long f10634i;

    i1(Iterable<ByteBuffer> iterable) {
        this.f10626a = iterable.iterator();
        for (ByteBuffer next : iterable) {
            this.f10628c++;
        }
        this.f10629d = -1;
        if (!a()) {
            this.f10627b = h1.f10609e;
            this.f10629d = 0;
            this.f10630e = 0;
            this.f10634i = 0;
        }
    }

    private boolean a() {
        this.f10629d++;
        if (!this.f10626a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f10626a.next();
        this.f10627b = next;
        this.f10630e = next.position();
        if (this.f10627b.hasArray()) {
            this.f10631f = true;
            this.f10632g = this.f10627b.array();
            this.f10633h = this.f10627b.arrayOffset();
        } else {
            this.f10631f = false;
            this.f10634i = y3.i(this.f10627b);
            this.f10632g = null;
        }
        return true;
    }

    private void c(int i10) {
        int i11 = this.f10630e + i10;
        this.f10630e = i11;
        if (i11 == this.f10627b.limit()) {
            a();
        }
    }

    public int read() throws IOException {
        if (this.f10629d == this.f10628c) {
            return -1;
        }
        byte y10 = (this.f10631f ? this.f10632g[this.f10630e + this.f10633h] : y3.y(((long) this.f10630e) + this.f10634i)) & 255;
        c(1);
        return y10;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f10629d == this.f10628c) {
            return -1;
        }
        int limit = this.f10627b.limit();
        int i12 = this.f10630e;
        int i13 = limit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.f10631f) {
            System.arraycopy(this.f10632g, i12 + this.f10633h, bArr, i10, i11);
        } else {
            int position = this.f10627b.position();
            this.f10627b.position(this.f10630e);
            this.f10627b.get(bArr, i10, i11);
            this.f10627b.position(position);
        }
        c(i11);
        return i11;
    }
}
