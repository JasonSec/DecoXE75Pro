package yh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.preamblepuncturing.repository.bo.PreamblePuncturingBean;
import io.reactivex.disposables.b;

public class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.preamblepuncturing.repository.d f68437e = ((com.tplink.tpm5.component.more.preamblepuncturing.repository.d) t.a(this.f60585c, com.tplink.tpm5.component.more.preamblepuncturing.repository.d.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f68438f = new SingleLiveEvent<>();

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(b bVar) throws Exception {
        this.f68438f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() throws Exception {
        this.f68438f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Throwable th2) throws Exception {
        this.f68438f.n(Boolean.FALSE);
    }

    public LiveData<k<PreamblePuncturingBean>> f() {
        return this.f68437e.h();
    }

    public void g() {
        this.f68437e.i().subscribe();
    }

    public LiveData<Boolean> h() {
        return this.f68438f;
    }

    public boolean i() {
        return this.f60585c.a7();
    }

    public void m(PreamblePuncturingBean preamblePuncturingBean) {
        this.f68437e.m(preamblePuncturingBean).R(new a(this)).M(new b(this)).O(new c(this)).J0();
    }
}
