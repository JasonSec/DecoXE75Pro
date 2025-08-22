package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.CircularRevealHelper;

public interface b extends CircularRevealHelper.a {

    /* renamed from: com.google.android.material.circularreveal.b$b  reason: collision with other inner class name */
    public static class C0259b implements TypeEvaluator<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final TypeEvaluator<e> f23274b = new C0259b();

        /* renamed from: a  reason: collision with root package name */
        private final e f23275a = new e();

        @NonNull
        /* renamed from: a */
        public e evaluate(float f10, @NonNull e eVar, @NonNull e eVar2) {
            this.f23275a.b(b3.a.f(eVar.f23279a, eVar2.f23279a, f10), b3.a.f(eVar.f23280b, eVar2.f23280b, f10), b3.a.f(eVar.f23281c, eVar2.f23281c, f10));
            return this.f23275a;
        }
    }

    public static class c extends Property<b, e> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<b, e> f23276a = new c("circularReveal");

        private c(String str) {
            super(e.class, str);
        }

        @Nullable
        /* renamed from: a */
        public e get(@NonNull b bVar) {
            return bVar.getRevealInfo();
        }

        /* renamed from: b */
        public void set(@NonNull b bVar, @Nullable e eVar) {
            bVar.setRevealInfo(eVar);
        }
    }

    public static class d extends Property<b, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<b, Integer> f23277a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        @NonNull
        /* renamed from: a */
        public Integer get(@NonNull b bVar) {
            return Integer.valueOf(bVar.getCircularRevealScrimColor());
        }

        /* renamed from: b */
        public void set(@NonNull b bVar, @NonNull Integer num) {
            bVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class e {

        /* renamed from: d  reason: collision with root package name */
        public static final float f23278d = Float.MAX_VALUE;

        /* renamed from: a  reason: collision with root package name */
        public float f23279a;

        /* renamed from: b  reason: collision with root package name */
        public float f23280b;

        /* renamed from: c  reason: collision with root package name */
        public float f23281c;

        private e() {
        }

        public e(float f10, float f11, float f12) {
            this.f23279a = f10;
            this.f23280b = f11;
            this.f23281c = f12;
        }

        public e(@NonNull e eVar) {
            this(eVar.f23279a, eVar.f23280b, eVar.f23281c);
        }

        public boolean a() {
            return this.f23281c == Float.MAX_VALUE;
        }

        public void b(float f10, float f11, float f12) {
            this.f23279a = f10;
            this.f23280b = f11;
            this.f23281c = f12;
        }

        public void c(@NonNull e eVar) {
            b(eVar.f23279a, eVar.f23280b, eVar.f23281c);
        }
    }

    void a();

    void b();

    void draw(Canvas canvas);

    @Nullable
    Drawable getCircularRevealOverlayDrawable();

    @ColorInt
    int getCircularRevealScrimColor();

    @Nullable
    e getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(@Nullable Drawable drawable);

    void setCircularRevealScrimColor(@ColorInt int i10);

    void setRevealInfo(@Nullable e eVar);
}
