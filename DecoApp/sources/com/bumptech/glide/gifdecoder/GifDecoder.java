package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

public interface GifDecoder {

    /* renamed from: a  reason: collision with root package name */
    public static final int f18504a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f18505b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f18506c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f18507d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f18508e = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GifDecodeStatus {
    }

    public interface a {
        void a(@NonNull Bitmap bitmap);

        @NonNull
        byte[] b(int i10);

        @NonNull
        Bitmap c(int i10, int i11, @NonNull Bitmap.Config config);

        @NonNull
        int[] d(int i10);

        void e(@NonNull byte[] bArr);

        void f(@NonNull int[] iArr);
    }

    @Nullable
    Bitmap a();

    void b();

    int c();

    void clear();

    void d(@NonNull Bitmap.Config config);

    int e(int i10);

    int f();

    @Deprecated
    int g();

    @NonNull
    ByteBuffer getData();

    int getHeight();

    int getStatus();

    int getWidth();

    void h(@NonNull b bVar, @NonNull byte[] bArr);

    int i();

    void j();

    void k(@NonNull b bVar, @NonNull ByteBuffer byteBuffer);

    int l();

    void m(@NonNull b bVar, @NonNull ByteBuffer byteBuffer, int i10);

    int n();

    int o();

    int read(@Nullable InputStream inputStream, int i10);

    int read(@Nullable byte[] bArr);
}
