package com.google.android.odml.image;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

public final class a {
    private a() {
    }

    @NonNull
    public static Bitmap a(@NonNull MlImage mlImage) {
        o g10 = mlImage.g();
        if (g10.zzb().b() == 1) {
            return ((m) g10).a();
        }
        throw new IllegalArgumentException("Extracting Bitmap from an MlImage created by objects other than Bitmap is not supported");
    }
}
