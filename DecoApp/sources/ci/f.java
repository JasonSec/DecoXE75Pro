package ci;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.report.tm.repository.bo.MonthlyReportMgrBean;
import com.tplink.tpm5.component.more.report.tm.repository.d;
import com.tplink.tpm5.component.network.message.repository.p;
import io.reactivex.a;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class f extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f53778e = ((d) t.a(this.f60585c, d.class));

    /* renamed from: f  reason: collision with root package name */
    private final p f53779f = ((p) t.a(this.f60585c, p.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f53780g = new SingleLiveEvent<>();

    public f(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() throws Exception {
        this.f53779f.x();
        this.f53778e.h();
        this.f53780g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Throwable th2) throws Exception {
        this.f53780g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() throws Exception {
        this.f53779f.x();
        this.f53780g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(Throwable th2) throws Exception {
        this.f53780g.n(Boolean.FALSE);
    }

    public void g() {
        this.f53778e.j().J0();
    }

    public LiveData<k<MonthlyReportMgrBean>> h() {
        return this.f53778e.k();
    }

    public LiveData<Boolean> i() {
        return this.f53780g;
    }

    public void n() {
        this.f53778e.q().M(new d(this)).O(new e(this)).J0();
    }

    public void o() {
        if (this.f60585c.n6()) {
            n();
        } else {
            p();
        }
    }

    public void p() {
        this.f53778e.q().M(new b(this)).O(new c(this)).J0();
    }

    public void q(boolean z10) {
        a s10 = this.f53778e.s(z10);
        d dVar = this.f53778e;
        Objects.requireNonNull(dVar);
        s10.M(new a(dVar)).J0();
    }
}
