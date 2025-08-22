package fh;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.IPv6ClientBean;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.results.IPv6ClientResult;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.g;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private g f66114e = ((g) t.a(this.f60585c, g.class));

    /* renamed from: f  reason: collision with root package name */
    private k0 f66115f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private d0<List<IPv6ClientBean>> f66116g = new d0<>();

    public c(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        g0 g0Var;
        LiveData liveData;
        d0<List<IPv6ClientBean>> d0Var;
        if (this.f60585c.Z1()) {
            d0Var = this.f66116g;
            liveData = this.f66114e.r();
            g0Var = new a(this);
        } else {
            d0Var = this.f66116g;
            liveData = this.f66115f.m0();
            g0Var = new b(this);
        }
        d0Var.r(liveData, g0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f66116g.n(new ArrayList(((IPv6ClientResult) kVar.c()).getClientList()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(k kVar) {
        List<ClientBean> G0 = this.f66115f.G0();
        if (G0 != null && !G0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (ClientBean next : G0) {
                if (!TextUtils.isEmpty(next.getIpv6())) {
                    IPv6ClientBean iPv6ClientBean = new IPv6ClientBean();
                    iPv6ClientBean.setIp(next.getIpv6());
                    iPv6ClientBean.setMac(next.getMac());
                    iPv6ClientBean.setClientType(next.getClientType());
                    iPv6ClientBean.setName(next.getName());
                    arrayList.add(iPv6ClientBean);
                }
            }
            this.f66116g.n(arrayList);
        }
    }

    public void e() {
        (this.f60585c.Z1() ? this.f66114e.q() : this.f66115f.l0()).subscribe();
    }

    public LiveData<List<IPv6ClientBean>> f() {
        return this.f66116g;
    }
}
