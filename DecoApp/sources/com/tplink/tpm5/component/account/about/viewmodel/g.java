package com.tplink.tpm5.component.account.about.viewmodel;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.m;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.analysis.repository.bo.params.DataAnalysisSetParams;
import com.tplink.tpm5.component.analysis.repository.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import hf.a;
import io.reactivex.disposables.b;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public class g extends h {

    /* renamed from: e  reason: collision with root package name */
    private final c f58259e = ((c) t.a(this.f60585c, c.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f58260f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    protected final SingleLiveEvent2<Boolean> f58261g = new SingleLiveEvent2<>();

    public g(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(b bVar) throws Exception {
        this.f58261g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f58261g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f58261g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(DataAnalysisSetParams dataAnalysisSetParams) throws Exception {
        boolean z10 = dataAnalysisSetParams != null && Boolean.TRUE.equals(dataAnalysisSetParams.getEnable());
        this.f58260f.n(Boolean.valueOf(z10));
        v(m(), z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        this.f58260f.n(Boolean.FALSE);
    }

    private void v(boolean z10, boolean z11) {
        p.t().T0(this.f60585c.z(), z10, z11);
    }

    public void h(boolean z10) {
        if (n()) {
            this.f58259e.e(z10).R(new d(this)).L0(new e(this), new f(this));
        }
    }

    public void i() {
        if (n()) {
            this.f58259e.f().doOnNext(new b(this)).doOnError(new c(this)).subscribe();
        }
    }

    public LiveData<Boolean> j() {
        return this.f58260f;
    }

    public LiveData<Boolean> k() {
        return this.f58261g;
    }

    public String l(Context context) {
        String str;
        String str2;
        String str3;
        String m10 = PlatformUtils.m(getApplication());
        String lowerCase = (AppPlatform.ANDROID + Build.VERSION.RELEASE).toLowerCase();
        String str4 = Build.BRAND;
        String str5 = "";
        if (str4 == null || (str2 = Build.MODEL) == null || (str3 = Build.DEVICE) == null) {
            str = str5;
        } else {
            str = str4 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2 + "(" + str3 + ")";
        }
        TCAccountBean d10 = this.f60392b.d();
        String a10 = m.a(Locale.getDefault());
        if (!(d10 == null || d10.getCloudUserName() == null)) {
            str5 = d10.getCloudUserName();
        }
        String e10 = PlatformUtils.e(context);
        a aVar = new a();
        aVar.l(com.tplink.tpm5.b.f21605p);
        aVar.s(ExtensionsKt.r(context));
        aVar.r(lowerCase);
        aVar.m(m10);
        aVar.q(e10);
        aVar.o(a10);
        aVar.k("TPLINK");
        aVar.n(str5);
        aVar.p(str);
        return aVar.toString();
    }

    public boolean m() {
        return this.f58259e.h();
    }

    public boolean n() {
        return this.f60585c.E2();
    }

    public void t(boolean z10, boolean z11) {
        u(z10);
        p.t().U0(z10, z11);
    }

    public void u(boolean z10) {
        this.f58259e.j(z10);
        sk.c.k().j(z10);
    }

    public void w(boolean z10, boolean z11) {
        p.t().U0(z10, z11);
    }
}
