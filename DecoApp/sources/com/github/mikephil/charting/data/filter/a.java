package com.github.mikephil.charting.data.filter;

import android.annotation.TargetApi;
import java.util.Arrays;

public class a {

    /* renamed from: com.github.mikephil.charting.data.filter.a$a  reason: collision with other inner class name */
    private class C0235a {

        /* renamed from: a  reason: collision with root package name */
        private float[] f20597a;

        /* renamed from: b  reason: collision with root package name */
        private float f20598b;

        /* renamed from: c  reason: collision with root package name */
        private float f20599c;

        /* renamed from: d  reason: collision with root package name */
        private float f20600d;

        /* renamed from: e  reason: collision with root package name */
        private float f20601e;

        /* renamed from: f  reason: collision with root package name */
        private float f20602f;

        public C0235a(float f10, float f11, float f12, float f13) {
            float f14 = f10 - f12;
            this.f20600d = f14;
            float f15 = f11 - f13;
            this.f20601e = f15;
            this.f20598b = f10 * f13;
            this.f20599c = f12 * f11;
            this.f20602f = (float) Math.sqrt((double) ((f14 * f14) + (f15 * f15)));
            this.f20597a = new float[]{f10, f11, f12, f13};
        }

        public float a(float f10, float f11) {
            return Math.abs((((this.f20601e * f10) - (this.f20600d * f11)) + this.f20598b) - this.f20599c) / this.f20602f;
        }

        public float[] b() {
            return this.f20597a;
        }
    }

    /* access modifiers changed from: package-private */
    public float[] a(float[]... fArr) {
        int i10 = 0;
        for (float[] length : fArr) {
            i10 += length.length;
        }
        float[] fArr2 = new float[i10];
        int i11 = 0;
        for (float[] fArr3 : fArr) {
            for (float f10 : fArr[r3]) {
                fArr2[i11] = f10;
                i11++;
            }
        }
        return fArr2;
    }

    @TargetApi(9)
    public float[] b(float[] fArr, float f10) {
        C0235a aVar = new C0235a(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1]);
        float f11 = 0.0f;
        int i10 = 0;
        for (int i11 = 2; i11 < fArr.length - 2; i11 += 2) {
            float a10 = aVar.a(fArr[i11], fArr[i11 + 1]);
            if (a10 > f11) {
                i10 = i11;
                f11 = a10;
            }
        }
        if (f11 <= f10) {
            return aVar.b();
        }
        float[] b10 = b(Arrays.copyOfRange(fArr, 0, i10 + 2), f10);
        float[] b11 = b(Arrays.copyOfRange(fArr, i10, fArr.length), f10);
        return a(b10, Arrays.copyOfRange(b11, 2, b11.length));
    }
}
