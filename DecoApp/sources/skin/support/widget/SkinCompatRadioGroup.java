package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;

public class SkinCompatRadioGroup extends RadioGroup implements h {

    /* renamed from: a  reason: collision with root package name */
    private final a f104300a;

    public SkinCompatRadioGroup(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f104300a = aVar;
        aVar.d(attributeSet, 0);
    }

    public void applySkin() {
        a aVar = this.f104300a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104300a;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104300a;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104300a;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }
}
