package aj;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.disposables.b;
import java.util.Collections;
import org.jetbrains.annotations.NotNull;

public class j extends h {

    /* renamed from: e  reason: collision with root package name */
    private final v0 f68479e = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f68480f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f68481g = new SingleLiveEvent2<>();

    public j(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f68481g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        this.f68481g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(b bVar) throws Exception {
        this.f68480f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() throws Exception {
        this.f68480f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68480f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68480f.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(b bVar) throws Exception {
        this.f68480f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() throws Exception {
        this.f68480f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68480f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68480f.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(b bVar) throws Exception {
        this.f68481g.n(null);
    }

    public void C(ContactBean contactBean) {
        this.f68479e.W0(contactBean).R(new d(this)).M(new e(this)).O(new f(this)).J0();
    }

    public void D(String str) {
        this.f68479e.h1(Collections.singletonList(str)).R(new a(this)).L0(new b(this), new c(this));
    }

    public void l(ContactBean contactBean) {
        this.f68479e.I(contactBean).doOnSubscribe(new g(this)).doOnComplete(new h(this)).doOnError(new i(this)).subscribe();
    }

    public LiveData<k<ContactInfoResult>> m() {
        return this.f68479e.R();
    }

    public LiveData<Integer> n() {
        return this.f68480f;
    }

    public void o() {
        this.f68479e.S().subscribe();
    }

    public int p() {
        return this.f68479e.T();
    }

    public LiveData<Boolean> q() {
        return this.f68481g;
    }

    public boolean r() {
        return this.f68479e.r0();
    }

    public boolean s() {
        return this.f60585c.p8();
    }
}
