package androidx.camera.extensions.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.impl.c;
import androidx.camera.camera2.impl.d;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.j;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.l0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.y1;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import androidx.camera.extensions.impl.CaptureStageImpl;
import androidx.camera.extensions.impl.ImageCaptureExtenderImpl;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public class k implements m0<a1> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f5047d = "ImageCaptureConfigProvider";

    /* renamed from: e  reason: collision with root package name */
    static final Config.a<Integer> f5048e = Config.a.a("camerax.extensions.imageCaptureConfigProvider.mode", Integer.class);

    /* renamed from: a  reason: collision with root package name */
    private final m f5049a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f5050b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5051c;

    private static class a extends c implements UseCase.b, i0 {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ImageCaptureExtenderImpl f5052a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Context f5053b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private n f5054c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private volatile CameraInfo f5055d;

        a(@NonNull ImageCaptureExtenderImpl imageCaptureExtenderImpl, @NonNull Context context, @Nullable n nVar) {
            this.f5052a = imageCaptureExtenderImpl;
            this.f5053b = context;
            this.f5054c = nVar;
        }

        public void a(@NonNull CameraInfo cameraInfo) {
            this.f5055d = cameraInfo;
        }

        public void b() {
        }

        @Nullable
        public List<l0> c() {
            List<CaptureStageImpl> captureStages = this.f5052a.getCaptureStages();
            if (captureStages == null || captureStages.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (CaptureStageImpl bVar : captureStages) {
                arrayList.add(new b(bVar));
            }
            return arrayList;
        }

        public void d() {
            n nVar = this.f5054c;
            if (nVar != null) {
                nVar.f();
            }
            this.f5052a.onDeInit();
        }

        @Nullable
        public j0 e() {
            y1.a(k.f5047d, "ImageCapture onDisableSession");
            CaptureStageImpl onDisableSession = this.f5052a.onDisableSession();
            if (onDisableSession != null) {
                return new b(onDisableSession).a();
            }
            return null;
        }

        @Nullable
        public j0 f() {
            y1.a(k.f5047d, "ImageCapture onEnableSession");
            CaptureStageImpl onEnableSession = this.f5052a.onEnableSession();
            if (onEnableSession != null) {
                return new b(onEnableSession).a();
            }
            return null;
        }

        @OptIn(markerClass = {ExperimentalCamera2Interop.class})
        @Nullable
        public j0 g() {
            r.m(this.f5055d, "ImageCaptureConfigProvider was not attached.");
            String e10 = j.b(this.f5055d).e();
            CameraCharacteristics a10 = j.a(this.f5055d);
            y1.a(k.f5047d, "ImageCapture onInit");
            this.f5052a.onInit(e10, a10, this.f5053b);
            n nVar = this.f5054c;
            if (nVar != null) {
                nVar.d();
            }
            CaptureStageImpl onPresetSession = this.f5052a.onPresetSession();
            if (onPresetSession == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                return new b(onPresetSession).a();
            }
            y1.p(k.f5047d, "The CaptureRequest parameters returned from onPresetSession() will be passed to the camera device as part of the capture session via SessionConfiguration#setSessionParameters(CaptureRequest) which only supported from API level 28!");
            return null;
        }
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public k(int i10, @NonNull m mVar, @NonNull Context context) {
        this.f5051c = i10;
        this.f5049a = mVar;
        this.f5050b = context;
    }

    @NonNull
    /* renamed from: a */
    public a1 b() {
        ImageCapture.h hVar = new ImageCapture.h();
        c(hVar, this.f5051c, this.f5049a, this.f5050b);
        return hVar.p();
    }

    /* access modifiers changed from: package-private */
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void c(@NonNull ImageCapture.h hVar, int i10, @NonNull m mVar, @NonNull Context context) {
        a aVar;
        if (mVar instanceof g) {
            ImageCaptureExtenderImpl i11 = ((g) mVar).i();
            if (i11 != null) {
                CaptureProcessorImpl captureProcessor = i11.getCaptureProcessor();
                if (captureProcessor != null) {
                    aVar = new a(captureProcessor);
                    hVar.D(aVar);
                } else {
                    aVar = null;
                }
                if (i11.getMaxCaptureStage() > 0) {
                    hVar.M(i11.getMaxCaptureStage());
                }
                a aVar2 = new a(i11, context, aVar);
                new b.C0029b(hVar).a(new d(aVar2));
                hVar.d(aVar2);
                hVar.A(aVar2);
            } else {
                y1.c(f5047d, "ImageCaptureExtenderImpl is null!");
            }
        }
        hVar.e().t(f5048e, Integer.valueOf(i10));
        hVar.r(mVar.a());
    }
}
