package androidx.camera.camera2;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.m1;
import androidx.camera.camera2.internal.p1;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.v;
import androidx.camera.core.w;
import java.util.Set;
import q.a;
import q.b;
import q.c;

@RequiresApi(21)
public final class Camera2Config {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final class DefaultProvider implements w.b {
        @NonNull
        public w getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    private Camera2Config() {
    }

    @NonNull
    public static w c() {
        a aVar = new a();
        b bVar = new b();
        return new w.a().j(aVar).l(bVar).v(new c()).c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ v d(Context context, Object obj, Set set) throws InitializationException {
        try {
            return new m1(context, obj, set);
        } catch (CameraUnavailableException e10) {
            throw new InitializationException((Throwable) e10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ UseCaseConfigFactory e(Context context) throws InitializationException {
        return new p1(context);
    }
}
