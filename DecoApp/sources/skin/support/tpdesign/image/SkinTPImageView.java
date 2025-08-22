package skin.support.tpdesign.image;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import com.tplink.design.image.TPImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.widget.a;
import skin.support.widget.e;
import skin.support.widget.h;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010&\u001a\u00020\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0014J\u0012\u0010\r\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lskin/support/tpdesign/image/SkinTPImageView;", "Lcom/tplink/design/image/TPImageView;", "Lskin/support/widget/h;", "", "resId", "Lkotlin/d1;", "setBackgroundResource", "resid", "setBackgroundResourceHighContrast", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "setImageResource", "setImageResourceHighContrast", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "Landroid/graphics/Bitmap;", "bm", "setImageBitmap", "Landroid/net/Uri;", "uri", "setImageURI", "setImageTintList", "applySkin", "Lskin/support/widget/a;", "f", "Lskin/support/widget/a;", "mBackgroundTintHelper", "Lskin/support/widget/e;", "g", "Lskin/support/widget/e;", "mImageHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPImageView extends TPImageView implements h {
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private a f104127f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private e f104128g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPImageView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f104127f = new a(this);
        this.f104128g = new e(this);
        a aVar = this.f104127f;
        if (aVar != null) {
            aVar.d(attributeSet, i10);
        }
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.d(attributeSet, i10);
        }
        a aVar2 = this.f104127f;
        if (aVar2 != null) {
            aVar2.f(getBackgroundResourceByMode());
        }
        e eVar2 = this.f104128g;
        if (eVar2 != null) {
            eVar2.e(b());
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPImageView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public void applySkin() {
        a aVar = this.f104127f;
        if (aVar != null) {
            aVar.a();
        }
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104127f;
        if (aVar != null) {
            aVar.c();
        }
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104127f;
        if (aVar != null) {
            aVar.f(getBackgroundResourceByMode());
        }
    }

    public void setBackgroundResourceHighContrast(int i10) {
        super.setBackgroundResourceHighContrast(i10);
        a aVar = this.f104127f;
        if (aVar != null) {
            aVar.f(getBackgroundResourceByMode());
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104127f;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setImageBitmap(@Nullable Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.c();
        }
    }

    public void setImageResource(@DrawableRes int i10) {
        super.setImageResource(i10);
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.e(b());
        }
    }

    public void setImageResourceHighContrast(int i10) {
        super.setImageResourceHighContrast(i10);
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.e(b());
        }
    }

    public void setImageTintList(@Nullable ColorStateList colorStateList) {
        super.setImageTintList(colorStateList);
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.f(colorStateList);
        }
    }

    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        e eVar = this.f104128g;
        if (eVar != null) {
            eVar.c();
        }
    }
}
