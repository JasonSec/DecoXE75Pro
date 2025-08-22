package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.h;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class d {

    /* renamed from: r  reason: collision with root package name */
    private static final String f24456r = "TextAppearance";

    /* renamed from: s  reason: collision with root package name */
    private static final int f24457s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f24458t = 2;

    /* renamed from: u  reason: collision with root package name */
    private static final int f24459u = 3;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f24460a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final ColorStateList f24461b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f24462c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final String f24463d;

    /* renamed from: e  reason: collision with root package name */
    public final int f24464e;

    /* renamed from: f  reason: collision with root package name */
    public final int f24465f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f24466g;

    /* renamed from: h  reason: collision with root package name */
    public final float f24467h;

    /* renamed from: i  reason: collision with root package name */
    public final float f24468i;

    /* renamed from: j  reason: collision with root package name */
    public final float f24469j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f24470k;

    /* renamed from: l  reason: collision with root package name */
    public final float f24471l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private ColorStateList f24472m;

    /* renamed from: n  reason: collision with root package name */
    private float f24473n;
    @FontRes

    /* renamed from: o  reason: collision with root package name */
    private final int f24474o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f24475p = false;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public Typeface f24476q;

    class a extends h.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f24477a;

        a(f fVar) {
            this.f24477a = fVar;
        }

        public void h(int i10) {
            boolean unused = d.this.f24475p = true;
            this.f24477a.a(i10);
        }

        public void i(@NonNull Typeface typeface) {
            d dVar = d.this;
            Typeface unused = dVar.f24476q = Typeface.create(typeface, dVar.f24464e);
            boolean unused2 = d.this.f24475p = true;
            this.f24477a.b(d.this.f24476q, false);
        }
    }

    class b extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f24479a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextPaint f24480b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f24481c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f24479a = context;
            this.f24480b = textPaint;
            this.f24481c = fVar;
        }

        public void a(int i10) {
            this.f24481c.a(i10);
        }

        public void b(@NonNull Typeface typeface, boolean z10) {
            d.this.p(this.f24479a, this.f24480b, typeface);
            this.f24481c.b(typeface, z10);
        }
    }

    public d(@NonNull Context context, @StyleRes int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, a.o.TextAppearance);
        l(obtainStyledAttributes.getDimension(a.o.TextAppearance_android_textSize, 0.0f));
        k(c.a(context, obtainStyledAttributes, a.o.TextAppearance_android_textColor));
        this.f24460a = c.a(context, obtainStyledAttributes, a.o.TextAppearance_android_textColorHint);
        this.f24461b = c.a(context, obtainStyledAttributes, a.o.TextAppearance_android_textColorLink);
        this.f24464e = obtainStyledAttributes.getInt(a.o.TextAppearance_android_textStyle, 0);
        this.f24465f = obtainStyledAttributes.getInt(a.o.TextAppearance_android_typeface, 1);
        int f10 = c.f(obtainStyledAttributes, a.o.TextAppearance_fontFamily, a.o.TextAppearance_android_fontFamily);
        this.f24474o = obtainStyledAttributes.getResourceId(f10, 0);
        this.f24463d = obtainStyledAttributes.getString(f10);
        this.f24466g = obtainStyledAttributes.getBoolean(a.o.TextAppearance_textAllCaps, false);
        this.f24462c = c.a(context, obtainStyledAttributes, a.o.TextAppearance_android_shadowColor);
        this.f24467h = obtainStyledAttributes.getFloat(a.o.TextAppearance_android_shadowDx, 0.0f);
        this.f24468i = obtainStyledAttributes.getFloat(a.o.TextAppearance_android_shadowDy, 0.0f);
        this.f24469j = obtainStyledAttributes.getFloat(a.o.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i10, a.o.MaterialTextAppearance);
        int i11 = a.o.MaterialTextAppearance_android_letterSpacing;
        this.f24470k = obtainStyledAttributes2.hasValue(i11);
        this.f24471l = obtainStyledAttributes2.getFloat(i11, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f24476q == null && (str = this.f24463d) != null) {
            this.f24476q = Typeface.create(str, this.f24464e);
        }
        if (this.f24476q == null) {
            int i10 = this.f24465f;
            this.f24476q = i10 != 1 ? i10 != 2 ? i10 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f24476q = Typeface.create(this.f24476q, this.f24464e);
        }
    }

    private boolean m(Context context) {
        if (e.b()) {
            return true;
        }
        int i10 = this.f24474o;
        return (i10 != 0 ? h.d(context, i10) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f24476q;
    }

    @VisibleForTesting
    @NonNull
    public Typeface f(@NonNull Context context) {
        if (this.f24475p) {
            return this.f24476q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface j10 = h.j(context, this.f24474o);
                this.f24476q = j10;
                if (j10 != null) {
                    this.f24476q = Typeface.create(j10, this.f24464e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d(f24456r, "Error loading font " + this.f24463d, e10);
            }
        }
        d();
        this.f24475p = true;
        return this.f24476q;
    }

    public void g(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        p(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(@NonNull Context context, @NonNull f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f24474o;
        if (i10 == 0) {
            this.f24475p = true;
        }
        if (this.f24475p) {
            fVar.b(this.f24476q, true);
            return;
        }
        try {
            h.l(context, i10, new a(fVar), (Handler) null);
        } catch (Resources.NotFoundException unused) {
            this.f24475p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d(f24456r, "Error loading font " + this.f24463d, e10);
            this.f24475p = true;
            fVar.a(-3);
        }
    }

    @Nullable
    public ColorStateList i() {
        return this.f24472m;
    }

    public float j() {
        return this.f24473n;
    }

    public void k(@Nullable ColorStateList colorStateList) {
        this.f24472m = colorStateList;
    }

    public void l(float f10) {
        this.f24473n = f10;
    }

    public void n(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f24472m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f24469j;
        float f11 = this.f24467h;
        float f12 = this.f24468i;
        ColorStateList colorStateList2 = this.f24462c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void p(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        Typeface a10 = i.a(context, typeface);
        if (a10 != null) {
            typeface = a10;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f24464e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f24473n);
        if (this.f24470k) {
            textPaint.setLetterSpacing(this.f24471l);
        }
    }
}
