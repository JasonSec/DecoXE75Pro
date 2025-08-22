package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import yp.b;

public class SkinCompatToolbar extends Toolbar implements h {
    private final l V1;

    /* renamed from: y1  reason: collision with root package name */
    private final a f104320y1;

    public SkinCompatToolbar(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatToolbar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.toolbarStyle);
    }

    public SkinCompatToolbar(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.f104320y1 = aVar;
        aVar.d(attributeSet, i10);
        l lVar = new l(this);
        this.V1 = lVar;
        lVar.i(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104320y1;
        if (aVar != null) {
            aVar.a();
        }
        l lVar = this.V1;
        if (lVar != null) {
            lVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104320y1;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104320y1;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104320y1;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCollapseIcon(int i10) {
        super.setCollapseIcon(i10);
        l lVar = this.V1;
        if (lVar != null) {
            lVar.j(i10);
        }
    }

    public void setLogo(int i10) {
        super.setLogo(i10);
        l lVar = this.V1;
        if (lVar != null) {
            lVar.k(i10);
        }
    }

    public void setNavigationIcon(@DrawableRes int i10) {
        super.setNavigationIcon(i10);
        l lVar = this.V1;
        if (lVar != null) {
            lVar.l(i10);
        }
    }

    public void setSubtitleTextAppearance(Context context, int i10) {
        super.setSubtitleTextAppearance(context, i10);
        l lVar = this.V1;
        if (lVar != null) {
            lVar.m(context, i10);
        }
    }

    public void setTitleTextAppearance(Context context, int i10) {
        super.setTitleTextAppearance(context, i10);
        l lVar = this.V1;
        if (lVar != null) {
            lVar.n(context, i10);
        }
    }
}
