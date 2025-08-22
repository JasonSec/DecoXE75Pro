package androidx.camera.core.internal.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.r;
import androidx.camera.core.internal.utils.b;
import androidx.camera.core.m1;
import androidx.camera.core.q1;

@RequiresApi(21)
public final class f extends a<q1> {
    public f(int i10, @NonNull b.a<q1> aVar) {
        super(i10, aVar);
    }

    private boolean e(@NonNull m1 m1Var) {
        q a10 = r.a(m1Var);
        return (a10.f() == CameraCaptureMetaData.AfState.LOCKED_FOCUSED || a10.f() == CameraCaptureMetaData.AfState.PASSIVE_FOCUSED) && a10.i() == CameraCaptureMetaData.AeState.CONVERGED && a10.g() == CameraCaptureMetaData.AwbState.CONVERGED;
    }

    /* renamed from: d */
    public void c(@NonNull q1 q1Var) {
        if (e(q1Var.e3())) {
            super.c(q1Var);
        } else {
            this.f4597d.a(q1Var);
        }
    }
}
