package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;

class w {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f14764a = true;

    /* renamed from: b  reason: collision with root package name */
    private static Field f14765b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f14766c;

    private w() {
    }

    static void a(@NonNull ImageView imageView, @Nullable Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            imageView.animateTransform(matrix);
        } else if (matrix == null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
                imageView.invalidate();
            }
        } else {
            c(imageView, matrix);
        }
    }

    private static void b() {
        if (!f14766c) {
            try {
                Field declaredField = ImageView.class.getDeclaredField("mDrawMatrix");
                f14765b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f14766c = true;
        }
    }

    @RequiresApi(21)
    @SuppressLint({"NewApi"})
    private static void c(@NonNull ImageView imageView, @Nullable Matrix matrix) {
        if (f14764a) {
            try {
                imageView.animateTransform(matrix);
            } catch (NoSuchMethodError unused) {
                f14764a = false;
            }
        }
    }
}
