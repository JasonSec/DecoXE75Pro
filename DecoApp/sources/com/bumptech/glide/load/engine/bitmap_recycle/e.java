package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

public interface e {
    void a(int i10);

    void b();

    void c(float f10);

    void d(Bitmap bitmap);

    @NonNull
    Bitmap e(int i10, int i11, Bitmap.Config config);

    @NonNull
    Bitmap f(int i10, int i11, Bitmap.Config config);

    long getMaxSize();
}
