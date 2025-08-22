package z2;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.q1;
import com.google.android.material.color.n;
import com.google.android.material.internal.j0;
import com.google.android.material.resources.b;
import v2.a;

public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final float f35495f = 4.5f;

    /* renamed from: g  reason: collision with root package name */
    private static final float f35496g = 2.0f;

    /* renamed from: h  reason: collision with root package name */
    private static final int f35497h = ((int) Math.round(5.1000000000000005d));

    /* renamed from: a  reason: collision with root package name */
    private final boolean f35498a;

    /* renamed from: b  reason: collision with root package name */
    private final int f35499b;

    /* renamed from: c  reason: collision with root package name */
    private final int f35500c;

    /* renamed from: d  reason: collision with root package name */
    private final int f35501d;

    /* renamed from: e  reason: collision with root package name */
    private final float f35502e;

    public a(@NonNull Context context) {
        this(b.b(context, a.c.elevationOverlayEnabled, false), n.b(context, a.c.elevationOverlayColor, 0), n.b(context, a.c.elevationOverlayAccentColor, 0), n.b(context, a.c.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public a(boolean z10, @ColorInt int i10, @ColorInt int i11, @ColorInt int i12, float f10) {
        this.f35498a = z10;
        this.f35499b = i10;
        this.f35500c = i11;
        this.f35501d = i12;
        this.f35502e = f10;
    }

    private boolean m(@ColorInt int i10) {
        return q1.B(i10, 255) == this.f35501d;
    }

    public int a(float f10) {
        return Math.round(b(f10) * 255.0f);
    }

    public float b(float f10) {
        float f11 = this.f35502e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p((double) (f10 / f11))) * f35495f) + 2.0f) / 100.0f, 1.0f);
    }

    @ColorInt
    public int c(@ColorInt int i10, float f10) {
        int i11;
        float b10 = b(f10);
        int alpha = Color.alpha(i10);
        int o10 = n.o(q1.B(i10, 255), this.f35499b, b10);
        if (b10 > 0.0f && (i11 = this.f35500c) != 0) {
            o10 = n.n(o10, q1.B(i11, f35497h));
        }
        return q1.B(o10, alpha);
    }

    @ColorInt
    public int d(@ColorInt int i10, float f10, @NonNull View view) {
        return c(i10, f10 + i(view));
    }

    @ColorInt
    public int e(@ColorInt int i10, float f10) {
        return (!this.f35498a || !m(i10)) ? i10 : c(i10, f10);
    }

    @ColorInt
    public int f(@ColorInt int i10, float f10, @NonNull View view) {
        return e(i10, f10 + i(view));
    }

    @ColorInt
    public int g(float f10) {
        return e(this.f35501d, f10);
    }

    @ColorInt
    public int h(float f10, @NonNull View view) {
        return g(f10 + i(view));
    }

    public float i(@NonNull View view) {
        return j0.n(view);
    }

    @ColorInt
    public int j() {
        return this.f35499b;
    }

    @ColorInt
    public int k() {
        return this.f35501d;
    }

    public boolean l() {
        return this.f35498a;
    }
}
