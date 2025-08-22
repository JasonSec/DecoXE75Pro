package jcifs.internal.smb2.notify;

import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import tl.d;
import tl.g;

public class a extends c<b> {

    /* renamed from: n1  reason: collision with root package name */
    public static final int f91554n1 = 1;

    /* renamed from: o1  reason: collision with root package name */
    public static final int f91555o1 = 1;

    /* renamed from: p1  reason: collision with root package name */
    public static final int f91556p1 = 2;

    /* renamed from: q1  reason: collision with root package name */
    public static final int f91557q1 = 4;

    /* renamed from: r1  reason: collision with root package name */
    public static final int f91558r1 = 8;

    /* renamed from: s1  reason: collision with root package name */
    public static final int f91559s1 = 16;

    /* renamed from: t1  reason: collision with root package name */
    public static final int f91560t1 = 32;

    /* renamed from: u1  reason: collision with root package name */
    public static final int f91561u1 = 64;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f91562v1 = 128;

    /* renamed from: w1  reason: collision with root package name */
    public static final int f91563w1 = 256;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f91564x1 = 512;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f91565y1 = 1024;

    /* renamed from: z1  reason: collision with root package name */
    public static final int f91566z1 = 2048;

    /* renamed from: j1  reason: collision with root package name */
    private final byte[] f91567j1;

    /* renamed from: k1  reason: collision with root package name */
    private int f91568k1;

    /* renamed from: l1  reason: collision with root package name */
    private int f91569l1;

    /* renamed from: m1  reason: collision with root package name */
    private int f91570m1;

    public a(g gVar, byte[] bArr) {
        super(gVar, 15);
        this.f91568k1 = gVar.r();
        this.f91567j1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(32, bArr, i10);
        wl.a.f((long) this.f91569l1, bArr, i10 + 2);
        int i11 = i10 + 4;
        wl.a.g((long) this.f91568k1, bArr, i11);
        int i12 = i11 + 4;
        System.arraycopy(this.f91567j1, 0, bArr, i12, 16);
        int i13 = i12 + 16;
        wl.a.g((long) this.f91570m1, bArr, i13);
        return ((i13 + 4) + 4) - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public b f1(d dVar, c<b> cVar) {
        return new b(dVar.b());
    }

    public void m1(int i10) {
        this.f91570m1 = i10;
    }

    public void n1(int i10) {
        this.f91569l1 = i10;
    }

    public int size() {
        return b.b1(96);
    }
}
