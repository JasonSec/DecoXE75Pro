package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.ExifData;
import androidx.core.util.r;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import kotlin.z0;

@RequiresApi(21)
public final class o extends FilterOutputStream {

    /* renamed from: g  reason: collision with root package name */
    private static final String f4503g = "ExifOutputStream";

    /* renamed from: h  reason: collision with root package name */
    private static final boolean f4504h = false;

    /* renamed from: i  reason: collision with root package name */
    private static final int f4505i = 65536;

    /* renamed from: j  reason: collision with root package name */
    private static final int f4506j = 0;

    /* renamed from: k  reason: collision with root package name */
    private static final int f4507k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f4508l = 2;

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f4509m = "Exif\u0000\u0000".getBytes(n.f4483g);

    /* renamed from: n  reason: collision with root package name */
    private static final short f4510n = 18761;

    /* renamed from: o  reason: collision with root package name */
    private static final short f4511o = 19789;

    /* renamed from: p  reason: collision with root package name */
    private static final byte f4512p = 42;

    /* renamed from: q  reason: collision with root package name */
    private static final int f4513q = 8;

    /* renamed from: a  reason: collision with root package name */
    private final ExifData f4514a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f4515b = new byte[1];

    /* renamed from: c  reason: collision with root package name */
    private final ByteBuffer f4516c = ByteBuffer.allocate(4);

    /* renamed from: d  reason: collision with root package name */
    private int f4517d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f4518e;

    /* renamed from: f  reason: collision with root package name */
    private int f4519f;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final short f4520a = -40;

        /* renamed from: b  reason: collision with root package name */
        public static final short f4521b = -31;

        /* renamed from: c  reason: collision with root package name */
        public static final short f4522c = -39;

        /* renamed from: d  reason: collision with root package name */
        public static final short f4523d = -64;

        /* renamed from: e  reason: collision with root package name */
        public static final short f4524e = -49;

        /* renamed from: f  reason: collision with root package name */
        public static final short f4525f = -60;

        /* renamed from: g  reason: collision with root package name */
        public static final short f4526g = -56;

        /* renamed from: h  reason: collision with root package name */
        public static final short f4527h = -52;

        private a() {
        }

        public static boolean a(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public o(@NonNull OutputStream outputStream, @NonNull ExifData exifData) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f4514a = exifData;
    }

    private int a(int i10, byte[] bArr, int i11, int i12) {
        int min = Math.min(i12, i10 - this.f4516c.position());
        this.f4516c.put(bArr, i11, min);
        return min;
    }

