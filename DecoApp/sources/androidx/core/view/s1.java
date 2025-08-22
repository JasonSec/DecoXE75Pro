package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

public final class s1 {

    /* renamed from: b  reason: collision with root package name */
    public static final int f9969b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9970c = 1000;

    /* renamed from: d  reason: collision with root package name */
    public static final int f9971d = 1001;

    /* renamed from: e  reason: collision with root package name */
    public static final int f9972e = 1002;

    /* renamed from: f  reason: collision with root package name */
    public static final int f9973f = 1003;

    /* renamed from: g  reason: collision with root package name */
    public static final int f9974g = 1004;

    /* renamed from: h  reason: collision with root package name */
    public static final int f9975h = 1006;

    /* renamed from: i  reason: collision with root package name */
    public static final int f9976i = 1007;

    /* renamed from: j  reason: collision with root package name */
    public static final int f9977j = 1008;

    /* renamed from: k  reason: collision with root package name */
    public static final int f9978k = 1009;

    /* renamed from: l  reason: collision with root package name */
    public static final int f9979l = 1010;

    /* renamed from: m  reason: collision with root package name */
    public static final int f9980m = 1011;

    /* renamed from: n  reason: collision with root package name */
    public static final int f9981n = 1012;

    /* renamed from: o  reason: collision with root package name */
    public static final int f9982o = 1013;

    /* renamed from: p  reason: collision with root package name */
    public static final int f9983p = 1014;

    /* renamed from: q  reason: collision with root package name */
    public static final int f9984q = 1015;

    /* renamed from: r  reason: collision with root package name */
    public static final int f9985r = 1016;

    /* renamed from: s  reason: collision with root package name */
    public static final int f9986s = 1017;

    /* renamed from: t  reason: collision with root package name */
    public static final int f9987t = 1018;

    /* renamed from: u  reason: collision with root package name */
    public static final int f9988u = 1019;

    /* renamed from: v  reason: collision with root package name */
    public static final int f9989v = 1020;

    /* renamed from: w  reason: collision with root package name */
    public static final int f9990w = 1021;

    /* renamed from: x  reason: collision with root package name */
    public static final int f9991x = 1000;

    /* renamed from: a  reason: collision with root package name */
    private final PointerIcon f9992a;

    @RequiresApi(24)
    static class a {
        private a() {
        }

        @DoNotInline
        static PointerIcon a(Bitmap bitmap, float f10, float f11) {
            return PointerIcon.create(bitmap, f10, f11);
        }

        @DoNotInline
        static PointerIcon b(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }

        @DoNotInline
        static PointerIcon c(Resources resources, int i10) {
            return PointerIcon.load(resources, i10);
        }
    }

    private s1(PointerIcon pointerIcon) {
        this.f9992a = pointerIcon;
    }

    @NonNull
    public static s1 a(@NonNull Bitmap bitmap, float f10, float f11) {
        return new s1(a.a(bitmap, f10, f11));
    }

    @NonNull
    public static s1 c(@NonNull Context context, int i10) {
        return new s1(a.b(context, i10));
    }

    @NonNull
    public static s1 d(@NonNull Resources resources, int i10) {
        return new s1(a.c(resources, i10));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Object b() {
        return this.f9992a;
    }
}
