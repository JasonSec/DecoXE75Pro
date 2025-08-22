package com.google.android.odml.image;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

public class c {
    private c() {
    }

    @NonNull
    public static ByteBuffer a(@NonNull MlImage mlImage) {
        o g10 = mlImage.g();
        if (g10.zzb().b() == 2) {
            return ((n) g10).a().asReadOnlyBuffer();
        }
        throw new IllegalArgumentException("Extract ByteBuffer from an MlImage created by objects other than Bytebuffer is not supported");
    }
}
