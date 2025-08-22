package fg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.backhaul.repository.bo.DedicatedBackhaulBean;
import com.tplink.tpm5.component.more.backhaul.repository.k;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;

public class h extends com.tplink.tpm5.component.core.h {

    /* renamed from: e  reason: collision with root package name */
    private final k f66110e = ((k) t.a(this.f60585c, k.class));

    /* renamed from: f  reason: collision with root package name */
    private final MeshWirelessRepository f66111f = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    public h(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DedicatedBackhaulBean i(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar == null) {
            return null;
        }
        return (DedicatedBackhaulBean) kVar.c();
    }

    public void d() {
        this.f66111f.n0().subscribe();
        if (this.f60585c.b8()) {
            this.f66111f.r0().subscribe();
        }
    }

    public LiveData<DedicatedBackhaulBean> e() {
        return r0.b(this.f66110e.i(), new g());
    }

    public void f() {
        this.f66110e.j().subscribe();
        d();
    }

    public boolean g() {
        WirelessInfoBean wirelessInfoBean;
        if (this.f66111f.p0().f() == null || (wirelessInfoBean = (WirelessInfoBean) this.f66111f.p0().f().c()) == null) {
            return false;
        }
        return wirelessInfoBean.isWirelessHostBand6GEnable() || wirelessInfoBean.isWirelessGuestBand6GEnable();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r0 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean) r3.f66111f.s0().f().c();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h() {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r0 = r3.f66111f
            androidx.lifecycle.LiveData r0 = r0.s0()
            java.lang.Object r0 = r0.f()
            r1 = 0
            if (r0 == 0) goto L_0x0032
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r0 = r3.f66111f
            androidx.lifecycle.LiveData r0 = r0.s0()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean r0 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean) r0
            if (r0 == 0) goto L_0x0032
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean r2 = r0.getMlo()
            if (r2 == 0) goto L_0x0032
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean r0 = r0.getMlo()
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto L_0x0032
            r1 = 1
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fg.h.h():boolean");
    }

    public void j(DedicatedBackhaulBean dedicatedBackhaulBean) {
        this.f66110e.o(dedicatedBackhaulBean).J0();
    }
}
