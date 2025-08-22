package skin.support.tpdesign.text;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import com.tplink.design.text.TPTextViewDrawable;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.h;
import skin.support.widget.k;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0014J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J0\u0010\u0012\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0003H\u0016J0\u0010\u0015\u001a\u00020\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0003H\u0016J\u001c\u0010\u001a\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006-"}, d2 = {"Lskin/support/tpdesign/text/SkinTPTextViewDrawable;", "Lcom/tplink/design/text/TPTextViewDrawable;", "Lskin/support/widget/h;", "", "resId", "Lkotlin/d1;", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "setTextAppearance", "Landroid/content/Context;", "context", "start", "top", "end", "bottom", "setCompoundDrawablesRelativeWithIntrinsicBounds", "left", "right", "setCompoundDrawablesWithIntrinsicBounds", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "applySkin", "Lskin/support/widget/k;", "C", "Lskin/support/widget/k;", "mTextHelper", "Lskin/support/widget/a;", "D", "Lskin/support/widget/a;", "mBackgroundHelper", "E", "I", "mStepNumberBackgroundTintId", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPTextViewDrawable extends TPTextViewDrawable implements h {
    @Nullable
    private final k C;
    @Nullable
    private final a D;
    private int E;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTextViewDrawable(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTextViewDrawable(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTextViewDrawable(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTextViewDrawable(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        k kVar = new k(this);
        this.C = kVar;
        a aVar = new a(this);
        this.D = aVar;
        aVar.e(attributeSet, i10, i11);
        kVar.l(attributeSet, i10);
        Context context2 = getContext();
        int[] iArr = b.q.SkinTPTextViewDrawable;
        m E2 = m.E(context2, attributeSet, iArr, i10, 0);
        ViewCompat.z1(this, getContext(), iArr, attributeSet, E2.z(), i10, 0);
        int i12 = b.q.SkinTPTextViewDrawable_stepNumberBackgroundEnable;
        if (E2.A(i12) && E2.a(i12, false)) {
            this.E = E2.s(b.q.SkinTPTextViewDrawable_stepNumberBackgroundTint, b.e.tpds_text_color_secondary_alpha_20);
        }
        int i13 = this.E;
        if (i13 != 0) {
            setStepNumberBackgroundTint(Integer.valueOf(e.e(context, i13)));
        }
        E2.G();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPTextViewDrawable(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 16842884 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void applySkin() {
        a aVar = this.D;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.C;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.D;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.C;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.D;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.D;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.C;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.C;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setText(@Nullable CharSequence charSequence, @Nullable TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.C;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        Context context = getContext();
        f0.o(context, "context");
        setTextAppearance(context, i10);
    }

    public void setTextAppearance(@NotNull Context context, int i10) {
        f0.p(context, "context");
        super.setTextAppearance(context, i10);
        k kVar = this.C;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
