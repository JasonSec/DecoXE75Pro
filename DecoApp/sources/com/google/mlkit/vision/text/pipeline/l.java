package com.google.mlkit.vision.text.pipeline;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcr;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz;
import com.google.android.libraries.vision.visionkit.pipeline.f0;
import com.google.android.libraries.vision.visionkit.pipeline.g0;
import java.nio.ByteBuffer;

final class l {
    static g0 a(@NonNull ByteBuffer byteBuffer, @NonNull zbnz zbnz) {
        f0 f0Var = new f0();
        f0Var.a(byteBuffer.array());
        f0Var.f(b(zbnz.zbc()));
        f0Var.b(new zbcr(zbnz.zbd(), zbnz.zba()));
        f0Var.c(zbnz.zbe() * 1000);
        f0Var.e(2);
        return f0Var.d();
    }

    static int b(int i10) {
        if (i10 == 1) {
            return 4;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 2;
        }
        return 3;
    }
}
