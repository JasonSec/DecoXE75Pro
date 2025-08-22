package tb;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;

public class a extends LayerDrawable {

    /* renamed from: a  reason: collision with root package name */
    public static final int f51926a = 8388693;

    /* renamed from: b  reason: collision with root package name */
    public static final int f51927b = 8388661;

    /* renamed from: c  reason: collision with root package name */
    public static final int f51928c = 8388691;

    /* renamed from: d  reason: collision with root package name */
    public static final int f51929d = 8388659;

    public a(Drawable drawable, Drawable drawable2, int i10) {
        this(a(drawable, drawable2), i10);
    }

    public a(Drawable drawable, Drawable drawable2, int i10, int i11) {
        this(a(drawable, drawable2), i10, i11);
    }

    public a(@NonNull Drawable[] drawableArr, int i10) {
        this(drawableArr, i10, 8388693);
    }

    public a(@NonNull Drawable[] drawableArr, int i10, int i11) {
        super(drawableArr);
        b(drawableArr.length, i10, i11);
    }

    private static Drawable[] a(Drawable drawable, Drawable drawable2) {
        if (drawable == null && drawable2 == null) {
            return new Drawable[0];
        }
        if (drawable == null) {
            return new Drawable[]{drawable2};
        } else if (drawable2 == null) {
            return new Drawable[]{drawable};
        } else {
            return new Drawable[]{drawable, drawable2};
        }
    }

    private void b(int i10, int i11, int i12) {
        if (i10 >= 2) {
            setLayerGravity(1, i12);
        }
    }
}
