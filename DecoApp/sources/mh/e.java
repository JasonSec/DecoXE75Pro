package mh;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import com.tplink.tpm5.component.more.lan.repository.i;
import org.jetbrains.annotations.NotNull;

public class e extends h {

    /* renamed from: e  reason: collision with root package name */
    private final i f67364e = ((i) t.a(this.f60585c, i.class));

    public e(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DHCPServerBean m(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (DHCPServerBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ LanIPResult n(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (LanIPResult) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(DHCPServerBean dHCPServerBean) throws Exception {
        p.t().s2(dHCPServerBean, true);
        if (this.f60585c.T5()) {
            this.f67364e.o().subscribe();
        }
    }

    public LiveData<DHCPServerBean> g() {
        return r0.b(this.f67364e.m(), new d());
    }

    public void h() {
        this.f67364e.n().subscribe();
    }

    public void i() {
        this.f67364e.o().subscribe();
    }

    public LiveData<LanIPResult> j() {
        return r0.b(this.f67364e.q(), new c());
    }

    public boolean k(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str.equals(str2);
    }

    public boolean l() {
        return this.f60585c.a3();
    }

    public void q(DHCPServerBean dHCPServerBean) {
        this.f67364e.B(dHCPServerBean).L0(new a(this, dHCPServerBean), new b(dHCPServerBean));
    }
}