    private void c(@NonNull c cVar) throws IOException {
        p[][] pVarArr = ExifData.f4362o;
        int[] iArr = new int[pVarArr.length];
        int[] iArr2 = new int[pVarArr.length];
        for (p pVar : ExifData.f4360m) {
            for (int i10 = 0; i10 < ExifData.f4362o.length; i10++) {
                this.f4514a.d(i10).remove(pVar.f4529b);
            }
        }
        if (!this.f4514a.d(1).isEmpty()) {
            this.f4514a.d(0).put(ExifData.f4360m[1].f4529b, n.i(0, this.f4514a.e()));
        }
        if (!this.f4514a.d(2).isEmpty()) {
            this.f4514a.d(0).put(ExifData.f4360m[2].f4529b, n.i(0, this.f4514a.e()));
        }
        if (!this.f4514a.d(3).isEmpty()) {
            this.f4514a.d(1).put(ExifData.f4360m[3].f4529b, n.i(0, this.f4514a.e()));
        }
        for (int i11 = 0; i11 < ExifData.f4362o.length; i11++) {
            int i12 = 0;
            for (Map.Entry<String, n> value : this.f4514a.d(i11).entrySet()) {
                int s10 = ((n) value.getValue()).s();
                if (s10 > 4) {
                    i12 += s10;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int i13 = 8;
        for (int i14 = 0; i14 < ExifData.f4362o.length; i14++) {
            if (!this.f4514a.d(i14).isEmpty()) {
                iArr[i14] = i13;
                i13 += (this.f4514a.d(i14).size() * 12) + 2 + 4 + iArr2[i14];
            }
        }
        int i15 = i13 + 8;
        if (!this.f4514a.d(1).isEmpty()) {
            this.f4514a.d(0).put(ExifData.f4360m[1].f4529b, n.i((long) iArr[1], this.f4514a.e()));
        }
        if (!this.f4514a.d(2).isEmpty()) {
            this.f4514a.d(0).put(ExifData.f4360m[2].f4529b, n.i((long) iArr[2], this.f4514a.e()));
        }
        if (!this.f4514a.d(3).isEmpty()) {
            this.f4514a.d(1).put(ExifData.f4360m[3].f4529b, n.i((long) iArr[3], this.f4514a.e()));
        }
        cVar.j(i15);
        cVar.write(f4509m);
        cVar.g(this.f4514a.e() == ByteOrder.BIG_ENDIAN ? f4511o : f4510n);
        cVar.a(this.f4514a.e());
        cVar.j(42);
        cVar.h(8);
        for (int i16 = 0; i16 < ExifData.f4362o.length; i16++) {
            if (!this.f4514a.d(i16).isEmpty()) {
                cVar.j(this.f4514a.d(i16).size());
                int size = iArr[i16] + 2 + (this.f4514a.d(i16).size() * 12) + 4;
                for (Map.Entry next : this.f4514a.d(i16).entrySet()) {
                    int i17 = ((p) r.m((p) ExifData.b.f4377g.get(i16).get(next.getKey()), "Tag not supported: " + ((String) next.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.")).f4528a;
                    n nVar = (n) next.getValue();
                    int s11 = nVar.s();
                    cVar.j(i17);
                    cVar.j(nVar.f4499a);
                    cVar.e(nVar.f4500b);
                    if (s11 > 4) {
                        cVar.h((long) size);
                        size += s11;
                    } else {
                        cVar.write(nVar.f4502d);
                        if (s11 < 4) {
                            while (s11 < 4) {
                                cVar.c(0);
                                s11++;
                            }
                        }
                    }
                }
                cVar.h(0);
                for (Map.Entry<String, n> value2 : this.f4514a.d(i16).entrySet()) {
                    byte[] bArr = ((n) value2.getValue()).f4502d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f4515b;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.f4518e;
            if ((i12 > 0 || this.f4519f > 0 || this.f4517d != 2) && i11 > 0) {
                if (i12 > 0) {
                    int min = Math.min(i11, i12);
                    i11 -= min;
                    this.f4518e -= min;
                    i10 += min;
                }
                int i13 = this.f4519f;
                if (i13 > 0) {
                    int min2 = Math.min(i11, i13);
                    this.out.write(bArr, i10, min2);
                    i11 -= min2;
                    this.f4519f -= min2;
                    i10 += min2;
                }
                if (i11 != 0) {
                    int i14 = this.f4517d;
                    if (i14 == 0) {
                        int a10 = a(2, bArr, i10, i11);
                        i10 += a10;
                        i11 -= a10;
                        if (this.f4516c.position() >= 2) {
                            this.f4516c.rewind();
                            if (this.f4516c.getShort() == -40) {
                                this.out.write(this.f4516c.array(), 0, 2);
                                this.f4517d = 1;
                                this.f4516c.rewind();
                                c cVar = new c(this.out, ByteOrder.BIG_ENDIAN);
                                cVar.g(-31);
                                c(cVar);
                            } else {
                                throw new IOException("Not a valid jpeg image, cannot write exif");
                            }
                        } else {
                            return;
                        }
                    } else if (i14 != 1) {
                        continue;
                    } else {
                        int a11 = a(4, bArr, i10, i11);
                        i10 += a11;
                        i11 -= a11;
                        if (this.f4516c.position() == 2 && this.f4516c.getShort() == -39) {
                            this.out.write(this.f4516c.array(), 0, 2);
                            this.f4516c.rewind();
                        }
                        if (this.f4516c.position() >= 4) {
                            this.f4516c.rewind();
                            short s10 = this.f4516c.getShort();
                            if (s10 == -31) {
                                this.f4518e = (this.f4516c.getShort() & z0.f92958d) - 2;
                            } else if (!a.a(s10)) {
                                this.out.write(this.f4516c.array(), 0, 4);
                                this.f4519f = (this.f4516c.getShort() & z0.f92958d) - 2;
                                this.f4516c.rewind();
                            } else {
                                this.out.write(this.f4516c.array(), 0, 4);
                            }
                            this.f4517d = 2;
                            this.f4516c.rewind();
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
        if (i11 > 0) {
            this.out.write(bArr, i10, i11);
        }
    }
}
