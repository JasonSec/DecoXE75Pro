package androidx.core.view.accessibility;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;

public final class b {

    @Deprecated
    public interface a {
        @Deprecated
        void onAccessibilityStateChanged(boolean z10);
    }

    @Deprecated
    /* renamed from: androidx.core.view.accessibility.b$b  reason: collision with other inner class name */
    public static abstract class C0078b implements a {
    }

    private static class c implements AccessibilityManager.AccessibilityStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        a f9680a;

        c(@NonNull a aVar) {
            this.f9680a = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            return this.f9680a.equals(((c) obj).f9680a);
        }

        public int hashCode() {
            return this.f9680a.hashCode();
        }

        public void onAccessibilityStateChanged(boolean z10) {
            this.f9680a.onAccessibilityStateChanged(z10);
        }
    }

    @RequiresApi(19)
    static class d {
        private d() {
        }

        @DoNotInline
        static boolean a(AccessibilityManager accessibilityManager, e eVar) {
            return accessibilityManager.addTouchExplorationStateChangeListener(new f(eVar));
        }

        @DoNotInline
        static boolean b(AccessibilityManager accessibilityManager, e eVar) {
            return accessibilityManager.removeTouchExplorationStateChangeListener(new f(eVar));
        }
    }

    public interface e {
        void onTouchExplorationStateChanged(boolean z10);
    }

    @RequiresApi(19)
    private static final class f implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final e f9681a;

        f(@NonNull e eVar) {
            this.f9681a = eVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            return this.f9681a.equals(((f) obj).f9681a);
        }

        public int hashCode() {
            return this.f9681a.hashCode();
        }

        public void onTouchExplorationStateChanged(boolean z10) {
            this.f9681a.onTouchExplorationStateChanged(z10);
        }
    }

    private b() {
    }

    @Deprecated
    public static boolean a(AccessibilityManager accessibilityManager, a aVar) {
        if (aVar == null) {
            return false;
        }
        return accessibilityManager.addAccessibilityStateChangeListener(new c(aVar));
    }

    public static boolean b(@NonNull AccessibilityManager accessibilityManager, @NonNull e eVar) {
        return d.a(accessibilityManager, eVar);
    }

    @Deprecated
    public static List<AccessibilityServiceInfo> c(AccessibilityManager accessibilityManager, int i10) {
        return accessibilityManager.getEnabledAccessibilityServiceList(i10);
    }

    @Deprecated
    public static List<AccessibilityServiceInfo> d(AccessibilityManager accessibilityManager) {
        return accessibilityManager.getInstalledAccessibilityServiceList();
    }

    @Deprecated
    public static boolean e(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isTouchExplorationEnabled();
    }

    @Deprecated
    public static boolean f(AccessibilityManager accessibilityManager, a aVar) {
        if (aVar == null) {
            return false;
        }
        return accessibilityManager.removeAccessibilityStateChangeListener(new c(aVar));
    }

    public static boolean g(@NonNull AccessibilityManager accessibilityManager, @NonNull e eVar) {
        return d.b(accessibilityManager, eVar);
    }
}
