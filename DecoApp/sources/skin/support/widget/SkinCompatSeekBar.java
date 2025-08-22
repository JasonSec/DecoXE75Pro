package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;
import yp.b;

public class SkinCompatSeekBar extends AppCompatSeekBar implements h {

    /* renamed from: b  reason: collision with root package name */
    private final a f104305b;

    /* renamed from: c  reason: collision with root package name */
    private final g f104306c;

    public SkinCompatSeekBar(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.seekBarStyle);
    }

    public SkinCompatSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.f104305b = aVar;
        aVar.d(attributeSet, i10);
        g gVar = new g(this);
        this.f104306c = gVar;
        gVar.j(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104305b;
        if (aVar != null) {
            aVar.a();
        }
        g gVar = this.f104306c;
        if (gVar != null) {
            gVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104305b;
        if (aVar != null) {
            aVar.c();
        }
        g gVar = this.f104306c;
        if (gVar != null) {
            gVar.q();
        }
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        g gVar = this.f104306c;
        if (gVar != null) {
            gVar.r();
        }
    }

    /* access modifiers changed from: protected */
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        g gVar = this.f104306c;
        if (gVar != null) {
            gVar.p(canvas);
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104305b;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104305b;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }
}
