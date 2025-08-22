package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.k0;
import java.util.Map;
import java.util.WeakHashMap;

public class a0 extends androidx.core.view.a {

    /* renamed from: d  reason: collision with root package name */
    final RecyclerView f13333d;

    /* renamed from: e  reason: collision with root package name */
    private final a f13334e;

    public static class a extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        final a0 f13335d;

        /* renamed from: e  reason: collision with root package name */
        private Map<View, androidx.core.view.a> f13336e = new WeakHashMap();

        public a(@NonNull a0 a0Var) {
            this.f13335d = a0Var;
        }

        public void B(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f13336e.get(view);
            if (aVar != null) {
                aVar.B(view, accessibilityEvent);
            } else {
                super.B(view, accessibilityEvent);
            }
        }

        public void C(View view, f0 f0Var) {
            if (!this.f13335d.K() && this.f13335d.f13333d.getLayoutManager() != null) {
                this.f13335d.f13333d.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, f0Var);
                androidx.core.view.a aVar = this.f13336e.get(view);
                if (aVar != null) {
                    aVar.C(view, f0Var);
                    return;
                }
            }
            super.C(view, f0Var);
        }

        public void D(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f13336e.get(view);
            if (aVar != null) {
                aVar.D(view, accessibilityEvent);
            } else {
                super.D(view, accessibilityEvent);
            }
        }

        public boolean E(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f13336e.get(viewGroup);
            return aVar != null ? aVar.E(viewGroup, view, accessibilityEvent) : super.E(viewGroup, view, accessibilityEvent);
        }

        public boolean F(View view, int i10, Bundle bundle) {
            if (this.f13335d.K() || this.f13335d.f13333d.getLayoutManager() == null) {
                return super.F(view, i10, bundle);
            }
            androidx.core.view.a aVar = this.f13336e.get(view);
            if (aVar != null) {
                if (aVar.F(view, i10, bundle)) {
                    return true;
                }
            } else if (super.F(view, i10, bundle)) {
                return true;
            }
            return this.f13335d.f13333d.getLayoutManager().performAccessibilityActionForItem(view, i10, bundle);
        }

        public void H(@NonNull View view, int i10) {
            androidx.core.view.a aVar = this.f13336e.get(view);
            if (aVar != null) {
                aVar.H(view, i10);
            } else {
                super.H(view, i10);
            }
        }

        public void I(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f13336e.get(view);
            if (aVar != null) {
                aVar.I(view, accessibilityEvent);
            } else {
                super.I(view, accessibilityEvent);
            }
        }

        /* access modifiers changed from: package-private */
        public androidx.core.view.a J(View view) {
            return this.f13336e.remove(view);
        }

        /* access modifiers changed from: package-private */
        public void K(View view) {
            androidx.core.view.a E = ViewCompat.E(view);
            if (E != null && E != this) {
                this.f13336e.put(view, E);
            }
        }

        public boolean w(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f13336e.get(view);
            return aVar != null ? aVar.w(view, accessibilityEvent) : super.w(view, accessibilityEvent);
        }

        @Nullable
        public k0 x(@NonNull View view) {
            androidx.core.view.a aVar = this.f13336e.get(view);
            return aVar != null ? aVar.x(view) : super.x(view);
        }
    }

    public a0(@NonNull RecyclerView recyclerView) {
        this.f13333d = recyclerView;
        androidx.core.view.a J = J();
        this.f13334e = (J == null || !(J instanceof a)) ? new a(this) : (a) J;
    }

    public void B(View view, AccessibilityEvent accessibilityEvent) {
        super.B(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !K()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
            }
        }
    }

    public void C(View view, f0 f0Var) {
        super.C(view, f0Var);
        if (!K() && this.f13333d.getLayoutManager() != null) {
            this.f13333d.getLayoutManager().onInitializeAccessibilityNodeInfo(f0Var);
        }
    }

    public boolean F(View view, int i10, Bundle bundle) {
        if (super.F(view, i10, bundle)) {
            return true;
        }
        if (K() || this.f13333d.getLayoutManager() == null) {
            return false;
        }
        return this.f13333d.getLayoutManager().performAccessibilityAction(i10, bundle);
    }

    @NonNull
    public androidx.core.view.a J() {
        return this.f13334e;
    }

    /* access modifiers changed from: package-private */
    public boolean K() {
        return this.f13333d.hasPendingAdapterUpdates();
    }
}
