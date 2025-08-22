package androidx.camera.core.impl;

import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;

@RequiresApi(21)
public interface d1 extends b2 {

    /* renamed from: h  reason: collision with root package name */
    public static final Config.a<Integer> f4204h = Config.a.a("camerax.core.imageInput.inputFormat", Integer.TYPE);

    int o() {
        return ((Integer) c(f4204h)).intValue();
    }
}
