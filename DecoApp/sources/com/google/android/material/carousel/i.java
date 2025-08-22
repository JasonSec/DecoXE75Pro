package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.c;
import v2.a;

public final class i extends b {

    /* renamed from: b  reason: collision with root package name */
    private static final float f23141b = 0.1f;

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f23142c = {1};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f23143d = {1, 0};

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f23144e = {0};

    /* renamed from: a  reason: collision with root package name */
    private final boolean f23145a;

    @VisibleForTesting
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        final int f23146a;

        /* renamed from: b  reason: collision with root package name */
        float f23147b;

        /* renamed from: c  reason: collision with root package name */
        final int f23148c;

        /* renamed from: d  reason: collision with root package name */
        final int f23149d;

        /* renamed from: e  reason: collision with root package name */
        float f23150e;

        /* renamed from: f  reason: collision with root package name */
        float f23151f;

        /* renamed from: g  reason: collision with root package name */
        final int f23152g;

        /* renamed from: h  reason: collision with root package name */
        final float f23153h;

        a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
            this.f23146a = i10;
            this.f23147b = x.a.d(f10, f11, f12);
            this.f23148c = i11;
            this.f23150e = f13;
            this.f23149d = i12;
            this.f23151f = f14;
            this.f23152g = i13;
            c(f15, f11, f12, f14);
            this.f23153h = b(f14);
        }

        private float a(float f10, int i10, float f11, int i11, int i12) {
            if (i10 <= 0) {
                f11 = 0.0f;
            }
            float f12 = ((float) i11) / 2.0f;
            return (f10 - ((((float) i10) + f12) * f11)) / (((float) i12) + f12);
        }

        private float b(float f10) {
            if (!e()) {
                return Float.MAX_VALUE;
            }
            return Math.abs(f10 - this.f23151f) * ((float) this.f23146a);
        }

        private void c(float f10, float f11, float f12, float f13) {
            float f14;
            float d10 = f10 - d();
            int i10 = this.f23148c;
            if (i10 > 0 && d10 > 0.0f) {
                float f15 = this.f23147b;
                this.f23147b = f15 + Math.min(d10 / ((float) i10), f12 - f15);
            } else if (i10 > 0 && d10 < 0.0f) {
                float f16 = this.f23147b;
                this.f23147b = f16 + Math.max(d10 / ((float) i10), f11 - f16);
            }
            float a10 = a(f10, this.f23148c, this.f23147b, this.f23149d, this.f23152g);
            this.f23151f = a10;
            float f17 = (this.f23147b + a10) / 2.0f;
            this.f23150e = f17;
            int i11 = this.f23149d;
            if (i11 > 0 && a10 != f13) {
                float f18 = (f13 - a10) * ((float) this.f23152g);
                float min = Math.min(Math.abs(f18), f17 * 0.1f * ((float) i11));
                if (f18 > 0.0f) {
                    this.f23150e -= min / ((float) this.f23149d);
                    f14 = this.f23151f + (min / ((float) this.f23152g));
                } else {
                    this.f23150e += min / ((float) this.f23149d);
                    f14 = this.f23151f - (min / ((float) this.f23152g));
                }
                this.f23151f = f14;
            }
        }

        private float d() {
            return (this.f23151f * ((float) this.f23152g)) + (this.f23150e * ((float) this.f23149d)) + (this.f23147b * ((float) this.f23148c));
        }

        private boolean e() {
            int i10 = this.f23152g;
            if (i10 > 0 && this.f23148c > 0 && this.f23149d > 0) {
                float f10 = this.f23151f;
                float f11 = this.f23150e;
                return f10 > f11 && f11 > this.f23147b;
            } else if (i10 <= 0 || this.f23148c <= 0) {
                return true;
            } else {
                return this.f23151f > this.f23147b;
            }
        }

        @NonNull
        public String toString() {
            return "Arrangement [priority=" + this.f23146a + ", smallCount=" + this.f23148c + ", smallSize=" + this.f23147b + ", mediumCount=" + this.f23149d + ", mediumSize=" + this.f23150e + ", largeCount=" + this.f23152g + ", largeSize=" + this.f23151f + ", cost=" + this.f23153h + "]";
        }
    }

    public i() {
        this(false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public i(boolean z10) {
        this.f23145a = z10;
    }

    private static a c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr5.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr5[i12];
                int length2 = iArr4.length;
                int i14 = 0;
                while (i14 < length2) {
                    a aVar2 = r8;
                    int i15 = i14;
                    int i16 = length2;
                    int i17 = i12;
                    int i18 = length;
                    a aVar3 = new a(i10, f11, f12, f13, iArr4[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f23153h < aVar.f23153h) {
                        if (aVar2.f23153h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    i10++;
                    i14 = i15 + 1;
                    length2 = i16;
                    i12 = i17;
                    length = i18;
                }
                int i19 = length;
                i12++;
            }
        }
        return aVar;
    }

    private float d(@NonNull Context context) {
        return context.getResources().getDimension(a.f.m3_carousel_gone_size);
    }

    private float e(@NonNull Context context) {
        return context.getResources().getDimension(a.f.m3_carousel_small_item_size_max);
    }

    private float f(@NonNull Context context) {
        return context.getResources().getDimension(a.f.m3_carousel_small_item_size_min);
    }

    private static int g(int[] iArr) {
        int i10 = Integer.MIN_VALUE;
        for (int i11 : iArr) {
            if (i11 > i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c b(@NonNull a aVar, @NonNull View view) {
        float a10 = (float) aVar.a();
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        float f10 = (float) (mVar.leftMargin + mVar.rightMargin);
        float f11 = f(view.getContext()) + f10;
        float e10 = e(view.getContext()) + f10;
        float measuredWidth = (float) view.getMeasuredWidth();
        float min = Math.min(measuredWidth + f10, a10);
        float d10 = x.a.d((measuredWidth / 3.0f) + f10, f(view.getContext()) + f10, e(view.getContext()) + f10);
        float f12 = (min + d10) / 2.0f;
        int[] iArr = f23142c;
        int[] iArr2 = this.f23145a ? f23144e : f23143d;
        int max = (int) Math.max(1.0d, Math.floor((double) (((a10 - (((float) g(iArr2)) * f12)) - (((float) g(iArr)) * e10)) / min)));
        int ceil = (int) Math.ceil((double) (a10 / min));
        int i10 = (ceil - max) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = ceil - i11;
        }
        a c10 = c(a10, d10, f11, e10, iArr, f12, iArr2, min, iArr3);
        float d11 = d(view.getContext()) + f10;
        float f13 = d11 / 2.0f;
        float f14 = 0.0f - f13;
        float f15 = (c10.f23151f / 2.0f) + 0.0f;
        float f16 = c10.f23151f;
        float max2 = f15 + (((float) Math.max(0, c10.f23152g - 1)) * f16);
        float f17 = (f16 / 2.0f) + max2;
        int i12 = c10.f23149d;
        if (i12 > 0) {
            max2 = (c10.f23150e / 2.0f) + f17;
        }
        if (i12 > 0) {
            f17 = (c10.f23150e / 2.0f) + max2;
        }
        float f18 = c10.f23148c > 0 ? f17 + (c10.f23147b / 2.0f) : max2;
        float a11 = ((float) aVar.a()) + f13;
        float a12 = b.a(d11, c10.f23151f, f10);
        float a13 = b.a(c10.f23147b, c10.f23151f, f10);
        float a14 = b.a(c10.f23150e, c10.f23151f, f10);
        c.b d12 = new c.b(c10.f23151f).a(f14, a12, d11).d(f15, 0.0f, c10.f23151f, c10.f23152g, true);
        if (c10.f23149d > 0) {
            d12.a(max2, a14, c10.f23150e);
        }
        int i13 = c10.f23148c;
        if (i13 > 0) {
            d12.c(f18, a13, c10.f23147b, i13);
        }
        d12.a(a11, a12, d11);
        return d12.e();
    }
}
