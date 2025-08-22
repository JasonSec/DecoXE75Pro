package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.ScrollView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;

public class SkinCompatScrollView extends ScrollView implements h {

    /* renamed from: a  reason: collision with root package name */
    private final a f104304a;

    public SkinCompatScrollView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842880);
    }

    public SkinCompatScrollView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SkinCompatScrollView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a aVar = new a(this);
        this.f104304a = aVar;
        aVar.e(attributeSet, i10, i11);
    }

    public void applySkin() {
        a aVar = this.f104304a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104304a;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104304a;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104304a;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }
}
