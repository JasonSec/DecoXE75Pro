package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcq;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw;
import com.google.android.libraries.vision.visionkit.pipeline.a2;
import com.google.android.libraries.vision.visionkit.pipeline.d1;
import com.google.android.libraries.vision.visionkit.pipeline.e1;
import com.google.android.libraries.vision.visionkit.pipeline.g0;
import com.google.android.libraries.vision.visionkit.pipeline.h0;
import com.google.android.libraries.vision.visionkit.pipeline.z0;
import java.nio.ByteBuffer;

public class c implements z0, e1 {

    /* renamed from: a  reason: collision with root package name */
    private final h0 f16102a;

    /* renamed from: b  reason: collision with root package name */
    private final a f16103b;

    /* renamed from: c  reason: collision with root package name */
    private long f16104c;

    /* renamed from: d  reason: collision with root package name */
    private final long f16105d;

    /* renamed from: e  reason: collision with root package name */
    private final long f16106e;

    /* renamed from: f  reason: collision with root package name */
    private final long f16107f;

    /* renamed from: g  reason: collision with root package name */
    protected final zbtu f16108g;

    public c(d1 d1Var, String str) {
        zbtu zbb = zbtu.zbb();
        zbb = zbb == null ? zbtu.zba() : zbb;
        this.f16103b = d1Var.g() ? new b(this) : d1Var.f() ? new NativePipelineImpl(this, this, zbb) : new NativePipelineImpl("mlkit_google_ocr_pipeline", this, this, zbb);
        this.f16102a = d1Var.zbi() ? new h0(d1Var.a()) : new h0(10);
        this.f16108g = zbb;
        long initializeFrameManager = this.f16103b.initializeFrameManager();
        this.f16105d = initializeFrameManager;
        long initializeFrameBufferReleaseCallback = this.f16103b.initializeFrameBufferReleaseCallback(initializeFrameManager);
        this.f16106e = initializeFrameBufferReleaseCallback;
        long initializeResultsCallback = this.f16103b.initializeResultsCallback();
        this.f16107f = initializeResultsCallback;
        this.f16104c = this.f16103b.initialize(d1Var.zbl(), initializeFrameBufferReleaseCallback, initializeResultsCallback, 0, 0);
    }

    public final void a(long j10) {
        this.f16102a.a(j10);
    }

    public final void b(a2 a2Var) {
        zbcq.zba.zbb(this, "Pipeline received results: ".concat(String.valueOf(a2Var)), new Object[0]);
    }

    public final zbkk c(g0 g0Var) {
        if (this.f16104c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        } else if (!this.f16102a.b(g0Var, g0Var.a())) {
            return zbkk.zbd();
        } else {
            byte[] process = this.f16103b.process(this.f16104c, this.f16105d, g0Var.a(), g0Var.c(), g0Var.b().zbb(), g0Var.b().zba(), g0Var.d() - 1, g0Var.e() - 1);
            if (process == null) {
                return zbkk.zbd();
            }
            try {
                return zbkk.zbe(a2.c(process, this.f16108g));
            } catch (zbuw e10) {
                throw new IllegalStateException("Could not parse results", e10);
            }
        }
    }

    public final synchronized void d() {
        long j10 = this.f16104c;
        if (j10 != 0) {
            this.f16103b.stop(j10);
            this.f16103b.close(this.f16104c, this.f16105d, this.f16106e, this.f16107f);
            this.f16104c = 0;
            this.f16103b.zba();
        }
    }

    public final void e() throws PipelineException {
        long j10 = this.f16104c;
        if (j10 != 0) {
            try {
                this.f16103b.start(j10);
                this.f16103b.waitUntilIdle(this.f16104c);
            } catch (PipelineException e10) {
                this.f16103b.stop(this.f16104c);
                throw e10;
            }
        } else {
            throw new PipelineException(zbd.FAILED_PRECONDITION.ordinal(), "Pipeline has been closed or was not initialized");
        }
    }

    public final void f() {
        long j10 = this.f16104c;
        if (j10 == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        } else if (!this.f16103b.stop(j10)) {
            throw new IllegalStateException("Pipeline did not stop successfully.");
        }
    }

    public final zbkk g(long j10, Bitmap bitmap, int i10) {
        if (this.f16104c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        } else if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            byte[] processBitmap = this.f16103b.processBitmap(this.f16104c, j10, bitmap, bitmap.getWidth(), bitmap.getHeight(), 0, i10 - 1);
            if (processBitmap == null) {
                return zbkk.zbd();
            }
            try {
                return zbkk.zbe(a2.c(processBitmap, this.f16108g));
            } catch (zbuw e10) {
                throw new IllegalStateException("Could not parse results", e10);
            }
        } else {
            throw new IllegalArgumentException("Unsupported bitmap config ".concat(String.valueOf(bitmap.getConfig())));
        }
    }

    public final zbkk h(long j10, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12, int i13, int i14, int i15) {
        if (this.f16104c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        } else if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw new IllegalStateException("Byte buffers are not direct.");
        } else {
            byte[] processYuvFrame = this.f16103b.processYuvFrame(this.f16104c, j10, byteBuffer, byteBuffer2, byteBuffer3, i10, i11, i12, i13, i14, i15 - 1);
            if (processYuvFrame == null) {
                return zbkk.zbd();
            }
            try {
                return zbkk.zbe(a2.c(processYuvFrame, this.f16108g));
            } catch (zbuw e10) {
                throw new IllegalStateException("Could not parse results", e10);
            }
        }
    }
}
