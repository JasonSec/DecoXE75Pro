package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class TracingConfig {

    /* renamed from: d  reason: collision with root package name */
    public static final int f15146d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f15147e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f15148f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f15149g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f15150h = 8;

    /* renamed from: i  reason: collision with root package name */
    public static final int f15151i = 16;

    /* renamed from: j  reason: collision with root package name */
    public static final int f15152j = 32;

    /* renamed from: k  reason: collision with root package name */
    public static final int f15153k = 64;

    /* renamed from: l  reason: collision with root package name */
    public static final int f15154l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f15155m = 1;

    /* renamed from: a  reason: collision with root package name */
    private int f15156a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f15157b;

    /* renamed from: c  reason: collision with root package name */
    private int f15158c;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface PredefinedCategories {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TracingMode {
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f15159a = 0;

        /* renamed from: b  reason: collision with root package name */
        private final List<String> f15160b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private int f15161c = 1;

        @NonNull
        public a a(@NonNull Collection<String> collection) {
            this.f15160b.addAll(collection);
            return this;
        }

        @NonNull
        public a b(@NonNull int... iArr) {
            for (int i10 : iArr) {
                this.f15159a = i10 | this.f15159a;
            }
            return this;
        }

        @NonNull
        public a c(@NonNull String... strArr) {
            this.f15160b.addAll(Arrays.asList(strArr));
            return this;
        }

        @NonNull
        public TracingConfig d() {
            return new TracingConfig(this.f15159a, this.f15160b, this.f15161c);
        }

        @NonNull
        public a e(int i10) {
            this.f15161c = i10;
            return this;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public TracingConfig(int i10, @NonNull List<String> list, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f15157b = arrayList;
        this.f15156a = i10;
        arrayList.addAll(list);
        this.f15158c = i11;
    }

    @NonNull
    public List<String> a() {
        return this.f15157b;
    }

    public int b() {
        return this.f15156a;
    }

    public int c() {
        return this.f15158c;
    }
}
