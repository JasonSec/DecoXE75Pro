package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import java.io.InputStream;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8902a = "RoundedBitmapDrawableFa";

    private static class a extends n {
        a(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        /* access modifiers changed from: package-private */
        public void f(int i10, int i11, int i12, Rect rect, Rect rect2) {
            d0.b(i10, i11, i12, rect, rect2, 0);
        }

        public boolean h() {
            Bitmap bitmap = this.f8889a;
            return bitmap != null && androidx.core.graphics.a.c(bitmap);
        }

        public void o(boolean z10) {
            Bitmap bitmap = this.f8889a;
            if (bitmap != null) {
                androidx.core.graphics.a.d(bitmap, z10);
                invalidateSelf();
            }
        }
    }

    private o() {
    }

    @NonNull
    public static n a(@NonNull Resources resources, @Nullable Bitmap bitmap) {
        return new m(resources, bitmap);
    }

    @NonNull
    public static n b(@NonNull Resources resources, @NonNull InputStream inputStream) {
        n a10 = a(resources, BitmapFactory.decodeStream(inputStream));
        if (a10.b() == null) {
            Log.w(f8902a, "RoundedBitmapDrawable cannot decode " + inputStream);
        }
        return a10;
    }

    @NonNull
    public static n c(@NonNull Resources resources, @NonNull String str) {
        n a10 = a(resources, BitmapFactory.decodeFile(str));
        if (a10.b() == null) {
            Log.w(f8902a, "RoundedBitmapDrawable cannot decode " + str);
        }
        return a10;
    }
}
