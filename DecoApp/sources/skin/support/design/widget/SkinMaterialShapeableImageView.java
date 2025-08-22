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
import com.google.android.material.imageview.ShapeableImageView;
import cq.b;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.e;
import skin.support.widget.h;

public class SkinMaterialShapeableImageView extends ShapeableImageView implements h {
    private static final int[] A = {b.c.strokeColor};

    /* renamed from: x  reason: collision with root package name */
    private final a f104047x;

    /* renamed from: y  reason: collision with root package name */
    private final e f104048y;

    /* renamed from: z  reason: collision with root package name */
    private int f104049z;

    public SkinMaterialShapeableImageView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinMaterialShapeableImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104049z = 0;
        a aVar = new a(this);
        this.f104047x = aVar;
        aVar.d(attributeSet, i10);
        e eVar = new e(this);
        this.f104048y = eVar;
        eVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, A, i10, b.n.Widget_MaterialComponents_ShapeableImageView);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f104049z = obtainStyledAttributes.getResourceId(0, 0);
        }
        obtainStyledAttributes.recycle();
        n();
    }

    private void n() {
        ColorStateList f10;
        int b10 = d.b(this.f104049z);
        this.f104049z = b10;
        if (b10 != 0 && (f10 = skin.support.content.res.e.f(getContext(), this.f104049z)) != null) {
            setStrokeColor(f10);
        }
    }

    public void applySkin() {
        a aVar = this.f104047x;
        if (aVar != null) {
            aVar.a();
        }
        e eVar = this.f104048y;
        if (eVar != null) {
            eVar.a();
        }
        n();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104047x;
        if (aVar != null) {
            aVar.c();
        }
        e eVar = this.f104048y;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104047x;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104047x;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        e eVar = this.f104048y;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        e eVar = this.f104048y;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageResource(@DrawableRes int i10) {
        super.setImageResource(i10);
        e eVar = this.f104048y;
        if (eVar != null) {
            eVar.e(i10);
        }
    }

    public void setImageTintList(@Nullable ColorStateList colorStateList) {
        super.setImageTintList(colorStateList);
        e eVar = this.f104048y;
        if (eVar != null) {
            eVar.f(colorStateList);
        }
    }

    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        e eVar = this.f104048y;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setStrokeColorResource(int i10) {
        super.setStrokeColorResource(i10);
        this.f104049z = i10;
        n();
    }
}
