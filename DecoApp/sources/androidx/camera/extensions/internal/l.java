package androidx.camera.extensions.internal;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.impl.c;
import androidx.camera.camera2.impl.d;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import androidx.camera.core.i2;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.y1;
import androidx.camera.extensions.impl.CaptureStageImpl;
import androidx.camera.extensions.impl.PreviewExtenderImpl;

@RequiresApi(21)
public class l implements m0<y1> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f5056d = "PreviewConfigProvider";

    /* renamed from: e  reason: collision with root package name */
    static final Config.a<Integer> f5057e = Config.a.a("camerax.extensions.previewConfigProvider.mode", Integer.class);

    /* renamed from: a  reason: collision with root package name */
    private final m f5058a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f5059b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5060c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5061a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.extensions.impl.PreviewExtenderImpl$ProcessorType[] r0 = androidx.camera.extensions.impl.PreviewExtenderImpl.ProcessorType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5061a = r0
                androidx.camera.extensions.impl.PreviewExtenderImpl$ProcessorType r1 = androidx.camera.extensions.impl.PreviewExtenderImpl.ProcessorType.PROCESSOR_TYPE_REQUEST_UPDATE_ONLY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5061a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.extensions.impl.PreviewExtenderImpl$ProcessorType r1 = androidx.camera.extensions.impl.PreviewExtenderImpl.ProcessorType.PROCESSOR_TYPE_IMAGE_PROCESSOR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.l.a.<clinit>():void");
        }
    }

    private static class b extends c implements UseCase.b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final PreviewExtenderImpl f5062a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Context f5063b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final n f5064c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        CameraInfo f5065d;
        @GuardedBy("mLock")

        /* renamed from: e  reason: collision with root package name */
        final Object f5066e = new Object();

        b(@NonNull PreviewExtenderImpl previewExtenderImpl, @NonNull Context context, @Nullable n nVar) {
            this.f5062a = previewExtenderImpl;
            this.f5063b = context;
            this.f5064c = nVar;
        }

        public void a(@NonNull CameraInfo cameraInfo) {
            synchronized (this.f5066e) {
                this.f5065d = cameraInfo;
            }
        }

        public void b() {
            synchronized (this.f5066e) {
                n nVar = this.f5064c;
                if (nVar != null) {
                    nVar.close();
                }
            }
        }

        public void d() {
            synchronized (this.f5066e) {
                androidx.camera.core.y1.a(l.f5056d, "Preview onDeInit");
                n nVar = this.f5064c;
                if (nVar != null) {
                    nVar.f();
                }
                this.f5062a.onDeInit();
            }
        }

        @Nullable
        public j0 e() {
            synchronized (this.f5066e) {
                androidx.camera.core.y1.a(l.f5056d, "Preview onDisableSession");
                CaptureStageImpl onDisableSession = this.f5062a.onDisableSession();
                if (onDisableSession == null) {
                    return null;
                }
                j0 a10 = new b(onDisableSession).a();
                return a10;
            }
        }

        @Nullable
        public j0 f() {
            synchronized (this.f5066e) {
                androidx.camera.core.y1.a(l.f5056d, "Preview onEnableSession");
                CaptureStageImpl onEnableSession = this.f5062a.onEnableSession();
                if (onEnableSession == null) {
                    return null;
                }
                j0 a10 = new b(onEnableSession).a();
                return a10;
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0050, code lost:
            return null;
         */
        @androidx.annotation.OptIn(markerClass = {androidx.camera.camera2.interop.ExperimentalCamera2Interop.class})
        @androidx.annotation.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public androidx.camera.core.impl.j0 g() {
            /*
                r5 = this;
                java.lang.Object r0 = r5.f5066e
                monitor-enter(r0)
                androidx.camera.core.CameraInfo r1 = r5.f5065d     // Catch:{ all -> 0x0052 }
                java.lang.String r2 = "PreviewConfigProvider was not attached."
                androidx.core.util.r.m(r1, r2)     // Catch:{ all -> 0x0052 }
                androidx.camera.core.CameraInfo r1 = r5.f5065d     // Catch:{ all -> 0x0052 }
                androidx.camera.camera2.interop.j r1 = androidx.camera.camera2.interop.j.b(r1)     // Catch:{ all -> 0x0052 }
                java.lang.String r1 = r1.e()     // Catch:{ all -> 0x0052 }
                androidx.camera.core.CameraInfo r2 = r5.f5065d     // Catch:{ all -> 0x0052 }
                android.hardware.camera2.CameraCharacteristics r2 = androidx.camera.camera2.interop.j.a(r2)     // Catch:{ all -> 0x0052 }
                java.lang.String r3 = "PreviewConfigProvider"
                java.lang.String r4 = "Preview onInit"
                androidx.camera.core.y1.a(r3, r4)     // Catch:{ all -> 0x0052 }
                androidx.camera.extensions.impl.PreviewExtenderImpl r3 = r5.f5062a     // Catch:{ all -> 0x0052 }
                android.content.Context r4 = r5.f5063b     // Catch:{ all -> 0x0052 }
                r3.onInit(r1, r2, r4)     // Catch:{ all -> 0x0052 }
                androidx.camera.extensions.internal.n r1 = r5.f5064c     // Catch:{ all -> 0x0052 }
                if (r1 == 0) goto L_0x002f
                r1.d()     // Catch:{ all -> 0x0052 }
            L_0x002f:
                androidx.camera.extensions.impl.PreviewExtenderImpl r1 = r5.f5062a     // Catch:{ all -> 0x0052 }
                androidx.camera.extensions.impl.CaptureStageImpl r1 = r1.onPresetSession()     // Catch:{ all -> 0x0052 }
                if (r1 == 0) goto L_0x004f
                int r2 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0052 }
                r3 = 28
                if (r2 < r3) goto L_0x0048
                androidx.camera.extensions.internal.b r2 = new androidx.camera.extensions.internal.b     // Catch:{ all -> 0x0052 }
                r2.<init>(r1)     // Catch:{ all -> 0x0052 }
                androidx.camera.core.impl.j0 r1 = r2.a()     // Catch:{ all -> 0x0052 }
                monitor-exit(r0)     // Catch:{ all -> 0x0052 }
                return r1
            L_0x0048:
                java.lang.String r1 = "PreviewConfigProvider"
                java.lang.String r2 = "The CaptureRequest parameters returned from onPresetSession() will be passed to the camera device as part of the capture session via SessionConfiguration#setSessionParameters(CaptureRequest) which only supported from API level 28!"
                androidx.camera.core.y1.p(r1, r2)     // Catch:{ all -> 0x0052 }
            L_0x004f:
                monitor-exit(r0)     // Catch:{ all -> 0x0052 }
                r0 = 0
                return r0
            L_0x0052:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0052 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.l.b.g():androidx.camera.core.impl.j0");
        }

        @Nullable
        public j0 h() {
            synchronized (this.f5066e) {
                CaptureStageImpl captureStage = this.f5062a.getCaptureStage();
                if (captureStage == null) {
                    return null;
                }
                j0 a10 = new b(captureStage).a();
                return a10;
            }
        }
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public l(int i10, @NonNull m mVar, @NonNull Context context) {
        this.f5060c = i10;
        this.f5058a = mVar;
        this.f5059b = context;
    }

    @NonNull
    /* renamed from: a */
    public y1 b() {
        i2.b bVar = new i2.b();
        c(bVar, this.f5060c, this.f5058a, this.f5059b);
        return bVar.p();
    }

    /* access modifiers changed from: package-private */
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void c(@NonNull i2.b bVar, int i10, @NonNull m mVar, @NonNull Context context) {
        b bVar2;
        b bVar3;
        if (mVar instanceof g) {
            PreviewExtenderImpl k10 = ((g) mVar).k();
            if (k10 != null) {
                int i11 = a.f5061a[k10.getProcessorType().ordinal()];
                if (i11 == 1) {
                    d dVar = new d(k10);
                    bVar.F(dVar);
                    bVar3 = new b(k10, context, dVar);
                } else if (i11 != 2) {
                    bVar2 = new b(k10, context, (n) null);
                    new b.C0029b(bVar).a(new d(bVar2));
                    bVar.d(bVar2);
                } else {
                    c cVar = new c(k10.getProcessor());
                    bVar.B(cVar);
                    bVar.G(true);
                    bVar3 = new b(k10, context, cVar);
                }
                bVar2 = bVar3;
                new b.C0029b(bVar).a(new d(bVar2));
                bVar.d(bVar2);
            } else {
                androidx.camera.core.y1.c(f5056d, "PreviewExtenderImpl is null!");
            }
        } else {
            bVar.G(true);
        }
        bVar.e().t(f5057e, Integer.valueOf(i10));
        bVar.r(mVar.b());
    }
}
