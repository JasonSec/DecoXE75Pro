package com.airbnb.lottie.model.content;

import com.airbnb.lottie.utils.d;
import com.airbnb.lottie.utils.i;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f16955a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f16956b;

    public c(float[] fArr, int[] iArr) {
        this.f16955a = fArr;
        this.f16956b = iArr;
    }

    public int[] a() {
        return this.f16956b;
    }

    public float[] b() {
        return this.f16955a;
    }

    public int c() {
        return this.f16956b.length;
    }

    public void d(c cVar, c cVar2, float f10) {
        if (cVar.f16956b.length == cVar2.f16956b.length) {
            for (int i10 = 0; i10 < cVar.f16956b.length; i10++) {
                this.f16955a[i10] = i.j(cVar.f16955a[i10], cVar2.f16955a[i10], f10);
                this.f16956b[i10] = d.c(f10, cVar.f16956b[i10], cVar2.f16956b[i10]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.f16956b.length + " vs " + cVar2.f16956b.length + ")");
    }
}
