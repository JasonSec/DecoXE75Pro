package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

@RequiresApi(21)
class s extends r {

    /* renamed from: h  reason: collision with root package name */
    private static final String f8910h = "WrappedDrawableApi21";

    /* renamed from: i  reason: collision with root package name */
    private static Method f8911i;

    s(Drawable drawable) {
        super(drawable);
        g();
    }

    s(t tVar, Resources resources) {
        super(tVar, resources);
        g();
    }

    private void g() {
        if (f8911i == null) {
            try {
                f8911i = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e10) {
                Log.w(f8910h, "Failed to retrieve Drawable#isProjected() method", e10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean c() {
        return false;
    }

    @NonNull
    public Rect getDirtyBounds() {
        return this.f8909f.getDirtyBounds();
    }

    public void getOutline(@NonNull Outline outline) {
        this.f8909f.getOutline(outline);
    }

    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f8909f;
        if (!(drawable == null || (method = f8911i) == null)) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception e10) {
                Log.w(f8910h, "Error calling Drawable#isProjected() method", e10);
            }
        }
        return false;
    }

    public void setHotspot(float f10, float f11) {
        this.f8909f.setHotspot(f10, f11);
    }

    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        this.f8909f.setHotspotBounds(i10, i11, i12, i13);
    }

    public boolean setState(@NonNull int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    public void setTint(int i10) {
        if (c()) {
            super.setTint(i10);
        } else {
            this.f8909f.setTint(i10);
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        if (c()) {
            super.setTintList(colorStateList);
        } else {
            this.f8909f.setTintList(colorStateList);
        }
    }

    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (c()) {
            super.setTintMode(mode);
        } else {
            this.f8909f.setTintMode(mode);
        }
    }
}
