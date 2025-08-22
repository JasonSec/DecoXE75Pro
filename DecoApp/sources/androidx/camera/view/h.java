package androidx.camera.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.l3;
import androidx.camera.core.m;
import androidx.camera.lifecycle.g;
import androidx.lifecycle.x;

@RequiresApi(21)
public final class h extends CameraController {
    private static final String W = "CamLifecycleController";
    @Nullable
    private x V;

    public h(@NonNull Context context) {
        super(context);
    }

    @SuppressLint({"MissingPermission"})
    @MainThread
    public void D0(@NonNull x xVar) {
        t.b();
        this.V = xVar;
        p0();
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.TESTS})
    public void E0() {
        g gVar = this.f5192q;
        if (gVar != null) {
            gVar.a();
            this.f5192q.w();
        }
    }

    @MainThread
    public void F0() {
        t.b();
        this.V = null;
        this.f5191p = null;
        g gVar = this.f5192q;
        if (gVar != null) {
            gVar.a();
        }
    }

    /* access modifiers changed from: package-private */
    @RequiresPermission("android.permission.CAMERA")
    @Nullable
    public m o0() {
        String str;
        if (this.V == null) {
            str = "Lifecycle is not set.";
        } else if (this.f5192q == null) {
            str = "CameraProvider is not ready.";
        } else {
            l3 h10 = h();
            if (h10 == null) {
                return null;
            }
            return this.f5192q.j(this.V, this.f5176a, h10);
        }
        Log.d(W, str);
        return null;
    }
}
