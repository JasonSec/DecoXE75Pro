package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

interface l {
    String a(Bitmap bitmap);

    String b(int i10, int i11, Bitmap.Config config);

    int c(Bitmap bitmap);

    void d(Bitmap bitmap);

    @Nullable
    Bitmap e(int i10, int i11, Bitmap.Config config);

    @Nullable
    Bitmap removeLast();
}
