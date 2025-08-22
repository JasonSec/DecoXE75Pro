package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.i;
import com.google.android.material.animation.k;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;
import v2.a;

@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private Map<View, Integer> f25480q;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void m0(@NonNull View view, boolean z10) {
        int i10;
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                this.f25480q = new HashMap(childCount);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                boolean z11 = (childAt.getLayoutParams() instanceof CoordinatorLayout.e) && (((CoordinatorLayout.e) childAt.getLayoutParams()).f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z11) {
                    Map<View, Integer> map = this.f25480q;
                    if (z10) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        i10 = 4;
                    } else if (map != null && map.containsKey(childAt)) {
                        i10 = this.f25480q.get(childAt).intValue();
                    }
                    ViewCompat.R1(childAt, i10);
                }
            }
            if (!z10) {
                this.f25480q = null;
            }
        }
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public boolean N(@NonNull View view, @NonNull View view2, boolean z10, boolean z11) {
        m0(view2, z10);
        return super.N(view, view2, z10, z11);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public FabTransformationBehavior.e k0(Context context, boolean z10) {
        int i10 = z10 ? a.b.mtrl_fab_transformation_sheet_expand_spec : a.b.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.e eVar = new FabTransformationBehavior.e();
        eVar.f25469a = i.d(context, i10);
        eVar.f25470b = new k(17, 0.0f, 0.0f);
        return eVar;
    }
}
