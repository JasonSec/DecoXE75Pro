package com.google.android.material.transformation;

import a3.b;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import java.util.List;

@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* renamed from: g  reason: collision with root package name */
    private static final int f25442g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f25443h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final int f25444i = 2;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f25445f = 0;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25446a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f25447b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f25448c;

        a(View view, int i10, b bVar) {
            this.f25446a = view;
            this.f25447b = i10;
            this.f25448c = bVar;
        }

        public boolean onPreDraw() {
            this.f25446a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f25445f == this.f25447b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                b bVar = this.f25448c;
                expandableBehavior.N((View) bVar, this.f25446a, bVar.b(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private boolean K(boolean z10) {
        if (!z10) {
            return this.f25445f == 1;
        }
        int i10 = this.f25445f;
        return i10 == 0 || i10 == 2;
    }

    @Nullable
    public static <T extends ExpandableBehavior> T M(@NonNull View view, @NonNull Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.e) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.e) layoutParams).f();
            if (f10 instanceof ExpandableBehavior) {
                return (ExpandableBehavior) cls.cast(f10);
            }
            throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public b L(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
        List<View> q10 = coordinatorLayout.q(view);
        int size = q10.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = q10.get(i10);
            if (i(coordinatorLayout, view, view2)) {
                return (b) view2;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract boolean N(View view, View view2, boolean z10, boolean z11);

    public abstract boolean i(CoordinatorLayout coordinatorLayout, View view, View view2);

    @CallSuper
    public boolean l(CoordinatorLayout coordinatorLayout, View view, View view2) {
        b bVar = (b) view2;
        if (!K(bVar.b())) {
            return false;
        }
        this.f25445f = bVar.b() ? 1 : 2;
        return N((View) bVar, view, bVar.b(), true);
    }

    @CallSuper
    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
        b L;
        if (ViewCompat.U0(view) || (L = L(coordinatorLayout, view)) == null || !K(L.b())) {
            return false;
        }
        int i11 = L.b() ? 1 : 2;
        this.f25445f = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i11, L));
        return false;
    }
}
