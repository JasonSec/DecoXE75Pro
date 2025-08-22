package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import yp.b;

public class SkinCompatProgressBar extends ProgressBar implements h {

    /* renamed from: a  reason: collision with root package name */
    private final a f104295a;

    /* renamed from: b  reason: collision with root package name */
    private final f f104296b;

    public SkinCompatProgressBar(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.progressBarStyle);
    }

    public SkinCompatProgressBar(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SkinCompatProgressBar(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a aVar = new a(this);
        this.f104295a = aVar;
        aVar.e(attributeSet, i10, i11);
        f fVar = new f(this);
        this.f104296b = fVar;
        fVar.k(attributeSet, i10, i11);
    }

    public void applySkin() {
        a aVar = this.f104295a;
        if (aVar != null) {
            aVar.a();
        }
        f fVar = this.f104296b;
        if (fVar != null) {
            fVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104295a;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104295a;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104295a;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }
}
