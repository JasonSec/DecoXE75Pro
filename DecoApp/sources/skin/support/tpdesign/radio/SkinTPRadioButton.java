package skin.support.tpdesign.radio;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.tplink.design.extentions.TPDesignCompoundButtonHelper;
import com.tplink.design.radio.TPRadioButton;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.widget.a;
import skin.support.widget.c;
import skin.support.widget.h;
import skin.support.widget.k;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\u0003¢\u0006\u0004\b5\u00106J\u0012\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0014J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001a\u0010\r\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J0\u0010\u0014\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u00032\b\b\u0001\u0010\u0013\u001a\u00020\u0003H\u0016J0\u0010\u0017\u001a\u00020\u00052\b\b\u0001\u0010\u0015\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u00032\b\b\u0001\u0010\u0013\u001a\u00020\u0003H\u0016J\u001c\u0010\u001c\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010!\u001a\u00020\u0005H\u0016R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00067"}, d2 = {"Lskin/support/tpdesign/radio/SkinTPRadioButton;", "Lcom/tplink/design/radio/TPRadioButton;", "Lskin/support/widget/h;", "", "resId", "Lkotlin/d1;", "setButtonDrawable", "Landroid/content/res/ColorStateList;", "tint", "setButtonTintList", "setBackgroundResource", "setBackgroundTintList", "drawableStateChanged", "setTextAppearance", "Landroid/content/Context;", "context", "start", "top", "end", "bottom", "setCompoundDrawablesRelativeWithIntrinsicBounds", "left", "right", "setCompoundDrawablesWithIntrinsicBounds", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "setLoadingDrawableResource", "Landroid/graphics/drawable/Drawable;", "loadingDrawable", "setLoadingDrawable", "applySkin", "Lskin/support/widget/k;", "j", "Lskin/support/widget/k;", "textHelper", "Lskin/support/widget/a;", "k", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/widget/c;", "l", "Lskin/support/widget/c;", "compoundButtonHelper", "Lgq/a;", "m", "Lgq/a;", "loadingCompoundButtonHelper", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPRadioButton extends TPRadioButton implements h {
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private k f104209j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private a f104210k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private c f104211l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final gq.a f104212m;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPRadioButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPRadioButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPRadioButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f104209j = new k(this);
        this.f104210k = new a(this);
        this.f104211l = new c(this);
        TPDesignCompoundButtonHelper designCompoundButtonHelper = getDesignCompoundButtonHelper();
        f0.m(designCompoundButtonHelper);
        gq.a aVar = new gq.a(designCompoundButtonHelper);
        this.f104212m = aVar;
        c cVar = this.f104211l;
        if (cVar != null) {
            cVar.d(attributeSet, i10);
        }
        a aVar2 = this.f104210k;
        if (aVar2 != null) {
            aVar2.d(attributeSet, i10);
        }
        k kVar = this.f104209j;
        if (kVar != null) {
            kVar.l(attributeSet, i10);
        }
        aVar.c(attributeSet, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPRadioButton(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.radioButtonStyle : i10);
    }

    public void applySkin() {
        c cVar = this.f104211l;
        if (cVar != null) {
            cVar.a();
        }
        a aVar = this.f104210k;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.f104209j;
        if (kVar != null) {
            kVar.a();
        }
        this.f104212m.a();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c cVar = this.f104211l;
        if (cVar != null) {
            cVar.c();
        }
        a aVar = this.f104210k;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.f104209j;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104210k;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104210k;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setButtonDrawable(@DrawableRes int i10) {
        super.setButtonDrawable(i10);
        c cVar = this.f104211l;
        if (cVar != null) {
            cVar.e(i10);
        }
    }

    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        super.setButtonTintList(colorStateList);
        c cVar = this.f104211l;
        if (cVar != null) {
            cVar.f(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104209j;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104209j;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setLoadingDrawable(@Nullable Drawable drawable) {
        super.setLoadingDrawable(drawable);
        this.f104212m.d(0);
    }

    public void setLoadingDrawableResource(int i10) {
        super.setLoadingDrawableResource(i10);
        this.f104212m.d(i10);
    }

    public void setText(@Nullable CharSequence charSequence, @Nullable TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.f104209j;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(@Nullable Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.f104209j;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
