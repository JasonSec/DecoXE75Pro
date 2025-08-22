package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import skin.support.content.res.e;
import zp.b;

public class SkinCompatCardView extends CardView implements h {

    /* renamed from: l  reason: collision with root package name */
    private static final int[] f104274l = {16842801};

    /* renamed from: j  reason: collision with root package name */
    private int f104275j;

    /* renamed from: k  reason: collision with root package name */
    private int f104276k;

    public SkinCompatCardView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.cardViewStyle);
    }

    public SkinCompatCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104275j = 0;
        this.f104276k = 0;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.n.SkinCompatCardView, i10, b.m.CardView);
        int i11 = b.n.SkinCompatCardView_cardBackgroundColor;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f104276k = obtainStyledAttributes.getResourceId(i11, 0);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f104274l);
            this.f104275j = obtainStyledAttributes2.getResourceId(0, 0);
            obtainStyledAttributes2.recycle();
        }
        obtainStyledAttributes.recycle();
        h();
    }

    private void h() {
        int i10;
        Context context;
        ColorStateList valueOf;
        this.f104276k = d.b(this.f104276k);
        int b10 = d.b(this.f104275j);
        this.f104275j = b10;
        if (this.f104276k != 0) {
            valueOf = e.f(getContext(), this.f104276k);
        } else if (b10 != 0) {
            float[] fArr = new float[3];
            Color.colorToHSV(e.e(getContext(), this.f104275j), fArr);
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

    public void applySkin() {
        h();
    }
}
