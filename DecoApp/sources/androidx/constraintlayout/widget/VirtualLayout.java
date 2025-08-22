package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.l;
import androidx.constraintlayout.widget.e;

public abstract class VirtualLayout extends ConstraintHelper {

    /* renamed from: j  reason: collision with root package name */
    private boolean f7691j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7692k;

    public VirtualLayout(Context context) {
        super(context);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void J(l lVar, int i10, int i11) {
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7691j || this.f7692k) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.f7543b; i10++) {
                    View p10 = constraintLayout.p(this.f7542a[i10]);
                    if (p10 != null) {
                        if (this.f7691j) {
                            p10.setVisibility(visibility);
                        }
                        if (this.f7692k && elevation > 0.0f) {
                            p10.setTranslationZ(p10.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r(ConstraintLayout constraintLayout) {
        q(constraintLayout);
    }

    public void setElevation(float f10) {
        super.setElevation(f10);
        p();
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        p();
    }

    /* access modifiers changed from: protected */
    public void y(AttributeSet attributeSet) {
        super.y(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_Layout_android_visibility) {
                    this.f7691j = true;
                } else if (index == e.m.ConstraintLayout_Layout_android_elevation) {
                    this.f7692k = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
