package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.h;
import androidx.core.graphics.j3;
import androidx.core.graphics.k2;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.Executor;

public class FontsContractCompat {
    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a  reason: collision with root package name */
    public static final String f9194a = "font_results";
    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: b  reason: collision with root package name */
    static final int f9195b = -1;
    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: c  reason: collision with root package name */
    static final int f9196c = -2;

    public static class FontRequestCallback {
        @Deprecated
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a  reason: collision with root package name */
        public static final int f9197a = 0;

        /* renamed from: b  reason: collision with root package name */
        static final int f9198b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f9199c = -1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f9200d = -2;

        /* renamed from: e  reason: collision with root package name */
        public static final int f9201e = -3;

        /* renamed from: f  reason: collision with root package name */
        public static final int f9202f = -4;

        /* renamed from: g  reason: collision with root package name */
        public static final int f9203g = 1;

        /* renamed from: h  reason: collision with root package name */
        public static final int f9204h = 2;

        /* renamed from: i  reason: collision with root package name */
        public static final int f9205i = 3;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Retention(RetentionPolicy.SOURCE)
        public @interface FontRequestFailReason {
        }

        public void a(int i10) {
        }

        public void b(Typeface typeface) {
        }
    }

    public static final class a implements BaseColumns {

        /* renamed from: a  reason: collision with root package name */
        public static final String f9206a = "file_id";

        /* renamed from: b  reason: collision with root package name */
        public static final String f9207b = "font_ttc_index";

        /* renamed from: c  reason: collision with root package name */
        public static final String f9208c = "font_variation_settings";

        /* renamed from: d  reason: collision with root package name */
        public static final String f9209d = "font_weight";

        /* renamed from: e  reason: collision with root package name */
        public static final String f9210e = "font_italic";

        /* renamed from: f  reason: collision with root package name */
        public static final String f9211f = "result_code";

        /* renamed from: g  reason: collision with root package name */
        public static final int f9212g = 0;

        /* renamed from: h  reason: collision with root package name */
        public static final int f9213h = 1;

        /* renamed from: i  reason: collision with root package name */
        public static final int f9214i = 2;

        /* renamed from: j  reason: collision with root package name */
        public static final int f9215j = 3;
    }

    public static class b {

        /* renamed from: c  reason: collision with root package name */
        public static final int f9216c = 0;

        /* renamed from: d  reason: collision with root package name */
        public static final int f9217d = 1;

        /* renamed from: e  reason: collision with root package name */
        public static final int f9218e = 2;

        /* renamed from: a  reason: collision with root package name */
        private final int f9219a;

        /* renamed from: b  reason: collision with root package name */
        private final c[] f9220b;

        @Deprecated
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public b(int i10, @Nullable c[] cVarArr) {
            this.f9219a = i10;
            this.f9220b = cVarArr;
        }

        static b a(int i10, @Nullable c[] cVarArr) {
            return new b(i10, cVarArr);
        }

        public c[] b() {
            return this.f9220b;
        }

        public int c() {
            return this.f9219a;
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f9221a;

        /* renamed from: b  reason: collision with root package name */
        private final int f9222b;

        /* renamed from: c  reason: collision with root package name */
        private final int f9223c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f9224d;

        /* renamed from: e  reason: collision with root package name */
        private final int f9225e;

        @Deprecated
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public c(@NonNull Uri uri, @IntRange(from = 0) int i10, @IntRange(from = 1, to = 1000) int i11, boolean z10, int i12) {
            this.f9221a = (Uri) r.l(uri);
            this.f9222b = i10;
            this.f9223c = i11;
            this.f9224d = z10;
            this.f9225e = i12;
        }

        static c a(@NonNull Uri uri, @IntRange(from = 0) int i10, @IntRange(from = 1, to = 1000) int i11, boolean z10, int i12) {
            return new c(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f9225e;
        }

        @IntRange(from = 0)
        public int c() {
            return this.f9222b;
        }

        @NonNull
        public Uri d() {
            return this.f9221a;
        }

        @IntRange(from = 1, to = 1000)
        public int e() {
            return this.f9223c;
        }

        public boolean f() {
            return this.f9224d;
        }
    }

    private FontsContractCompat() {
    }

    @Nullable
    public static Typeface a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull c[] cVarArr) {
        return k2.d(context, cancellationSignal, cVarArr, 0);
    }

    @NonNull
    public static b b(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull f fVar) throws PackageManager.NameNotFoundException {
        return e.e(context, fVar, cancellationSignal);
    }

    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface c(Context context, f fVar, @Nullable h.g gVar, @Nullable Handler handler, boolean z10, int i10, int i11) {
        return f(context, fVar, i11, z10, i10, h.g.e(handler), new k2.a(gVar));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    @Deprecated
    public static ProviderInfo d(@NonNull PackageManager packageManager, @NonNull f fVar, @Nullable Resources resources) throws PackageManager.NameNotFoundException {
        return e.f(packageManager, fVar, resources);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Map<Uri, ByteBuffer> e(Context context, c[] cVarArr, CancellationSignal cancellationSignal) {
        return j3.h(context, cVarArr, cancellationSignal);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface f(@NonNull Context context, @NonNull f fVar, int i10, boolean z10, @IntRange(from = 0) int i11, @NonNull Handler handler, @NonNull FontRequestCallback fontRequestCallback) {
        a aVar = new a(fontRequestCallback, handler);
        return z10 ? g.e(context, fVar, aVar, i10, i11) : g.d(context, fVar, i10, (Executor) null, aVar);
    }

    public static void g(@NonNull Context context, @NonNull f fVar, @NonNull FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        a aVar = new a(fontRequestCallback);
        g.d(context.getApplicationContext(), fVar, 0, h.b(handler), aVar);
    }

    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void h() {
        g.f();
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.TESTS})
    public static void i() {
        g.f();
    }
}
