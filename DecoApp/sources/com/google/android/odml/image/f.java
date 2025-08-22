package com.google.android.odml.image;

import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
public class f {
    private f() {
    }

    @NonNull
    public static Image a(@NonNull MlImage mlImage) {
        o g10 = mlImage.g();
        if (g10.zzb().b() == 3) {
            return ((q) g10).a();
        }
        throw new IllegalArgumentException("Extract Media Image from an MlImage created by objects other than Media Image is not supported");
    }
}
