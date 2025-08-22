package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;
import java.util.Arrays;

public class CircularFlow extends VirtualLayout {

    /* renamed from: v  reason: collision with root package name */
    private static final String f6795v = "CircularFlow";

    /* renamed from: w  reason: collision with root package name */
    private static int f6796w;

    /* renamed from: x  reason: collision with root package name */
    private static float f6797x;

    /* renamed from: l  reason: collision with root package name */
    ConstraintLayout f6798l;

    /* renamed from: m  reason: collision with root package name */
    int f6799m;

    /* renamed from: n  reason: collision with root package name */
    private float[] f6800n;

    /* renamed from: o  reason: collision with root package name */
    private int[] f6801o;

    /* renamed from: p  reason: collision with root package name */
    private int f6802p;

    /* renamed from: q  reason: collision with root package name */
    private int f6803q;

    /* renamed from: r  reason: collision with root package name */
    private String f6804r;

    /* renamed from: s  reason: collision with root package name */
    private String f6805s;

    /* renamed from: t  reason: collision with root package name */
    private Float f6806t;

    /* renamed from: u  reason: collision with root package name */
    private Integer f6807u;

    public CircularFlow(Context context) {
        super(context);
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    private void K(String str) {
        float[] fArr;
        if (str != null && str.length() != 0 && this.f7544c != null && (fArr = this.f6800n) != null) {
            if (this.f6803q + 1 > fArr.length) {
                this.f6800n = Arrays.copyOf(fArr, fArr.length + 1);
            }
            this.f6800n[this.f6803q] = (float) Integer.parseInt(str);
            this.f6803q++;
        }
    }

    private void L(String str) {
        int[] iArr;
        if (str != null && str.length() != 0 && this.f7544c != null && (iArr = this.f6801o) != null) {
            if (this.f6802p + 1 > iArr.length) {
                this.f6801o = Arrays.copyOf(iArr, iArr.length + 1);
            }
            this.f6801o[this.f6802p] = (int) (((float) Integer.parseInt(str)) * this.f7544c.getResources().getDisplayMetrics().density);
            this.f6802p++;
        }
    }

    private void N() {
        this.f6798l = (ConstraintLayout) getParent();
        for (int i10 = 0; i10 < this.f7543b; i10++) {
            View p10 = this.f6798l.p(this.f7542a[i10]);
            if (p10 != null) {
                int i11 = f6796w;
                float f10 = f6797x;
                int[] iArr = this.f6801o;
                if (iArr == null || i10 >= iArr.length) {
                    Integer num = this.f6807u;
                    if (num == null || num.intValue() == -1) {
                        Log.e(f6795v, "Added radius to view with id: " + this.f7550i.get(Integer.valueOf(p10.getId())));
                    } else {
                        this.f6802p++;
                        if (this.f6801o == null) {
                            this.f6801o = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f6801o = radius;
                        radius[this.f6802p - 1] = i11;
                    }
                } else {
                    i11 = iArr[i10];
                }
                float[] fArr = this.f6800n;
                if (fArr == null || i10 >= fArr.length) {
                    Float f11 = this.f6806t;
                    if (f11 == null || f11.floatValue() == -1.0f) {
                        Log.e(f6795v, "Added angle to view with id: " + this.f7550i.get(Integer.valueOf(p10.getId())));
                    } else {
                        this.f6803q++;
                        if (this.f6800n == null) {
                            this.f6800n = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f6800n = angles;
                        angles[this.f6803q - 1] = f10;
                    }
                } else {
                    f10 = fArr[i10];
                }
                ConstraintLayout.b bVar = (ConstraintLayout.b) p10.getLayoutParams();
                bVar.f7615r = f10;
                bVar.f7611p = this.f6799m;
                bVar.f7613q = i11;
                p10.setLayoutParams(bVar);
            }
        }
        p();
    }

    private float[] P(float[] fArr, int i10) {
        return (fArr == null || i10 < 0 || i10 >= this.f6803q) ? fArr : Q(fArr, i10);
    }

    public static float[] Q(float[] fArr, int i10) {
        float[] fArr2 = new float[(fArr.length - 1)];
        int i11 = 0;
        for (int i12 = 0; i12 < fArr.length; i12++) {
            if (i12 != i10) {
                fArr2[i11] = fArr[i12];
                i11++;
            }
        }
        return fArr2;
    }

    public static int[] R(int[] iArr, int i10) {
        int[] iArr2 = new int[(iArr.length - 1)];
        int i11 = 0;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            if (i12 != i10) {
                iArr2[i11] = iArr[i12];
                i11++;
            }
        }
        return iArr2;
    }

    private int[] S(int[] iArr, int i10) {
        return (iArr == null || i10 < 0 || i10 >= this.f6802p) ? iArr : R(iArr, i10);
    }

    private void setAngles(String str) {
        if (str != null) {
            int i10 = 0;
            this.f6803q = 0;
            while (true) {
                int indexOf = str.indexOf(44, i10);
                if (indexOf == -1) {
                    K(str.substring(i10).trim());
                    return;
                } else {
                    K(str.substring(i10, indexOf).trim());
                    i10 = indexOf + 1;
                }
            }
        }
    }

    private void setRadius(String str) {
        if (str != null) {
            int i10 = 0;
            this.f6802p = 0;
            while (true) {
                int indexOf = str.indexOf(44, i10);
                if (indexOf == -1) {
                    L(str.substring(i10).trim());
                    return;
                } else {
                    L(str.substring(i10, indexOf).trim());
                    i10 = indexOf + 1;
                }
            }
        }
    }

    public int A(View view) {
        int A = super.A(view);
        if (A == -1) {
            return A;
        }
        c cVar = new c();
        cVar.H(this.f6798l);
        cVar.F(view.getId(), 8);
        cVar.r(this.f6798l);
        float[] fArr = this.f6800n;
        if (A < fArr.length) {
            this.f6800n = P(fArr, A);
            this.f6803q--;
        }
        int[] iArr = this.f6801o;
        if (A < iArr.length) {
            this.f6801o = S(iArr, A);
            this.f6802p--;
        }
        N();
        return A;
    }

    public void M(View view, int i10, float f10) {
        if (!s(view.getId())) {
            o(view);
            this.f6803q++;
            float[] angles = getAngles();
            this.f6800n = angles;
            angles[this.f6803q - 1] = f10;
            this.f6802p++;
            int[] radius = getRadius();
            this.f6801o = radius;
            radius[this.f6802p - 1] = (int) (((float) i10) * this.f7544c.getResources().getDisplayMetrics().density);
            N();
        }
    }

    public boolean O(View view) {
        return s(view.getId()) && x(view.getId()) != -1;
    }

    public void T(View view, float f10) {
        if (!O(view)) {
            Log.e(f6795v, "It was not possible to update angle to view with id: " + view.getId());
            return;
        }
        int x10 = x(view.getId());
        if (x10 <= this.f6800n.length) {
            float[] angles = getAngles();
            this.f6800n = angles;
            angles[x10] = f10;
            N();
        }
    }

    public void U(View view, int i10) {
        if (!O(view)) {
            Log.e(f6795v, "It was not possible to update radius to view with id: " + view.getId());
            return;
        }
        int x10 = x(view.getId());
        if (x10 <= this.f6801o.length) {
            int[] radius = getRadius();
            this.f6801o = radius;
            radius[x10] = (int) (((float) i10) * this.f7544c.getResources().getDisplayMetrics().density);
            N();
        }
    }

    public void V(View view, int i10, float f10) {
        if (!O(view)) {
            Log.e(f6795v, "It was not possible to update radius and angle to view with id: " + view.getId());
            return;
        }
        int x10 = x(view.getId());
        if (getAngles().length > x10) {
            float[] angles = getAngles();
            this.f6800n = angles;
            angles[x10] = f10;
        }
        if (getRadius().length > x10) {
            int[] radius = getRadius();
            this.f6801o = radius;
            radius[x10] = (int) (((float) i10) * this.f7544c.getResources().getDisplayMetrics().density);
        }
        N();
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f6800n, this.f6803q);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f6801o, this.f6802p);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f6804r;
        if (str != null) {
            this.f6800n = new float[1];
            setAngles(str);
        }
        String str2 = this.f6805s;
        if (str2 != null) {
            this.f6801o = new int[1];
            setRadius(str2);
        }
        Float f10 = this.f6806t;
        if (f10 != null) {
            setDefaultAngle(f10.floatValue());
        }
        Integer num = this.f6807u;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        N();
    }

    public void setDefaultAngle(float f10) {
        f6797x = f10;
    }

    public void setDefaultRadius(int i10) {
        f6796w = i10;
    }

    /* access modifiers changed from: protected */
    public void y(AttributeSet attributeSet) {
        super.y(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.f6799m = obtainStyledAttributes.getResourceId(index, 0);
                } else if (index == e.m.ConstraintLayout_Layout_circularflow_angles) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f6804r = string;
                    setAngles(string);
                } else if (index == e.m.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f6805s = string2;
                    setRadius(string2);
                } else if (index == e.m.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float valueOf = Float.valueOf(obtainStyledAttributes.getFloat(index, f6797x));
                    this.f6806t = valueOf;
                    setDefaultAngle(valueOf.floatValue());
                } else if (index == e.m.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer valueOf2 = Integer.valueOf(obtainStyledAttributes.getDimensionPixelSize(index, f6796w));
                    this.f6807u = valueOf2;
                    setDefaultRadius(valueOf2.intValue());
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
