package androidx.camera.core.internal.utils;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.o2;

@RequiresApi(21)
public final class d {
    private d() {
    }

    public static void a(@NonNull o2.a<?, ?, ?> aVar, int i10) {
        Size S;
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) aVar.p();
        int I = imageOutputConfig.I(-1);
        if (I == -1 || I != i10) {
            ((ImageOutputConfig.a) aVar).g(i10);
        }
        if (I != -1 && i10 != -1 && I != i10) {
            if (Math.abs(androidx.camera.core.impl.utils.d.c(i10) - androidx.camera.core.impl.utils.d.c(I)) % 180 == 90 && (S = imageOutputConfig.S((Size) null)) != null) {
                ((ImageOutputConfig.a) aVar).n(new Size(S.getHeight(), S.getWidth()));
            }
        }
    }
}
