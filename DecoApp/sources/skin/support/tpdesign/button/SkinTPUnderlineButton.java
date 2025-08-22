package skin.support.tpdesign.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.tplink.design.button.TPUnderlineButton;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.h;
import skin.support.widget.k;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\b\b\u0002\u00105\u001a\u00020\u0003¢\u0006\u0004\b6\u00107J\u0012\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0014J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J0\u0010\u0012\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0003H\u0016J0\u0010\u0015\u001a\u00020\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\u001c\u0010\"\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0014J\b\u0010&\u001a\u00020\u0005H\u0016R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00068"}, d2 = {"Lskin/support/tpdesign/button/SkinTPUnderlineButton;", "Lcom/tplink/design/button/TPUnderlineButton;", "Lskin/support/widget/h;", "", "resId", "Lkotlin/d1;", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "setTextAppearance", "Landroid/content/Context;", "context", "start", "top", "end", "bottom", "setCompoundDrawablesRelativeWithIntrinsicBounds", "left", "right", "setCompoundDrawablesWithIntrinsicBounds", "iconResourceId", "setIconResource", "iconTintResourceId", "setIconTintResource", "strokeColorResourceId", "setStrokeColorResource", "rippleColorResourceId", "setRippleColorResource", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "getTextColorStateList", "color", "s", "applySkin", "Lskin/support/widget/k;", "G", "Lskin/support/widget/k;", "mTextHelper", "Lskin/support/widget/a;", "H", "Lskin/support/widget/a;", "mBackgroundTintHelper", "Lskin/support/design/widget/a;", "I", "Lskin/support/design/widget/a;", "mButtonHelper", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPUnderlineButton extends TPUnderlineButton implements h {
    @NotNull
    private k G;
    @NotNull
    private a H;
    @NotNull
    private skin.support.design.widget.a I;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPUnderlineButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPUnderlineButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPUnderlineButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.G = new k(this);
        this.H = new a(this);
        this.I = new skin.support.design.widget.a(this);
        this.H.d(attributeSet, i10);
        this.G.l(attributeSet, i10);
        this.I.h(attributeSet, i10);
        this.G.s(r(16842907));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPUnderlineButton(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.borderlessButtonStyle : i10);
    }

    public void applySkin() {
        a aVar = this.H;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.G;
        if (kVar != null) {
            kVar.a();
        }
        skin.support.design.widget.a aVar2 = this.I;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.H;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.G;
        if (kVar != null) {
            kVar.e();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public ColorStateList getTextColorStateList() {
        return e.f(getContext(), r(16842907));
    }

    /* access modifiers changed from: protected */
    public int s(int i10) {
        return e.e(getContext(), i10);
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.H;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.H;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.G;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.G;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setIconResource(int i10) {
        super.setIconResource(i10);
        skin.support.design.widget.a aVar = this.I;
        if (aVar != null) {
            aVar.i(i10);
        }
    }

    public void setIconTintResource(int i10) {
        super.setIconTintResource(i10);
        skin.support.design.widget.a aVar = this.I;
        if (aVar != null) {
            aVar.j(i10);
        }
    }

    public void setRippleColorResource(int i10) {
        super.setRippleColorResource(i10);
        skin.support.design.widget.a aVar = this.I;
        if (aVar != null) {
            aVar.k(i10);
        }
    }

    public void setStrokeColorResource(int i10) {
        super.setStrokeColorResource(i10);
        skin.support.design.widget.a aVar = this.I;
        if (aVar != null) {
            aVar.l(i10);
        }
    }

    public void setText(@Nullable CharSequence charSequence, @Nullable TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.G;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(@Nullable Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.G;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
