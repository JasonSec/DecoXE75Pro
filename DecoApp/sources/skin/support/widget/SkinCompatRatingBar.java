package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRatingBar;
import yp.b;

public class SkinCompatRatingBar extends AppCompatRatingBar implements h {

    /* renamed from: b  reason: collision with root package name */
    private final a f104301b;

    /* renamed from: c  reason: collision with root package name */
    private final f f104302c;

    public SkinCompatRatingBar(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.ratingBarStyle);
    }

    public SkinCompatRatingBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.f104301b = aVar;
        aVar.d(attributeSet, i10);
        f fVar = new f(this);
        this.f104302c = fVar;
        fVar.j(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104301b;
        if (aVar != null) {
            aVar.a();
        }
        f fVar = this.f104302c;
        if (fVar != null) {
            fVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104301b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104301b;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104301b;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }
}
