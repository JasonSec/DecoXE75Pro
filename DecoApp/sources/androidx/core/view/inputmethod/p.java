package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    private final c f9913a;

    @RequiresApi(25)
    private static final class a implements c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final InputContentInfo f9914a;

        a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f9914a = new InputContentInfo(uri, clipDescription, uri2);
        }

        a(@NonNull Object obj) {
            this.f9914a = (InputContentInfo) obj;
        }

        @Nullable
        public Uri a() {
            return this.f9914a.getLinkUri();
        }

        @NonNull
        public Object b() {
            return this.f9914a;
        }

        @NonNull
        public Uri c() {
            return this.f9914a.getContentUri();
        }

        public void d() {
            this.f9914a.requestPermission();
        }

        public void e() {
            this.f9914a.releasePermission();
        }

        @NonNull
        public ClipDescription getDescription() {
            return this.f9914a.getDescription();
        }
    }

    private static final class b implements c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Uri f9915a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final ClipDescription f9916b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Uri f9917c;

        b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f9915a = uri;
            this.f9916b = clipDescription;
            this.f9917c = uri2;
        }

        @Nullable
        public Uri a() {
            return this.f9917c;
        }

        @Nullable
        public Object b() {
            return null;
        }

        @NonNull
        public Uri c() {
            return this.f9915a;
        }

        public void d() {
        }

        public void e() {
        }

        @NonNull
        public ClipDescription getDescription() {
            return this.f9916b;
        }
    }

    private interface c {
        @Nullable
        Uri a();

        @Nullable
        Object b();

        @NonNull
        Uri c();

        void d();

        void e();

        @NonNull
        ClipDescription getDescription();
    }

    public p(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        this.f9913a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    private p(@NonNull c cVar) {
        this.f9913a = cVar;
    }

    @Nullable
    public static p g(@Nullable Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new p(new a(obj));
        }
        return null;
    }

    @NonNull
    public Uri a() {
        return this.f9913a.c();
    }

    @NonNull
    public ClipDescription b() {
        return this.f9913a.getDescription();
    }

    @Nullable
    public Uri c() {
        return this.f9913a.a();
    }

    public void d() {
        this.f9913a.e();
    }

    public void e() {
        this.f9913a.d();
    }

    @Nullable
    public Object f() {
        return this.f9913a.b();
    }
}
