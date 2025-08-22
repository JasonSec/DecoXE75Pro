package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class a {
    @ColorInt
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final Integer f2632a;
    @ColorInt
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Integer f2633b;
    @ColorInt
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final Integer f2634c;
    @ColorInt
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final Integer f2635d;

    /* renamed from: androidx.browser.customtabs.a$a  reason: collision with other inner class name */
    public static final class C0026a {
        @ColorInt
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Integer f2636a;
        @ColorInt
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Integer f2637b;
        @ColorInt
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Integer f2638c;
        @ColorInt
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Integer f2639d;

        @NonNull
        public a a() {
            return new a(this.f2636a, this.f2637b, this.f2638c, this.f2639d);
        }

        @NonNull
        public C0026a b(@ColorInt int i10) {
            this.f2638c = Integer.valueOf(i10 | -16777216);
            return this;
        }

        @NonNull
        public C0026a c(@ColorInt int i10) {
            this.f2639d = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public C0026a d(@ColorInt int i10) {
            this.f2637b = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public C0026a e(@ColorInt int i10) {
            this.f2636a = Integer.valueOf(i10 | -16777216);
            return this;
        }
    }

    a(@ColorInt @Nullable Integer num, @ColorInt @Nullable Integer num2, @ColorInt @Nullable Integer num3, @ColorInt @Nullable Integer num4) {
        this.f2632a = num;
        this.f2633b = num2;
        this.f2634c = num3;
        this.f2635d = num4;
    }

    @NonNull
    static a a(@Nullable Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        return new a((Integer) bundle.get(CustomTabsIntent.f2585k), (Integer) bundle.get(CustomTabsIntent.f2593s), (Integer) bundle.get(CustomTabsIntent.M), (Integer) bundle.get(CustomTabsIntent.Z));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Bundle b() {
        Bundle bundle = new Bundle();
        Integer num = this.f2632a;
        if (num != null) {
            bundle.putInt(CustomTabsIntent.f2585k, num.intValue());
        }
        Integer num2 = this.f2633b;
        if (num2 != null) {
            bundle.putInt(CustomTabsIntent.f2593s, num2.intValue());
        }
        Integer num3 = this.f2634c;
        if (num3 != null) {
            bundle.putInt(CustomTabsIntent.M, num3.intValue());
        }
        Integer num4 = this.f2635d;
        if (num4 != null) {
            bundle.putInt(CustomTabsIntent.Z, num4.intValue());
        }
        return bundle;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a c(@NonNull a aVar) {
        Integer num = this.f2632a;
        if (num == null) {
            num = aVar.f2632a;
        }
        Integer num2 = this.f2633b;
        if (num2 == null) {
            num2 = aVar.f2633b;
        }
        Integer num3 = this.f2634c;
        if (num3 == null) {
            num3 = aVar.f2634c;
        }
        Integer num4 = this.f2635d;
        if (num4 == null) {
            num4 = aVar.f2635d;
        }
        return new a(num, num2, num3, num4);
    }
}
