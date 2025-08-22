package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;

public class Constraints extends ViewGroup {

    /* renamed from: b  reason: collision with root package name */
    public static final String f7673b = "Constraints";

    /* renamed from: a  reason: collision with root package name */
    c f7674a;

    public static class a extends ConstraintLayout.b {
        public float V0;
        public boolean W0;
        public float X0;
        public float Y0;
        public float Z0;

        /* renamed from: a1  reason: collision with root package name */
        public float f7675a1;

        /* renamed from: b1  reason: collision with root package name */
        public float f7676b1;

        /* renamed from: c1  reason: collision with root package name */
        public float f7677c1;

        /* renamed from: d1  reason: collision with root package name */
        public float f7678d1;

        /* renamed from: e1  reason: collision with root package name */
        public float f7679e1;

        /* renamed from: f1  reason: collision with root package name */
        public float f7680f1;

        /* renamed from: g1  reason: collision with root package name */
        public float f7681g1;

        /* renamed from: h1  reason: collision with root package name */
        public float f7682h1;

        public a(int i10, int i11) {
            super(i10, i11);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.f7675a1 = 0.0f;
            this.f7676b1 = 1.0f;
            this.f7677c1 = 1.0f;
            this.f7678d1 = 0.0f;
            this.f7679e1 = 0.0f;
            this.f7680f1 = 0.0f;
            this.f7681g1 = 0.0f;
            this.f7682h1 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.f7675a1 = 0.0f;
            this.f7676b1 = 1.0f;
            this.f7677c1 = 1.0f;
            this.f7678d1 = 0.0f;
            this.f7679e1 = 0.0f;
            this.f7680f1 = 0.0f;
            this.f7681g1 = 0.0f;
            this.f7682h1 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintSet_android_alpha) {
                    this.V0 = obtainStyledAttributes.getFloat(index, this.V0);
                } else if (index == e.m.ConstraintSet_android_elevation) {
                    this.X0 = obtainStyledAttributes.getFloat(index, this.X0);
                    this.W0 = true;
                } else if (index == e.m.ConstraintSet_android_rotationX) {
                    this.Z0 = obtainStyledAttributes.getFloat(index, this.Z0);
                } else if (index == e.m.ConstraintSet_android_rotationY) {
                    this.f7675a1 = obtainStyledAttributes.getFloat(index, this.f7675a1);
                } else if (index == e.m.ConstraintSet_android_rotation) {
                    this.Y0 = obtainStyledAttributes.getFloat(index, this.Y0);
                } else if (index == e.m.ConstraintSet_android_scaleX) {
                    this.f7676b1 = obtainStyledAttributes.getFloat(index, this.f7676b1);
                } else if (index == e.m.ConstraintSet_android_scaleY) {
                    this.f7677c1 = obtainStyledAttributes.getFloat(index, this.f7677c1);
                } else if (index == e.m.ConstraintSet_android_transformPivotX) {
                    this.f7678d1 = obtainStyledAttributes.getFloat(index, this.f7678d1);
                } else if (index == e.m.ConstraintSet_android_transformPivotY) {
                    this.f7679e1 = obtainStyledAttributes.getFloat(index, this.f7679e1);
                } else if (index == e.m.ConstraintSet_android_translationX) {
                    this.f7680f1 = obtainStyledAttributes.getFloat(index, this.f7680f1);
                } else if (index == e.m.ConstraintSet_android_translationY) {
                    this.f7681g1 = obtainStyledAttributes.getFloat(index, this.f7681g1);
                } else if (index == e.m.ConstraintSet_android_translationZ) {
                    this.f7682h1 = obtainStyledAttributes.getFloat(index, this.f7682h1);
                }
            }
            obtainStyledAttributes.recycle();
        }

        public a(a aVar) {
            super((ConstraintLayout.b) aVar);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.f7675a1 = 0.0f;
            this.f7676b1 = 1.0f;
            this.f7677c1 = 1.0f;
            this.f7678d1 = 0.0f;
            this.f7679e1 = 0.0f;
            this.f7680f1 = 0.0f;
            this.f7681g1 = 0.0f;
            this.f7682h1 = 0.0f;
        }
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c(attributeSet);
        super.setVisibility(8);
    }

    private void c(AttributeSet attributeSet) {
        Log.v(f7673b, " ################# init");
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    /* renamed from: b */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    public c getConstraintSet() {
        if (this.f7674a == null) {
            this.f7674a = new c();
        }
        this.f7674a.J(this);
        return this.f7674a;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
