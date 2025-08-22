package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.k0;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import t.a;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final View.AccessibilityDelegate f9645c = new View.AccessibilityDelegate();

    /* renamed from: a  reason: collision with root package name */
    private final View.AccessibilityDelegate f9646a;

    /* renamed from: b  reason: collision with root package name */
    private final View.AccessibilityDelegate f9647b;

    /* renamed from: androidx.core.view.a$a  reason: collision with other inner class name */
    static final class C0077a extends View.AccessibilityDelegate {

        /* renamed from: a  reason: collision with root package name */
        final a f9648a;

        C0077a(a aVar) {
            this.f9648a = aVar;
        }

        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f9648a.w(view, accessibilityEvent);
        }

        @RequiresApi(16)
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            k0 x10 = this.f9648a.x(view);
            if (x10 != null) {
                return (AccessibilityNodeProvider) x10.e();
            }
            return null;
        }

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f9648a.B(view, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            f0 c22 = f0.c2(accessibilityNodeInfo);
            c22.H1(ViewCompat.Z0(view));
            c22.n1(ViewCompat.N0(view));
            c22.B1(ViewCompat.J(view));
            c22.N1(ViewCompat.v0(view));
            this.f9648a.C(view, c22);
            c22.f(accessibilityNodeInfo.getText(), view);
            List<f0.a> y10 = a.y(view);
            for (int i10 = 0; i10 < y10.size(); i10++) {
                c22.b(y10.get(i10));
            }
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f9648a.D(view, accessibilityEvent);
        }

        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f9648a.E(viewGroup, view, accessibilityEvent);
        }

        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f9648a.F(view, i10, bundle);
        }

        public void sendAccessibilityEvent(View view, int i10) {
            this.f9648a.H(view, i10);
        }

        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f9648a.I(view, accessibilityEvent);
        }
    }

    @RequiresApi(16)
    static class b {
        private b() {
        }

        @DoNotInline
        static AccessibilityNodeProvider a(View.AccessibilityDelegate accessibilityDelegate, View view) {
            return accessibilityDelegate.getAccessibilityNodeProvider(view);
        }

        @DoNotInline
        static boolean b(View.AccessibilityDelegate accessibilityDelegate, View view, int i10, Bundle bundle) {
            return accessibilityDelegate.performAccessibilityAction(view, i10, bundle);
        }
    }

    public a() {
        this(f9645c);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public a(@NonNull View.AccessibilityDelegate accessibilityDelegate) {
        this.f9646a = accessibilityDelegate;
        this.f9647b = new C0077a(this);
    }

    private boolean A(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] x10 = f0.x(view.createAccessibilityNodeInfo().getText());
            int i10 = 0;
            while (x10 != null && i10 < x10.length) {
                if (clickableSpan.equals(x10[i10])) {
                    return true;
                }
                i10++;
            }
        }
        return false;
    }

    private boolean G(int i10, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(a.e.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i10)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!A(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    static List<f0.a> y(View view) {
        List<f0.a> list = (List) view.getTag(a.e.tag_accessibility_actions);
        return list == null ? Collections.emptyList() : list;
    }

    public void B(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.f9646a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void C(@NonNull View view, @NonNull f0 f0Var) {
        this.f9646a.onInitializeAccessibilityNodeInfo(view, f0Var.b2());
    }

    public void D(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.f9646a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean E(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        return this.f9646a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean F(@NonNull View view, int i10, @Nullable Bundle bundle) {
        List<f0.a> y10 = y(view);
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= y10.size()) {
                break;
            }
            f0.a aVar = y10.get(i11);
            if (aVar.b() == i10) {
                z10 = aVar.d(view, bundle);
                break;
            }
            i11++;
        }
        if (!z10) {
            z10 = b.b(this.f9646a, view, i10, bundle);
        }
        return (z10 || i10 != a.e.accessibility_action_clickable_span || bundle == null) ? z10 : G(bundle.getInt(androidx.core.view.accessibility.a.f9676d, -1), view);
    }

    public void H(@NonNull View view, int i10) {
        this.f9646a.sendAccessibilityEvent(view, i10);
    }

    public void I(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.f9646a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public boolean w(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        return this.f9646a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Nullable
    public k0 x(@NonNull View view) {
        AccessibilityNodeProvider a10 = b.a(this.f9646a, view);
        if (a10 != null) {
            return new k0(a10);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public View.AccessibilityDelegate z() {
        return this.f9647b;
    }
}
