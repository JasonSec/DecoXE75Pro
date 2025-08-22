package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.google.android.apps.common.proguard.UsedByNative;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcq;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw;
import com.google.android.libraries.vision.visionkit.pipeline.a2;
import com.google.android.libraries.vision.visionkit.pipeline.e1;
import com.google.android.libraries.vision.visionkit.pipeline.z0;
import java.nio.ByteBuffer;

class NativePipelineImpl implements a {

    /* renamed from: a  reason: collision with root package name */
    private zbtu f16099a;

    /* renamed from: b  reason: collision with root package name */
    private z0 f16100b;

    /* renamed from: c  reason: collision with root package name */
    private e1 f16101c;

    public NativePipelineImpl(z0 z0Var, e1 e1Var, zbtu zbtu) {
        this.f16100b = z0Var;
        this.f16101c = e1Var;
        this.f16099a = zbtu;
    }

    public NativePipelineImpl(String str, z0 z0Var, e1 e1Var, zbtu zbtu) {
        this(z0Var, e1Var, zbtu);
        System.loadLibrary("mlkit_google_ocr_pipeline");
    }

    public native void close(long j10, long j11, long j12, long j13);

    public native long initialize(byte[] bArr, long j10, long j11, long j12, long j13);

    public native long initializeFrameBufferReleaseCallback(long j10);

    public native long initializeFrameManager();

    public native long initializeResultsCallback();

    @UsedByNative("pipeline_jni.cc")
    @Keep
    public void onReleaseAtTimestampUs(long j10) {
        this.f16100b.a(j10);
    }

    @UsedByNative("pipeline_jni.cc")
    @Keep
    public void onResult(byte[] bArr) {
        try {
            this.f16101c.b(a2.c(bArr, this.f16099a));
        } catch (zbuw e10) {
            zbcq.zba.zba(e10, "Error in result from JNI layer", new Object[0]);
        }
    }

    public native byte[] process(long j10, long j11, long j12, byte[] bArr, int i10, int i11, int i12, int i13);

    public native byte[] processBitmap(long j10, long j11, Bitmap bitmap, int i10, int i11, int i12, int i13);

    public native byte[] processYuvFrame(long j10, long j11, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12, int i13, int i14, int i15);

    public native void start(long j10) throws PipelineException;

    public native boolean stop(long j10);

    public native void waitUntilIdle(long j10) throws PipelineException;

    public final void zba() {
        this.f16099a = null;
        this.f16100b = null;
        this.f16101c = null;
    }
}
