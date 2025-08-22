package zg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.dslwan.repository.a;
import com.tplink.tpm5.component.more.dslwan.repository.bo.DslWanBean;
import com.tplink.tpm5.component.more.dslwan.repository.bo.params.DslWanParams;
import com.tplink.tpm5.component.more.vlan.repository.k;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class e extends h {

    /* renamed from: e  reason: collision with root package name */
    private final a f68457e = ((a) t.a(this.f60585c, a.class));

    /* renamed from: f  reason: collision with root package name */
    private final s f68458f = ((s) t.a(this.f60585c, s.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<DslWanBean> f68459g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f68460h = new f0<>();

    public e(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        this.f68460h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(QsDslWanBean qsDslWanBean) throws Exception {
        this.f68460h.n(Boolean.TRUE);
        s();
        p.t().y2(qsDslWanBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(QsDslWanBean qsDslWanBean, Throwable th2) throws Exception {
        this.f68460h.n(Boolean.FALSE);
        p.t().y2(qsDslWanBean, false);
    }

    private void s() {
        ArrayList arrayList = new ArrayList(this.f68458f.U());
        if (this.f60585c.I8()) {
            arrayList.add(((k) t.a(this.f60585c, k.class)).A());
        }
        z.mergeDelayError(arrayList).subscribe();
    }

    public String f() {
        return this.f60585c.z0();
    }

    public String g() {
        return this.f60585c.r();
    }

    public LiveData<Boolean> h() {
        return this.f68460h;
    }

    public void i() {
        z<DslWanBean> e10 = this.f68457e.e();
        f0<DslWanBean> f0Var = this.f68459g;
        Objects.requireNonNull(f0Var);
        e10.subscribe(new a(f0Var), new b(this));
    }

    public LiveData<DslWanBean> j() {
        return this.f68459g;
    }

    public IPv4InfoBean k() {
        return this.f68458f.D();
    }

    public String l() {
        return ExtensionsKt.u(this.f60585c.g(), getApplication());
    }

    public boolean m() {
        return this.f60585c.b3();
    }

    public boolean n() {
        return this.f60585c.T5();
    }

    public boolean o() {
        return this.f60585c.q8();
    }

    public void t(QsDslWanBean qsDslWanBean) {
        this.f68457e.f(new DslWanParams(qsDslWanBean)).L0(new c(this, qsDslWanBean), new d(this, qsDslWanBean));
    }
}
