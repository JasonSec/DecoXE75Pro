package gg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.bandwidthenhance.repository.bo.BandwidthEnhanceBean;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class e extends h {

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.bandwidthenhance.repository.e f66158e = ((com.tplink.tpm5.component.more.bandwidthenhance.repository.e) t.a(this.f60585c, com.tplink.tpm5.component.more.bandwidthenhance.repository.e.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f66159f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private boolean f66160g;

    public e(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(b bVar) throws Exception {
        this.f66159f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n() throws Exception {
        this.f66159f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        this.f66159f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean p(k kVar) {
        boolean z10 = (kVar == null || kVar.c() == null || !((BandwidthEnhanceBean) kVar.c()).isEnableHt160()) ? false : true;
        this.f66160g = z10;
        return Boolean.valueOf(z10);
    }

    public void g(boolean z10) {
        this.f66158e.i(z10).R(new a(this)).L0(new b(this), new c(this));
    }

    public void h() {
        this.f66158e.j().subscribe();
    }

    public LiveData<Boolean> i() {
        return this.f66159f;
    }

    public LiveData<Boolean> j() {
        return r0.b(this.f66158e.k(), new d(this));
    }

    public boolean k() {
        return this.f60585c.z1();
    }

    public boolean l() {
        return this.f66160g;
    }
}
