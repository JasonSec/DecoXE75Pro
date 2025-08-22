package jcifs.internal.smb2.io;

import jcifs.internal.smb2.a;
import jcifs.internal.smb2.b;
import tl.d;
import tl.g;

public class c extends jcifs.internal.smb2.c<d> implements a {

    /* renamed from: t1  reason: collision with root package name */
    public static byte f91426t1 = 1;

    /* renamed from: u1  reason: collision with root package name */
    public static int f91427u1 = 0;

    /* renamed from: v1  reason: collision with root package name */
    public static int f91428v1 = 1;

    /* renamed from: w1  reason: collision with root package name */
    public static int f91429w1 = 2;

    /* renamed from: j1  reason: collision with root package name */
    private byte[] f91430j1;

    /* renamed from: k1  reason: collision with root package name */
    private final byte[] f91431k1;

    /* renamed from: l1  reason: collision with root package name */
    private final int f91432l1;

    /* renamed from: m1  reason: collision with root package name */
    private byte f91433m1;

    /* renamed from: n1  reason: collision with root package name */
    private byte f91434n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91435o1;

    /* renamed from: p1  reason: collision with root package name */
    private long f91436p1;

    /* renamed from: q1  reason: collision with root package name */
    private int f91437q1;

    /* renamed from: r1  reason: collision with root package name */
    private int f91438r1;

    /* renamed from: s1  reason: collision with root package name */
    private int f91439s1;

    public c(g gVar, byte[] bArr, byte[] bArr2, int i10) {
        super(gVar, 8);
        this.f91430j1 = bArr;
        this.f91431k1 = bArr2;
        this.f91432l1 = i10;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(49, bArr, i10);
        bArr[i10 + 2] = this.f91433m1;
        bArr[i10 + 3] = this.f91434n1;
        int i11 = i10 + 4;
        wl.a.g((long) this.f91435o1, bArr, i11);
        int i12 = i11 + 4;
        wl.a.h(this.f91436p1, bArr, i12);
        int i13 = i12 + 8;
        System.arraycopy(this.f91430j1, 0, bArr, i13, 16);
        int i14 = i13 + 16;
        wl.a.g((long) this.f91437q1, bArr, i14);
        int i15 = i14 + 4;
        wl.a.g((long) this.f91438r1, bArr, i15);
        int i16 = i15 + 4;
        wl.a.g((long) this.f91439s1, bArr, i16);
        int i17 = i16 + 4;
        wl.a.f(0, bArr, i17);
        wl.a.f(0, bArr, i17 + 2);
        int i18 = i17 + 4;
        bArr[i18] = 0;
        return (i18 + 1) - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public d f1(d dVar, jcifs.internal.smb2.c<d> cVar) {
        return new d(dVar.b(), this.f91431k1, this.f91432l1);
    }

    public void m1(int i10) {
        this.f91437q1 = i10;
    }

    public void n1(long j10) {
        this.f91436p1 = j10;
    }

    public void o1(byte b10) {
        this.f91433m1 = b10;
    }

    public void p1(byte b10) {
        this.f91434n1 = b10;
    }

    public void q1(int i10) {
        this.f91435o1 = i10;
    }

    public void r1(int i10) {
        this.f91439s1 = i10;
    }

    public int size() {
        return b.b1(113);
    }

    public void y(byte[] bArr) {
        this.f91430j1 = bArr;
    }
}
