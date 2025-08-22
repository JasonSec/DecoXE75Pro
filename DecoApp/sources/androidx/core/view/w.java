package androidx.core.view;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.v1;
import androidx.core.util.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class w {

    /* renamed from: a  reason: collision with root package name */
    private final DisplayCutout f10011a;

    @RequiresApi(28)
    static class a {
        private a() {
        }

        @DoNotInline
        static DisplayCutout a(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        @DoNotInline
        static List<Rect> b(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        @DoNotInline
        static int c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        @DoNotInline
        static int d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        @DoNotInline
        static int e(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        @DoNotInline
        static int f(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    @RequiresApi(29)
    static class b {
        private b() {
        }

        @DoNotInline
        static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4);
        }
    }

    @RequiresApi(30)
    static class c {
        private c() {
        }

        @DoNotInline
        static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        }

        @DoNotInline
        static Insets b(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public w(@Nullable Rect rect, @Nullable List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? a.a(rect, list) : null);
    }

    private w(DisplayCutout displayCutout) {
        this.f10011a = displayCutout;
    }

    public w(@NonNull v1 v1Var, @Nullable Rect rect, @Nullable Rect rect2, @Nullable Rect rect3, @Nullable Rect rect4, @NonNull v1 v1Var2) {
        this(a(v1Var, rect, rect2, rect3, rect4, v1Var2));
    }

    private static DisplayCutout a(@NonNull v1 v1Var, @Nullable Rect rect, @Nullable Rect rect2, @Nullable Rect rect3, @Nullable Rect rect4, @NonNull v1 v1Var2) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            return c.a(v1Var.h(), rect, rect2, rect3, rect4, v1Var2.h());
        } else if (i10 >= 29) {
            return b.a(v1Var.h(), rect, rect2, rect3, rect4);
        } else {
            if (i10 < 28) {
                return null;
            }
            Rect rect5 = new Rect(v1Var.f8996a, v1Var.f8997b, v1Var.f8998c, v1Var.f8999d);
            ArrayList arrayList = new ArrayList();
            if (rect != null) {
                arrayList.add(rect);
            }
            if (rect2 != null) {
                arrayList.add(rect2);
            }
            if (rect3 != null) {
                arrayList.add(rect3);
            }
            if (rect4 != null) {
                arrayList.add(rect4);
            }
            return a.a(rect5, arrayList);
        }
    }

    static w i(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new w(displayCutout);
    }

    @NonNull
    public List<Rect> b() {
        return Build.VERSION.SDK_INT >= 28 ? a.b(this.f10011a) : Collections.emptyList();
    }

    public int c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.c(this.f10011a);
        }
        return 0;
    }

    public int d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.d(this.f10011a);
        }
        return 0;
    }

    public int e() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.e(this.f10011a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        return m.a(this.f10011a, ((w) obj).f10011a);
    }

    public int f() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.f(this.f10011a);
        }
        return 0;
    }

    @NonNull
    public v1 g() {
        return Build.VERSION.SDK_INT >= 30 ? v1.g(c.b(this.f10011a)) : v1.f8995e;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(28)
    public DisplayCutout h() {
        return this.f10011a;
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f10011a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    @NonNull
    public String toString() {
        return "DisplayCutoutCompat{" + this.f10011a + "}";
    }
}
