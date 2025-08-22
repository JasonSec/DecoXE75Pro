package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

public class f implements e {
    public void a(int i10) {
    }

    public void b() {
    }

    public void c(float f10) {
    }

    public void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @NonNull
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @NonNull
    public Bitmap f(int i10, int i11, Bitmap.Config config) {
        return e(i10, i11, config);
    }

    public long getMaxSize() {
        return 0;
    }
}
