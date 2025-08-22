package jcifs.internal.smb2.info;

import java.nio.charset.StandardCharsets;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import jcifs.internal.smb2.f;
import tl.d;
import tl.g;

public class a extends c<b> implements jcifs.internal.smb2.a {

    /* renamed from: p1  reason: collision with root package name */
    public static final byte f91391p1 = 1;

    /* renamed from: q1  reason: collision with root package name */
    public static final byte f91392q1 = 2;

    /* renamed from: r1  reason: collision with root package name */
    public static final byte f91393r1 = 3;

    /* renamed from: s1  reason: collision with root package name */
    public static final byte f91394s1 = 12;

    /* renamed from: t1  reason: collision with root package name */
    public static final byte f91395t1 = 36;

    /* renamed from: u1  reason: collision with root package name */
    public static final byte f91396u1 = 38;

    /* renamed from: v1  reason: collision with root package name */
    public static final byte f91397v1 = 1;

    /* renamed from: w1  reason: collision with root package name */
    public static final byte f91398w1 = 2;

    /* renamed from: x1  reason: collision with root package name */
    public static final byte f91399x1 = 4;

    /* renamed from: y1  reason: collision with root package name */
    public static final byte f91400y1 = 16;

    /* renamed from: j1  reason: collision with root package name */
    private byte f91401j1;

    /* renamed from: k1  reason: collision with root package name */
    private byte f91402k1;

    /* renamed from: l1  reason: collision with root package name */
    private int f91403l1;

    /* renamed from: m1  reason: collision with root package name */
    private byte[] f91404m1;

    /* renamed from: n1  reason: collision with root package name */
    private int f91405n1;

    /* renamed from: o1  reason: collision with root package name */
    private String f91406o1;

    public a(g gVar) {
        this(gVar, f.f91383u);
    }

    public a(g gVar, byte[] bArr) {
        super(gVar, 14);
        this.f91401j1 = 3;
        this.f91405n1 = (gVar.u() - 72) & -8;
        this.f91404m1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(33, bArr, i10);
        bArr[i10 + 2] = this.f91401j1;
        bArr[i10 + 3] = this.f91402k1;
        int i11 = i10 + 4;
        wl.a.g((long) this.f91403l1, bArr, i11);
        int i12 = i11 + 4;
        System.arraycopy(this.f91404m1, 0, bArr, i12, 16);
        int i13 = i12 + 16;
        int i14 = i13 + 2;
        int i15 = i13 + 4;
        wl.a.g((long) this.f91405n1, bArr, i15);
        int i16 = i15 + 4;
        String str = this.f91406o1;
        if (str == null) {
            wl.a.f(0, bArr, i13);
            wl.a.f(0, bArr, i14);
        } else {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_16LE);
            wl.a.f((long) (i16 - H0()), bArr, i13);
            wl.a.f((long) bytes.length, bArr, i14);
            System.arraycopy(bytes, 0, bArr, i16, bytes.length);
            i16 += bytes.length;
        }
        return i16 - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public b f1(d dVar, c<b> cVar) {
        return new b(dVar.b(), this.f91401j1);
    }

    public void m1(int i10) {
        this.f91403l1 = i10;
    }

    public void n1(byte b10) {
        this.f91401j1 = b10;
    }

    public void o1(String str) {
        this.f91406o1 = str;
    }

    public void p1(byte b10) {
        this.f91402k1 = b10;
    }

    public int size() {
        String str = this.f91406o1;
        return b.b1((str != null ? str.length() * 2 : 0) + 96);
    }

    public void y(byte[] bArr) {
        this.f91404m1 = bArr;
    }
}
