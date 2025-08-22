package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import com.google.android.libraries.vision.visionkit.pipeline.a2;
import com.google.android.libraries.vision.visionkit.pipeline.z0;
import java.nio.ByteBuffer;

final class b implements a {
    public b(z0 z0Var) {
    }

    public final void close(long j10, long j11, long j12, long j13) {
    }

    public final long initialize(byte[] bArr, long j10, long j11, long j12, long j13) {
        return 1;
    }

    public final long initializeFrameBufferReleaseCallback(long j10) {
        return 1;
    }

    public final long initializeFrameManager() {
        return 1;
    }

    public final long initializeResultsCallback() {
        return 1;
    }

    public final byte[] process(long j10, long j11, long j12, byte[] bArr, int i10, int i11, int i12, int i13) {
        return a2.b().zbl();
    }

    public final byte[] processBitmap(long j10, long j11, Bitmap bitmap, int i10, int i11, int i12, int i13) {
        return a2.b().zbl();
    }

    public final byte[] processYuvFrame(long j10, long j11, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12, int i13, int i14, int i15) {
        return a2.b().zbl();
    }

    public final void start(long j10) throws PipelineException {
    }

    public final boolean stop(long j10) {
        return true;
    }

    public final void waitUntilIdle(long j10) throws PipelineException {
    }

    public final void zba() {
    }
}
