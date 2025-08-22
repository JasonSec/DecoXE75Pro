package com.github.mikephil.charting.utils;

import com.github.mikephil.charting.utils.h.a;
import java.util.List;

public class h<T extends a> {

    /* renamed from: g  reason: collision with root package name */
    private static int f20849g;

    /* renamed from: a  reason: collision with root package name */
    private int f20850a;

    /* renamed from: b  reason: collision with root package name */
    private int f20851b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f20852c;

    /* renamed from: d  reason: collision with root package name */
    private int f20853d;

    /* renamed from: e  reason: collision with root package name */
    private T f20854e;

    /* renamed from: f  reason: collision with root package name */
    private float f20855f;

    public static abstract class a {

        /* renamed from: b  reason: collision with root package name */
        public static int f20856b = -1;

        /* renamed from: a  reason: collision with root package name */
        int f20857a = f20856b;

        /* access modifiers changed from: protected */
        public abstract a a();
    }

    private h(int i10, T t10) {
        if (i10 > 0) {
            this.f20851b = i10;
            this.f20852c = new Object[i10];
            this.f20853d = 0;
            this.f20854e = t10;
            this.f20855f = 1.0f;
            i();
            return;
        }
        throw new IllegalArgumentException("Object Pool must be instantiated with a capacity greater than 0!");
    }

    public static synchronized h a(int i10, a aVar) {
        h hVar;
        synchronized (h.class) {
            hVar = new h(i10, aVar);
            int i11 = f20849g;
            hVar.f20850a = i11;
            f20849g = i11 + 1;
        }
        return hVar;
    }

    private void i() {
        j(this.f20855f);
    }

    private void j(float f10) {
        int i10 = this.f20851b;
        int i11 = (int) (((float) i10) * f10);
        if (i11 < 1) {
            i10 = 1;
        } else if (i11 <= i10) {
            i10 = i11;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            this.f20852c[i12] = this.f20854e.a();
        }
        this.f20853d = i10 - 1;
    }

    private void k() {
        int i10 = this.f20851b;
        int i11 = i10 * 2;
        this.f20851b = i11;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i10; i12++) {
            objArr[i12] = this.f20852c[i12];
        }
        this.f20852c = objArr;
    }

    public synchronized T b() {
        T t10;
        if (this.f20853d == -1 && this.f20855f > 0.0f) {
            i();
        }
        T[] tArr = this.f20852c;
        int i10 = this.f20853d;
        t10 = (a) tArr[i10];
        t10.f20857a = a.f20856b;
        this.f20853d = i10 - 1;
        return t10;
    }

    public int c() {
        return this.f20852c.length;
    }

    public int d() {
        return this.f20853d + 1;
    }

    public int e() {
        return this.f20850a;
    }

    public float f() {
        return this.f20855f;
    }

    public synchronized void g(T t10) {
        int i10 = t10.f20857a;
        if (i10 == a.f20856b) {
            int i11 = this.f20853d + 1;
            this.f20853d = i11;
            if (i11 >= this.f20852c.length) {
                k();
            }
            t10.f20857a = this.f20850a;
            this.f20852c[this.f20853d] = t10;
        } else if (i10 == this.f20850a) {
            throw new IllegalArgumentException("The object passed is already stored in this pool!");
        } else {
            throw new IllegalArgumentException("The object to recycle already belongs to poolId " + t10.f20857a + ".  Object cannot belong to two different pool instances simultaneously!");
        }
    }

    public synchronized void h(List<T> list) {
        while (list.size() + this.f20853d + 1 > this.f20851b) {
            k();
        }
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            a aVar = (a) list.get(i10);
            int i11 = aVar.f20857a;
            if (i11 == a.f20856b) {
                aVar.f20857a = this.f20850a;
                this.f20852c[this.f20853d + 1 + i10] = aVar;
                i10++;
            } else if (i11 == this.f20850a) {
                throw new IllegalArgumentException("The object passed is already stored in this pool!");
            } else {
                throw new IllegalArgumentException("The object to recycle already belongs to poolId " + aVar.f20857a + ".  Object cannot belong to two different pool instances simultaneously!");
            }
        }
        this.f20853d += size;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        if (r3 < 0.0f) goto L_0x0006;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(float r3) {
        /*
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0008
        L_0x0006:
            r3 = r0
            goto L_0x000e
        L_0x0008:
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x000e
            goto L_0x0006
        L_0x000e:
            r2.f20855f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.utils.h.l(float):void");
    }
}
