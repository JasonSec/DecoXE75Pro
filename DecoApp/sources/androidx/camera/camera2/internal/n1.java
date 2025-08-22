package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.CaptureSession;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.c2;
import androidx.camera.core.impl.e2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.o;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

@RequiresApi(21)
public class n1 implements c2 {

    /* renamed from: e  reason: collision with root package name */
    private static final String f3306e = "Camera2RequestProcessor";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CaptureSession f3307a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<e2> f3308b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f3309c = false;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private volatile SessionConfig f3310d;

    private class a extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        private final c2.a f3311a;

        /* renamed from: b  reason: collision with root package name */
        private final c2.b f3312b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f3313c;

        a(@NonNull c2.b bVar, @NonNull c2.a aVar, boolean z10) {
            this.f3311a = aVar;
            this.f3312b = bVar;
            this.f3313c = z10;
        }

        public void onCaptureBufferLost(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull Surface surface, long j10) {
            this.f3311a.d(this.f3312b, j10, n1.this.h(surface));
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            this.f3311a.c(this.f3312b, new i(totalCaptureResult));
        }

        public void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
            this.f3311a.f(this.f3312b, new h(CameraCaptureFailure.Reason.ERROR, captureFailure));
        }

        public void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
            this.f3311a.g(this.f3312b, new i(captureResult));
        }

        public void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
            if (this.f3313c) {
                this.f3311a.a(i10);
            }
        }

        public void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            if (this.f3313c) {
                this.f3311a.b(i10, j10);
            }
        }

        public void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
            this.f3311a.e(this.f3312b, j11, j10);
        }
    }

    public n1(@NonNull CaptureSession captureSession, @NonNull List<e2> list) {
        boolean z10 = false;
        z10 = captureSession.f2879l == CaptureSession.State.OPENED ? true : z10;
        r.b(z10, "CaptureSession state must be OPENED. Current state:" + captureSession.f2879l);
        this.f3307a = captureSession;
        this.f3308b = Collections.unmodifiableList(new ArrayList(list));
    }

    private boolean f(@NonNull List<c2.b> list) {
        for (c2.b j10 : list) {
            if (!j(j10)) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    private DeferrableSurface i(int i10) {
        for (e2 next : this.f3308b) {
            if (next.q() == i10) {
                return next;
            }
        }
        return null;
    }

    private boolean j(@NonNull c2.b bVar) {
        String str;
        if (bVar.b().isEmpty()) {
            str = "Unable to submit the RequestProcessor.Request: empty targetOutputConfigIds";
        } else {
            for (Integer next : bVar.b()) {
                if (i(next.intValue()) == null) {
                    str = "Unable to submit the RequestProcessor.Request: targetOutputConfigId(" + next + ") is not a valid id";
                }
            }
            return true;
        }
        y1.c(f3306e, str);
        return false;
    }

    public int a(@NonNull c2.b bVar, @NonNull c2.a aVar) {
        if (this.f3309c || !j(bVar)) {
            return -1;
        }
        SessionConfig.b bVar2 = new SessionConfig.b();
        bVar2.w(bVar.a());
        bVar2.u(bVar.getParameters());
        bVar2.e(y1.d(new a(bVar, aVar, true)));
        if (this.f3310d != null) {
            for (o e10 : this.f3310d.g()) {
                bVar2.e(e10);
            }
            j2 f10 = this.f3310d.h().f();
            for (String next : f10.e()) {
                bVar2.n(next, f10.d(next));
            }
        }
        for (Integer intValue : bVar.b()) {
            bVar2.m(i(intValue.intValue()));
        }
        return this.f3307a.s(bVar2.o());
    }

    public void b() {
        if (!this.f3309c) {
            this.f3307a.z();
        }
    }

    public void c() {
        if (!this.f3309c) {
            this.f3307a.k();
        }
    }

    public int d(@NonNull List<c2.b> list, @NonNull c2.a aVar) {
        if (this.f3309c || !f(list)) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        for (c2.b next : list) {
            j0.a aVar2 = new j0.a();
            aVar2.u(next.a());
            aVar2.t(next.getParameters());
            aVar2.c(y1.d(new a(next, aVar, z10)));
            for (Integer intValue : next.b()) {
                aVar2.f(i(intValue.intValue()));
            }
            arrayList.add(aVar2.h());
            z10 = false;
        }
        return this.f3307a.q(arrayList);
    }

    public int e(@NonNull c2.b bVar, @NonNull c2.a aVar) {
        return d(Arrays.asList(new c2.b[]{bVar}), aVar);
    }

    public void g() {
        this.f3309c = true;
    }

    /* access modifiers changed from: package-private */
    public int h(@NonNull Surface surface) {
        for (e2 next : this.f3308b) {
            try {
                if (next.h().get() == surface) {
                    return next.q();
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return -1;
    }

    public void k(@Nullable SessionConfig sessionConfig) {
        this.f3310d = sessionConfig;
    }
}
