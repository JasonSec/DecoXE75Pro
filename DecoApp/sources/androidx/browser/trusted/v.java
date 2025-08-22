package androidx.browser.trusted;

import android.os.Bundle;
import androidx.annotation.NonNull;

public interface v {

    /* renamed from: a  reason: collision with root package name */
    public static final String f2770a = "androidx.browser.trusted.displaymode.KEY_ID";

    public static class a implements v {

        /* renamed from: b  reason: collision with root package name */
        private static final int f2771b = 0;

        @NonNull
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(v.f2770a, 0);
            return bundle;
        }
    }

    public static class b implements v {

        /* renamed from: d  reason: collision with root package name */
        private static final int f2772d = 1;

        /* renamed from: e  reason: collision with root package name */
        public static final String f2773e = "androidx.browser.trusted.displaymode.KEY_STICKY";

        /* renamed from: f  reason: collision with root package name */
        public static final String f2774f = "androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE";

        /* renamed from: b  reason: collision with root package name */
        private final boolean f2775b;

        /* renamed from: c  reason: collision with root package name */
        private final int f2776c;

        public b(boolean z10, int i10) {
            this.f2775b = z10;
            this.f2776c = i10;
        }

        @NonNull
        static v a(@NonNull Bundle bundle) {
            return new b(bundle.getBoolean(f2773e), bundle.getInt(f2774f));
        }

        public boolean b() {
            return this.f2775b;
        }

        public int c() {
            return this.f2776c;
        }

        @NonNull
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(v.f2770a, 1);
            bundle.putBoolean(f2773e, this.f2775b);
            bundle.putInt(f2774f, this.f2776c);
            return bundle;
        }
    }

    @NonNull
    static v a(@NonNull Bundle bundle) {
        return bundle.getInt(f2770a) != 1 ? new a() : b.a(bundle);
    }

    @NonNull
    Bundle toBundle();
}
