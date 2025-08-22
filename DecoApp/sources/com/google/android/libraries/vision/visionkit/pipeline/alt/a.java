package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

interface a {
    void close(long j10, long j11, long j12, long j13);

    long initialize(byte[] bArr, long j10, long j11, long j12, long j13);

    long initializeFrameBufferReleaseCallback(long j10);

    long initializeFrameManager();

    long initializeResultsCallback();

    byte[] process(long j10, long j11, long j12, byte[] bArr, int i10, int i11, int i12, int i13);

    byte[] processBitmap(long j10, long j11, Bitmap bitmap, int i10, int i11, int i12, int i13);

    byte[] processYuvFrame(long j10, long j11, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12, int i13, int i14, int i15);

    void start(long j10) throws PipelineException;

    boolean stop(long j10);

    void waitUntilIdle(long j10) throws PipelineException;

    void zba();
}
