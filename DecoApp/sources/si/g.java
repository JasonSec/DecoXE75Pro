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
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.RuleIdResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class g extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87346e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final v0 f87347f = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f87348g = new f0<>();

    public g(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        this.f87348g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(RuleIdResult ruleIdResult) throws Exception {
        this.f87348g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        this.f87348g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(b bVar) throws Exception {
        this.f87348g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() throws Exception {
        this.f87348g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        this.f87348g.n(Boolean.FALSE);
    }

    public void i(RuleBean ruleBean) {
        this.f87346e.u(ruleBean).doOnSubscribe(new d(this)).subscribe(new e(this), new f(this));
    }

    public LiveData<k<CallForwardingBean>> j() {
        return this.f87346e.B();
    }

    public LiveData<k<ContactInfoResult>> k() {
        return this.f87347f.R();
    }

    public LiveData<Boolean> l() {
        return this.f87348g;
    }

    public boolean m() {
        return this.f60585c.J2();
    }

    public void t(RuleBean ruleBean) {
        this.f87346e.Z(ruleBean).R(new a(this)).L0(new b(this), new c(this));
    }
}
