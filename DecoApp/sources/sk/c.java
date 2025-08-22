package sk;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.RequiresPermission;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tplink.libtpanalytics.core.e;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.libtputility.security.b;
import com.tplink.libtputility.security.c;
import mb.d;
import xc.a;

public class c {

    /* renamed from: j  reason: collision with root package name */
    private static final c f87363j = new c();

    /* renamed from: k  reason: collision with root package name */
    private static final int f87364k = 100;

    /* renamed from: l  reason: collision with root package name */
    private static final String f87365l = "event_custom_bundle";

    /* renamed from: m  reason: collision with root package name */
    private static final String f87366m = "event_action";

    /* renamed from: n  reason: collision with root package name */
    private static final String f87367n = "event_label";

    /* renamed from: o  reason: collision with root package name */
    private static final String f87368o = "event_value";

    /* renamed from: p  reason: collision with root package name */
    private static final String f87369p = "event_screen_name";

    /* renamed from: q  reason: collision with root package name */
    private static final String f87370q = "event_purchase_state";

    /* renamed from: r  reason: collision with root package name */
    private static final String f87371r = "free";

    /* renamed from: s  reason: collision with root package name */
    private static final String f87372s = "paid";

    /* renamed from: a  reason: collision with root package name */
    private FirebaseCrashlytics f87373a = null;

    /* renamed from: b  reason: collision with root package name */
    private com.tplink.libtputility.security.c f87374b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f87375c = false;

    /* renamed from: d  reason: collision with root package name */
    private a f87376d = null;

    /* renamed from: e  reason: collision with root package name */
    private String f87377e;

    /* renamed from: f  reason: collision with root package name */
    private String f87378f;

    /* renamed from: g  reason: collision with root package name */
    private String f87379g;

    /* renamed from: h  reason: collision with root package name */
    private String f87380h;

    /* renamed from: i  reason: collision with root package name */
    private String f87381i;

    private c() {
        b.g(new b(this));
    }

    private void C(String str, String str2, String str3) {
        this.f87373a.setCustomKey("Last Category", this.f87378f);
        this.f87373a.setCustomKey("Current Category", str);
        this.f87373a.setCustomKey("Last Action", this.f87379g);
        this.f87373a.setCustomKey("Current Action", str2);
        this.f87373a.setCustomKey("Last Label", this.f87380h);
        this.f87373a.setCustomKey("Current Label", str3);
        this.f87378f = str;
        this.f87379g = str2;
        this.f87380h = str3;
    }

    private void D(String str, String str2, String str3, String str4) {
        C(str2, str3, str4);
        this.f87373a.setCustomKey("Last Screen", this.f87377e);
        this.f87373a.setCustomKey("Current Screen", str);
        this.f87377e = str;
    }

    private Bundle b(String str, String str2, Long l10) {
        Bundle c10 = c(str, str2, false);
        c10.putLong("event_value", l10.longValue());
        return c10;
    }

    private Bundle c(String str, String str2, boolean z10) {
        Bundle d10 = d(str, false);
        p(d10, "event_label", str2, z10);
        return d10;
    }

    private Bundle d(String str, boolean z10) {
        Bundle bundle = new Bundle();
        p(bundle, "event_action", str, z10);
        return bundle;
    }

    private Bundle e(String str) {
        Bundle bundle = new Bundle();
        p(bundle, f87369p, str, false);
        return bundle;
    }

    private Bundle f(String str, String str2) {
        Bundle e10 = e(str);
        p(e10, "event_action", str2, false);
        p(e10, "event_label", str, false);
        return e10;
    }

    private Bundle g(String str, String str2, String str3) {
        Bundle f10 = f(str, str2);
        p(f10, "event_label", str3, false);
        return f10;
    }

    private Bundle h(String str, String str2, String str3, Long l10) {
        Bundle g10 = g(str, str2, str3);
        g10.putLong("event_value", l10.longValue());
        return g10;
    }

    public static c k() {
        return f87363j;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Exception exc) {
        FirebaseCrashlytics firebaseCrashlytics;
        if (this.f87375c && (firebaseCrashlytics = this.f87373a) != null) {
            firebaseCrashlytics.recordException(exc);
        }
    }

