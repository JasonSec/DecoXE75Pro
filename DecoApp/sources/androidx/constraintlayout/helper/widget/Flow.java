package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.h;
import androidx.constraintlayout.core.widgets.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;

public class Flow extends VirtualLayout {
    public static final int A = 2;
    public static final int B = 3;

    /* renamed from: m  reason: collision with root package name */
    private static final String f6808m = "Flow";

    /* renamed from: n  reason: collision with root package name */
    public static final int f6809n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static final int f6810o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f6811p = 0;

    /* renamed from: q  reason: collision with root package name */
    public static final int f6812q = 1;

    /* renamed from: r  reason: collision with root package name */
    public static final int f6813r = 2;

    /* renamed from: s  reason: collision with root package name */
    public static final int f6814s = 0;

    /* renamed from: t  reason: collision with root package name */
    public static final int f6815t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f6816u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final int f6817v = 0;

    /* renamed from: w  reason: collision with root package name */
    public static final int f6818w = 1;

    /* renamed from: x  reason: collision with root package name */
    public static final int f6819x = 2;

    /* renamed from: y  reason: collision with root package name */
    public static final int f6820y = 0;

    /* renamed from: z  reason: collision with root package name */
    public static final int f6821z = 1;

    /* renamed from: l  reason: collision with root package name */
    private e f6822l;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void B(ConstraintWidget constraintWidget, boolean z10) {
        this.f6822l.m2(z10);
    }

    public void J(l lVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (lVar != null) {
            lVar.v2(mode, size, mode2, size2);
            setMeasuredDimension(lVar.q2(), lVar.p2());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i10, int i11) {
        J(this.f6822l, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f6822l.k3(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f6822l.l3(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f6822l.m3(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f6822l.n3(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f6822l.o3(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f6822l.p3(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f6822l.q3(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f6822l.r3(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.f6822l.s3(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.f6822l.t3(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.f6822l.u3(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.f6822l.v3(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f6822l.w3(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f6822l.x3(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f6822l.B2(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f6822l.C2(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f6822l.E2(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f6822l.F2(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f6822l.H2(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f6822l.y3(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f6822l.z3(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f6822l.A3(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f6822l.B3(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f6822l.C3(i10);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public void y(AttributeSet attributeSet) {
        super.y(attributeSet);
        this.f6822l = new e();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_Layout_android_orientation) {
                    this.f6822l.x3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_android_padding) {
                    this.f6822l.B2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_android_paddingStart) {
                    this.f6822l.G2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f6822l.D2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f6822l.E2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_android_paddingTop) {
                    this.f6822l.H2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_android_paddingRight) {
                    this.f6822l.F2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f6822l.C2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f6822l.C3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f6822l.r3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f6822l.B3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f6822l.l3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f6822l.t3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f6822l.n3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f6822l.v3(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f6822l.p3(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == e.m.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f6822l.k3(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == e.m.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f6822l.s3(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == e.m.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f6822l.m3(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == e.m.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f6822l.u3(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == e.m.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f6822l.z3(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == e.m.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f6822l.o3(obtainStyledAttributes.getInt(index, 2));
                } else if (index == e.m.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f6822l.y3(obtainStyledAttributes.getInt(index, 2));
                } else if (index == e.m.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f6822l.q3(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f6822l.A3(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f6822l.w3(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f7545d = this.f6822l;
        I();
    }

    public void z(c.a aVar, h hVar, ConstraintLayout.b bVar, SparseArray<ConstraintWidget> sparseArray) {
        super.z(aVar, hVar, bVar, sparseArray);
        if (hVar instanceof androidx.constraintlayout.core.widgets.e) {
            androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) hVar;
            int i10 = bVar.Z;
            if (i10 != -1) {
                eVar.x3(i10);
            }
        }
    }
}
