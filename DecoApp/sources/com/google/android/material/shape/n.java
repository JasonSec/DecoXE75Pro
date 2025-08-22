package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AttrRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import v2.a;

public class n {

    /* renamed from: m  reason: collision with root package name */
    public static final d f24734m = new l(0.5f);

    /* renamed from: a  reason: collision with root package name */
    e f24735a;

    /* renamed from: b  reason: collision with root package name */
    e f24736b;

    /* renamed from: c  reason: collision with root package name */
    e f24737c;

    /* renamed from: d  reason: collision with root package name */
    e f24738d;

    /* renamed from: e  reason: collision with root package name */
    d f24739e;

    /* renamed from: f  reason: collision with root package name */
    d f24740f;

    /* renamed from: g  reason: collision with root package name */
    d f24741g;

    /* renamed from: h  reason: collision with root package name */
    d f24742h;

    /* renamed from: i  reason: collision with root package name */
    g f24743i;

    /* renamed from: j  reason: collision with root package name */
    g f24744j;

    /* renamed from: k  reason: collision with root package name */
    g f24745k;

    /* renamed from: l  reason: collision with root package name */
    g f24746l;

    public static final class b {
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public e f24747a = j.b();
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public e f24748b = j.b();
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public e f24749c = j.b();
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        public e f24750d = j.b();
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        public d f24751e = new a(0.0f);
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: f  reason: collision with root package name */
        public d f24752f = new a(0.0f);
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: g  reason: collision with root package name */
        public d f24753g = new a(0.0f);
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: h  reason: collision with root package name */
        public d f24754h = new a(0.0f);
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: i  reason: collision with root package name */
        public g f24755i = j.c();
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: j  reason: collision with root package name */
        public g f24756j = j.c();
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: k  reason: collision with root package name */
        public g f24757k = j.c();
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: l  reason: collision with root package name */
        public g f24758l = j.c();

        public b() {
        }

        public b(@NonNull n nVar) {
            this.f24747a = nVar.f24735a;
            this.f24748b = nVar.f24736b;
            this.f24749c = nVar.f24737c;
            this.f24750d = nVar.f24738d;
            this.f24751e = nVar.f24739e;
            this.f24752f = nVar.f24740f;
            this.f24753g = nVar.f24741g;
            this.f24754h = nVar.f24742h;
            this.f24755i = nVar.f24743i;
            this.f24756j = nVar.f24744j;
            this.f24757k = nVar.f24745k;
            this.f24758l = nVar.f24746l;
        }

