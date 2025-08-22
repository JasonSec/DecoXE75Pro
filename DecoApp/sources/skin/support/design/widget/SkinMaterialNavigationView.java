package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.navigation.NavigationView;
import cq.b;
import skin.support.content.res.e;
import skin.support.content.res.i;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

public class SkinMaterialNavigationView extends NavigationView implements h {
    private static final int[] D = {16842912};
    private static final int[] E = {-16842910};
    private int A;
    private int B;
    private int C;

    /* renamed from: y  reason: collision with root package name */
    private final a f104034y;

    /* renamed from: z  reason: collision with root package name */
    private int f104035z;

    public SkinMaterialNavigationView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.navigationViewStyle);
    }

    public SkinMaterialNavigationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int resourceId;
        this.f104035z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        a aVar = new a(this);
        this.f104034y = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialNavigationView, i10, b.n.Widget_Design_NavigationView);
        int i11 = b.o.SkinMaterialNavigationView_itemIconTint;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.B = obtainStyledAttributes.getResourceId(i11, 0);
        } else {
            this.C = i.c(getContext());
        }
        int i12 = b.o.SkinMaterialNavigationView_itemTextAppearance;
        if (obtainStyledAttributes.hasValue(i12) && (resourceId = obtainStyledAttributes.getResourceId(i12, 0)) != 0) {
            m C2 = m.C(getContext(), resourceId, b.o.TextAppearance);
            int i13 = b.o.TextAppearance_android_textColor;
            if (C2.A(i13)) {
                this.A = C2.s(i13, 0);
            }
            C2.G();
        }
        int i14 = b.o.SkinMaterialNavigationView_itemTextColor;
        if (obtainStyledAttributes.hasValue(i14)) {
            this.A = obtainStyledAttributes.getResourceId(i14, 0);
        } else {
            this.C = i.c(getContext());
        }
        if (this.A == 0) {
            this.A = i.f(getContext());
        }
        int i15 = b.o.SkinMaterialNavigationView_itemBackground;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.f104035z = obtainStyledAttributes.getResourceId(i15, 0);
        }
        obtainStyledAttributes.recycle();
        r();
        s();
        q();
    }

    private void q() {
        Drawable a10;
        int b10 = d.b(this.f104035z);
        this.f104035z = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.f104035z)) != null) {
            setItemBackground(a10);
        }
    }

    private void r() {
        ColorStateList colorStateList;
        int b10 = d.b(this.B);
        this.B = b10;
        if (b10 != 0) {
            colorStateList = e.f(getContext(), this.B);
            if (colorStateList == null) {
                return;
            }
        } else {
            int b11 = d.b(this.C);
            this.C = b11;
            if (b11 != 0) {
                colorStateList = t(16842808);
            } else {
                return;
            }
        }
        setItemIconTintList(colorStateList);
    }

    private void s() {
        ColorStateList colorStateList;
        int b10 = d.b(this.A);
        this.A = b10;
        if (b10 != 0) {
            colorStateList = e.f(getContext(), this.A);
            if (colorStateList == null) {
                return;
            }
        } else {
            int b11 = d.b(this.C);
            this.C = b11;
            if (b11 != 0) {
                colorStateList = t(16842806);
            } else {
                return;
            }
        }
        setItemTextColor(colorStateList);
    }

    private ColorStateList t(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList f10 = e.f(getContext(), typedValue.resourceId);
        int e10 = e.e(getContext(), this.C);
        int defaultColor = f10.getDefaultColor();
        int[] iArr = E;
        return new ColorStateList(new int[][]{iArr, D, FrameLayout.EMPTY_STATE_SET}, new int[]{f10.getColorForState(iArr, defaultColor), e10, defaultColor});
    }

    public void applySkin() {
        a aVar = this.f104034y;
        if (aVar != null) {
            aVar.a();
        }
        r();
        s();
        q();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104034y;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104034y;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104034y;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setItemBackgroundResource(@DrawableRes int i10) {
        super.setItemBackgroundResource(i10);
        this.f104035z = i10;
        q();
    }

    public void setItemTextAppearance(@StyleRes int i10) {
        super.setItemTextAppearance(i10);
        if (i10 != 0) {
            m C2 = m.C(getContext(), i10, b.o.TextAppearance);
            int i11 = b.o.TextAppearance_android_textColor;
            if (C2.A(i11)) {
                this.A = C2.s(i11, 0);
            }
            C2.G();
            s();
        }
    }
}
