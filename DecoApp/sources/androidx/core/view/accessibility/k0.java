package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

public class k0 {

    /* renamed from: b  reason: collision with root package name */
    public static final int f9757b = -1;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Object f9758a;

    @RequiresApi(16)
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a  reason: collision with root package name */
        final k0 f9759a;

        a(k0 k0Var) {
            this.f9759a = k0Var;
        }

        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            f0 b10 = this.f9759a.b(i10);
            if (b10 == null) {
                return null;
            }
            return b10.b2();
        }

        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<f0> c10 = this.f9759a.c(str, i10);
            if (c10 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c10.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(c10.get(i11).b2());
            }
            return arrayList;
        }

        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f9759a.f(i10, i11, bundle);
        }
    }

    @RequiresApi(19)
    static class b extends a {
        b(k0 k0Var) {
            super(k0Var);
        }

        public AccessibilityNodeInfo findFocus(int i10) {
            f0 d10 = this.f9759a.d(i10);
            if (d10 == null) {
                return null;
            }
            return d10.b2();
        }
    }

    @RequiresApi(26)
    static class c extends b {
        c(k0 k0Var) {
            super(k0Var);
        }

        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f9759a.a(i10, f0.c2(accessibilityNodeInfo), str, bundle);
        }
    }

    public k0() {
        this.f9758a = Build.VERSION.SDK_INT >= 26 ? new c(this) : new b(this);
    }

    public k0(@Nullable Object obj) {
        this.f9758a = obj;
    }

    public void a(int i10, @NonNull f0 f0Var, @NonNull String str, @Nullable Bundle bundle) {
    }

    @Nullable
    public f0 b(int i10) {
        return null;
    }

    @Nullable
    public List<f0> c(@NonNull String str, int i10) {
        return null;
    }

    @Nullable
    public f0 d(int i10) {
        return null;
    }

    @Nullable
    public Object e() {
        return this.f9758a;
    }

    public boolean f(int i10, int i11, @Nullable Bundle bundle) {
        return false;
    }
}
