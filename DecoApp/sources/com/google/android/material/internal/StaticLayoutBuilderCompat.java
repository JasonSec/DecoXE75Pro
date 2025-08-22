package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.reflect.Constructor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
final class StaticLayoutBuilderCompat {

    /* renamed from: o  reason: collision with root package name */
    static final int f23994o = 1;

    /* renamed from: p  reason: collision with root package name */
    static final float f23995p = 0.0f;

    /* renamed from: q  reason: collision with root package name */
    static final float f23996q = 1.0f;

    /* renamed from: r  reason: collision with root package name */
    private static final String f23997r = "android.text.TextDirectionHeuristic";

    /* renamed from: s  reason: collision with root package name */
    private static final String f23998s = "android.text.TextDirectionHeuristics";

    /* renamed from: t  reason: collision with root package name */
    private static final String f23999t = "LTR";

    /* renamed from: u  reason: collision with root package name */
    private static final String f24000u = "RTL";

    /* renamed from: v  reason: collision with root package name */
    private static boolean f24001v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private static Constructor<StaticLayout> f24002w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private static Object f24003x;

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f24004a;

    /* renamed from: b  reason: collision with root package name */
    private final TextPaint f24005b;

    /* renamed from: c  reason: collision with root package name */
    private final int f24006c;

    /* renamed from: d  reason: collision with root package name */
    private int f24007d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f24008e;

    /* renamed from: f  reason: collision with root package name */
    private Layout.Alignment f24009f;

    /* renamed from: g  reason: collision with root package name */
    private int f24010g;

    /* renamed from: h  reason: collision with root package name */
    private float f24011h;

    /* renamed from: i  reason: collision with root package name */
    private float f24012i;

    /* renamed from: j  reason: collision with root package name */
    private int f24013j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f24014k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f24015l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private TextUtils.TruncateAt f24016m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private x f24017n;

    static class StaticLayoutBuilderCompatException extends Exception {
        StaticLayoutBuilderCompatException(Throwable th2) {
            super("Error thrown initializing StaticLayout " + th2.getMessage(), th2);
        }
    }

    private StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f24004a = charSequence;
        this.f24005b = textPaint;
        this.f24006c = i10;
        this.f24008e = charSequence.length();
        this.f24009f = Layout.Alignment.ALIGN_NORMAL;
        this.f24010g = Integer.MAX_VALUE;
        this.f24011h = 0.0f;
        this.f24012i = 1.0f;
        this.f24013j = f23994o;
        this.f24014k = true;
        this.f24016m = null;
    }

    private void b() throws StaticLayoutBuilderCompatException {
        if (!f24001v) {
            try {
                Class<TextDirectionHeuristic> cls = TextDirectionHeuristic.class;
                f24003x = this.f24015l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                Class cls2 = Integer.TYPE;
                Class cls3 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(new Class[]{CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2});
                f24002w = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f24001v = true;
            } catch (Exception e10) {
                throw new StaticLayoutBuilderCompatException(e10);
            }
        }
    }

    @NonNull
    public static StaticLayoutBuilderCompat c(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint, @IntRange(from = 0) int i10) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i10);
    }

    public StaticLayout a() throws StaticLayoutBuilderCompatException {
        if (this.f24004a == null) {
            this.f24004a = "";
        }
        int max = Math.max(0, this.f24006c);
        CharSequence charSequence = this.f24004a;
        if (this.f24010g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f24005b, (float) max, this.f24016m);
        }
        int min = Math.min(charSequence.length(), this.f24008e);
        this.f24008e = min;
        if (this.f24015l && this.f24010g == 1) {
            this.f24009f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f24007d, min, this.f24005b, max);
        obtain.setAlignment(this.f24009f);
        obtain.setIncludePad(this.f24014k);
        obtain.setTextDirection(this.f24015l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f24016m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f24010g);
        float f10 = this.f24011h;
        if (!(f10 == 0.0f && this.f24012i == 1.0f)) {
            obtain.setLineSpacing(f10, this.f24012i);
        }
        if (this.f24010g > 1) {
            obtain.setHyphenationFrequency(this.f24013j);
        }
        x xVar = this.f24017n;
        if (xVar != null) {
            xVar.a(obtain);
        }
        return obtain.build();
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat d(@NonNull Layout.Alignment alignment) {
        this.f24009f = alignment;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat e(@Nullable TextUtils.TruncateAt truncateAt) {
        this.f24016m = truncateAt;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat f(@IntRange(from = 0) int i10) {
        this.f24008e = i10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat g(int i10) {
        this.f24013j = i10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat h(boolean z10) {
        this.f24014k = z10;
        return this;
    }

    public StaticLayoutBuilderCompat i(boolean z10) {
        this.f24015l = z10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat j(float f10, float f11) {
        this.f24011h = f10;
        this.f24012i = f11;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat k(@IntRange(from = 0) int i10) {
        this.f24010g = i10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat l(@IntRange(from = 0) int i10) {
        this.f24007d = i10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat m(@Nullable x xVar) {
        this.f24017n = xVar;
        return this;
    }
}
