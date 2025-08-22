package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.MaterialToolbar;
import cq.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.l;
import skin.support.widget.m;

public class SkinMaterialToolbar extends MaterialToolbar implements h {
    private final l O2;
    private int V2;

    /* renamed from: y2  reason: collision with root package name */
    private final a f104070y2;

    public SkinMaterialToolbar(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialToolbar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.toolbarStyle);
    }

    public SkinMaterialToolbar(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.V2 = 0;
        a aVar = new a(this);
        this.f104070y2 = aVar;
        aVar.d(attributeSet, i10);
        l lVar = new l(this);
        this.O2 = lVar;
        lVar.i(attributeSet, i10);
        Context context2 = getContext();
        int[] iArr = b.o.MaterialToolbar;
        int i11 = b.n.Widget_MaterialComponents_Toolbar;
        m E = m.E(context2, attributeSet, iArr, i10, i11);
        ViewCompat.z1(this, context, iArr, attributeSet, E.z(), i10, i11);
        int i12 = b.o.MaterialToolbar_navigationIconTint;
        if (E.A(i12)) {
            this.V2 = E.s(i12, 0);
        }
        E.G();
        b0();
    }

    private void b0() {
        int b10 = d.b(this.V2);
        this.V2 = b10;
        if (b10 != 0) {
            setNavigationIconTint(e.e(getContext(), this.V2));
        }
    }

    public void applySkin() {
        a aVar = this.f104070y2;
        if (aVar != null) {
            aVar.a();
        }
        l lVar = this.O2;
        if (lVar != null) {
            lVar.a();
        }
        b0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104070y2;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104070y2;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104070y2;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCollapseIcon(int i10) {
        super.setCollapseIcon(i10);
        l lVar = this.O2;
        if (lVar != null) {
            lVar.j(i10);
        }
    }

    public void setLogo(int i10) {
        super.setLogo(i10);
        l lVar = this.O2;
        if (lVar != null) {
            lVar.k(i10);
        }
    }

    public void setNavigationIcon(@DrawableRes int i10) {
        super.setNavigationIcon(i10);
        l lVar = this.O2;
        if (lVar != null) {
            lVar.l(i10);
        }
    }

    public void setSubtitleTextAppearance(Context context, int i10) {
        super.setSubtitleTextAppearance(context, i10);
        l lVar = this.O2;
        if (lVar != null) {
            lVar.m(context, i10);
        }
    }

    public void setTitleTextAppearance(Context context, int i10) {
        super.setTitleTextAppearance(context, i10);
        l lVar = this.O2;
        if (lVar != null) {
            lVar.n(context, i10);
        }
    }
}
