package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class n3 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9933a = "ViewParentCompat";

    /* renamed from: b  reason: collision with root package name */
    private static int[] f9934b;

    @RequiresApi(19)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i10);
        }
    }

    @RequiresApi(21)
    static class b {
        private b() {
        }

        @DoNotInline
        static boolean a(ViewParent viewParent, View view, float f10, float f11, boolean z10) {
            return viewParent.onNestedFling(view, f10, f11, z10);
        }

        @DoNotInline
        static boolean b(ViewParent viewParent, View view, float f10, float f11) {
            return viewParent.onNestedPreFling(view, f10, f11);
        }

        @DoNotInline
        static void c(ViewParent viewParent, View view, int i10, int i11, int[] iArr) {
            viewParent.onNestedPreScroll(view, i10, i11, iArr);
        }

        @DoNotInline
        static void d(ViewParent viewParent, View view, int i10, int i11, int i12, int i13) {
            viewParent.onNestedScroll(view, i10, i11, i12, i13);
        }

        @DoNotInline
        static void e(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.onNestedScrollAccepted(view, view2, i10);
        }

        @DoNotInline
        static boolean f(ViewParent viewParent, View view, View view2, int i10) {
            return viewParent.onStartNestedScroll(view, view2, i10);
        }

        @DoNotInline
        static void g(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    private n3() {
    }

    private static int[] a() {
        int[] iArr = f9934b;
        if (iArr == null) {
            f9934b = new int[2];
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        return f9934b;
    }

    public static void b(@NonNull ViewParent viewParent, @NonNull View view, @NonNull View view2, int i10) {
        a.a(viewParent, view, view2, i10);
    }

    public static boolean c(@NonNull ViewParent viewParent, @NonNull View view, float f10, float f11, boolean z10) {
        try {
            return b.a(viewParent, view, f10, f11, z10);
        } catch (AbstractMethodError e10) {
            Log.e(f9933a, "ViewParent " + viewParent + " does not implement interface method onNestedFling", e10);
            return false;
        }
    }

    public static boolean d(@NonNull ViewParent viewParent, @NonNull View view, float f10, float f11) {
        try {
            return b.b(viewParent, view, f10, f11);
        } catch (AbstractMethodError e10) {
            Log.e(f9933a, "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e10);
            return false;
        }
    }

    public static void e(@NonNull ViewParent viewParent, @NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        f(viewParent, view, i10, i11, iArr, 0);
    }

    public static void f(@NonNull ViewParent viewParent, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        if (viewParent instanceof k1) {
            ((k1) viewParent).u(view, i10, i11, iArr, i12);
        } else if (i12 == 0) {
            try {
                b.c(viewParent, view, i10, i11, iArr);
            } catch (AbstractMethodError e10) {
                Log.e(f9933a, "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e10);
            }
        }
    }

    public static void g(@NonNull ViewParent viewParent, @NonNull View view, int i10, int i11, int i12, int i13) {
        i(viewParent, view, i10, i11, i12, i13, 0, a());
    }

    public static void h(@NonNull ViewParent viewParent, @NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        i(viewParent, view, i10, i11, i12, i13, i14, a());
    }

    public static void i(@NonNull ViewParent viewParent, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        ViewParent viewParent2 = viewParent;
        if (viewParent2 instanceof l1) {
            ((l1) viewParent2).o0(view, i10, i11, i12, i13, i14, iArr);
            return;
        }
        iArr[0] = iArr[0] + i12;
        iArr[1] = iArr[1] + i13;
        if (viewParent2 instanceof k1) {
            ((k1) viewParent2).q0(view, i10, i11, i12, i13, i14);
        } else if (i14 == 0) {
            try {
                b.d(viewParent, view, i10, i11, i12, i13);
            } catch (AbstractMethodError e10) {
                AbstractMethodError abstractMethodError = e10;
                Log.e(f9933a, "ViewParent " + viewParent + " does not implement interface method onNestedScroll", abstractMethodError);
            }
        }
    }

    public static void j(@NonNull ViewParent viewParent, @NonNull View view, @NonNull View view2, int i10) {
        k(viewParent, view, view2, i10, 0);
    }

    public static void k(@NonNull ViewParent viewParent, @NonNull View view, @NonNull View view2, int i10, int i11) {
        if (viewParent instanceof k1) {
            ((k1) viewParent).r(view, view2, i10, i11);
        } else if (i11 == 0) {
            try {
                b.e(viewParent, view, view2, i10);
            } catch (AbstractMethodError e10) {
                Log.e(f9933a, "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e10);
            }
        }
    }

    public static boolean l(@NonNull ViewParent viewParent, @NonNull View view, @NonNull View view2, int i10) {
        return m(viewParent, view, view2, i10, 0);
    }

    public static boolean m(@NonNull ViewParent viewParent, @NonNull View view, @NonNull View view2, int i10, int i11) {
        if (viewParent instanceof k1) {
            return ((k1) viewParent).r0(view, view2, i10, i11);
        }
        if (i11 != 0) {
            return false;
        }
        try {
            return b.f(viewParent, view, view2, i10);
        } catch (AbstractMethodError e10) {
            Log.e(f9933a, "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e10);
            return false;
        }
    }

    public static void n(@NonNull ViewParent viewParent, @NonNull View view) {
        o(viewParent, view, 0);
    }

    public static void o(@NonNull ViewParent viewParent, @NonNull View view, int i10) {
        if (viewParent instanceof k1) {
            ((k1) viewParent).t(view, i10);
        } else if (i10 == 0) {
            try {
                b.g(viewParent, view);
            } catch (AbstractMethodError e10) {
                Log.e(f9933a, "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e10);
            }
        }
    }

    @Deprecated
    public static boolean p(ViewParent viewParent, View view, AccessibilityEvent accessibilityEvent) {
        return viewParent.requestSendAccessibilityEvent(view, accessibilityEvent);
    }
}
