package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.a;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.h;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;

public class Barrier extends ConstraintHelper {

    /* renamed from: m  reason: collision with root package name */
    public static final int f7523m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f7524n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f7525o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f7526p = 3;

    /* renamed from: q  reason: collision with root package name */
    public static final int f7527q = 5;

    /* renamed from: r  reason: collision with root package name */
    public static final int f7528r = 6;

    /* renamed from: j  reason: collision with root package name */
    private int f7529j;

    /* renamed from: k  reason: collision with root package name */
    private int f7530k;

    /* renamed from: l  reason: collision with root package name */
    private a f7531l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        if (r6 == 6) goto L_0x0016;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r6 == 6) goto L_0x000c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void K(androidx.constraintlayout.core.widgets.ConstraintWidget r4, int r5, boolean r6) {
        /*
            r3 = this;
            r3.f7530k = r5
            r5 = 1
            r0 = 0
            r1 = 6
            r2 = 5
            if (r6 == 0) goto L_0x0012
            int r6 = r3.f7529j
            if (r6 != r2) goto L_0x000f
        L_0x000c:
            r3.f7530k = r5
            goto L_0x001c
        L_0x000f:
            if (r6 != r1) goto L_0x001c
            goto L_0x0016
        L_0x0012:
            int r6 = r3.f7529j
            if (r6 != r2) goto L_0x0019
        L_0x0016:
            r3.f7530k = r0
            goto L_0x001c
        L_0x0019:
            if (r6 != r1) goto L_0x001c
            goto L_0x000c
        L_0x001c:
            boolean r5 = r4 instanceof androidx.constraintlayout.core.widgets.a
            if (r5 == 0) goto L_0x0027
            androidx.constraintlayout.core.widgets.a r4 = (androidx.constraintlayout.core.widgets.a) r4
            int r5 = r3.f7530k
            r4.u2(r5)
        L_0x0027:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.Barrier.K(androidx.constraintlayout.core.widgets.ConstraintWidget, int, boolean):void");
    }

    public void B(ConstraintWidget constraintWidget, boolean z10) {
        K(constraintWidget, this.f7529j, z10);
    }

    @Deprecated
    public boolean J() {
        return this.f7531l.o2();
    }

    public boolean getAllowsGoneWidget() {
        return this.f7531l.o2();
    }

    public int getMargin() {
        return this.f7531l.q2();
    }

    public int getType() {
        return this.f7529j;
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f7531l.t2(z10);
    }

    public void setDpMargin(int i10) {
        a aVar = this.f7531l;
        aVar.v2((int) ((((float) i10) * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f7531l.v2(i10);
    }

    public void setType(int i10) {
        this.f7529j = i10;
    }

    /* access modifiers changed from: protected */
    public void y(AttributeSet attributeSet) {
        super.y(attributeSet);
        this.f7531l = new a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == e.m.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f7531l.t2(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == e.m.ConstraintLayout_Layout_barrierMargin) {
                    this.f7531l.v2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f7545d = this.f7531l;
        I();
    }

    public void z(c.a aVar, h hVar, ConstraintLayout.b bVar, SparseArray<ConstraintWidget> sparseArray) {
        super.z(aVar, hVar, bVar, sparseArray);
        if (hVar instanceof a) {
            a aVar2 = (a) hVar;
            K(aVar2, aVar.f7810e.f7880h0, ((d) hVar.U()).O2());
            aVar2.t2(aVar.f7810e.f7896p0);
            aVar2.v2(aVar.f7810e.f7882i0);
        }
    }
}
