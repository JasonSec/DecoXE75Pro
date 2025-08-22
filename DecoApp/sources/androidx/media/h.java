package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.media.o;
import androidx.media.p;

public final class h {

    /* renamed from: b  reason: collision with root package name */
    static final String f12380b = "MediaSessionManager";

    /* renamed from: c  reason: collision with root package name */
    static final boolean f12381c = Log.isLoggable(f12380b, 3);

    /* renamed from: d  reason: collision with root package name */
    private static final Object f12382d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private static volatile h f12383e;

    /* renamed from: a  reason: collision with root package name */
    a f12384a;

    interface a {
        boolean a(c cVar);

        Context getContext();
    }

    public static final class b {

        /* renamed from: b  reason: collision with root package name */
        public static final String f12385b = "android.media.session.MediaController";

        /* renamed from: a  reason: collision with root package name */
        c f12386a;

        @RequiresApi(28)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f12386a = new o.a(remoteUserInfo);
        }

        public b(@NonNull String str, int i10, int i11) {
            this.f12386a = Build.VERSION.SDK_INT >= 28 ? new o.a(str, i10, i11) : new p.a(str, i10, i11);
        }

        @NonNull
        public String a() {
            return this.f12386a.getPackageName();
        }

        public int b() {
            return this.f12386a.a();
        }

        public int c() {
            return this.f12386a.getUid();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            return this.f12386a.equals(((b) obj).f12386a);
        }

        public int hashCode() {
            return this.f12386a.hashCode();
        }
    }

    interface c {
        int a();

        String getPackageName();

        int getUid();
    }

    private h(Context context) {
        this.f12384a = Build.VERSION.SDK_INT >= 28 ? new o(context) : new i(context);
    }

    @NonNull
    public static h b(@NonNull Context context) {
        h hVar = f12383e;
        if (hVar == null) {
            synchronized (f12382d) {
                hVar = f12383e;
                if (hVar == null) {
                    f12383e = new h(context.getApplicationContext());
                    hVar = f12383e;
                }
            }
        }
        return hVar;
    }

    /* access modifiers changed from: package-private */
    public Context a() {
        return this.f12384a.getContext();
    }

    public boolean c(@NonNull b bVar) {
        if (bVar != null) {
            return this.f12384a.a(bVar.f12386a);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }
}
