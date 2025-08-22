package fh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.results.FirewallResult;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.g;
import io.reactivex.disposables.b;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class t extends h {

    /* renamed from: e  reason: collision with root package name */
    private final g f66141e = ((g) com.tplink.libtpnetwork.mesh.context.base.t.a(this.f60585c, g.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f66142f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f66143g = new SingleLiveEvent<>();

    public t(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(b bVar) throws Exception {
        this.f66143g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f66143g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f66143g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List r(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((FirewallResult) kVar.c()).getFirewallList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        this.f66142f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        this.f66142f.n(Boolean.TRUE);
    }

    public void i(FirewallBean firewallBean) {
        this.f66141e.B(firewallBean).R(new p(this)).M(new q(this)).O(new r(this)).J0();
    }

    public LiveData<Boolean> j() {
        return this.f66143g;
    }

    public LiveData<Boolean> k() {
        return this.f66142f;
    }

    public int l() {
        return this.f66141e.o();
    }

    public LiveData<List<FirewallBean>> m() {
        return r0.b(this.f66141e.p(), new s());
    }

    public void n() {
        this.f66141e.s().doOnSubscribe(new n(this)).doOnTerminate(new o(this)).subscribe();
    }
}
