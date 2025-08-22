package qi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallBlockingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class n extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87308e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f87309f = new f0<>();

    public n(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(b bVar) throws Exception {
        this.f87309f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() throws Exception {
        this.f87309f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Throwable th2) throws Exception {
        this.f87309f.n(Boolean.FALSE);
    }

    public LiveData<k<CallBlockingBean>> f() {
        return this.f87308e.z();
    }

    public LiveData<Boolean> g() {
        return this.f87309f;
    }

    public boolean h() {
        return this.f60585c.p8();
    }

    public void l(NumberParams numberParams) {
        this.f87308e.c0(numberParams).R(new k(this)).L0(new l(this), new m(this));
    }
}
