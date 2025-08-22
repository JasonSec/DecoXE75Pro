package org.bouncycastle.asn1;

public class i {

    /* renamed from: d  reason: collision with root package name */
    static final h[] f96421d = new h[0];

    /* renamed from: e  reason: collision with root package name */
    private static final int f96422e = 10;

    /* renamed from: a  reason: collision with root package name */
    private h[] f96423a;

    /* renamed from: b  reason: collision with root package name */
    private int f96424b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f96425c;

    public i() {
        this(10);
    }

    public i(int i10) {
        if (i10 >= 0) {
            this.f96423a = i10 == 0 ? f96421d : new h[i10];
            this.f96424b = 0;
            this.f96425c = false;
            return;
        }
        throw new IllegalArgumentException("'initialCapacity' must not be negative");
    }

    static h[] d(h[] hVarArr) {
        return hVarArr.length < 1 ? f96421d : (h[]) hVarArr.clone();
    }

    private void f(h[] hVarArr, String str) {
        int length = hVarArr.length;
        boolean z10 = true;
        if (length >= 1) {
            int length2 = this.f96423a.length;
            int i10 = this.f96424b + length;
            int i11 = 0;
            if (i10 <= length2) {
                z10 = false;
            }
            if (z10 || this.f96425c) {
                h(i10);
            }
            do {
                h hVar = hVarArr[i11];
                if (hVar != null) {
                    this.f96423a[this.f96424b + i11] = hVar;
                    i11++;
                } else {
                    throw new NullPointerException(str);
                }
            } while (i11 < length);
            this.f96424b = i10;
        }
    }

    private void h(int i10) {
        h[] hVarArr = new h[Math.max(this.f96423a.length, i10 + (i10 >> 1))];
        System.arraycopy(this.f96423a, 0, hVarArr, 0, this.f96424b);
        this.f96423a = hVarArr;
        this.f96425c = false;
    }

    public void a(h hVar) {
        if (hVar != null) {
            int length = this.f96423a.length;
            boolean z10 = true;
            int i10 = this.f96424b + 1;
            if (i10 <= length) {
                z10 = false;
            }
            if (this.f96425c || z10) {
                h(i10);
            }
            this.f96423a[this.f96424b] = hVar;
            this.f96424b = i10;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public void b(i iVar) {
        if (iVar != null) {
            f(iVar.f96423a, "'other' elements cannot be null");
            return;
        }
        throw new NullPointerException("'other' cannot be null");
    }

    public void c(h[] hVarArr) {
        if (hVarArr != null) {
            f(hVarArr, "'others' elements cannot be null");
            return;
        }
        throw new NullPointerException("'others' cannot be null");
    }

    /* access modifiers changed from: package-private */
    public h[] e() {
        int i10 = this.f96424b;
        if (i10 == 0) {
            return f96421d;
        }
        h[] hVarArr = new h[i10];
        System.arraycopy(this.f96423a, 0, hVarArr, 0, i10);
        return hVarArr;
    }

    public h g(int i10) {
        if (i10 < this.f96424b) {
            return this.f96423a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.f96424b);
    }

    public int i() {
        return this.f96424b;
    }

    /* access modifiers changed from: package-private */
    public h[] j() {
        int i10 = this.f96424b;
        if (i10 == 0) {
            return f96421d;
        }
        h[] hVarArr = this.f96423a;
        if (hVarArr.length == i10) {
            this.f96425c = true;
            return hVarArr;
        }
        h[] hVarArr2 = new h[i10];
        System.arraycopy(hVarArr, 0, hVarArr2, 0, i10);
        return hVarArr2;
    }
}
