package th;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.beamforming.repository.e;
import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean;
import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaMode;
import com.tplink.tpm5.component.more.ofdma.repository.d;
import io.reactivex.schedulers.b;

public class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f68093e = ((d) t.a(this.f60585c, d.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f68094f = ((e) t.a(this.f60585c, e.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f68095g = new SingleLiveEvent<>();

    public c(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Throwable th2) throws Exception {
        this.f68095g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(boolean z10) throws Exception {
        if (z10 && j()) {
            this.f68094f.j().subscribe();
        }
    }

    public void e(@OfdmaMode String str) {
        this.f68093e.l(new OfdmaBean(true, str)).O(new a(this)).N0(b.d()).J0();
    }

    public void f(boolean z10) {
        this.f68093e.l(new OfdmaBean(z10)).N0(b.d()).K0(new b(this, z10));
    }

    public LiveData<Boolean> g() {
        return this.f68095g;
    }

    public void h() {
        this.f68093e.h().subscribeOn(b.d()).subscribe();
    }

    public LiveData<k<OfdmaBean>> i() {
        return this.f68093e.i();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r0 = (com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean) r2.f68094f.k().f().c();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j() {
        /*
            r2 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r2.f60585c
            boolean r0 = r0.G1()
            r1 = 1
            if (r0 == 0) goto L_0x0031
            com.tplink.tpm5.component.more.beamforming.repository.e r0 = r2.f68094f
            androidx.lifecycle.LiveData r0 = r0.k()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x0031
            com.tplink.tpm5.component.more.beamforming.repository.e r0 = r2.f68094f
            androidx.lifecycle.LiveData r0 = r0.k()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean r0 = (com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean) r0
            if (r0 == 0) goto L_0x0031
            boolean r0 = r0.isEnable()
            if (r0 != 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r1 = 0
        L_0x0031:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: th.c.j():boolean");
    }

    public boolean k() {
        return this.f60585c.x6();
    }
}
