package skin.support.tpdesign.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.tplink.design.card.TPConstraintCardView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;
import yb.g;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001)B)\b\u0007\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0016\u0010\u0012\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0016\u0010\u001a\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011¨\u0006*"}, d2 = {"Lskin/support/tpdesign/card/SkinTPConstraintCardView;", "Lcom/tplink/design/card/TPConstraintCardView;", "Lskin/support/widget/h;", "Lkotlin/d1;", "N", "O", "Q", "P", "R", "S", "", "id", "setCheckedIconResource", "rippleColorResourceId", "setRippleColorResource", "applySkin", "E3", "I", "mThemeColorBackgroundResId", "M3", "mBackgroundColorResId", "E4", "mBackgroundColorResIdHighContrast", "M4", "mStrokeColorResId", "S4", "mCheckedIconResId", "G5", "mCheckedIconTintResId", "M5", "mRippleColorResId", "G6", "mForegroundColorResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "P7", "a", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPConstraintCardView extends TPConstraintCardView implements h {
    @NotNull
    public static final a P7 = new a((u) null);
    @NotNull
    private static final int[] S7 = {16842801};
    private int E3;
    private int E4;
    private int G5;
    private int G6;
    private int M3;
    private int M4;
    private int M5;
    private int S4;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lskin/support/tpdesign/card/SkinTPConstraintCardView$a;", "", "", "COLOR_BACKGROUND_ATTR", "[I", "<init>", "()V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @JvmOverloads
    public SkinTPConstraintCardView(@Nullable Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
    }

    @JvmOverloads
    public SkinTPConstraintCardView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
    }

    @JvmOverloads
    public SkinTPConstraintCardView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPConstraintCardView, i10, b.p.Widget_MaterialComponents_CardView);
        int i11 = b.q.SkinTPConstraintCardView_cardBackgroundColor;
        if (E.A(i11)) {
            this.M3 = E.s(i11, 0);
        } else {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(S7);
            f0.o(obtainStyledAttributes, "getContext().obtainStyle…es(COLOR_BACKGROUND_ATTR)");
            this.E3 = obtainStyledAttributes.getResourceId(0, 0);
            obtainStyledAttributes.recycle();
        }
        int i12 = b.q.SkinTPConstraintCardView_strokeColor;
        if (E.A(i12)) {
            this.M4 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPConstraintCardView_checkedIconTint;
        if (E.A(i13)) {
            this.G5 = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPConstraintCardView_checkedIcon;
        if (E.A(i14)) {
            this.S4 = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPConstraintCardView_rippleColor;
        if (E.A(i15)) {
            this.M5 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPConstraintCardView_cardForegroundColor;
        if (E.A(i16)) {
            this.G6 = E.s(i16, 0);
        }
        int i17 = b.q.SkinTPConstraintCardView_cardBackgroundColorHighContrast;
        if (E.A(i17)) {
            this.E4 = E.s(i17, 0);
        }
        E.G();
        applySkin();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPConstraintCardView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.materialCardViewStyle : i10);
    }

    private final void N() {
        String str;
        ColorStateList colorStateList;
        int i10;
        Context context;
        this.M3 = d.b(this.M3);
        this.E3 = d.b(this.E3);
        if (g.f53357a.f() && this.E4 != 0) {
            colorStateList = e.f(getContext(), this.E4);
            str = "getColorStateList(contex…ndColorResIdHighContrast)";
        } else if (this.M3 != 0) {
            colorStateList = e.f(getContext(), this.M3);
            str = "getColorStateList(context, mBackgroundColorResId)";
        } else if (this.E3 != 0) {
            float[] fArr = new float[3];
            Color.colorToHSV(e.e(getContext(), this.E3), fArr);
            if (fArr[2] > 0.5f) {
                context = getContext();
                i10 = b.e.cardview_light_background;
            } else {
                context = getContext();
                i10 = b.e.cardview_dark_background;
            }
            colorStateList = ColorStateList.valueOf(ContextCompat.getColor(context, i10));
            str = "valueOf(\n               …background)\n            )";
        } else {
            return;
        }
        f0.o(colorStateList, str);
        setCardBackgroundColor(colorStateList);
    }

    private final void O() {
        ColorStateList f10;
        int b10 = d.b(this.G6);
        this.G6 = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.G6)) != null) {
            setCardForegroundColor(f10);
        }
    }

    private final void P() {
        Drawable a10;
        int b10 = d.b(this.S4);
        this.S4 = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.S4)) != null) {
            setCheckedIcon(a10);
        }
    }

    private final void Q() {
        ColorStateList f10;
        int b10 = d.b(this.G5);
        this.G5 = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.G5)) != null) {
            setCheckedIconTint(f10);
        }
    }

    private final void R() {
        ColorStateList f10;
        int b10 = d.b(this.M5);
        this.M5 = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.M5)) != null) {
            setRippleColor(f10);
        }
    }

    private final void S() {
        ColorStateList f10;
        int b10 = d.b(this.M4);
        this.M4 = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.M4)) != null) {
            setStrokeColor(f10);
        }
    }

    public void applySkin() {
        N();
        Q();
        P();
        O();
        R();
        S();
    }

    public void setCheckedIconResource(int i10) {
        super.setCheckedIconResource(i10);
        this.S4 = i10;
        P();
    }

    public void setRippleColorResource(int i10) {
        super.setRippleColorResource(i10);
        this.M5 = i10;
        R();
    }
}
