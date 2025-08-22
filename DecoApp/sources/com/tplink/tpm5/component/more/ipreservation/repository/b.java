package com.tplink.tpm5.component.more.ipreservation.repository;

import androidx.collection.a;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ClientLeaseBean;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ClientLeaseListBean;
import io.reactivex.z;
import java.util.Map;

public class b extends d {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, ClientLeaseBean> f63443a = new a();

    protected b(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(ClientLeaseListBean clientLeaseListBean) throws Exception {
        a aVar = new a();
        for (ClientLeaseBean next : clientLeaseListBean.getClientLeaseList()) {
            aVar.put(next.getIp(), next);
        }
        this.f63443a.clear();
        this.f63443a.putAll(aVar);
    }

    public Map<String, ClientLeaseBean> f() {
        return this.f63443a;
    }

    public z<ClientLeaseListBean> g() {
        return postRequestForGet(r.L2, null, ClientLeaseListBean.class).V(new a(this)).N1();
    }
}
