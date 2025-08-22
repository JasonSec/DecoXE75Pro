package androidx.camera.core.imagecapture;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.processing.s;
import androidx.camera.core.processing.t;
import androidx.camera.core.q1;
import androidx.camera.core.x1;
import androidx.camera.core.y2;

@RequiresApi(api = 21)
public class u implements s<t<q1>, q1> {
    @NonNull
    /* renamed from: a */
    public q1 apply(@NonNull t<q1> tVar) throws ImageCaptureException {
        q1 c10 = tVar.c();
        y2 y2Var = new y2(c10, tVar.h(), x1.f(c10.e3().b(), c10.e3().d(), tVar.f(), tVar.g()));
        y2Var.V0(tVar.b());
        return y2Var;
    }
}
