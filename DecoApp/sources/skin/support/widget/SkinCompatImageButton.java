package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import d.a;

public class SkinCompatImageButton extends AppCompatImageButton implements h {

    /* renamed from: d  reason: collision with root package name */
    private final a f104286d;

    /* renamed from: e  reason: collision with root package name */
    private final e f104287e;

    public SkinCompatImageButton(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.imageButtonStyle);
    }

    public SkinCompatImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.f104286d = aVar;
        aVar.d(attributeSet, i10);
        e eVar = new e(this);
        this.f104287e = eVar;
        eVar.d(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104286d;
        if (aVar != null) {
            aVar.a();
        }
        e eVar = this.f104287e;
        if (eVar != null) {
            eVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104286d;
        if (aVar != null) {
            aVar.c();
        }
        e eVar = this.f104287e;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104286d;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104286d;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        e eVar = this.f104287e;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        e eVar = this.f104287e;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageResource(@DrawableRes int i10) {
        super.setImageResource(i10);
        e eVar = this.f104287e;
        if (eVar != null) {
            eVar.e(i10);
        }
    }

    public void setImageTintList(@Nullable ColorStateList colorStateList) {
        super.setImageTintList(colorStateList);
        e eVar = this.f104287e;
        if (eVar != null) {
            eVar.f(colorStateList);
        }
    }

    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        e eVar = this.f104287e;
        if (eVar != null) {
            eVar.c();
        }
    }
}
