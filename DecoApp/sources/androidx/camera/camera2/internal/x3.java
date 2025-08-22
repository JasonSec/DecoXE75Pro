package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.a;
import androidx.camera.camera2.internal.k3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequiresApi(21)
final class x3 extends k3.a {

    /* renamed from: a  reason: collision with root package name */
    private final List<k3.a> f3498a;

    @RequiresApi(21)
    static class a extends k3.a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f3499a;

        a(@NonNull CameraCaptureSession.StateCallback stateCallback) {
            this.f3499a = stateCallback;
        }

        a(@NonNull List<CameraCaptureSession.StateCallback> list) {
            this(r1.a(list));
        }

        /* access modifiers changed from: package-private */
        public void A(@NonNull k3 k3Var) {
        }

        @RequiresApi(api = 23)
        public void B(@NonNull k3 k3Var, @NonNull Surface surface) {
            a.b.a(this.f3499a, k3Var.s().e(), surface);
        }

        public void u(@NonNull k3 k3Var) {
            this.f3499a.onActive(k3Var.s().e());
        }

        @RequiresApi(api = 26)
        public void v(@NonNull k3 k3Var) {
            a.d.b(this.f3499a, k3Var.s().e());
        }

        public void w(@NonNull k3 k3Var) {
            this.f3499a.onClosed(k3Var.s().e());
        }

        public void x(@NonNull k3 k3Var) {
            this.f3499a.onConfigureFailed(k3Var.s().e());
        }

        public void y(@NonNull k3 k3Var) {
            this.f3499a.onConfigured(k3Var.s().e());
        }

        public void z(@NonNull k3 k3Var) {
            this.f3499a.onReady(k3Var.s().e());
        }
    }

    x3(@NonNull List<k3.a> list) {
        ArrayList arrayList = new ArrayList();
        this.f3498a = arrayList;
        arrayList.addAll(list);
    }

    @NonNull
    static k3.a C(@NonNull k3.a... aVarArr) {
        return new x3(Arrays.asList(aVarArr));
    }

    /* access modifiers changed from: package-private */
    public void A(@NonNull k3 k3Var) {
        for (k3.a A : this.f3498a) {
            A.A(k3Var);
        }
    }

    @RequiresApi(api = 23)
    public void B(@NonNull k3 k3Var, @NonNull Surface surface) {
        for (k3.a B : this.f3498a) {
            B.B(k3Var, surface);
        }
    }

    public void u(@NonNull k3 k3Var) {
        for (k3.a u10 : this.f3498a) {
            u10.u(k3Var);
        }
    }

    @RequiresApi(api = 26)
    public void v(@NonNull k3 k3Var) {
        for (k3.a v10 : this.f3498a) {
            v10.v(k3Var);
        }
    }

    public void w(@NonNull k3 k3Var) {
        for (k3.a w10 : this.f3498a) {
            w10.w(k3Var);
        }
    }

    public void x(@NonNull k3 k3Var) {
        for (k3.a x10 : this.f3498a) {
            x10.x(k3Var);
        }
    }

    public void y(@NonNull k3 k3Var) {
        for (k3.a y10 : this.f3498a) {
            y10.y(k3Var);
        }
    }

    public void z(@NonNull k3 k3Var) {
        for (k3.a z10 : this.f3498a) {
            z10.z(k3Var);
        }
    }
}
