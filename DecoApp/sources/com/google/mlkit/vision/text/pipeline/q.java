package com.google.mlkit.vision.text.pipeline;

import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;

public abstract class q {
    static q c(int i10, RemoteException remoteException) {
        return new d(i10, zbkk.zbe(remoteException));
    }

    public static q d() {
        return new d(0, zbkk.zbd());
    }

    public abstract int a();

    public abstract zbkk b();

    public final boolean e() {
        return !b().zbc();
    }
}
