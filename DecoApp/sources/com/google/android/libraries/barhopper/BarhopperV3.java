package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdo;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo;
import com.google.photos.vision.barhopper.a;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

public class BarhopperV3 implements Closeable {

    /* renamed from: b  reason: collision with root package name */
    private static final long f16079b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final String f16080c = "BarhopperV3";

    /* renamed from: a  reason: collision with root package name */
    private long f16081a;

    public BarhopperV3() {
        System.loadLibrary("barhopper_v3");
    }

    private native void closeNative(long j10);

    private native long createNative();

    private native long createNativeWithClientOptions(byte[] bArr);

    private static a m(byte[] bArr) {
        bArr.getClass();
        try {
            return a.b(bArr, zzdo.zza());
        } catch (zzeo e10) {
            throw new IllegalStateException("Received unexpected BarhopperResponse buffer: {0}", e10);
        }
    }

    private native byte[] recognizeBitmapNative(long j10, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j10, int i10, int i11, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j10, int i10, int i11, byte[] bArr, RecognitionOptions recognitionOptions);

    private native byte[] recognizeStridedBufferNative(long j10, int i10, int i11, int i12, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeStridedNative(long j10, int i10, int i11, int i12, byte[] bArr, RecognitionOptions recognitionOptions);

    public void a() {
        if (this.f16081a != 0) {
            Log.w(f16080c, "Native context already exists.");
            return;
        }
        long createNative = createNative();
        this.f16081a = createNative;
        if (createNative == 0) {
            throw new IllegalStateException("Failed to create native context.");
        }
    }

    public void c(@NonNull com.google.barhopper.deeplearning.a aVar) {
        if (this.f16081a == 0) {
            try {
                int zzE = aVar.zzE();
                byte[] bArr = new byte[zzE];
                zzdj zzA = zzdj.zzA(bArr, 0, zzE);
                aVar.zzaa(zzA);
                zzA.zzB();
                long createNativeWithClientOptions = createNativeWithClientOptions(bArr);
                this.f16081a = createNativeWithClientOptions;
                if (createNativeWithClientOptions == 0) {
                    throw new IllegalArgumentException("Failed to create native context with client options.");
                }
            } catch (IOException e10) {
                String name = aVar.getClass().getName();
                throw new RuntimeException("Serializing " + name + " to a byte array threw an IOException (should never happen).", e10);
            }
        } else {
            Log.w(f16080c, "Native context already exists.");
        }
    }

    public void close() {
        long j10 = this.f16081a;
        if (j10 != 0) {
            closeNative(j10);
            this.f16081a = 0;
        }
    }

    @NonNull
    public a e(int i10, int i11, int i12, @NonNull ByteBuffer byteBuffer, @NonNull RecognitionOptions recognitionOptions) {
        long j10 = this.f16081a;
        if (j10 != 0) {
            return m(recognizeStridedBufferNative(j10, i10, i11, i12, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native context does not exist.");
    }

    @NonNull
    public a g(int i10, int i11, int i12, @NonNull byte[] bArr, @NonNull RecognitionOptions recognitionOptions) {
        long j10 = this.f16081a;
        if (j10 != 0) {
            return m(recognizeStridedNative(j10, i10, i11, i12, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native context does not exist.");
    }

    @NonNull
    public a h(int i10, int i11, @NonNull ByteBuffer byteBuffer, @NonNull RecognitionOptions recognitionOptions) {
        long j10 = this.f16081a;
        if (j10 != 0) {
            return m(recognizeBufferNative(j10, i10, i11, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native context does not exist.");
    }

    @NonNull
    public a j(int i10, int i11, @NonNull byte[] bArr, @NonNull RecognitionOptions recognitionOptions) {
        long j10 = this.f16081a;
        if (j10 != 0) {
            return m(recognizeNative(j10, i10, i11, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native context does not exist.");
    }

    @NonNull
    public a l(@NonNull Bitmap bitmap, @NonNull RecognitionOptions recognitionOptions) {
        if (this.f16081a != 0) {
            if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                Log.d(f16080c, "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig())));
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
            }
            return m(recognizeBitmapNative(this.f16081a, bitmap, recognitionOptions));
        }
        throw new IllegalStateException("Native context does not exist.");
    }
}
