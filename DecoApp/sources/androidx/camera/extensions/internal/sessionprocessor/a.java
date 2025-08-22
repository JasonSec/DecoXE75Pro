package androidx.camera.extensions.internal.sessionprocessor;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.c2;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.x1;
import androidx.camera.extensions.impl.advanced.Camera2OutputConfigImpl;
import androidx.camera.extensions.impl.advanced.Camera2SessionConfigImpl;
import androidx.camera.extensions.impl.advanced.ImageProcessorImpl;
import androidx.camera.extensions.impl.advanced.ImageReferenceImpl;
import androidx.camera.extensions.impl.advanced.OutputSurfaceImpl;
import androidx.camera.extensions.impl.advanced.RequestProcessorImpl;
import androidx.camera.extensions.impl.advanced.SessionProcessorImpl;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
public class a extends o {

    /* renamed from: h  reason: collision with root package name */
    private final SessionProcessorImpl f5073h;

    /* renamed from: i  reason: collision with root package name */
    private final Context f5074i;

    /* renamed from: androidx.camera.extensions.internal.sessionprocessor.a$a  reason: collision with other inner class name */
    private static class C0037a implements c2.a {

        /* renamed from: a  reason: collision with root package name */
        private final RequestProcessorImpl.Callback f5075a;

        C0037a(RequestProcessorImpl.Callback callback) {
            this.f5075a = callback;
        }

        private RequestProcessorImpl.Request h(c2.b bVar) {
            r.a(bVar instanceof e);
            return ((e) bVar).c();
        }

        public void a(int i10) {
            this.f5075a.onCaptureSequenceAborted(i10);
        }

        public void b(int i10, long j10) {
            this.f5075a.onCaptureSequenceCompleted(i10, j10);
        }

        public void c(@NonNull c2.b bVar, @Nullable q qVar) {
            CaptureResult b10 = androidx.camera.camera2.impl.a.b(qVar);
            r.b(b10 instanceof TotalCaptureResult, "CaptureResult in cameraCaptureResult is not a TotalCaptureResult");
            this.f5075a.onCaptureCompleted(h(bVar), (TotalCaptureResult) b10);
        }

        public void d(@NonNull c2.b bVar, long j10, int i10) {
            this.f5075a.onCaptureBufferLost(h(bVar), j10, i10);
        }

        public void e(@NonNull c2.b bVar, long j10, long j11) {
            this.f5075a.onCaptureStarted(h(bVar), j10, j11);
        }

        public void f(@NonNull c2.b bVar, @Nullable CameraCaptureFailure cameraCaptureFailure) {
            CaptureFailure a10 = androidx.camera.camera2.impl.a.a(cameraCaptureFailure);
            r.b(a10 != null, "CameraCaptureFailure does not contain CaptureFailure.");
            this.f5075a.onCaptureFailed(h(bVar), a10);
        }

        public void g(@NonNull c2.b bVar, @NonNull q qVar) {
            CaptureResult b10 = androidx.camera.camera2.impl.a.b(qVar);
            r.b(b10 != null, "Cannot get CaptureResult from the cameraCaptureResult ");
            this.f5075a.onCaptureProgressed(h(bVar), b10);
        }
    }

    private static class b implements i {

        /* renamed from: a  reason: collision with root package name */
        private final ImageProcessorImpl f5076a;

        b(ImageProcessorImpl imageProcessorImpl) {
            this.f5076a = imageProcessorImpl;
        }

        public void a(int i10, long j10, @NonNull k kVar, @Nullable String str) {
            this.f5076a.onNextImageAvailable(i10, j10, new c(kVar), str);
        }
    }

    private static class c implements ImageReferenceImpl {

        /* renamed from: a  reason: collision with root package name */
        private final k f5077a;

        c(k kVar) {
            this.f5077a = kVar;
        }

        public boolean a() {
            return this.f5077a.decrement();
        }

        @Nullable
        public Image b() {
            return this.f5077a.get();
        }

        public boolean c() {
            return this.f5077a.increment();
        }
    }

    private static class d implements OutputSurfaceImpl {

        /* renamed from: a  reason: collision with root package name */
        private final x1 f5078a;

        d(x1 x1Var) {
            this.f5078a = x1Var;
        }

        public int a() {
            return this.f5078a.b();
        }

        @NonNull
        public Size b() {
            return this.f5078a.c();
        }

        @NonNull
        public Surface c() {
            return this.f5078a.d();
        }
    }

    private static class e implements c2.b {

        /* renamed from: a  reason: collision with root package name */
        private final RequestProcessorImpl.Request f5079a;

        /* renamed from: b  reason: collision with root package name */
        private final List<Integer> f5080b;

        /* renamed from: c  reason: collision with root package name */
        private final Config f5081c;

        /* renamed from: d  reason: collision with root package name */
        private final int f5082d;

