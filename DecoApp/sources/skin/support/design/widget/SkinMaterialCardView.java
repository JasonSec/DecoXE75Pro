package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.google.android.material.card.MaterialCardView;
import cq.b;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

public class SkinMaterialCardView extends MaterialCardView implements h {
    private static final int[] F = {16842801};
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;

    /* renamed from: y  reason: collision with root package name */
    private int f104027y;

    /* renamed from: z  reason: collision with root package name */
    private int f104028z;

    public SkinMaterialCardView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.materialCardViewStyle);
    }

    public SkinMaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104027y = 0;
        this.f104028z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        m E2 = m.E(getContext(), attributeSet, b.o.SkinMaterialCardView, i10, b.n.Widget_MaterialComponents_CardView);
        int i11 = b.o.SkinMaterialCardView_cardBackgroundColor;
        if (E2.A(i11)) {
            this.f104028z = E2.s(i11, 0);
        } else {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(F);
            this.f104027y = obtainStyledAttributes.getResourceId(0, 0);
            obtainStyledAttributes.recycle();
        }
        int i12 = b.o.SkinMaterialCardView_strokeColor;
        if (E2.A(i12)) {
            this.A = E2.s(i12, 0);
        }
        int i13 = b.o.SkinMaterialCardView_checkedIconTint;
        if (E2.A(i13)) {
            this.C = E2.s(i13, 0);
        }
        int i14 = b.o.SkinMaterialCardView_checkedIcon;
        if (E2.A(i14)) {
            this.B = E2.s(i14, 0);
        }
        int i15 = b.o.SkinMaterialCardView_rippleColor;
        if (E2.A(i15)) {
            this.D = E2.s(i15, 0);
        }
        int i16 = b.o.SkinMaterialCardView_cardForegroundColor;
        if (E2.A(i16)) {
            this.E = E2.s(i16, 0);
        }
        E2.G();
        applySkin();
    }

    private void m() {
        int i10;
        Context context;
        ColorStateList valueOf;
        this.f104028z = d.b(this.f104028z);
        int b10 = d.b(this.f104027y);
        this.f104027y = b10;
        if (this.f104028z != 0) {
            valueOf = e.f(getContext(), this.f104028z);
        } else if (b10 != 0) {
            float[] fArr = new float[3];
            Color.colorToHSV(e.e(getContext(), this.f104027y), fArr);
            if (fArr[2] > 0.5f) {
                context = getContext();
                i10 = b.e.cardview_light_background;
            } else {
                context = getContext();
                i10 = b.e.cardview_dark_background;
            }
            valueOf = ColorStateList.valueOf(ContextCompat.getColor(context, i10));
        } else {
            return;
        }
        setCardBackgroundColor(valueOf);
    }

    private void n() {
        ColorStateList f10;
        int b10 = d.b(this.E);
        this.E = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.E)) != null) {
            setCardForegroundColor(f10);
        }
    }

    private void o() {
        Drawable a10;
        int b10 = d.b(this.B);
        this.B = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.B)) != null) {
            setCheckedIcon(a10);
        }
    }

    private void p() {
        ColorStateList f10;
        int b10 = d.b(this.C);
        this.C = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.C)) != null) {
            setCheckedIconTint(f10);
        }
    }

    private void q() {
        ColorStateList f10;
        int b10 = d.b(this.D);
        this.D = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.D)) != null) {
            setRippleColor(f10);
        }
    }

    private void r() {
        ColorStateList f10;
        int b10 = d.b(this.A);
        this.A = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.A)) != null) {
            setStrokeColor(f10);
        }
    }

    public void applySkin() {
        m();
        p();
        o();
        n();
        q();
        r();
    }

    public void setCheckedIconResource(int i10) {
        super.setCheckedIconResource(i10);
        this.B = i10;
        o();
    }

    public void setRippleColorResource(int i10) {
        super.setRippleColorResource(i10);
        this.D = i10;
        q();
    }
}
