package com.bumptech.glide.gifdecoder;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public class c {

    /* renamed from: e  reason: collision with root package name */
    private static final String f18539e = "GifHeaderParser";

    /* renamed from: f  reason: collision with root package name */
    private static final int f18540f = 255;

    /* renamed from: g  reason: collision with root package name */
    private static final int f18541g = 44;

    /* renamed from: h  reason: collision with root package name */
    private static final int f18542h = 33;

    /* renamed from: i  reason: collision with root package name */
    private static final int f18543i = 59;

    /* renamed from: j  reason: collision with root package name */
    private static final int f18544j = 249;

    /* renamed from: k  reason: collision with root package name */
    private static final int f18545k = 255;

    /* renamed from: l  reason: collision with root package name */
    private static final int f18546l = 254;

    /* renamed from: m  reason: collision with root package name */
    private static final int f18547m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f18548n = 28;

    /* renamed from: o  reason: collision with root package name */
    private static final int f18549o = 2;

    /* renamed from: p  reason: collision with root package name */
    private static final int f18550p = 1;

    /* renamed from: q  reason: collision with root package name */
    private static final int f18551q = 128;

    /* renamed from: r  reason: collision with root package name */
    private static final int f18552r = 64;

    /* renamed from: s  reason: collision with root package name */
    private static final int f18553s = 7;

    /* renamed from: t  reason: collision with root package name */
    private static final int f18554t = 128;

    /* renamed from: u  reason: collision with root package name */
    private static final int f18555u = 7;

    /* renamed from: v  reason: collision with root package name */
    static final int f18556v = 2;

    /* renamed from: w  reason: collision with root package name */
    static final int f18557w = 10;

    /* renamed from: x  reason: collision with root package name */
    private static final int f18558x = 256;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f18559a = new byte[256];

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f18560b;

    /* renamed from: c  reason: collision with root package name */
    private b f18561c;

    /* renamed from: d  reason: collision with root package name */
    private int f18562d = 0;

    private boolean b() {
        return this.f18561c.f18527b != 0;
    }

    private int e() {
        try {
            return this.f18560b.get() & 255;
        } catch (Exception unused) {
            this.f18561c.f18527b = 1;
            return 0;
        }
    }

    private void f() {
        this.f18561c.f18529d.f18513a = o();
        this.f18561c.f18529d.f18514b = o();
        this.f18561c.f18529d.f18515c = o();
        this.f18561c.f18529d.f18516d = o();
        int e10 = e();
        boolean z10 = false;
        boolean z11 = (e10 & 128) != 0;
        int pow = (int) Math.pow(2.0d, (double) ((e10 & 7) + 1));
        a aVar = this.f18561c.f18529d;
        if ((e10 & 64) != 0) {
            z10 = true;
        }
        aVar.f18517e = z10;
        if (z11) {
            aVar.f18523k = h(pow);
        } else {
            aVar.f18523k = null;
        }
        this.f18561c.f18529d.f18522j = this.f18560b.position();
        t();
        if (!b()) {
            b bVar = this.f18561c;
            bVar.f18528c++;
            bVar.f18530e.add(bVar.f18529d);
        }
    }

    private void g() {
        int e10 = e();
        this.f18562d = e10;
        if (e10 > 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                try {
                    int i12 = this.f18562d;
                    if (i10 < i12) {
                        i11 = i12 - i10;
                        this.f18560b.get(this.f18559a, i10, i11);
                        i10 += i11;
                    } else {
                        return;
                    }
                } catch (Exception e11) {
                    if (Log.isLoggable(f18539e, 3)) {
                        Log.d(f18539e, "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f18562d, e11);
                    }
                    this.f18561c.f18527b = 1;
                    return;
                }
            }
        }
    }

    @Nullable
    private int[] h(int i10) {
        byte[] bArr = new byte[(i10 * 3)];
        int[] iArr = null;
        try {
            this.f18560b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = i12 + 1;
                int i14 = i13 + 1;
                int i15 = i14 + 1;
                int i16 = i11 + 1;
                iArr[i11] = ((bArr[i12] & 255) << 16) | -16777216 | ((bArr[i13] & 255) << 8) | (bArr[i14] & 255);
                i12 = i15;
                i11 = i16;
            }
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable(f18539e, 3)) {
                Log.d(f18539e, "Format Error Reading Color Table", e10);
            }
            this.f18561c.f18527b = 1;
        }
        return iArr;
    }

    private void i() {
        j(Integer.MAX_VALUE);
    }

    private void j(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f18561c.f18528c <= i10) {
            int e10 = e();
            if (e10 == 33) {
                int e11 = e();
                if (e11 != 1) {
                    if (e11 == 249) {
                        this.f18561c.f18529d = new a();
                        k();
                    } else if (e11 != 254 && e11 == 255) {
                        g();
                        StringBuilder sb2 = new StringBuilder();
                        for (int i11 = 0; i11 < 11; i11++) {
                            sb2.append((char) this.f18559a[i11]);
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            n();
                        }
                    }
                }
                s();
            } else if (e10 == 44) {
                b bVar = this.f18561c;
                if (bVar.f18529d == null) {
                    bVar.f18529d = new a();
                }
                f();
            } else if (e10 != 59) {
                this.f18561c.f18527b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void k() {
        e();
        int e10 = e();
        a aVar = this.f18561c.f18529d;
        int i10 = (e10 & 28) >> 2;
        aVar.f18519g = i10;
        boolean z10 = true;
        if (i10 == 0) {
            aVar.f18519g = 1;
        }
        if ((e10 & 1) == 0) {
            z10 = false;
        }
        aVar.f18518f = z10;
        int o10 = o();
        if (o10 < 2) {
            o10 = 10;
        }
        a aVar2 = this.f18561c.f18529d;
        aVar2.f18521i = o10 * 10;
        aVar2.f18520h = e();
        e();
    }

    private void l() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) e());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f18561c.f18527b = 1;
            return;
        }
        m();
        if (this.f18561c.f18533h && !b()) {
            b bVar = this.f18561c;
            bVar.f18526a = h(bVar.f18534i);
            b bVar2 = this.f18561c;
            bVar2.f18537l = bVar2.f18526a[bVar2.f18535j];
        }
    }

    private void m() {
        this.f18561c.f18531f = o();
        this.f18561c.f18532g = o();
        int e10 = e();
        b bVar = this.f18561c;
        bVar.f18533h = (e10 & 128) != 0;
        bVar.f18534i = (int) Math.pow(2.0d, (double) ((e10 & 7) + 1));
        this.f18561c.f18535j = e();
        this.f18561c.f18536k = e();
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void n() {
        /*
            r3 = this;
        L_0x0000:
            r3.g()
            byte[] r0 = r3.f18559a
            r1 = 0
            byte r1 = r0[r1]
            r2 = 1
            if (r1 != r2) goto L_0x001b
            byte r1 = r0[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 2
            byte r0 = r0[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            com.bumptech.glide.gifdecoder.b r2 = r3.f18561c
            int r0 = r0 << 8
            r0 = r0 | r1
            r2.f18538m = r0
        L_0x001b:
            int r0 = r3.f18562d
            if (r0 <= 0) goto L_0x0025
            boolean r0 = r3.b()
            if (r0 == 0) goto L_0x0000
        L_0x0025:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.c.n():void");
    }

    private int o() {
        return this.f18560b.getShort();
    }

    private void p() {
        this.f18560b = null;
        Arrays.fill(this.f18559a, (byte) 0);
        this.f18561c = new b();
        this.f18562d = 0;
    }

    private void s() {
        int e10;
        do {
            e10 = e();
            this.f18560b.position(Math.min(this.f18560b.position() + e10, this.f18560b.limit()));
        } while (e10 > 0);
    }

    private void t() {
        e();
        s();
    }

    public void a() {
        this.f18560b = null;
        this.f18561c = null;
    }

    public boolean c() {
        l();
        if (!b()) {
            j(2);
        }
        return this.f18561c.f18528c > 1;
    }

    @NonNull
    public b d() {
        if (this.f18560b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (b()) {
            return this.f18561c;
        } else {
            l();
            if (!b()) {
                i();
                b bVar = this.f18561c;
                if (bVar.f18528c < 0) {
                    bVar.f18527b = 1;
                }
            }
            return this.f18561c;
        }
    }

    public c q(@NonNull ByteBuffer byteBuffer) {
        p();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f18560b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f18560b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public c r(@Nullable byte[] bArr) {
        if (bArr != null) {
            q(ByteBuffer.wrap(bArr));
        } else {
            this.f18560b = null;
            this.f18561c.f18527b = 2;
        }
        return this;
    }
}
