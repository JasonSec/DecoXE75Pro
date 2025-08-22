package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.AspectRatio;
import androidx.camera.core.impl.Config;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

@RequiresApi(21)
public interface ImageOutputConfig extends b2 {

    /* renamed from: i  reason: collision with root package name */
    public static final int f4149i = -1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f4150j = -1;

    /* renamed from: k  reason: collision with root package name */
    public static final Config.a<Integer> f4151k = Config.a.a("camerax.core.imageOutput.targetAspectRatio", AspectRatio.class);

    /* renamed from: l  reason: collision with root package name */
    public static final Config.a<Integer> f4152l;

    /* renamed from: m  reason: collision with root package name */
    public static final Config.a<Integer> f4153m;

    /* renamed from: n  reason: collision with root package name */
    public static final Config.a<Size> f4154n;

    /* renamed from: o  reason: collision with root package name */
    public static final Config.a<Size> f4155o;

    /* renamed from: p  reason: collision with root package name */
    public static final Config.a<Size> f4156p;

    /* renamed from: q  reason: collision with root package name */
    public static final Config.a<List<Pair<Integer, Size[]>>> f4157q = Config.a.a("camerax.core.imageOutput.supportedResolutions", List.class);

    @Retention(RetentionPolicy.SOURCE)
    public @interface OptionalRotationValue {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationDegreesValue {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationValue {
    }

    public interface a<B> {
        @NonNull
        B g(int i10);

        @NonNull
        B j(@NonNull Size size);

        @NonNull
        B l(@NonNull Size size);

        @NonNull
        B n(@NonNull Size size);

        @NonNull
        B o(int i10);

        @NonNull
        B r(@NonNull List<Pair<Integer, Size[]>> list);
    }

    static {
        Class cls = Integer.TYPE;
        f4152l = Config.a.a("camerax.core.imageOutput.targetRotation", cls);
        f4153m = Config.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        Class<Size> cls2 = Size.class;
        f4154n = Config.a.a("camerax.core.imageOutput.targetResolution", cls2);
        f4155o = Config.a.a("camerax.core.imageOutput.defaultResolution", cls2);
        f4156p = Config.a.a("camerax.core.imageOutput.maxResolution", cls2);
    }

    @NonNull
    Size A() {
        return (Size) c(f4154n);
    }

    boolean D() {
        return d(f4151k);
    }

    int G() {
        return ((Integer) c(f4151k)).intValue();
    }

    @NonNull
    Size H() {
        return (Size) c(f4156p);
    }

    int I(int i10) {
        return ((Integer) i(f4152l, Integer.valueOf(i10))).intValue();
    }

    @Nullable
    Size M(@Nullable Size size) {
        return (Size) i(f4155o, size);
    }

    @Nullable
    Size S(@Nullable Size size) {
        return (Size) i(f4154n, size);
    }

    @Nullable
    Size k(@Nullable Size size) {
        return (Size) i(f4156p, size);
    }

    @Nullable
    List<Pair<Integer, Size[]>> m(@Nullable List<Pair<Integer, Size[]>> list) {
        return (List) i(f4157q, list);
    }

    @NonNull
    List<Pair<Integer, Size[]>> n() {
        return (List) c(f4157q);
    }

    int v(int i10) {
        return ((Integer) i(f4153m, Integer.valueOf(i10))).intValue();
    }

    @NonNull
    Size x() {
        return (Size) c(f4155o);
    }

    int z() {
        return ((Integer) c(f4152l)).intValue();
    }
}
