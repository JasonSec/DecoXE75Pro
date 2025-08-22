package qi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.NumberIdResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class j extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87302e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f87303f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Integer> f87304g = new f0<>();

    public j(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(b bVar) throws Exception {
        this.f87303f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(NumberIdResult numberIdResult) throws Exception {
        this.f87303f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f87303f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f87303f.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(b bVar) throws Exception {
        this.f87304g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f87304g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f87304g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f87304g.n(1);
        }
    }

    public void i(NumberParams numberParams) {
        this.f87302e.t(numberParams).doOnSubscribe(new g(this)).subscribe(new h(this), new i(this));
    }

    public LiveData<Integer> j() {
        return this.f87303f;
    }

    public LiveData<Integer> k() {
        return this.f87304g;
    }

    public void r(NumberParams numberParams) {
        this.f87302e.Y(numberParams).R(new d(this)).L0(new e(this), new f(this));
    }
}
