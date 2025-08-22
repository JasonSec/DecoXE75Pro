package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public class n0 {

    /* renamed from: b  reason: collision with root package name */
    private static final int f9762b = -1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9763c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f9764d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f9765e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f9766f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f9767g = 5;

    /* renamed from: a  reason: collision with root package name */
    private final Object f9768a;

    @RequiresApi(21)
    private static class a {
        private a() {
        }

        @DoNotInline
        static void a(AccessibilityWindowInfo accessibilityWindowInfo, Rect rect) {
            accessibilityWindowInfo.getBoundsInScreen(rect);
        }

        @DoNotInline
        static AccessibilityWindowInfo b(AccessibilityWindowInfo accessibilityWindowInfo, int i10) {
            return accessibilityWindowInfo.getChild(i10);
        }

        @DoNotInline
        static int c(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getChildCount();
        }

        @DoNotInline
        static int d(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getId();
        }

        @DoNotInline
        static int e(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLayer();
        }

        @DoNotInline
        static AccessibilityWindowInfo f(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getParent();
        }

        @DoNotInline
        static AccessibilityNodeInfo g(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getRoot();
        }

        @DoNotInline
        static int h(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getType();
        }

        @DoNotInline
        static boolean i(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isAccessibilityFocused();
        }

        @DoNotInline
        static boolean j(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isActive();
        }

        @DoNotInline
        static boolean k(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isFocused();
        }

        @DoNotInline
        static AccessibilityWindowInfo l() {
            return AccessibilityWindowInfo.obtain();
        }

        @DoNotInline
        static AccessibilityWindowInfo m(AccessibilityWindowInfo accessibilityWindowInfo) {
            return AccessibilityWindowInfo.obtain(accessibilityWindowInfo);
        }

        @DoNotInline
        static void n(AccessibilityWindowInfo accessibilityWindowInfo) {
            accessibilityWindowInfo.recycle();
        }
    }

    @RequiresApi(24)
    private static class b {
        private b() {
        }

        @DoNotInline
        static AccessibilityNodeInfo a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getAnchor();
        }

        @DoNotInline
        static CharSequence b(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTitle();
        }
    }

    @RequiresApi(33)
    private static class c {
        private c() {
        }

        @DoNotInline
        static int a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getDisplayId();
        }

        @DoNotInline
        static void b(AccessibilityWindowInfo accessibilityWindowInfo, Region region) {
            accessibilityWindowInfo.getRegionInScreen(region);
        }

        @DoNotInline
        static boolean c(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isInPictureInPictureMode();
        }
    }

    private n0(Object obj) {
        this.f9768a = obj;
    }

    @Nullable
    public static n0 q() {
        return v(a.l());
    }

    @Nullable
    public static n0 r(@Nullable n0 n0Var) {
        if (n0Var == null) {
            return null;
        }
        return v(a.m((AccessibilityWindowInfo) n0Var.f9768a));
    }

    private static String t(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "<UNKNOWN>" : "TYPE_ACCESSIBILITY_OVERLAY" : "TYPE_SYSTEM" : "TYPE_INPUT_METHOD" : "TYPE_APPLICATION";
    }

    static n0 v(Object obj) {
        if (obj != null) {
            return new n0(obj);
        }
        return null;
    }

    @Nullable
    public f0 a() {
        return f0.d2(b.a((AccessibilityWindowInfo) this.f9768a));
    }

    public void b(@NonNull Rect rect) {
        a.a((AccessibilityWindowInfo) this.f9768a, rect);
    }

    @Nullable
    public n0 c(int i10) {
        return v(a.b((AccessibilityWindowInfo) this.f9768a, i10));
    }

    public int d() {
        return a.c((AccessibilityWindowInfo) this.f9768a);
    }

    public int e() {
        if (Build.VERSION.SDK_INT >= 33) {
            return c.a((AccessibilityWindowInfo) this.f9768a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n0)) {
            return false;
        }
        Object obj2 = this.f9768a;
        Object obj3 = ((n0) obj).f9768a;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int f() {
        return a.d((AccessibilityWindowInfo) this.f9768a);
    }

    public int g() {
        return a.e((AccessibilityWindowInfo) this.f9768a);
    }

    @Nullable
    public n0 h() {
        return v(a.f((AccessibilityWindowInfo) this.f9768a));
    }

    public int hashCode() {
        Object obj = this.f9768a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public void i(@NonNull Region region) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b((AccessibilityWindowInfo) this.f9768a, region);
            return;
        }
        Rect rect = new Rect();
        a.a((AccessibilityWindowInfo) this.f9768a, rect);
        region.set(rect);
    }

    @Nullable
    public f0 j() {
        return f0.d2(a.g((AccessibilityWindowInfo) this.f9768a));
    }

    @Nullable
    public CharSequence k() {
        return b.b((AccessibilityWindowInfo) this.f9768a);
    }

    public int l() {
        return a.h((AccessibilityWindowInfo) this.f9768a);
    }

    public boolean m() {
        return a.i((AccessibilityWindowInfo) this.f9768a);
    }

    public boolean n() {
        return a.j((AccessibilityWindowInfo) this.f9768a);
    }

    public boolean o() {
        return a.k((AccessibilityWindowInfo) this.f9768a);
    }

    public boolean p() {
        if (Build.VERSION.SDK_INT >= 33) {
            return c.c((AccessibilityWindowInfo) this.f9768a);
        }
        return false;
    }

    public void s() {
        a.n((AccessibilityWindowInfo) this.f9768a);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Rect rect = new Rect();
        b(rect);
        sb2.append("AccessibilityWindowInfo[");
        sb2.append("id=");
        sb2.append(f());
        sb2.append(", type=");
        sb2.append(t(l()));
        sb2.append(", layer=");
        sb2.append(g());
        sb2.append(", bounds=");
        sb2.append(rect);
        sb2.append(", focused=");
        sb2.append(o());
        sb2.append(", active=");
        sb2.append(n());
        sb2.append(", hasParent=");
        boolean z10 = true;
        sb2.append(h() != null);
        sb2.append(", hasChildren=");
        if (d() <= 0) {
            z10 = false;
        }
        sb2.append(z10);
        sb2.append(']');
        return sb2.toString();
    }

    @Nullable
    public AccessibilityWindowInfo u() {
        return (AccessibilityWindowInfo) this.f9768a;
    }
}
