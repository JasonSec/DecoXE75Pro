package qi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallBlockingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import org.jetbrains.annotations.NotNull;

public class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87294e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f87295f = new f0<>();

    public c(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() throws Exception {
        this.f87295f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f87295f.n(Boolean.FALSE);
        }
    }

    public void e() {
        this.f87294e.y().subscribe();
    }

    public LiveData<Boolean> f() {
        return this.f87295f;
    }

    public LiveData<k<CallBlockingBean>> g() {
        return this.f87294e.z();
    }

    public boolean h() {
        return this.f60585c.p8();
    }

    public void k(CallBlockingBean callBlockingBean) {
        this.f87294e.j0(callBlockingBean).L0(new a(this), new b(this));
    }
}
