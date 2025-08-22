package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import cq.b;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.e;
import skin.support.widget.h;

public class SkinMaterialFloatingActionButton extends FloatingActionButton implements h {
    private final e A;
    private int B;

    /* renamed from: z  reason: collision with root package name */
    private final a f104033z;

    public SkinMaterialFloatingActionButton(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.floatingActionButtonStyle);
    }

    public SkinMaterialFloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.B = 0;
        a aVar = new a(this);
        this.f104033z = aVar;
        aVar.d(attributeSet, i10);
        e eVar = new e(this);
        this.A = eVar;
        eVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialFloatingActionButton, i10, b.n.Widget_Design_FloatingActionButton);
        int i11 = b.o.SkinMaterialFloatingActionButton_rippleColor;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.B = obtainStyledAttributes.getResourceId(i11, 0);
        }
        obtainStyledAttributes.recycle();
        C();
    }

    private void C() {
        ColorStateList f10;
        int b10 = d.b(this.B);
        this.B = b10;
        if (b10 != 0 && (f10 = skin.support.content.res.e.f(getContext(), this.B)) != null) {
            setRippleColor(f10);
        }
    }

    public void applySkin() {
        a aVar = this.f104033z;
        if (aVar != null) {
            aVar.a();
        }
        e eVar = this.A;
        if (eVar != null) {
            eVar.a();
        }
        C();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104033z;
        if (aVar != null) {
            aVar.c();
        }
        e eVar = this.A;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104033z;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104033z;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        e eVar = this.A;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        e eVar = this.A;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageResource(int i10) {
        super.setImageResource(i10);
        e eVar = this.A;
        if (eVar != null) {
            eVar.e(i10);
        }
    }

    public void setImageTintList(@Nullable ColorStateList colorStateList) {
        super.setImageTintList(colorStateList);
        e eVar = this.A;
        if (eVar != null) {
            eVar.f(colorStateList);
        }
    }

    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        e eVar = this.A;
        if (eVar != null) {
            eVar.c();
        }
    }
}
