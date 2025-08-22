package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Field;
import java.util.Objects;

public class TPNestedScrollView extends NestedScrollView {
    private final OverScroller M = getOverScroller();
    public boolean P = false;

    public TPNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private OverScroller getOverScroller() {
        try {
            Class<? super Object> superclass = getClass().getSuperclass();
            Objects.requireNonNull(superclass);
            Field declaredField = superclass.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            return (OverScroller) declaredField.get(this);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void m(int i10) {
        super.m(i10);
        if (getChildCount() > 0) {
            ViewCompat.n1(this);
            this.P = true;
        }
    }

    /* access modifiers changed from: protected */
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        if (this.P && (Math.abs(i11 - i13) <= 3 || i11 == 0 || i11 == getChildAt(0).getMeasuredHeight() - getMeasuredHeight())) {
            this.P = false;
            OverScroller overScroller = this.M;
            if (overScroller != null) {
                overScroller.abortAnimation();
            }
        }
    }
}
