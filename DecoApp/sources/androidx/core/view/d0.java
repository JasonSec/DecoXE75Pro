package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9813a = 8388608;

    /* renamed from: b  reason: collision with root package name */
    public static final int f9814b = 8388611;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9815c = 8388613;

    /* renamed from: d  reason: collision with root package name */
    public static final int f9816d = 8388615;

    @RequiresApi(17)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(int i10, int i11, int i12, Rect rect, int i13, int i14, Rect rect2, int i15) {
            Gravity.apply(i10, i11, i12, rect, i13, i14, rect2, i15);
        }

        @DoNotInline
        static void b(int i10, int i11, int i12, Rect rect, Rect rect2, int i13) {
            Gravity.apply(i10, i11, i12, rect, rect2, i13);
        }

        @DoNotInline
        static void c(int i10, Rect rect, Rect rect2, int i11) {
            Gravity.applyDisplay(i10, rect, rect2, i11);
        }
    }

    private d0() {
    }

    public static void a(int i10, int i11, int i12, @NonNull Rect rect, int i13, int i14, @NonNull Rect rect2, int i15) {
        a.a(i10, i11, i12, rect, i13, i14, rect2, i15);
    }

    public static void b(int i10, int i11, int i12, @NonNull Rect rect, @NonNull Rect rect2, int i13) {
        a.b(i10, i11, i12, rect, rect2, i13);
    }

    public static void c(int i10, @NonNull Rect rect, @NonNull Rect rect2, int i11) {
        a.c(i10, rect, rect2, i11);
    }

    public static int d(int i10, int i11) {
        return Gravity.getAbsoluteGravity(i10, i11);
    }
}
