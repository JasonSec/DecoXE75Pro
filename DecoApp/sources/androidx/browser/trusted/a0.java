package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

public final class a0 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f2719c = "TWAConnectionPool";

    /* renamed from: a  reason: collision with root package name */
    private final Context f2720a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Uri, b> f2721b = new HashMap();

    static class a extends AsyncTask<Void, Void, Exception> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f2722a;

        /* renamed from: b  reason: collision with root package name */
        private final Intent f2723b;

        /* renamed from: c  reason: collision with root package name */
        private final b f2724c;

        a(Context context, Intent intent, b bVar) {
            this.f2722a = context.getApplicationContext();
            this.f2723b = intent;
            this.f2724c = bVar;
        }

        /* access modifiers changed from: protected */
        @Nullable
        /* renamed from: a */
        public Exception doInBackground(Void... voidArr) {
            try {
                if (this.f2722a.bindService(this.f2723b, this.f2724c, 4097)) {
                    return null;
                }
                this.f2722a.unbindService(this.f2724c);
                return new IllegalStateException("Could not bind to the service");
            } catch (SecurityException e10) {
                Log.w(a0.f2719c, "SecurityException while binding.", e10);
                return e10;
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(Exception exc) {
            if (exc != null) {
                this.f2724c.b(exc);
            }
        }
    }

    private a0(@NonNull Context context) {
        this.f2720a = context.getApplicationContext();
    }

    @NonNull
    public static a0 c(@NonNull Context context) {
        return new a0(context);
    }

    @Nullable
    private Intent d(Context context, Uri uri, Set<p> set, boolean z10) {
        if (set == null || set.size() == 0) {
            return null;
        }
        Intent intent = new Intent();
        intent.setData(uri);
        intent.setAction("android.intent.action.VIEW");
        String str = null;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 65536)) {
            String str2 = resolveInfo.activityInfo.packageName;
            Iterator<p> it2 = set.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().c(str2, context.getPackageManager())) {
                        str = str2;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (str == null) {
            if (z10) {
                Log.w(f2719c, "No TWA candidates for " + uri + " have been registered.");
            }
            return null;
        }
        Intent intent2 = new Intent();
        intent2.setPackage(str);
        intent2.setAction(TrustedWebActivityService.f2709d);
        ResolveInfo resolveService = context.getPackageManager().resolveService(intent2, 131072);
        if (resolveService == null) {
            if (z10) {
                Log.w(f2719c, "Could not find TWAService for " + str);
            }
            return null;
        }
        if (z10) {
            Log.i(f2719c, "Found " + resolveService.serviceInfo.name + " to handle request for " + uri);
        }
        Intent intent3 = new Intent();
        intent3.setComponent(new ComponentName(str, resolveService.serviceInfo.name));
        return intent3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(Uri uri) {
        this.f2721b.remove(uri);
    }

    @MainThread
    @NonNull
    public e3.a<y> b(@NonNull Uri uri, @NonNull Set<p> set, @NonNull Executor executor) {
        b bVar = this.f2721b.get(uri);
        if (bVar != null) {
            return bVar.c();
        }
        Intent d10 = d(this.f2720a, uri, set, true);
        if (d10 == null) {
            return c.a(new IllegalArgumentException("No service exists for scope"));
        }
        b bVar2 = new b(new z(this, uri));
        this.f2721b.put(uri, bVar2);
        new a(this.f2720a, d10, bVar2).executeOnExecutor(executor, new Void[0]);
        return bVar2.c();
    }

    @MainThread
    public boolean f(@NonNull Uri uri, @NonNull Set<p> set) {
        return (this.f2721b.get(uri) == null && d(this.f2720a, uri, set, false) == null) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public void g() {
        for (b unbindService : this.f2721b.values()) {
            this.f2720a.unbindService(unbindService);
        }
        this.f2721b.clear();
    }
}
