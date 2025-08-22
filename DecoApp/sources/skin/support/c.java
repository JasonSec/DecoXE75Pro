package skin.support;

import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import skin.support.app.d;
import skin.support.content.res.e;

public class c {

    /* renamed from: h  reason: collision with root package name */
    public static final int f103915h = -1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f103916i = 0;

    /* renamed from: j  reason: collision with root package name */
    public static final int f103917j = 1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f103918k = 2;

    /* renamed from: l  reason: collision with root package name */
    private static volatile c f103919l;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Object f103920a = new Object();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Context f103921b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f103922c = false;

    /* renamed from: d  reason: collision with root package name */
    private final List<d> f103923d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final SparseArray<C0744c> f103924e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final hq.c f103925f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final skin.support.app.a f103926g;

    private class a extends AsyncTask<String, Void, String> {

        /* renamed from: a  reason: collision with root package name */
        private final b f103927a;

        /* renamed from: b  reason: collision with root package name */
        private final C0744c f103928b;

        a(@Nullable b bVar, @NonNull C0744c cVar) {
            this.f103927a = bVar;
            this.f103928b = cVar;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public String doInBackground(String... strArr) {
            synchronized (c.this.f103920a) {
                while (c.this.f103922c) {
                    try {
                        c.this.f103920a.wait();
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                }
                boolean unused = c.this.f103922c = true;
            }
            try {
                if (strArr.length == 1) {
                    if (!TextUtils.isEmpty(this.f103928b.b(c.this.f103921b, strArr[0]))) {
                        return strArr[0];
                    }
                    this.f103928b.d(c.this.f103921b);
                    return "";
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            c.this.m().get(-1).d(c.this.f103921b);
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(String str) {
            synchronized (c.this.f103920a) {
                if (str != null) {
                    c.this.f103925f.g(str).h(this.f103928b.getType()).a();
                    c.this.f103926g.e();
                    b bVar = this.f103927a;
                    if (bVar != null) {
                        bVar.onSuccess();
                    }
                } else {
                    c.this.f103925f.g("").h(-1).a();
                    b bVar2 = this.f103927a;
                    if (bVar2 != null) {
                        bVar2.a("皮肤资源获取失败");
                    }
                }
                boolean unused = c.this.f103922c = false;
                c.this.f103920a.notifyAll();
            }
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            b bVar = this.f103927a;
            if (bVar != null) {
                bVar.onStart();
            }
        }
    }

    public interface b {
        void a(String str);

        void onStart();

        void onSuccess();
    }

    /* renamed from: skin.support.c$c  reason: collision with other inner class name */
    public interface C0744c {
        Drawable a(Context context, String str, int i10);

        String b(Context context, String str);

        String c(Context context, String str, int i10);

        void d(Context context);

        ColorStateList e(Context context, String str, int i10);

        ColorStateList f(Context context, String str, int i10);

        int getType();
    }

    private c(Context context) {
        SparseArray<C0744c> sparseArray = new SparseArray<>();
        this.f103924e = sparseArray;
        this.f103921b = context.getApplicationContext();
        e h10 = e.h();
        sparseArray.put(-1, new skin.support.load.d());
        sparseArray.put(0, new skin.support.load.b(h10));
        sparseArray.put(1, new skin.support.load.c(h10));
        sparseArray.put(2, new skin.support.load.e(h10));
        hq.c.f(context);
        this.f103925f = hq.c.b();
        this.f103926g = skin.support.app.a.n((Application) context);
    }

    public static c l() {
        return f103919l;
    }

    private static c n(Context context) {
        if (f103919l == null) {
            synchronized (c.class) {
                if (f103919l == null) {
                    f103919l = new c(context);
                }
            }
        }
        return f103919l;
    }

    public static c x(Application application) {
        n(application);
        return f103919l;
    }

    public c g(d dVar) {
        this.f103923d.add(dVar);
        return this;
    }

    public c h(String... strArr) {
        this.f103926g.k(Arrays.asList(strArr));
        return this;
    }

    public c i(C0744c cVar) {
        this.f103924e.put(cVar.getType(), cVar);
        return this;
    }

    public Context j() {
        return this.f103921b;
    }

    public List<d> k() {
        return this.f103923d;
    }

    public SparseArray<C0744c> m() {
        return this.f103924e;
    }

    public boolean o(Context context) {
        return this.f103926g.p(context);
    }

    public AsyncTask<String, Void, String> p() {
        return s((b) null);
    }

    public AsyncTask<String, Void, String> q(String str, int i10) {
        return r(str, (b) null, i10);
    }

    public AsyncTask<String, Void, String> r(String str, b bVar, int i10) {
        C0744c cVar = this.f103924e.get(i10);
        if (cVar == null) {
            return null;
        }
        return new a(bVar, cVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[]{str});
    }

    public AsyncTask<String, Void, String> s(b bVar) {
        String c10 = this.f103925f.c();
        int d10 = this.f103925f.d();
        if (TextUtils.isEmpty(c10) || d10 == -1) {
            return null;
        }
        return r(c10, bVar, d10);
    }

    public void t() {
        this.f103926g.e();
    }

    public void u() {
        q("", -1);
    }

    public c v(boolean z10) {
        this.f103926g.s(z10);
        return this;
    }

    public c w(boolean z10) {
        this.f103926g.t(z10);
        return this;
    }
}