    private void o(String str, Bundle bundle) {
        Bundle bundle2;
        String str2;
        if (!(bundle == null || (str2 = this.f87381i) == null)) {
            p(bundle, f87370q, str2, false);
        }
        if (bundle != null) {
            bundle2 = bundle.getBundle(f87365l);
            bundle.remove(f87365l);
        } else {
            bundle2 = null;
        }
        if (!(!this.f87375c || this.f87373a == null || bundle == null)) {
            String string = bundle.getString("event_action");
            String string2 = bundle.getString("event_label");
            if (bundle.containsKey(f87369p)) {
                D(bundle.getString(f87369p), str, string, string2);
            } else {
                C(str, string, string2);
            }
        }
        if (this.f87375c && this.f87376d != null && bundle2 != null && !xd.b.i(bundle2.getString("event_action"))) {
            try {
                this.f87376d.h(str, bundle2);
            } catch (Exception e10) {
                td.a.f(e10.toString());
            }
        }
    }

    private void p(Bundle bundle, String str, String str2, boolean z10) {
        if (z10) {
            try {
                str2 = this.f87374b.k(str2);
            } catch (Exception e10) {
                td.a.f(e10.toString());
                return;
            }
        }
        if (str2 == null || str2.length() <= 100) {
            bundle.putString(str, str2);
        } else {
            String str3 = str2;
            int i10 = 0;
            while (str3.length() > 100) {
                bundle.putString(str + "_" + i10, str3.substring(0, 100));
                str3 = str3.substring(100);
                i10++;
            }
            bundle.putString(str + "_" + i10, str3);
        }
        if (this.f87376d != null) {
            Bundle bundle2 = bundle.getBundle(f87365l);
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(f87365l, bundle2);
            }
            bundle2.putString(str, str2);
        }
    }

    public static void x(String str, boolean z10) {
        FirebaseCrashlytics firebaseCrashlytics;
        c cVar = f87363j;
        if (cVar != null && (firebaseCrashlytics = cVar.f87373a) != null && cVar.f87375c) {
            firebaseCrashlytics.setCustomKey("mesh_network_context_account", str);
            cVar.f87373a.setCustomKey("mesh_network_context_token", z10 ? ok.a.f87262g : ok.a.f87261f);
        }
    }

    public void A(String str, String str2, String str3, String str4) {
        o(str2, g(str, str3, str4));
    }

    public void B(String str, String str2, String str3, String str4, Long l10) {
        o(str2, h(str, str3, str4, l10));
    }

    public void i() {
        q("", "");
    }

    public void j(boolean z10) {
        this.f87373a.setCrashlyticsCollectionEnabled(z10);
        a aVar = this.f87376d;
        if (aVar != null) {
            if (z10) {
                aVar.k();
            } else {
                aVar.e();
            }
        }
        if (z10 && !this.f87375c) {
            this.f87375c = true;
        }
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    public void l(Application application, d dVar, boolean z10) {
        this.f87373a = FirebaseCrashlytics.getInstance();
        if (dVar != null) {
            a v10 = e.v();
            this.f87376d = v10;
            v10.n(application, dVar, z10);
        }
        j(z10);
        this.f87374b = new c.b().d(PlainEncryptKeyDelegate.e()).a();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @Deprecated
    public void m(Application application, boolean z10) {
        l(application, (d) null, z10);
    }

    public void q(String str, String str2) {
        a aVar = this.f87376d;
        if (aVar != null) {
            aVar.d(str);
            this.f87376d.a(str2);
        }
    }

    public void r(Boolean bool) {
        this.f87381i = bool == null ? null : bool.booleanValue() ? f87372s : "free";
    }

    public void s(String str, String str2) {
        try {
            o(str, d(str2, true));
        } catch (Exception e10) {
            td.a.f(e10.toString());
        }
    }

    public void t(String str, String str2, String str3) {
        try {
            o(str, c(str2, str3, true));
        } catch (Exception e10) {
            td.a.f(e10.toString());
        }
    }

    public void u(String str, String str2) {
        o(str, d(str2, false));
    }

    public void v(String str, String str2, String str3) {
        o(str, c(str2, str3, false));
    }

    public void w(String str, String str2, String str3, Long l10) {
        o(str, b(str2, str3, l10));
    }

    public void y(String str) {
        z(str, "ScreenName", "EnterScreen");
    }

    public void z(String str, String str2, String str3) {
        o(str2, f(str, str3));
    }
}
