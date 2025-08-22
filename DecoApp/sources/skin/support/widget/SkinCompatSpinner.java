package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import skin.support.content.res.k;
import yp.b;

public class SkinCompatSpinner extends AppCompatSpinner implements h {

    /* renamed from: q  reason: collision with root package name */
    private static final int[] f104307q = {16843505};

    /* renamed from: r  reason: collision with root package name */
    private static final int f104308r = 0;

    /* renamed from: s  reason: collision with root package name */
    private static final int f104309s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f104310t = -1;

    /* renamed from: o  reason: collision with root package name */
    private final a f104311o;

    /* renamed from: p  reason: collision with root package name */
    private int f104312p;

    public SkinCompatSpinner(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatSpinner(Context context, int i10) {
        this(context, (AttributeSet) null, b.c.spinnerStyle, i10);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.spinnerStyle);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, (Resources.Theme) null);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) {
        super(context, attributeSet, i10, i11, theme);
        this.f104312p = 0;
        int[] iArr = b.n.Spinner;
        m E = m.E(context, attributeSet, iArr, i10, 0);
        if (getPopupContext() != null) {
            if (i11 == -1) {
                TypedArray typedArray = null;
                try {
                    TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f104307q, i10, 0);
                    i11 = obtainStyledAttributes.hasValue(0) ? obtainStyledAttributes.getInt(0, 0) : i11;
                    obtainStyledAttributes.recycle();
                } catch (Throwable th2) {
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    throw th2;
                }
            }
            if (i11 == 1) {
                m E2 = m.E(getPopupContext(), attributeSet, iArr, i10, 0);
                this.f104312p = E2.s(b.n.Spinner_android_popupBackground, 0);
                E2.G();
            }
        }
        E.G();
        a aVar = new a(this);
        this.f104311o = aVar;
        aVar.d(attributeSet, i10);
    }

    private void c() {
        int b10 = d.b(this.f104312p);
        this.f104312p = b10;
        if (b10 != 0) {
            setPopupBackgroundDrawable(k.a(getContext(), this.f104312p));
        }
    }

    public void applySkin() {
        a aVar = this.f104311o;
        if (aVar != null) {
            aVar.a();
        }
        c();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104311o;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104311o;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104311o;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setPopupBackgroundResource(@DrawableRes int i10) {
        super.setPopupBackgroundResource(i10);
        this.f104312p = i10;
        c();
    }
}
