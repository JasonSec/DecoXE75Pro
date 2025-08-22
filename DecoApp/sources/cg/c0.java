package cg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.j;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class c0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final j f53723e = ((j) c.a(this.f60585c.g(), NbuNotificationIntegratedRepository.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f53724f = new SingleLiveEvent<>();

    public c0(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(b bVar) throws Exception {
        this.f53724f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() throws Exception {
        this.f53724f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(Throwable th2) throws Exception {
        this.f53724f.n(Boolean.FALSE);
    }

    public LiveData<Boolean> f() {
        return this.f53724f;
    }

    public void j(boolean z10, Integer num) {
        j jVar = this.f53723e;
        String B = this.f60585c.B();
        Integer valueOf = Integer.valueOf(z10 ? 1 : 0);
        if (!z10) {
            num = null;
        }
        jVar.J1(B, 1, valueOf, num).R(new z(this)).L0(new a0(this), new b0(this));
    }
}
