package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.f;

public class ReactiveGuide extends View implements f.a {

    /* renamed from: a  reason: collision with root package name */
    private int f7687a = -1;

    /* renamed from: b  reason: collision with root package name */
    private boolean f7688b = false;

    /* renamed from: c  reason: collision with root package name */
    private int f7689c = 0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7690d = true;

    public ReactiveGuide(Context context) {
        super(context);
        super.setVisibility(8);
        c((AttributeSet) null);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
        c(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
        c(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
        c(attributeSet);
    }

    private void b(int i10, int i11, MotionLayout motionLayout, int i12) {
        c B0 = motionLayout.B0(i12);
        B0.d1(i11, i10);
        motionLayout.j1(i12, B0);
    }

    private void c(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_ReactiveGuide);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_ReactiveGuide_reactiveGuide_valueId) {
                    this.f7687a = obtainStyledAttributes.getResourceId(index, this.f7687a);
                } else if (index == e.m.ConstraintLayout_ReactiveGuide_reactiveGuide_animateChange) {
                    this.f7688b = obtainStyledAttributes.getBoolean(index, this.f7688b);
                } else if (index == e.m.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToConstraintSet) {
                    this.f7689c = obtainStyledAttributes.getResourceId(index, this.f7689c);
                } else if (index == e.m.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToAllConstraintSets) {
                    this.f7690d = obtainStyledAttributes.getBoolean(index, this.f7690d);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f7687a != -1) {
            ConstraintLayout.getSharedValues().a(this.f7687a, this);
        }
    }

    public void a(int i10, int i11, int i12) {
        setGuidelineBegin(i11);
        int id2 = getId();
        if (id2 > 0 && (getParent() instanceof MotionLayout)) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            int currentState = motionLayout.getCurrentState();
            int i13 = this.f7689c;
            if (i13 != 0) {
                currentState = i13;
            }
            int i14 = 0;
            if (this.f7688b) {
                if (this.f7690d) {
                    int[] constraintSetIds = motionLayout.getConstraintSetIds();
                    while (i14 < constraintSetIds.length) {
                        int i15 = constraintSetIds[i14];
                        if (i15 != currentState) {
                            b(i11, id2, motionLayout, i15);
                        }
                        i14++;
                    }
                }
                c k02 = motionLayout.k0(currentState);
                k02.d1(id2, i11);
                motionLayout.k1(currentState, k02, 1000);
            } else if (this.f7690d) {
                int[] constraintSetIds2 = motionLayout.getConstraintSetIds();
                while (i14 < constraintSetIds2.length) {
                    b(i11, id2, motionLayout, constraintSetIds2[i14]);
                    i14++;
                }
            } else {
                b(i11, id2, motionLayout, currentState);
            }
        }
    }

    public boolean d() {
        return this.f7688b;
    }

    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.f7689c;
    }

    public int getAttributeId() {
        return this.f7687a;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z10) {
        this.f7688b = z10;
    }

    public void setApplyToConstraintSetId(int i10) {
        this.f7689c = i10;
    }

    public void setAttributeId(int i10) {
        f sharedValues = ConstraintLayout.getSharedValues();
        int i11 = this.f7687a;
        if (i11 != -1) {
            sharedValues.e(i11, this);
        }
        this.f7687a = i10;
        if (i10 != -1) {
            sharedValues.a(i10, this);
        }
    }

    public void setGuidelineBegin(int i10) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        bVar.f7581a = i10;
        setLayoutParams(bVar);
    }

    public void setGuidelineEnd(int i10) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        bVar.f7583b = i10;
        setLayoutParams(bVar);
    }

    public void setGuidelinePercent(float f10) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        bVar.f7585c = f10;
        setLayoutParams(bVar);
    }

    public void setVisibility(int i10) {
    }
}
