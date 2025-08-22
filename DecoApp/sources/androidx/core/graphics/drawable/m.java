package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
class m extends n {
    protected m(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    /* access modifiers changed from: package-private */
    public void f(int i10, int i11, int i12, Rect rect, Rect rect2) {
        Gravity.apply(i10, i11, i12, rect, rect2, 0);
    }

    public void getOutline(@NonNull Outline outline) {
        t();
        outline.setRoundRect(this.f8896h, c());
    }

    public boolean h() {
        Bitmap bitmap = this.f8889a;
        return bitmap != null && bitmap.hasMipMap();
    }

    public void o(boolean z10) {
        Bitmap bitmap = this.f8889a;
        if (bitmap != null) {
            bitmap.setHasMipMap(z10);
            invalidateSelf();
        }
    }
}
