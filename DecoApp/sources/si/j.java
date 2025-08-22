package si;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallForwardingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.RuleRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import org.jetbrains.annotations.NotNull;

public class j extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87351e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f87352f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f87353g = new f0<>();

    public j(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() throws Exception {
        this.f87352f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Throwable th2) throws Exception {
        this.f87352f.n(Boolean.FALSE);
    }

    public void e() {
        this.f87351e.A().subscribe();
    }

    public LiveData<k<CallForwardingBean>> f() {
        return this.f87351e.B();
    }

    public LiveData<Boolean> g() {
        return this.f87353g;
    }

    public LiveData<Boolean> h() {
        return this.f87352f;
    }

    public boolean i() {
        return this.f60585c.J2();
    }

    public boolean j() {
        return this.f60585c.p8();
    }

    public void m(RuleBean ruleBean) {
        this.f87351e.Z(ruleBean).J0();
    }

    public void n(RuleRemoveParams ruleRemoveParams) {
        this.f87351e.d0(ruleRemoveParams).L0(new h(this), new i(this));
    }
}
