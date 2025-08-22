package io.reactivex.internal.util;

import io.reactivex.g0;
import ol.d;
import ol.r;
import org.reactivestreams.p;

public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    final int f90337a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f90338b;

    /* renamed from: c  reason: collision with root package name */
    Object[] f90339c;

    /* renamed from: d  reason: collision with root package name */
    int f90340d;

    /* renamed from: io.reactivex.internal.util.a$a  reason: collision with other inner class name */
    public interface C0563a<T> extends r<T> {
        boolean test(T t10);
    }

    public a(int i10) {
        this.f90337a = i10;
        Object[] objArr = new Object[(i10 + 1)];
        this.f90338b = objArr;
        this.f90339c = objArr;
    }

    public <U> boolean a(g0<? super U> g0Var) {
        Object[] objArr = this.f90338b;
        int i10 = this.f90337a;
        while (true) {
            int i11 = 0;
            if (objArr == null) {
                return false;
            }
            while (i11 < i10) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    continue;
                    break;
                } else if (NotificationLite.acceptFull((Object) objArr2, g0Var)) {
                    return true;
                } else {
                    i11++;
                }
            }
            objArr = objArr[i10];
        }
    }

    public <U> boolean b(p<? super U> pVar) {
        Object[] objArr = this.f90338b;
        int i10 = this.f90337a;
        while (true) {
            int i11 = 0;
            if (objArr == null) {
                return false;
            }
            while (i11 < i10) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    continue;
                    break;
                } else if (NotificationLite.acceptFull((Object) objArr2, pVar)) {
                    return true;
                } else {
                    i11++;
                }
            }
            objArr = objArr[i10];
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(T r4) {
        /*
            r3 = this;
            int r0 = r3.f90337a
            int r1 = r3.f90340d
            if (r1 != r0) goto L_0x0011
            int r1 = r0 + 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Object[] r2 = r3.f90339c
            r2[r0] = r1
            r3.f90339c = r1
            r1 = 0
        L_0x0011:
            java.lang.Object[] r0 = r3.f90339c
            r0[r1] = r4
            int r1 = r1 + 1
            r3.f90340d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.a.c(java.lang.Object):void");
    }

    public void d(C0563a<? super T> aVar) {
        int i10 = this.f90337a;
        for (Object[] objArr = this.f90338b; objArr != null; objArr = objArr[i10]) {
            int i11 = 0;
            while (i11 < i10) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    continue;
                    break;
                } else if (!aVar.test(objArr2)) {
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    public <S> void e(S s10, d<? super S, ? super T> dVar) throws Exception {
        Object[] objArr = this.f90338b;
        int i10 = this.f90337a;
        while (true) {
            int i11 = 0;
            while (i11 < i10) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 != null && !dVar.a(s10, objArr2)) {
                    i11++;
                } else {
                    return;
                }
            }
            objArr = objArr[i10];
        }
    }

    public void f(T t10) {
        this.f90338b[0] = t10;
    }
}