        @OptIn(markerClass = {ExperimentalCamera2Interop.class})
        e(@NonNull RequestProcessorImpl.Request request) {
            this.f5079a = request;
            ArrayList arrayList = new ArrayList();
            for (Integer add : request.getTargetOutputConfigIds()) {
                arrayList.add(add);
            }
            this.f5080b = arrayList;
            b.a aVar = new b.a();
            for (CaptureRequest.Key key : request.getParameters().keySet()) {
                aVar.h(key, request.getParameters().get(key));
            }
            this.f5081c = aVar.c();
            this.f5082d = request.getTemplateId().intValue();
        }

        public int a() {
            return this.f5082d;
        }

        @NonNull
        public List<Integer> b() {
            return this.f5080b;
        }

        @Nullable
        public RequestProcessorImpl.Request c() {
            return this.f5079a;
        }

        @NonNull
        public Config getParameters() {
            return this.f5081c;
        }
    }

    private class f implements RequestProcessorImpl {

        /* renamed from: a  reason: collision with root package name */
        private final c2 f5083a;

        f(@NonNull c2 c2Var) {
            this.f5083a = c2Var;
        }

        public void a() {
            this.f5083a.c();
        }

        public void b(int i10, @NonNull ImageProcessorImpl imageProcessorImpl) {
            a.this.q(i10, new b(imageProcessorImpl));
        }

        public int c(@NonNull RequestProcessorImpl.Request request, @NonNull RequestProcessorImpl.Callback callback) {
            return this.f5083a.a(new e(request), new C0037a(callback));
        }

        public void d() {
            this.f5083a.b();
        }

        public int e(@NonNull RequestProcessorImpl.Request request, @NonNull RequestProcessorImpl.Callback callback) {
            return this.f5083a.e(new e(request), new C0037a(callback));
        }

        public int f(@NonNull List<RequestProcessorImpl.Request> list, @NonNull RequestProcessorImpl.Callback callback) {
            ArrayList arrayList = new ArrayList();
            for (RequestProcessorImpl.Request eVar : list) {
                arrayList.add(new e(eVar));
            }
            return this.f5083a.d(arrayList, new C0037a(callback));
        }
    }

    private static class g implements SessionProcessorImpl.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        private final d2.a f5085a;

        g(@NonNull d2.a aVar) {
            this.f5085a = aVar;
        }

        public void a(long j10, int i10, Map<CaptureResult.Key, Object> map) {
            this.f5085a.f(j10, i10, map);
        }

        public void b(int i10) {
            this.f5085a.c(i10);
        }

        public void c(int i10) {
            this.f5085a.e(i10);
        }

        public void d(int i10) {
            this.f5085a.a(i10);
        }

        public void e(int i10) {
            this.f5085a.b(i10);
        }

        public void f(int i10, long j10) {
            this.f5085a.d(i10, j10);
        }
    }

    public a(@NonNull SessionProcessorImpl sessionProcessorImpl, @NonNull Context context) {
        this.f5073h = sessionProcessorImpl;
        this.f5074i = context;
    }

    private g r(@NonNull Camera2SessionConfigImpl camera2SessionConfigImpl) {
        h hVar = new h();
        for (Camera2OutputConfigImpl a10 : camera2SessionConfigImpl.getOutputConfigs()) {
            hVar.a(f.a(a10));
        }
        for (CaptureRequest.Key key : camera2SessionConfigImpl.getSessionParameters().keySet()) {
            hVar.b(key, camera2SessionConfigImpl.getSessionParameters().get(key));
        }
        hVar.g(camera2SessionConfigImpl.getSessionTemplateId());
        return hVar.c();
    }

    public void a(@NonNull c2 c2Var) {
        this.f5073h.onCaptureSessionStart(new f(c2Var));
    }

    public void b() {
        this.f5073h.stopRepeating();
    }

    public void d(int i10) {
        this.f5073h.abortCapture(i10);
    }

    public void e() {
        this.f5073h.onCaptureSessionEnd();
    }

    public int g(@NonNull d2.a aVar) {
        return this.f5073h.startRepeating(new g(aVar));
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void h(@NonNull Config config) {
        HashMap hashMap = new HashMap();
        m g10 = m.a.i(config).c();
        for (Config.a next : g10.g()) {
            hashMap.put((CaptureRequest.Key) next.d(), g10.c(next));
        }
        this.f5073h.setParameters(hashMap);
    }

    public int i(@NonNull d2.a aVar) {
        return this.f5073h.startCapture(new g(aVar));
    }

    /* access modifiers changed from: protected */
    public void m() {
        this.f5073h.deInitSession();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public g n(@NonNull String str, @NonNull Map<String, CameraCharacteristics> map, @NonNull x1 x1Var, @NonNull x1 x1Var2, @Nullable x1 x1Var3) {
        return r(this.f5073h.initSession(str, map, this.f5074i, new d(x1Var), new d(x1Var2), x1Var3 == null ? null : new d(x1Var3)));
    }
}
