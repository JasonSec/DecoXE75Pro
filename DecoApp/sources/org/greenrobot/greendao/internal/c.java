package org.greenrobot.greendao.internal;

import java.util.Arrays;
import org.greenrobot.greendao.d;

public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private a<T>[] f102706a;

    /* renamed from: b  reason: collision with root package name */
    private int f102707b;

    /* renamed from: c  reason: collision with root package name */
    private int f102708c;

    /* renamed from: d  reason: collision with root package name */
    private int f102709d;

    static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        final long f102710a;

        /* renamed from: b  reason: collision with root package name */
        T f102711b;

        /* renamed from: c  reason: collision with root package name */
        a<T> f102712c;

        a(long j10, T t10, a<T> aVar) {
            this.f102710a = j10;
            this.f102711b = t10;
            this.f102712c = aVar;
        }
    }

    public c() {
        this(16);
    }

    public c(int i10) {
        this.f102707b = i10;
        this.f102708c = (i10 * 4) / 3;
        this.f102706a = new a[i10];
    }

    public void a() {
        this.f102709d = 0;
        Arrays.fill(this.f102706a, (Object) null);
    }

    public boolean b(long j10) {
        for (a<T> aVar = this.f102706a[((((int) (j10 >>> 32)) ^ ((int) j10)) & Integer.MAX_VALUE) % this.f102707b]; aVar != null; aVar = aVar.f102712c) {
            if (aVar.f102710a == j10) {
                return true;
            }
        }
        return false;
    }

    public T c(long j10) {
        for (a<T> aVar = this.f102706a[((((int) (j10 >>> 32)) ^ ((int) j10)) & Integer.MAX_VALUE) % this.f102707b]; aVar != null; aVar = aVar.f102712c) {
            if (aVar.f102710a == j10) {
                return aVar.f102711b;
            }
        }
        return null;
    }

    public void d() {
        int i10 = 0;
        for (a<T> aVar : this.f102706a) {
            while (aVar != null) {
                aVar = aVar.f102712c;
                if (aVar == null) {
                    break;
                }
                i10++;
            }
        }
        d.a("load: " + (((float) this.f102709d) / ((float) this.f102707b)) + ", size: " + this.f102709d + ", capa: " + this.f102707b + ", collisions: " + i10 + ", collision ratio: " + (((float) i10) / ((float) this.f102709d)));
    }

    public T e(long j10, T t10) {
        int i10 = ((((int) (j10 >>> 32)) ^ ((int) j10)) & Integer.MAX_VALUE) % this.f102707b;
        a<T> aVar = this.f102706a[i10];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f102712c) {
            if (aVar2.f102710a == j10) {
                T t11 = aVar2.f102711b;
                aVar2.f102711b = t10;
                return t11;
            }
        }
        this.f102706a[i10] = new a<>(j10, t10, aVar);
        int i11 = this.f102709d + 1;
        this.f102709d = i11;
        if (i11 <= this.f102708c) {
            return null;
        }
        h(this.f102707b * 2);
        return null;
    }

    public T f(long j10) {
        int i10 = ((((int) (j10 >>> 32)) ^ ((int) j10)) & Integer.MAX_VALUE) % this.f102707b;
        a<T> aVar = this.f102706a[i10];
        a<T> aVar2 = null;
        while (aVar != null) {
            a<T> aVar3 = aVar.f102712c;
            if (aVar.f102710a == j10) {
                if (aVar2 == null) {
                    this.f102706a[i10] = aVar3;
                } else {
                    aVar2.f102712c = aVar3;
                }
                this.f102709d--;
                return aVar.f102711b;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
        return null;
    }

    public void g(int i10) {
        h((i10 * 5) / 3);
    }

    public void h(int i10) {
        a<T>[] aVarArr = new a[i10];
        for (a<T> aVar : this.f102706a) {
            while (aVar != null) {
                long j10 = aVar.f102710a;
                int i11 = ((((int) j10) ^ ((int) (j10 >>> 32))) & Integer.MAX_VALUE) % i10;
                a<T> aVar2 = aVar.f102712c;
                aVar.f102712c = aVarArr[i11];
                aVarArr[i11] = aVar;
                aVar = aVar2;
            }
        }
        this.f102706a = aVarArr;
        this.f102707b = i10;
        this.f102708c = (i10 * 4) / 3;
    }

    public int i() {
        return this.f102709d;
    }
}
