package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.g;
import androidx.constraintlayout.core.widgets.h;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.Arrays;
import java.util.HashMap;

public abstract class ConstraintHelper extends View {

    /* renamed from: a  reason: collision with root package name */
    protected int[] f7542a = new int[32];

    /* renamed from: b  reason: collision with root package name */
    protected int f7543b;

    /* renamed from: c  reason: collision with root package name */
    protected Context f7544c;

    /* renamed from: d  reason: collision with root package name */
    protected g f7545d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f7546e = false;

    /* renamed from: f  reason: collision with root package name */
    protected String f7547f;

    /* renamed from: g  reason: collision with root package name */
    protected String f7548g;

    /* renamed from: h  reason: collision with root package name */
    private View[] f7549h = null;

    /* renamed from: i  reason: collision with root package name */
    protected HashMap<Integer, String> f7550i = new HashMap<>();

    public ConstraintHelper(Context context) {
        super(context);
        this.f7544c = context;
        y((AttributeSet) null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7544c = context;
        y(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7544c = context;
        y(attributeSet);
    }

    private void l(String str) {
        if (str != null && str.length() != 0 && this.f7544c != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            }
            int v10 = v(trim);
            if (v10 != 0) {
                this.f7550i.put(Integer.valueOf(v10), trim);
                m(v10);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    private void m(int i10) {
        if (i10 != getId()) {
            int i11 = this.f7543b + 1;
            int[] iArr = this.f7542a;
            if (i11 > iArr.length) {
                this.f7542a = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f7542a;
            int i12 = this.f7543b;
            iArr2[i12] = i10;
            this.f7543b = i12 + 1;
        }
    }

    private void n(String str) {
        if (str != null && str.length() != 0 && this.f7544c != null) {
            String trim = str.trim();
            ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
            if (constraintLayout == null) {
                Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = constraintLayout.getChildAt(i10);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.b) && trim.equals(((ConstraintLayout.b) layoutParams).f7586c0)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        m(childAt.getId());
                    }
                }
            }
        }
    }

    private int[] t(View view, String str) {
        String[] split = str.split(AppInfo.f17638o);
        view.getContext();
        int[] iArr = new int[split.length];
        int i10 = 0;
        for (String trim : split) {
            int v10 = v(trim.trim());
            if (v10 != 0) {
                iArr[i10] = v10;
                i10++;
            }
        }
        return i10 != split.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    private int u(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f7544c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int v(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i10 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object n10 = constraintLayout.n(0, str);
            if (n10 instanceof Integer) {
                i10 = ((Integer) n10).intValue();
            }
        }
        if (i10 == 0 && constraintLayout != null) {
            i10 = u(constraintLayout, str);
        }
        if (i10 == 0) {
            try {
                i10 = e.g.class.getField(str).getInt((Object) null);
            } catch (Exception unused) {
            }
        }
        return i10 == 0 ? this.f7544c.getResources().getIdentifier(str, "id", this.f7544c.getPackageName()) : i10;
    }

    public int A(View view) {
        int i10;
        int id2 = view.getId();
        int i11 = -1;
        if (id2 == -1) {
            return -1;
        }
        this.f7547f = null;
        int i12 = 0;
        while (true) {
            if (i12 >= this.f7543b) {
                break;
            } else if (this.f7542a[i12] == id2) {
                int i13 = i12;
                while (true) {
                    i10 = this.f7543b;
                    if (i13 >= i10 - 1) {
                        break;
                    }
                    int[] iArr = this.f7542a;
                    int i14 = i13 + 1;
                    iArr[i13] = iArr[i14];
                    i13 = i14;
                }
                this.f7542a[i10 - 1] = 0;
                this.f7543b = i10 - 1;
                i11 = i12;
            } else {
                i12++;
            }
        }
        requestLayout();
        return i11;
    }

    public void B(ConstraintWidget constraintWidget, boolean z10) {
    }

    public void C(ConstraintLayout constraintLayout) {
    }

    public void D(ConstraintLayout constraintLayout) {
    }

    public void E(ConstraintLayout constraintLayout) {
    }

    public void F(ConstraintLayout constraintLayout) {
    }

    public void G(d dVar, g gVar, SparseArray<ConstraintWidget> sparseArray) {
        gVar.b();
        for (int i10 = 0; i10 < this.f7543b; i10++) {
            gVar.a(sparseArray.get(this.f7542a[i10]));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        r1 = r5.f7550i.get(java.lang.Integer.valueOf(r1));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void H(androidx.constraintlayout.widget.ConstraintLayout r6) {
        /*
            r5 = this;
            boolean r0 = r5.isInEditMode()
            if (r0 == 0) goto L_0x000b
            java.lang.String r0 = r5.f7547f
            r5.setIds(r0)
        L_0x000b:
            androidx.constraintlayout.core.widgets.g r0 = r5.f7545d
            if (r0 != 0) goto L_0x0010
            return
        L_0x0010:
            r0.b()
            r0 = 0
        L_0x0014:
            int r1 = r5.f7543b
            if (r0 >= r1) goto L_0x0053
            int[] r1 = r5.f7542a
            r1 = r1[r0]
            android.view.View r2 = r6.p(r1)
            if (r2 != 0) goto L_0x0045
            java.util.HashMap<java.lang.Integer, java.lang.String> r3 = r5.f7550i
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r3.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            int r3 = r5.u(r6, r1)
            if (r3 == 0) goto L_0x0045
            int[] r2 = r5.f7542a
            r2[r0] = r3
            java.util.HashMap<java.lang.Integer, java.lang.String> r2 = r5.f7550i
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r2.put(r4, r1)
            android.view.View r2 = r6.p(r3)
        L_0x0045:
            if (r2 == 0) goto L_0x0050
            androidx.constraintlayout.core.widgets.g r1 = r5.f7545d
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r6.q(r2)
            r1.a(r2)
        L_0x0050:
            int r0 = r0 + 1
            goto L_0x0014
        L_0x0053:
            androidx.constraintlayout.core.widgets.g r0 = r5.f7545d
            androidx.constraintlayout.core.widgets.d r6 = r6.f7554c
            r0.c(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintHelper.H(androidx.constraintlayout.widget.ConstraintLayout):void");
    }

    public void I() {
        if (this.f7545d != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) layoutParams).f7624v0 = (ConstraintWidget) this.f7545d;
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f7542a, this.f7543b);
    }

    public void o(View view) {
        if (view != this) {
            if (view.getId() == -1) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
            } else if (view.getParent() == null) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
            } else {
                this.f7547f = null;
                m(view.getId());
                requestLayout();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f7547f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f7548g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    public void onDraw(Canvas canvas) {
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.f7546e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* access modifiers changed from: protected */
    public void p() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            q((ConstraintLayout) parent);
        }
    }

    /* access modifiers changed from: protected */
    public void q(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f7543b; i10++) {
            View p10 = constraintLayout.p(this.f7542a[i10]);
            if (p10 != null) {
                p10.setVisibility(visibility);
                if (elevation > 0.0f) {
                    p10.setTranslationZ(p10.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r(ConstraintLayout constraintLayout) {
    }

    public boolean s(int i10) {
        for (int i11 : this.f7542a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void setIds(String str) {
        this.f7547f = str;
        if (str != null) {
            int i10 = 0;
            this.f7543b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i10);
                if (indexOf == -1) {
                    l(str.substring(i10));
                    return;
                } else {
                    l(str.substring(i10, indexOf));
                    i10 = indexOf + 1;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void setReferenceTags(String str) {
        this.f7548g = str;
        if (str != null) {
            int i10 = 0;
            this.f7543b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i10);
                if (indexOf == -1) {
                    n(str.substring(i10));
                    return;
                } else {
                    n(str.substring(i10, indexOf));
                    i10 = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f7547f = null;
        this.f7543b = 0;
        for (int m10 : iArr) {
            m(m10);
        }
    }

    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f7547f == null) {
            m(i10);
        }
    }

    /* access modifiers changed from: protected */
    public View[] w(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f7549h;
        if (viewArr == null || viewArr.length != this.f7543b) {
            this.f7549h = new View[this.f7543b];
        }
        for (int i10 = 0; i10 < this.f7543b; i10++) {
            this.f7549h[i10] = constraintLayout.p(this.f7542a[i10]);
        }
        return this.f7549h;
    }

    public int x(int i10) {
        int i11 = -1;
        for (int i12 : this.f7542a) {
            i11++;
            if (i12 == i10) {
                return i11;
            }
        }
        return i11;
    }

    /* access modifiers changed from: protected */
    public void y(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f7547f = string;
                    setIds(string);
                } else if (index == e.m.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f7548g = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void z(c.a aVar, h hVar, ConstraintLayout.b bVar, SparseArray<ConstraintWidget> sparseArray) {
        c.b bVar2 = aVar.f7810e;
        int[] iArr = bVar2.f7886k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar2.f7888l0;
            if (str != null) {
                if (str.length() > 0) {
                    c.b bVar3 = aVar.f7810e;
                    bVar3.f7886k0 = t(this, bVar3.f7888l0);
                } else {
                    aVar.f7810e.f7886k0 = null;
                }
            }
        }
        if (hVar != null) {
            hVar.b();
            if (aVar.f7810e.f7886k0 != null) {
                int i10 = 0;
                while (true) {
                    int[] iArr2 = aVar.f7810e.f7886k0;
                    if (i10 < iArr2.length) {
                        ConstraintWidget constraintWidget = sparseArray.get(iArr2[i10]);
                        if (constraintWidget != null) {
                            hVar.a(constraintWidget);
                        }
                        i10++;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
