package com.google.mlkit.vision.interfaces;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.lifecycle.w;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

public interface Detector<DetectionResultT> extends Closeable, w {
    @KeepForSdk
    public static final int A0 = 9;
    @KeepForSdk
    public static final int B0 = 10;
    @KeepForSdk

    /* renamed from: s0  reason: collision with root package name */
    public static final int f26714s0 = 1;
    @KeepForSdk

    /* renamed from: t0  reason: collision with root package name */
    public static final int f26715t0 = 2;
    @KeepForSdk

    /* renamed from: u0  reason: collision with root package name */
    public static final int f26716u0 = 3;
    @KeepForSdk

    /* renamed from: v0  reason: collision with root package name */
    public static final int f26717v0 = 4;
    @KeepForSdk

    /* renamed from: w0  reason: collision with root package name */
    public static final int f26718w0 = 5;
    @KeepForSdk

    /* renamed from: x0  reason: collision with root package name */
    public static final int f26719x0 = 6;
    @KeepForSdk

    /* renamed from: y0  reason: collision with root package name */
    public static final int f26720y0 = 7;
    @KeepForSdk

    /* renamed from: z0  reason: collision with root package name */
    public static final int f26721z0 = 8;

    @KeepForSdk
    @Retention(RetentionPolicy.CLASS)
    public @interface DetectorType {
    }

    @NonNull
    @KeepForSdk
    Task<DetectionResultT> C0(@NonNull Image image, int i10);

    @NonNull
    @KeepForSdk
    Task<DetectionResultT> S0(@NonNull Bitmap bitmap, int i10);

    @NonNull
    @KeepForSdk
    Task<DetectionResultT> Y2(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, int i13);

    @NonNull
    @KeepForSdk
    Task<DetectionResultT> d2(@NonNull Image image, int i10, @NonNull Matrix matrix);

    @DetectorType
    @KeepForSdk
    int g2();
}
