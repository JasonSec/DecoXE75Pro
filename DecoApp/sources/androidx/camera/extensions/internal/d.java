package androidx.camera.extensions.internal;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.a;
import androidx.camera.core.impl.c1;
import androidx.camera.core.impl.l0;
import androidx.camera.core.m1;
import androidx.camera.extensions.impl.PreviewExtenderImpl;
import androidx.camera.extensions.impl.RequestUpdateProcessorImpl;
import androidx.core.util.r;

@RequiresApi(21)
public final class d implements c1, n {

    /* renamed from: a  reason: collision with root package name */
    private final PreviewExtenderImpl f5019a;

    /* renamed from: b  reason: collision with root package name */
    private final RequestUpdateProcessorImpl f5020b;

    /* renamed from: c  reason: collision with root package name */
    private h f5021c = new h();

    public d(@NonNull PreviewExtenderImpl previewExtenderImpl) {
        r.b(previewExtenderImpl.getProcessorType() == PreviewExtenderImpl.ProcessorType.PROCESSOR_TYPE_REQUEST_UPDATE_ONLY, "AdaptingRequestUpdateProcess can only adapt extender with PROCESSOR_TYPE_REQUEST_UPDATE_ONLY ProcessorType.");
        this.f5019a = previewExtenderImpl;
        this.f5020b = previewExtenderImpl.getProcessor();
    }

    public boolean a(@NonNull m1 m1Var) {
        boolean z10 = false;
        if (!this.f5021c.c()) {
            return false;
        }
        try {
            CaptureResult b10 = a.b(androidx.camera.core.impl.r.a(m1Var));
            if ((b10 instanceof TotalCaptureResult) && this.f5020b.process((TotalCaptureResult) b10) != null) {
                z10 = true;
            }
            return z10;
        } finally {
            this.f5021c.a();
        }
    }

    @Nullable
    public l0 b() {
        if (!this.f5021c.c()) {
            return null;
        }
        try {
            return new b(this.f5019a.getCaptureStage());
        } finally {
            this.f5021c.a();
        }
    }

    public void close() {
        this.f5021c.b();
    }
}
