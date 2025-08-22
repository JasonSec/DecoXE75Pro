package com.tplink.tpm5.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.o1;
import com.tplink.tpm5.R;
import com.tplink.tpm5.d;

public class ImmersiveCoordinatorLayout extends CoordinatorLayout {
    private boolean F;
    private int G;
    private int H;
    private o1 I;

    public ImmersiveCoordinatorLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ImmersiveCoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    public ImmersiveCoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.F = false;
        this.G = -1;
        this.H = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.t.ImmersiveCoordinatorLayout);
            this.F = obtainStyledAttributes.getBoolean(1, false);
            this.G = obtainStyledAttributes.getResourceId(2, -1);
            this.H = obtainStyledAttributes.getResourceId(0, -1);
            obtainStyledAttributes.recycle();
        }
        f0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WindowInsetsCompat d0(View view, WindowInsetsCompat windowInsetsCompat) {
        return e0(windowInsetsCompat);
    }

    private WindowInsetsCompat e0(WindowInsetsCompat windowInsetsCompat) {
        if (this.H > 0 || this.G > 0) {
            setToolBarMargin(windowInsetsCompat);
            setContentLayoutPadding(windowInsetsCompat);
        } else {
            setPadding(0, windowInsetsCompat.r(), 0, 0);
        }
        return WindowInsetsCompat.f9600c;
    }

    private void f0() {
        if (this.F) {
            if (this.I == null) {
                this.I = new c(this);
            }
            ViewCompat.a2(this, this.I);
            setSystemUiVisibility(1280);
            return;
        }
        ViewCompat.a2(this, (o1) null);
    }

    private void setContentLayoutPadding(WindowInsetsCompat windowInsetsCompat) {
        View findViewById;
        int i10 = this.H;
        if (i10 > 0 && (findViewById = findViewById(i10)) != null) {
            findViewById.setPadding(0, windowInsetsCompat.r(), 0, 0);
        }
    }

    private void setToolBarMargin(WindowInsetsCompat windowInsetsCompat) {
        View findViewById;
        int i10 = this.G;
        if (i10 > 0 && (findViewById = findViewById(i10)) != null) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsCompat.r();
            }
        }
    }

    public void b0() {
        this.H = -1;
    }

    public void c0(int i10) {
        this.H = i10;
        setPadding(0, 0, 0, 0);
        requestLayout();
    }
}
