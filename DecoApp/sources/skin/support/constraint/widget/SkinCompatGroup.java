package skin.support.constraint.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import skin.support.widget.a;
import skin.support.widget.h;

public class SkinCompatGroup extends Group implements h {

    /* renamed from: j  reason: collision with root package name */
    private final a f103930j;

    public SkinCompatGroup(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatGroup(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.f103930j = aVar;
        aVar.d(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f103930j;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f103930j;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f103930j;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f103930j;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }
}
