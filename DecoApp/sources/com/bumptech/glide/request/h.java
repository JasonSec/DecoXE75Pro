package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

public class h extends a<h> {
    @Nullable
    private static h V1;
    @Nullable

    /* renamed from: b2  reason: collision with root package name */
    private static h f19704b2;
    @Nullable

    /* renamed from: i1  reason: collision with root package name */
    private static h f19705i1;
    @Nullable

    /* renamed from: i2  reason: collision with root package name */
    private static h f19706i2;
    @Nullable

    /* renamed from: v1  reason: collision with root package name */
    private static h f19707v1;
    @Nullable

    /* renamed from: v2  reason: collision with root package name */
    private static h f19708v2;
    @Nullable

    /* renamed from: x1  reason: collision with root package name */
    private static h f19709x1;
    @Nullable

    /* renamed from: y1  reason: collision with root package name */
    private static h f19710y1;

    @CheckResult
    @NonNull
    public static h A1(@IntRange(from = 0) int i10) {
        return (h) new h().O0(i10);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bumptech.glide.request.h Y0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r1) {
        /*
            com.bumptech.glide.request.h r0 = new com.bumptech.glide.request.h
            r0.<init>()
            com.bumptech.glide.request.a r1 = r0.P0(r1)
            com.bumptech.glide.request.h r1 = (com.bumptech.glide.request.h) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.h.Y0(com.bumptech.glide.load.i):com.bumptech.glide.request.h");
    }

    @CheckResult
    @NonNull
    public static h Z0() {
        if (V1 == null) {
            V1 = (h) ((h) new h().i()).h();
        }
        return V1;
    }

    @CheckResult
    @NonNull
    public static h a1() {
        if (f19710y1 == null) {
            f19710y1 = (h) ((h) new h().j()).h();
        }
        return f19710y1;
    }

    @CheckResult
    @NonNull
    public static h b1() {
        if (f19704b2 == null) {
            f19704b2 = (h) ((h) new h().k()).h();
        }
        return f19704b2;
    }

    @CheckResult
    @NonNull
    public static h c1(@NonNull Class<?> cls) {
        return (h) new h().q(cls);
    }

    @CheckResult
    @NonNull
    public static h d1(@NonNull com.bumptech.glide.load.engine.h hVar) {
        return (h) new h().t(hVar);
    }

    @CheckResult
    @NonNull
    public static h e1(@NonNull DownsampleStrategy downsampleStrategy) {
        return (h) new h().w(downsampleStrategy);
    }

    @CheckResult
    @NonNull
    public static h f1(@NonNull Bitmap.CompressFormat compressFormat) {
        return (h) new h().x(compressFormat);
    }

    @CheckResult
    @NonNull
    public static h h1(@IntRange(from = 0, to = 100) int i10) {
        return (h) new h().y(i10);
    }

    @CheckResult
    @NonNull
    public static h i1(@DrawableRes int i10) {
        return (h) new h().z(i10);
    }

    @CheckResult
    @NonNull
    public static h j1(@Nullable Drawable drawable) {
        return (h) new h().A(drawable);
    }

    @CheckResult
    @NonNull
    public static h k1() {
        if (f19709x1 == null) {
            f19709x1 = (h) ((h) new h().D()).h();
        }
        return f19709x1;
    }

    @CheckResult
    @NonNull
    public static h m1(@NonNull DecodeFormat decodeFormat) {
        return (h) new h().E(decodeFormat);
    }

    @CheckResult
    @NonNull
    public static h n1(@IntRange(from = 0) long j10) {
        return (h) new h().F(j10);
    }

    @CheckResult
    @NonNull
    public static h o1() {
        if (f19708v2 == null) {
            f19708v2 = (h) ((h) new h().u()).h();
        }
        return f19708v2;
    }

    @CheckResult
    @NonNull
    public static h p1() {
        if (f19706i2 == null) {
            f19706i2 = (h) ((h) new h().v()).h();
        }
        return f19706i2;
    }

    @CheckResult
    @NonNull
    public static <T> h q1(@NonNull e<T> eVar, @NonNull T t10) {
        return (h) new h().J0(eVar, t10);
    }

    @CheckResult
    @NonNull
    public static h r1(int i10) {
        return s1(i10, i10);
    }

    @CheckResult
    @NonNull
    public static h s1(int i10, int i11) {
        return (h) new h().A0(i10, i11);
    }

    @CheckResult
    @NonNull
    public static h t1(@DrawableRes int i10) {
        return (h) new h().B0(i10);
    }

    @CheckResult
    @NonNull
    public static h u1(@Nullable Drawable drawable) {
        return (h) new h().C0(drawable);
    }

    @CheckResult
    @NonNull
    public static h w1(@NonNull Priority priority) {
        return (h) new h().D0(priority);
    }

    @CheckResult
    @NonNull
    public static h x1(@NonNull c cVar) {
        return (h) new h().K0(cVar);
    }

    @CheckResult
    @NonNull
    public static h y1(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return (h) new h().L0(f10);
    }

    @CheckResult
    @NonNull
    public static h z1(boolean z10) {
        if (z10) {
            if (f19705i1 == null) {
                f19705i1 = (h) ((h) new h().M0(true)).h();
            }
            return f19705i1;
        }
        if (f19707v1 == null) {
            f19707v1 = (h) ((h) new h().M0(false)).h();
        }
        return f19707v1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof h) && super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }
}
