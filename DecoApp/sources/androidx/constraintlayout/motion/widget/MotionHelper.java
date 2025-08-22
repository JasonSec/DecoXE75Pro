package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import java.util.HashMap;

public class MotionHelper extends ConstraintHelper implements p {

    /* renamed from: j  reason: collision with root package name */
    private boolean f6882j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f6883k = false;

    /* renamed from: l  reason: collision with root package name */
    private float f6884l;

    /* renamed from: m  reason: collision with root package name */
    protected View[] f6885m;

    public MotionHelper(Context context) {
        super(context);
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        y(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        y(attributeSet);
    }

    public void a(MotionLayout motionLayout, int i10, int i11, float f10) {
    }

    public void b(MotionLayout motionLayout) {
    }

    public void c(MotionLayout motionLayout, HashMap<View, o> hashMap) {
    }

    public void d(Canvas canvas) {
    }

    public void e(Canvas canvas) {
    }

    public void f(MotionLayout motionLayout, int i10) {
    }

    public void g(MotionLayout motionLayout, int i10, int i11) {
    }

    public float getProgress() {
        return this.f6884l;
    }

    public void h(MotionLayout motionLayout, int i10, boolean z10, float f10) {
    }

    public boolean i() {
        return this.f6882j;
    }

    public boolean j() {
        return this.f6883k;
    }

    public boolean k() {
        return false;
    }

    public void setProgress(float f10) {
        this.f6884l = f10;
        int i10 = 0;
        if (this.f7543b > 0) {
            this.f6885m = w((ConstraintLayout) getParent());
            while (i10 < this.f7543b) {
                setProgress(this.f6885m[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof MotionHelper)) {
                setProgress(childAt, f10);
            }
            i10++;
        }
    }

    public void setProgress(View view, float f10) {
    }

    /* access modifiers changed from: protected */
    public void y(AttributeSet attributeSet) {
        super.y(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.MotionHelper);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.MotionHelper_onShow) {
                    this.f6882j = obtainStyledAttributes.getBoolean(index, this.f6882j);
                } else if (index == e.m.MotionHelper_onHide) {
                    this.f6883k = obtainStyledAttributes.getBoolean(index, this.f6883k);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
