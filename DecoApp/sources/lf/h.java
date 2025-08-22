package lf;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.alexa.NbuAlexaIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.alexa.b;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.m;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.nbu.bean.alexa.AccountLinkStatusResult;
import com.tplink.nbu.bean.alexa.ActivateParams;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.core.a;
import java.util.Locale;
import mb.d;
import org.jetbrains.annotations.NotNull;

public class h extends a {

    /* renamed from: j  reason: collision with root package name */
    public static final String f67219j = "com.amazon.dee.app";

    /* renamed from: c  reason: collision with root package name */
    private final b f67220c;

    /* renamed from: d  reason: collision with root package name */
    private final AppDataStoreDAO f67221d;

    /* renamed from: e  reason: collision with root package name */
    private final f0<kf.a> f67222e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f67223f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f67224g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private String f67225h = com.tplink.tpm5.b.f21597h;

    /* renamed from: i  reason: collision with root package name */
    private String f67226i = "";

    public h(@NotNull @NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        this.f67220c = (b) c.a(dVar, NbuAlexaIntegratedRepository.class);
        this.f67221d = AppDataStoreDAO.A();
    }

    private ActivateParams i(String str) {
        String str2;
        if (!str.contains(l.f58371r) || !str.contains(l.f58373t)) {
            return null;
        }
        int indexOf = str.indexOf(l.f58371r) + 5;
        int indexOf2 = str.indexOf(l.f58373t) + 6;
        int indexOf3 = str.indexOf(l.f58374u, indexOf);
        int indexOf4 = str.indexOf(l.f58374u, indexOf2);
        if (indexOf4 <= 0) {
            indexOf4 = str.length();
        }
        if (str.contains(l.f58372s)) {
            int indexOf5 = str.indexOf(l.f58372s) + 6;
            str2 = str.substring(indexOf5, str.indexOf(l.f58374u, indexOf5));
        } else {
            str2 = this.f67226i;
        }
        return new ActivateParams(str.substring(indexOf, indexOf3), str2, str.substring(indexOf2, indexOf4));
    }

    private String n(String str) {
        int indexOf = str.indexOf(l.f58375v) + 13;
        return str.substring(indexOf, str.indexOf(l.f58374u, indexOf));
    }

    private String q(String str) {
        int indexOf = str.indexOf(l.f58372s) + 6;
        int indexOf2 = str.indexOf(l.f58374u, indexOf);
        if (indexOf2 <= 0) {
            indexOf2 = str.length();
        }
        return str.substring(indexOf, indexOf2);
    }

    private String r(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (this.f60392b.d() != null) {
            sb2.append(this.f60392b.d().getCloudUserName());
            sb2.append("_web_inf");
        }
        if (l.f58366m.equals(str)) {
            sb2.append("_");
            str2 = l.f58363j;
        } else {
            if (l.f58367n.equals(str)) {
                sb2.append("_");
                str2 = l.f58364k;
            }
            return sb2.toString();
        }
        sb2.append(str2);
        return sb2.toString();
    }

    private void s(AccountLinkStatusResult accountLinkStatusResult) {
        kf.a aVar;
        f0<kf.a> f0Var;
        if (accountLinkStatusResult != null && !accountLinkStatusResult.isLinkStatus()) {
            if (PlatformUtils.q(getApplication(), f67219j)) {
                this.f67225h = n(accountLinkStatusResult.getAppToAppLinkingUrl());
                this.f67226i = q(accountLinkStatusResult.getAppToAppLinkingUrl());
                f0Var = this.f67222e;
                aVar = new kf.a(true, accountLinkStatusResult.getAppToAppLinkingUrl());
            } else {
                this.f67225h = n(accountLinkStatusResult.getAuthorizationUrl());
                f0Var = this.f67222e;
                aVar = new kf.a(false, accountLinkStatusResult.getAuthorizationUrl());
            }
            f0Var.n(aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(io.reactivex.disposables.b bVar) throws Exception {
        this.f67224g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() throws Exception {
        this.f67224g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        this.f67224g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(io.reactivex.disposables.b bVar) throws Exception {
        this.f67223f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(AccountLinkStatusResult accountLinkStatusResult) throws Exception {
        this.f67223f.n(Boolean.TRUE);
        s(accountLinkStatusResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f67223f.n(Boolean.FALSE);
    }

    public void A(String str) {
        this.f67221d.E0(r(str), Boolean.FALSE);
    }

    public boolean B(String str) {
        return str.startsWith(this.f67225h) && str.contains(l.f58371r) && str.contains(l.f58372s) && str.contains(l.f58373t);
    }

    public void h(String str) {
        ActivateParams i10 = i(str);
        if (i10 != null) {
            this.f67220c.P1(i10).R(new b(this)).L0(new c(this), new d(this));
        }
    }

    public LiveData<kf.a> j() {
        return this.f67222e;
    }

    public void k() {
        this.f67220c.Y1().doOnSubscribe(new e(this)).subscribe(new f(this), new g(this));
    }

    public LiveData<Boolean> l() {
        return this.f67224g;
    }

    public LiveData<Boolean> m() {
        return this.f67223f;
    }

    public String o(String str) {
        TCAccountBean d10 = this.f60392b.d();
        String token = d10 != null ? d10.getToken() : null;
        StringBuilder sb2 = new StringBuilder(str);
        if (!TextUtils.isEmpty(token)) {
            sb2.append("?token=");
            sb2.append(token);
        }
        sb2.append("&locale=");
        sb2.append(m.a(Locale.getDefault()));
        sb2.append("&isHighContrastMode=");
        sb2.append(AccessibilityManager.f58274a.l());
        return sb2.toString();
    }

    public String p(boolean z10, String str, String str2) {
        TCAccountBean d10 = this.f60392b.d();
        String token = d10 != null ? d10.getToken() : null;
        kf.b bVar = new kf.b();
        bVar.q("active");
        bVar.l("Deco");
        bVar.s(token);
        bVar.m(PlatformUtils.m(getApplication()));
        bVar.r("Android");
        bVar.p(Locale.getDefault().getLanguage() + '_' + Locale.getDefault().getCountry());
        bVar.n(z10 ? 1 : 0);
        if (l.f58365l.equals(str)) {
            bVar.t("2.0");
        }
        bVar.o(AccessibilityManager.f58274a.l());
        td.a.k(bVar.toString());
        return String.format("javascript:post('%s', %s);", new Object[]{ok.a.c(str2), bVar.c()});
    }

    public boolean t(String str) {
        return this.f67221d.m(r(str), true);
    }
}
