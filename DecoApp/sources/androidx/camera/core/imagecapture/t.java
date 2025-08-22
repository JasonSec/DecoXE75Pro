package androidx.camera.core.imagecapture;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.processing.s;
import androidx.camera.core.q1;
import androidx.camera.core.t1;
import androidx.camera.core.x2;
import java.util.Objects;

@RequiresApi(api = 21)
public class t implements s<androidx.camera.core.processing.t<byte[]>, androidx.camera.core.processing.t<q1>> {

    /* renamed from: a  reason: collision with root package name */
    private static final int f4118a = 2;

    @NonNull
    /* renamed from: a */
    public androidx.camera.core.processing.t<q1> apply(@NonNull androidx.camera.core.processing.t<byte[]> tVar) throws ImageCaptureException {
        x2 x2Var = new x2(t1.a(tVar.h().getWidth(), tVar.h().getHeight(), 256, 2));
        q1 e10 = ImageProcessingUtil.e(x2Var, tVar.c());
        x2Var.m();
        Objects.requireNonNull(e10);
        m d10 = tVar.d();
        Objects.requireNonNull(d10);
        return androidx.camera.core.processing.t.k(e10, d10, tVar.b(), tVar.f(), tVar.g(), tVar.a());
    }
}
