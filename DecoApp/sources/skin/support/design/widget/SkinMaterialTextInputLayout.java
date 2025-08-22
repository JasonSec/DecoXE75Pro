package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.textfield.TextInputLayout;
import cq.b;
import skin.support.widget.a;
import skin.support.widget.h;

public class SkinMaterialTextInputLayout extends TextInputLayout implements h {

    /* renamed from: a  reason: collision with root package name */
    private final a f104066a;

    /* renamed from: b  reason: collision with root package name */
    private final c f104067b;

    public SkinMaterialTextInputLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialTextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.textInputStyle);
    }

    public SkinMaterialTextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.f104066a = aVar;
        aVar.d(attributeSet, i10);
        c cVar = new c(this);
        this.f104067b = cVar;
        cVar.r(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104066a;
        if (aVar != null) {
            aVar.a();
        }
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104066a;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104066a;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104066a;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        super.setBoxBackgroundColorResource(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.t(i10);
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        super.setCounterOverflowTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.u(i10);
        }
    }

    public void setCounterTextAppearance(int i10) {
        super.setCounterTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.v(i10);
        }
    }

    public void setEndIconDrawable(int i10) {
        super.setEndIconDrawable(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.w(i10);
        }
    }

    public void setErrorIconDrawable(int i10) {
        super.setErrorIconDrawable(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.x(i10);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i10) {
        super.setErrorTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.y(i10);
        }
    }

    public void setHelperTextTextAppearance(int i10) {
        super.setHelperTextTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.z(i10);
        }
    }

    public void setHintTextAppearance(int i10) {
        super.setHintTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.A(i10);
        }
    }

    public void setPlaceholderTextAppearance(int i10) {
        super.setPlaceholderTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.B(i10);
        }
    }

    public void setPrefixTextAppearance(int i10) {
        super.setPrefixTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.C(i10);
        }
    }

    public void setStartIconDrawable(int i10) {
        super.setStartIconDrawable(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.D(i10);
        }
    }

    public void setSuffixTextAppearance(int i10) {
        super.setSuffixTextAppearance(i10);
        c cVar = this.f104067b;
        if (cVar != null) {
            cVar.E(i10);
        }
    }
}
