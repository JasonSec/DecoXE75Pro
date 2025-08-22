package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.m;
import androidx.media.h;

class p implements h.a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f12389c = "MediaSessionManager";

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f12390d = h.f12381c;

    /* renamed from: e  reason: collision with root package name */
    private static final String f12391e = "android.permission.STATUS_BAR_SERVICE";

    /* renamed from: f  reason: collision with root package name */
    private static final String f12392f = "android.permission.MEDIA_CONTENT_CONTROL";

    /* renamed from: g  reason: collision with root package name */
    private static final String f12393g = "enabled_notification_listeners";

    /* renamed from: a  reason: collision with root package name */
    Context f12394a;

    /* renamed from: b  reason: collision with root package name */
    ContentResolver f12395b;

    static class a implements h.c {

        /* renamed from: a  reason: collision with root package name */
        private String f12396a;

        /* renamed from: b  reason: collision with root package name */
        private int f12397b;

        /* renamed from: c  reason: collision with root package name */
        private int f12398c;

        a(String str, int i10, int i11) {
            this.f12396a = str;
            this.f12397b = i10;
            this.f12398c = i11;
        }

        public int a() {
            return this.f12397b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return TextUtils.equals(this.f12396a, aVar.f12396a) && this.f12397b == aVar.f12397b && this.f12398c == aVar.f12398c;
        }

        public String getPackageName() {
            return this.f12396a;
        }

        public int getUid() {
            return this.f12398c;
        }

        public int hashCode() {
            return m.b(this.f12396a, Integer.valueOf(this.f12397b), Integer.valueOf(this.f12398c));
        }
    }

    p(Context context) {
        this.f12394a = context;
        this.f12395b = context.getContentResolver();
    }

    private boolean c(h.c cVar, String str) {
        return cVar.a() < 0 ? this.f12394a.getPackageManager().checkPermission(str, cVar.getPackageName()) == 0 : this.f12394a.checkPermission(str, cVar.a(), cVar.getUid()) == 0;
    }

    public boolean a(@NonNull h.c cVar) {
        try {
            if (this.f12394a.getPackageManager().getApplicationInfo(cVar.getPackageName(), 0).uid == cVar.getUid()) {
                return c(cVar, f12391e) || c(cVar, f12392f) || cVar.getUid() == 1000 || b(cVar);
            }
            if (f12390d) {
                Log.d(f12389c, "Package name " + cVar.getPackageName() + " doesn't match with the uid " + cVar.getUid());
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            if (f12390d) {
                Log.d(f12389c, "Package " + cVar.getPackageName() + " doesn't exist");
            }
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean b(@NonNull h.c cVar) {
        String string = Settings.Secure.getString(this.f12395b, f12393g);
        if (string != null) {
            String[] split = string.split(":");
            for (String unflattenFromString : split) {
                ComponentName unflattenFromString2 = ComponentName.unflattenFromString(unflattenFromString);
                if (unflattenFromString2 != null && unflattenFromString2.getPackageName().equals(cVar.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public Context getContext() {
        return this.f12394a;
    }
}
