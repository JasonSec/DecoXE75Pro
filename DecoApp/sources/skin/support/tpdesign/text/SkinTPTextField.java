package skin.support.tpdesign.text;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.StyleRes;
import com.tplink.design.text.TPTextField;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.design.widget.c;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0014J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006H\u0016J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\"\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010-¨\u00067"}, d2 = {"Lskin/support/tpdesign/text/SkinTPTextField;", "Lcom/tplink/design/text/TPTextField;", "Lskin/support/widget/h;", "Lkotlin/d1;", "d", "e", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "boxBackgroundColorId", "setBoxBackgroundColorResource", "setHintTextAppearance", "setErrorTextAppearance", "setErrorIconDrawable", "helperTextTextAppearance", "setHelperTextTextAppearance", "placeholderTextAppearance", "setPlaceholderTextAppearance", "prefixTextAppearance", "setPrefixTextAppearance", "suffixTextAppearance", "setSuffixTextAppearance", "counterTextAppearance", "setCounterTextAppearance", "counterOverflowTextAppearance", "setCounterOverflowTextAppearance", "setStartIconDrawable", "setEndIconDrawable", "Landroid/graphics/drawable/Drawable;", "icon", "setLoadingIcon", "applySkin", "Lskin/support/widget/a;", "a", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/design/widget/c;", "b", "Lskin/support/design/widget/c;", "textFieldHelper", "c", "I", "errorViewTextColorId", "loadingIconId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPTextField extends TPTextField implements h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private a f104240a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private c f104241b;

    /* renamed from: c  reason: collision with root package name */
    private int f104242c;

    /* renamed from: d  reason: collision with root package name */
    private int f104243d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTextField(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTextField(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f104240a = new a(this);
        this.f104241b = new c(this);
        a aVar = this.f104240a;
        if (aVar != null) {
            aVar.d(attributeSet, i10);
        }
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.r(attributeSet, i10);
        }
        Context context2 = getContext();
        int[] iArr = b.q.SkinTPTextField;
        m D = m.D(context2, attributeSet, iArr);
        boolean a10 = D.a(b.q.SkinTPTextField_exposedDropdownMenu, false);
        D.G();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, iArr, i10, a10 ? b.p.Widget_TPDesign_TextInputLayout_ExposedDropdownMenu : b.p.Widget_TPDesign_TextInputLayout);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…TextInputLayout\n        )");
        int i11 = b.q.SkinTPTextField_errorTextColor;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f104242c = obtainStyledAttributes.getResourceId(i11, 0);
        }
        this.f104243d = obtainStyledAttributes.getResourceId(b.q.SkinTPTextField_loadingIcon, b.m.tpds_ic_loading_common);
        obtainStyledAttributes.recycle();
        d();
        e();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPTextField(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.textInputStyle : i10);
    }

    private final void d() {
        int b10 = d.b(this.f104242c);
        this.f104242c = b10;
        if (b10 != 0) {
            setErrorViewTextColor(e.f(getContext(), this.f104242c));
        }
    }

    private final void e() {
        int b10 = d.b(this.f104243d);
        this.f104243d = b10;
        if (b10 != 0) {
            super.setLoadingIcon(k.a(getContext(), this.f104243d));
        }
    }

    public void applySkin() {
        a aVar = this.f104240a;
        if (aVar != null) {
            aVar.a();
        }
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.a();
        }
        d();
        e();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104240a;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104240a;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104240a;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        super.setBoxBackgroundColorResource(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.t(i10);
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        super.setCounterOverflowTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.u(i10);
        }
    }

    public void setCounterTextAppearance(int i10) {
        super.setCounterTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.v(i10);
        }
    }

    public void setEndIconDrawable(int i10) {
        super.setEndIconDrawable(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.w(i10);
        }
    }

    public void setErrorIconDrawable(int i10) {
        super.setErrorIconDrawable(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.x(i10);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i10) {
        super.setErrorTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.y(i10);
        }
    }

    public void setHelperTextTextAppearance(int i10) {
        super.setHelperTextTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.z(i10);
        }
    }

    public void setHintTextAppearance(int i10) {
        super.setHintTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.A(i10);
        }
    }

    public void setLoadingIcon(@Nullable Drawable drawable) {
        super.setLoadingIcon(drawable);
        this.f104243d = 0;
        e();
    }

    public void setPlaceholderTextAppearance(int i10) {
        super.setPlaceholderTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.B(i10);
        }
    }

    public void setPrefixTextAppearance(int i10) {
        super.setPrefixTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.C(i10);
        }
    }

    public void setStartIconDrawable(int i10) {
        super.setStartIconDrawable(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.D(i10);
        }
    }

    public void setSuffixTextAppearance(int i10) {
        super.setSuffixTextAppearance(i10);
        c cVar = this.f104241b;
        if (cVar != null) {
            cVar.E(i10);
        }
    }
}
