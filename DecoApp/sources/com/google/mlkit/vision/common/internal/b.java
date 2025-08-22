package com.google.mlkit.vision.common.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.vision.common.InputImage;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

@KeepForSdk
public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final GmsLogger f26696c = new GmsLogger("StreamingFormatChecker", "");

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList f26697a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private long f26698b = -1;

    @KeepForSdk
    public void a(@NonNull InputImage inputImage) {
        if (inputImage.j() == -1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f26697a.add(Long.valueOf(elapsedRealtime));
            if (this.f26697a.size() > 5) {
                this.f26697a.removeFirst();
            }
            if (this.f26697a.size() == 5 && elapsedRealtime - ((Long) Preconditions.checkNotNull((Long) this.f26697a.peekFirst())).longValue() < CoroutineLiveDataKt.f11872a) {
                long j10 = this.f26698b;
                if (j10 == -1 || elapsedRealtime - j10 >= TimeUnit.SECONDS.toMillis(5)) {
                    this.f26698b = elapsedRealtime;
                    f26696c.w("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
                }
            }
        }
    }
}
