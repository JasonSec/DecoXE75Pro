package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import v2.a;

class RadialViewGroup extends ConstraintLayout {
    private static final String L = "skip";
    static final int M = 1;
    static final int P = 2;
    static final float Q = 0.66f;
    private final Runnable I;
    private int J;
    private MaterialShapeDrawable K;

    public RadialViewGroup(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public RadialViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadialViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(a.k.material_radial_view_group, this);
        ViewCompat.I1(this, G());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.RadialViewGroup, i10, 0);
        this.J = obtainStyledAttributes.getDimensionPixelSize(a.o.RadialViewGroup_materialCircleRadius, 0);
        this.I = new e(this);
        obtainStyledAttributes.recycle();
    }

    private void F(List<View> list, c cVar, int i10) {
        float f10 = 0.0f;
        for (View id2 : list) {
            cVar.M(id2.getId(), a.h.circle_center, i10, f10);
            f10 += 360.0f / ((float) list.size());
        }
    }

    private Drawable G() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.K = materialShapeDrawable;
        materialShapeDrawable.l0(new l(0.5f));
        this.K.o0(ColorStateList.valueOf(-1));
        return this.K;
    }

    private static boolean K(View view) {
        return "skip".equals(view.getTag());
    }

    private void M() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.I);
            handler.post(this.I);
        }
    }

    /* access modifiers changed from: package-private */
    @Dimension
    public int H(int i10) {
        return i10 == 2 ? Math.round(((float) this.J) * Q) : this.J;
    }

    @Dimension
    public int I() {
        return this.J;
    }

    public void J(@Dimension int i10) {
        this.J = i10;
        L();
    }

    /* access modifiers changed from: protected */
    public void L() {
        c cVar = new c();
        cVar.H(this);
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != a.h.circle_center && !K(childAt)) {
                int i11 = (Integer) childAt.getTag(a.h.material_clock_level);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!hashMap.containsKey(i11)) {
                    hashMap.put(i11, new ArrayList());
                }
                ((List) hashMap.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            F((List) entry.getValue(), cVar, H(((Integer) entry.getKey()).intValue()));
        }
        cVar.r(this);
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(ViewCompat.D());
        }
        M();
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        L();
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        M();
    }

    public void setBackgroundColor(@ColorInt int i10) {
        this.K.o0(ColorStateList.valueOf(i10));
    }
}