        private static float n(e eVar) {
            if (eVar instanceof m) {
                return ((m) eVar).f24733a;
            }
            if (eVar instanceof f) {
                return ((f) eVar).f24721a;
            }
            return -1.0f;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b A(int i10, @NonNull d dVar) {
            return B(j.a(i10)).D(dVar);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b B(@NonNull e eVar) {
            this.f24749c = eVar;
            float n10 = n(eVar);
            if (n10 != -1.0f) {
                C(n10);
            }
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b C(@Dimension float f10) {
            this.f24753g = new a(f10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b D(@NonNull d dVar) {
            this.f24753g = dVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b E(@NonNull g gVar) {
            this.f24758l = gVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b F(@NonNull g gVar) {
            this.f24756j = gVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b G(@NonNull g gVar) {
            this.f24755i = gVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b H(int i10, @Dimension float f10) {
            return J(j.a(i10)).K(f10);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b I(int i10, @NonNull d dVar) {
            return J(j.a(i10)).L(dVar);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b J(@NonNull e eVar) {
            this.f24747a = eVar;
            float n10 = n(eVar);
            if (n10 != -1.0f) {
                K(n10);
            }
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b K(@Dimension float f10) {
            this.f24751e = new a(f10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b L(@NonNull d dVar) {
            this.f24751e = dVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b M(int i10, @Dimension float f10) {
            return O(j.a(i10)).P(f10);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b N(int i10, @NonNull d dVar) {
            return O(j.a(i10)).Q(dVar);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b O(@NonNull e eVar) {
            this.f24748b = eVar;
            float n10 = n(eVar);
            if (n10 != -1.0f) {
                P(n10);
            }
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b P(@Dimension float f10) {
            this.f24752f = new a(f10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b Q(@NonNull d dVar) {
            this.f24752f = dVar;
            return this;
        }

        @NonNull
        public n m() {
            return new n(this);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b o(@Dimension float f10) {
            return K(f10).P(f10).C(f10).x(f10);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b p(@NonNull d dVar) {
            return L(dVar).Q(dVar).D(dVar).y(dVar);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b q(int i10, @Dimension float f10) {
            return r(j.a(i10)).o(f10);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b r(@NonNull e eVar) {
            return J(eVar).O(eVar).B(eVar).w(eVar);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b s(@NonNull g gVar) {
            return E(gVar).G(gVar).F(gVar).t(gVar);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b t(@NonNull g gVar) {
            this.f24757k = gVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b u(int i10, @Dimension float f10) {
            return w(j.a(i10)).x(f10);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b v(int i10, @NonNull d dVar) {
            return w(j.a(i10)).y(dVar);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b w(@NonNull e eVar) {
            this.f24750d = eVar;
            float n10 = n(eVar);
            if (n10 != -1.0f) {
                x(n10);
            }
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b x(@Dimension float f10) {
            this.f24754h = new a(f10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b y(@NonNull d dVar) {
            this.f24754h = dVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b z(int i10, @Dimension float f10) {
            return B(j.a(i10)).C(f10);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface c {
        @NonNull
        d a(@NonNull d dVar);
    }

    public n() {
        this.f24735a = j.b();
        this.f24736b = j.b();
        this.f24737c = j.b();
        this.f24738d = j.b();
        this.f24739e = new a(0.0f);
        this.f24740f = new a(0.0f);
        this.f24741g = new a(0.0f);
        this.f24742h = new a(0.0f);
        this.f24743i = j.c();
        this.f24744j = j.c();
        this.f24745k = j.c();
        this.f24746l = j.c();
    }

    private n(@NonNull b bVar) {
        this.f24735a = bVar.f24747a;
        this.f24736b = bVar.f24748b;
        this.f24737c = bVar.f24749c;
        this.f24738d = bVar.f24750d;
        this.f24739e = bVar.f24751e;
        this.f24740f = bVar.f24752f;
        this.f24741g = bVar.f24753g;
        this.f24742h = bVar.f24754h;
        this.f24743i = bVar.f24755i;
        this.f24744j = bVar.f24756j;
        this.f24745k = bVar.f24757k;
        this.f24746l = bVar.f24758l;
    }

    @NonNull
    public static b a() {
        return new b();
    }

    @NonNull
    public static b b(Context context, @StyleRes int i10, @StyleRes int i11) {
        return c(context, i10, i11, 0);
    }

    @NonNull
    private static b c(Context context, @StyleRes int i10, @StyleRes int i11, int i12) {
        return d(context, i10, i11, new a((float) i12));
    }

    @NonNull
    private static b d(Context context, @StyleRes int i10, @StyleRes int i11, @NonNull d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(a.o.ShapeAppearance);
        try {
            int i12 = obtainStyledAttributes.getInt(a.o.ShapeAppearance_cornerFamily, 0);
            int i13 = obtainStyledAttributes.getInt(a.o.ShapeAppearance_cornerFamilyTopLeft, i12);
            int i14 = obtainStyledAttributes.getInt(a.o.ShapeAppearance_cornerFamilyTopRight, i12);
            int i15 = obtainStyledAttributes.getInt(a.o.ShapeAppearance_cornerFamilyBottomRight, i12);
            int i16 = obtainStyledAttributes.getInt(a.o.ShapeAppearance_cornerFamilyBottomLeft, i12);
            d m10 = m(obtainStyledAttributes, a.o.ShapeAppearance_cornerSize, dVar);
            d m11 = m(obtainStyledAttributes, a.o.ShapeAppearance_cornerSizeTopLeft, m10);
            d m12 = m(obtainStyledAttributes, a.o.ShapeAppearance_cornerSizeTopRight, m10);
            d m13 = m(obtainStyledAttributes, a.o.ShapeAppearance_cornerSizeBottomRight, m10);
            return new b().I(i13, m11).N(i14, m12).A(i15, m13).v(i16, m(obtainStyledAttributes, a.o.ShapeAppearance_cornerSizeBottomLeft, m10));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static b e(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    @NonNull
    public static b f(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11, int i12) {
        return g(context, attributeSet, i10, i11, new a((float) i12));
    }

    @NonNull
    public static b g(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11, @NonNull d dVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.MaterialShape, i10, i11);
        int resourceId = obtainStyledAttributes.getResourceId(a.o.MaterialShape_shapeAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(a.o.MaterialShape_shapeAppearanceOverlay, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, dVar);
    }

    @NonNull
    private static d m(TypedArray typedArray, int i10, @NonNull d dVar) {
        TypedValue peekValue = typedArray.peekValue(i10);
        if (peekValue == null) {
            return dVar;
        }
        int i11 = peekValue.type;
        return i11 == 5 ? new a((float) TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i11 == 6 ? new l(peekValue.getFraction(1.0f, 1.0f)) : dVar;
    }

    @NonNull
    public g h() {
        return this.f24745k;
    }

    @NonNull
    public e i() {
        return this.f24738d;
    }

    @NonNull
    public d j() {
        return this.f24742h;
    }

    @NonNull
    public e k() {
        return this.f24737c;
    }

    @NonNull
    public d l() {
        return this.f24741g;
    }

    @NonNull
    public g n() {
        return this.f24746l;
    }

    @NonNull
    public g o() {
        return this.f24744j;
    }

    @NonNull
    public g p() {
        return this.f24743i;
    }

    @NonNull
    public e q() {
        return this.f24735a;
    }

    @NonNull
    public d r() {
        return this.f24739e;
    }

    @NonNull
    public e s() {
        return this.f24736b;
    }

    @NonNull
    public d t() {
        return this.f24740f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean u(@NonNull RectF rectF) {
        Class<g> cls = g.class;
        boolean z10 = this.f24746l.getClass().equals(cls) && this.f24744j.getClass().equals(cls) && this.f24743i.getClass().equals(cls) && this.f24745k.getClass().equals(cls);
        float a10 = this.f24739e.a(rectF);
        return z10 && ((this.f24740f.a(rectF) > a10 ? 1 : (this.f24740f.a(rectF) == a10 ? 0 : -1)) == 0 && (this.f24742h.a(rectF) > a10 ? 1 : (this.f24742h.a(rectF) == a10 ? 0 : -1)) == 0 && (this.f24741g.a(rectF) > a10 ? 1 : (this.f24741g.a(rectF) == a10 ? 0 : -1)) == 0) && ((this.f24736b instanceof m) && (this.f24735a instanceof m) && (this.f24737c instanceof m) && (this.f24738d instanceof m));
    }

    @NonNull
    public b v() {
        return new b(this);
    }

    @NonNull
    public n w(float f10) {
        return v().o(f10).m();
    }

    @NonNull
    public n x(@NonNull d dVar) {
        return v().p(dVar).m();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public n y(@NonNull c cVar) {
        return v().L(cVar.a(r())).Q(cVar.a(t())).y(cVar.a(j())).D(cVar.a(l())).m();
    }
}
