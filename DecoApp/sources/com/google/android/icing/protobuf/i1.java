package com.google.android.icing.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

class i1 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private Iterator<ByteBuffer> f15753a;

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f15754b;

    /* renamed from: c  reason: collision with root package name */
    private int f15755c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f15756d;

    /* renamed from: e  reason: collision with root package name */
    private int f15757e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f15758f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f15759g;

    /* renamed from: h  reason: collision with root package name */
    private int f15760h;

    /* renamed from: i  reason: collision with root package name */
    private long f15761i;

    i1(Iterable<ByteBuffer> iterable) {
        this.f15753a = iterable.iterator();
        for (ByteBuffer next : iterable) {
            this.f15755c++;
        }
        this.f15756d = -1;
        if (!a()) {
            this.f15754b = h1.f15736e;
            this.f15756d = 0;
            this.f15757e = 0;
            this.f15761i = 0;
        }
    }

    private boolean a() {
        this.f15756d++;
        if (!this.f15753a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f15753a.next();
        this.f15754b = next;
        this.f15757e = next.position();
        if (this.f15754b.hasArray()) {
            this.f15758f = true;
            this.f15759g = this.f15754b.array();
            this.f15760h = this.f15754b.arrayOffset();
        } else {
            this.f15758f = false;
            this.f15761i = y3.i(this.f15754b);
            this.f15759g = null;
        }
        return true;
    }

    private void c(int i10) {
        int i11 = this.f15757e + i10;
        this.f15757e = i11;
        if (i11 == this.f15754b.limit()) {
            a();
        }
    }

    public int read() throws IOException {
        if (this.f15756d == this.f15755c) {
            return -1;
        }
        byte y10 = (this.f15758f ? this.f15759g[this.f15757e + this.f15760h] : y3.y(((long) this.f15757e) + this.f15761i)) & 255;
        c(1);
        return y10;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f15756d == this.f15755c) {
            return -1;
        }
        int limit = this.f15754b.limit();
        int i12 = this.f15757e;
        int i13 = limit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.f15758f) {
            System.arraycopy(this.f15759g, i12 + this.f15760h, bArr, i10, i11);
        } else {
            int position = this.f15754b.position();
            this.f15754b.position(this.f15757e);
            this.f15754b.get(bArr, i10, i11);
            this.f15754b.position(position);
        }
        c(i11);
        return i11;
    }
}
