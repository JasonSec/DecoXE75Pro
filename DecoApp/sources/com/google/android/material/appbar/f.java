package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d0;
import java.util.List;
import x.a;

abstract class f extends g<View> {

    /* renamed from: i  reason: collision with root package name */
    final Rect f22668i = new Rect();

    /* renamed from: j  reason: collision with root package name */
    final Rect f22669j = new Rect();

    /* renamed from: k  reason: collision with root package name */
    private int f22670k = 0;

    /* renamed from: l  reason: collision with root package name */
    private int f22671l;

    public f() {
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static int Y(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public void N(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
        int i11;
        View S = S(coordinatorLayout.q(view));
        if (S != null) {
            CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
            Rect rect = this.f22668i;
            rect.set(coordinatorLayout.getPaddingLeft() + eVar.leftMargin, S.getBottom() + eVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - eVar.rightMargin, ((coordinatorLayout.getHeight() + S.getBottom()) - coordinatorLayout.getPaddingBottom()) - eVar.bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.U(coordinatorLayout) && !ViewCompat.U(view)) {
                rect.left += lastWindowInsets.p();
                rect.right -= lastWindowInsets.q();
            }
            Rect rect2 = this.f22669j;
            d0.b(Y(eVar.f8051c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
            int T = T(S);
            view.layout(rect2.left, rect2.top - T, rect2.right, rect2.bottom - T);
            i11 = rect2.top - S.getBottom();
        } else {
            super.N(coordinatorLayout, view, i10);
            i11 = 0;
        }
        this.f22670k = i11;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract View S(List<View> list);

    /* access modifiers changed from: package-private */
    public final int T(View view) {
        if (this.f22671l == 0) {
            return 0;
        }
        float U = U(view);
        int i10 = this.f22671l;
        return a.e((int) (U * ((float) i10)), 0, i10);
    }

    /* access modifiers changed from: package-private */
    public float U(View view) {
        return 1.0f;
    }

    public final int V() {
        return this.f22671l;
    }

    /* access modifiers changed from: package-private */
    public int W(@NonNull View view) {
        return view.getMeasuredHeight();
    }

    /* access modifiers changed from: package-private */
    public final int X() {
        return this.f22670k;
    }

    public void Z(int i10) {
        this.f22671l = i10;
    }

    /* access modifiers changed from: protected */
    public boolean a0() {
        return false;
    }

    public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12, int i13) {
        View S;
        WindowInsetsCompat lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (S = S(coordinatorLayout.q(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (ViewCompat.U(S) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.r() + lastWindowInsets.o();
        }
        int W = size + W(S);
        int measuredHeight = S.getMeasuredHeight();
        if (a0()) {
            view.setTranslationY((float) (-measuredHeight));
        } else {
            view.setTranslationY(0.0f);
            W -= measuredHeight;
        }
        coordinatorLayout.L(view, i10, i11, View.MeasureSpec.makeMeasureSpec(W, i14 == -1 ? 1073741824 : Integer.MIN_VALUE), i13);
        return true;
    }
}
