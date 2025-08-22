package androidx.camera.view;

import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.d;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.y1;
import androidx.camera.view.PreviewView;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.lifecycle.f0;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
final class l implements u1.a<CameraInternal.State> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f5291g = "StreamStateObserver";

    /* renamed from: a  reason: collision with root package name */
    private final b0 f5292a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<PreviewView.StreamState> f5293b;
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    private PreviewView.StreamState f5294c;

    /* renamed from: d  reason: collision with root package name */
    private final s f5295d;

    /* renamed from: e  reason: collision with root package name */
    e3.a<Void> f5296e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f5297f = false;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f5298a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CameraInfo f5299b;

        a(List list, CameraInfo cameraInfo) {
            this.f5298a = list;
            this.f5299b = cameraInfo;
        }

        public void a(@NonNull Throwable th2) {
            l.this.f5296e = null;
            if (!this.f5298a.isEmpty()) {
                for (o l10 : this.f5298a) {
                    ((b0) this.f5299b).l(l10);
                }
                this.f5298a.clear();
            }
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
            l.this.f5296e = null;
        }
    }

    class b extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f5301a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CameraInfo f5302b;

        b(CallbackToFutureAdapter.a aVar, CameraInfo cameraInfo) {
            this.f5301a = aVar;
            this.f5302b = cameraInfo;
        }

        public void b(@NonNull q qVar) {
            this.f5301a.c(null);
            ((b0) this.f5302b).l(this);
        }
    }

    l(b0 b0Var, f0<PreviewView.StreamState> f0Var, s sVar) {
        this.f5292a = b0Var;
        this.f5293b = f0Var;
        this.f5295d = sVar;
        synchronized (this) {
            this.f5294c = f0Var.f();
        }
    }

    private void e() {
        e3.a<Void> aVar = this.f5296e;
        if (aVar != null) {
            aVar.cancel(false);
            this.f5296e = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3.a g(Void voidR) throws Exception {
        return this.f5295d.k();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void h(Void voidR) {
        l(PreviewView.StreamState.STREAMING);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object i(CameraInfo cameraInfo, List list, CallbackToFutureAdapter.a aVar) throws Exception {
        b bVar = new b(aVar, cameraInfo);
        list.add(bVar);
        ((b0) cameraInfo).c(androidx.camera.core.impl.utils.executor.a.a(), bVar);
        return "waitForCaptureResult";
    }

    @MainThread
    private void k(CameraInfo cameraInfo) {
        l(PreviewView.StreamState.IDLE);
        ArrayList arrayList = new ArrayList();
        d<T> e10 = d.b(m(cameraInfo, arrayList)).f(new i(this), androidx.camera.core.impl.utils.executor.a.a()).e(new j(this), androidx.camera.core.impl.utils.executor.a.a());
        this.f5296e = e10;
        f.b(e10, new a(arrayList, cameraInfo), androidx.camera.core.impl.utils.executor.a.a());
    }

    private e3.a<Void> m(CameraInfo cameraInfo, List<o> list) {
        return CallbackToFutureAdapter.a(new k(this, cameraInfo, list));
    }

    /* access modifiers changed from: package-private */
    public void f() {
        e();
    }

    @MainThread
    /* renamed from: j */
    public void a(@Nullable CameraInternal.State state) {
        if (state == CameraInternal.State.CLOSING || state == CameraInternal.State.CLOSED || state == CameraInternal.State.RELEASING || state == CameraInternal.State.RELEASED) {
            l(PreviewView.StreamState.IDLE);
            if (this.f5297f) {
                this.f5297f = false;
                e();
            }
        } else if ((state == CameraInternal.State.OPENING || state == CameraInternal.State.OPEN || state == CameraInternal.State.PENDING_OPEN) && !this.f5297f) {
            k(this.f5292a);
            this.f5297f = true;
        }
    }

    /* access modifiers changed from: package-private */
    public void l(PreviewView.StreamState streamState) {
        synchronized (this) {
            if (!this.f5294c.equals(streamState)) {
                this.f5294c = streamState;
                y1.a(f5291g, "Update Preview stream state to " + streamState);
                this.f5293b.n(streamState);
            }
        }
    }

    @MainThread
    public void onError(@NonNull Throwable th2) {
        f();
        l(PreviewView.StreamState.IDLE);
    }
}
