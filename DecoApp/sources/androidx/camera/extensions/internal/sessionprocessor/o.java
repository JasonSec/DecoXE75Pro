package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.j;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.e2;
import androidx.camera.core.impl.x1;
import androidx.camera.core.y1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
abstract class o implements d2 {

    /* renamed from: g  reason: collision with root package name */
    private static final String f5114g = "SessionProcessorBase";
    @GuardedBy("mLock")
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private Map<Integer, ImageReader> f5115a = new HashMap();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private Map<Integer, e> f5116b = new HashMap();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private HandlerThread f5117c;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private List<DeferrableSurface> f5118d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final Object f5119e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private String f5120f;

    private static class a implements k {

        /* renamed from: a  reason: collision with root package name */
        private int f5121a = 1;

        /* renamed from: b  reason: collision with root package name */
        private Image f5122b;

        /* renamed from: c  reason: collision with root package name */
        private final Object f5123c = new Object();

        a(@NonNull Image image) {
            this.f5122b = image;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0016, code lost:
            return true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean decrement() {
            /*
                r3 = this;
                java.lang.Object r0 = r3.f5123c
                monitor-enter(r0)
                int r1 = r3.f5121a     // Catch:{ all -> 0x0017 }
                if (r1 > 0) goto L_0x000a
                monitor-exit(r0)     // Catch:{ all -> 0x0017 }
                r0 = 0
                return r0
            L_0x000a:
                r2 = 1
                int r1 = r1 - r2
                r3.f5121a = r1     // Catch:{ all -> 0x0017 }
                if (r1 > 0) goto L_0x0015
                android.media.Image r1 = r3.f5122b     // Catch:{ all -> 0x0017 }
                r1.close()     // Catch:{ all -> 0x0017 }
            L_0x0015:
                monitor-exit(r0)     // Catch:{ all -> 0x0017 }
                return r2
            L_0x0017:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0017 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.sessionprocessor.o.a.decrement():boolean");
        }

        @Nullable
        public Image get() {
            return this.f5122b;
        }

        public boolean increment() {
            synchronized (this.f5123c) {
                int i10 = this.f5121a;
                if (i10 <= 0) {
                    return false;
                }
                this.f5121a = i10 + 1;
                return true;
            }
        }
    }

    o() {
    }

    @NonNull
    private static e2 l(@NonNull e eVar, Map<Integer, ImageReader> map) {
        if (eVar instanceof p) {
            return new e2(((p) eVar).e(), eVar.getId());
        }
        if (eVar instanceof j) {
            j jVar = (j) eVar;
            ImageReader newInstance = ImageReader.newInstance(jVar.g().getWidth(), jVar.g().getHeight(), jVar.e(), jVar.f());
            map.put(Integer.valueOf(eVar.getId()), newInstance);
            e2 e2Var = new e2(newInstance.getSurface(), eVar.getId());
            e2Var.i().addListener(new m(newInstance), androidx.camera.core.impl.utils.executor.a.a());
            return e2Var;
        } else if (eVar instanceof l) {
            throw new UnsupportedOperationException("MultiResolutionImageReader not supported yet");
        } else {
            throw new UnsupportedOperationException("Unsupported Camera2OutputConfig:" + eVar);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void p(i iVar, int i10, String str, ImageReader imageReader) {
        try {
            Image acquireNextImage = imageReader.acquireNextImage();
            i iVar2 = iVar;
            int i11 = i10;
            iVar2.a(i11, acquireNextImage.getTimestamp(), new a(acquireNextImage), str);
        } catch (IllegalStateException e10) {
            y1.d(f5114g, "Failed to acquire next image.", e10);
        }
    }

    @NonNull
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public final SessionConfig c(@NonNull CameraInfo cameraInfo, @NonNull x1 x1Var, @NonNull x1 x1Var2, @Nullable x1 x1Var3) {
        j b10 = j.b(cameraInfo);
        g n10 = n(b10.e(), b10.d(), x1Var, x1Var2, x1Var3);
        SessionConfig.b bVar = new SessionConfig.b();
        synchronized (this.f5119e) {
            for (e next : n10.c()) {
                e2 l10 = l(next, this.f5115a);
                this.f5118d.add(l10);
                this.f5116b.put(Integer.valueOf(next.getId()), next);
                SessionConfig.e.a e10 = SessionConfig.e.a(l10).b(next.b()).e(next.a());
                List<e> c10 = next.c();
                if (c10 != null && !c10.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (e next2 : c10) {
                        this.f5116b.put(Integer.valueOf(next2.getId()), next2);
                        arrayList.add(l(next2, this.f5115a));
                    }
                    e10.c(arrayList);
                }
                bVar.j(e10.a());
            }
        }
        b.a aVar = new b.a();
        for (CaptureRequest.Key next3 : n10.b().keySet()) {
            aVar.h(next3, n10.b().get(next3));
        }
        bVar.u(aVar.c());
        bVar.w(n10.a());
        HandlerThread handlerThread = new HandlerThread("CameraX-extensions_image_reader");
        this.f5117c = handlerThread;
        handlerThread.start();
        this.f5120f = b10.e();
        y1.a(f5114g, "initSession: cameraId=" + this.f5120f);
        return bVar.o();
    }

    public final void f() {
        y1.c(f5114g, "deInitSession: cameraId=" + this.f5120f);
        m();
        synchronized (this.f5119e) {
            for (DeferrableSurface c10 : this.f5118d) {
                c10.c();
            }
            this.f5118d.clear();
            this.f5115a.clear();
            this.f5116b.clear();
        }
        HandlerThread handlerThread = this.f5117c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f5117c = null;
        }
    }

    /* access modifiers changed from: protected */
    public abstract void m();

    /* access modifiers changed from: protected */
    @NonNull
    public abstract g n(@NonNull String str, @NonNull Map<String, CameraCharacteristics> map, @NonNull x1 x1Var, @NonNull x1 x1Var2, @Nullable x1 x1Var3);

    /* access modifiers changed from: protected */
    public void q(int i10, @NonNull i iVar) {
        ImageReader imageReader;
        String b10;
        synchronized (this.f5119e) {
            imageReader = this.f5115a.get(Integer.valueOf(i10));
            e eVar = this.f5116b.get(Integer.valueOf(i10));
            b10 = eVar == null ? null : eVar.b();
        }
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(new n(iVar, i10, b10), new Handler(this.f5117c.getLooper()));
        }
    }
}
