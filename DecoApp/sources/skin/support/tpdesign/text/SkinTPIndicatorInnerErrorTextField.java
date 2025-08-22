package skin.support.tpdesign.text;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.StyleRes;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\u0005¢\u0006\u0004\b-\u0010.J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010 ¨\u0006/"}, d2 = {"Lskin/support/tpdesign/text/SkinTPIndicatorInnerErrorTextField;", "Lcom/tplink/design/text/TPIndicatorInnerErrorTextField;", "Lskin/support/widget/h;", "Lkotlin/d1;", "A0", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "errorTextAppearance", "setErrorTextAppearance", "helperTextTextAppearance", "setHelperTextAppearance", "colorStateListState", "setHintTextColor", "drawableResId", "setStartIconDrawable", "setEndIconDrawable", "setPasswordIconDrawable", "applySkin", "Lskin/support/widget/a;", "qd", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/tpdesign/text/a;", "rd", "Lskin/support/tpdesign/text/a;", "textFieldHelper", "sd", "I", "errorViewTextColorId", "td", "startIconTintId", "ud", "passwordIconTintId", "vd", "clearIconTintId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPIndicatorInnerErrorTextField extends TPIndicatorInnerErrorTextField implements h {
    @Nullable

    /* renamed from: qd  reason: collision with root package name */
    private a f104224qd;
    @Nullable

    /* renamed from: rd  reason: collision with root package name */
    private a f104225rd;

    /* renamed from: sd  reason: collision with root package name */
    private int f104226sd;

    /* renamed from: td  reason: collision with root package name */
    private int f104227td;

    /* renamed from: ud  reason: collision with root package name */
    private int f104228ud;

    /* renamed from: vd  reason: collision with root package name */
    private int f104229vd;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPIndicatorInnerErrorTextField(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPIndicatorInnerErrorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPIndicatorInnerErrorTextField(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f104224qd = new a(this);
        this.f104225rd = new a(this);
        a aVar = this.f104224qd;
        if (aVar != null) {
            aVar.d(attributeSet, i10);
        }
        a aVar2 = this.f104225rd;
        if (aVar2 != null) {
            aVar2.i(attributeSet, i10);
        }
        m E = m.E(getContext(), attributeSet, b.q.SkinTPInnerErrorTextField, i10, b.p.Widget_TPDesign_TextInputLayout_InnerError);
        int i11 = b.q.SkinTPInnerErrorTextField_errorTextColor;
        if (E.A(i11)) {
            this.f104226sd = E.s(i11, 0);
        }
        int i12 = b.q.SkinTPInnerErrorTextField_startIconTint;
        if (E.A(i12)) {
            this.f104227td = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPInnerErrorTextField_passwordToggleTint;
        if (E.A(i13)) {
            this.f104228ud = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPInnerErrorTextField_endIconTint;
        if (E.A(i14)) {
            this.f104229vd = E.s(i14, 0);
        }
        E.G();
        A0();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPIndicatorInnerErrorTextField(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.textInputStyle : i10);
    }

    private final void A0() {
        int b10 = d.b(this.f104226sd);
        this.f104226sd = b10;
        if (b10 != 0) {
            setErrorViewTextColor(e.f(getContext(), this.f104226sd));
        }
    }

    public void applySkin() {
        a aVar = this.f104224qd;
        if (aVar != null) {
            aVar.a();
        }
        a aVar2 = this.f104225rd;
        if (aVar2 != null) {
            aVar2.a();
        }
        A0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104224qd;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104224qd;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104224qd;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setEndIconDrawable(int i10) {
        super.setEndIconDrawable(i10);
        a aVar = this.f104225rd;
        if (aVar != null) {
            aVar.k(i10);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i10) {
        super.setErrorTextAppearance(i10);
        a aVar = this.f104225rd;
        if (aVar != null) {
            aVar.l(i10);
        }
    }

    public void setHelperTextAppearance(int i10) {
        super.setHelperTextAppearance(i10);
        a aVar = this.f104225rd;
        if (aVar != null) {
            aVar.m(i10);
        }
    }

    public void setHintTextColor(int i10) {
        super.setHintTextColor(i10);
        a aVar = this.f104225rd;
        if (aVar != null) {
            aVar.n(i10);
        }
    }

    public void setPasswordIconDrawable(int i10) {
        super.setPasswordIconDrawable(i10);
        a aVar = this.f104225rd;
        if (aVar != null) {
            aVar.o(i10);
        }
    }

    public void setStartIconDrawable(int i10) {
        super.setStartIconDrawable(i10);
        a aVar = this.f104225rd;
        if (aVar != null) {
            aVar.p(i10);
        }
    }
}
