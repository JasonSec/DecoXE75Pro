package com.tplink.tpm5.component.more.bridgeport.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.bridgeport.repository.bo.BridgePortBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class c extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f61424c = "BridgePort";

    /* renamed from: d  reason: collision with root package name */
    private static final String f61425d = "mBridgePortResultBean";

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<BridgePortBean>> f61426a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private BridgePortBean f61427b;

    protected c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BridgePortBean i(BridgePortBean bridgePortBean) throws Exception {
        this.f61427b = bridgePortBean;
        return bridgePortBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BridgePortBean j(int i10, Boolean bool) throws Exception {
        if (this.f61427b == null) {
            this.f61427b = new BridgePortBean();
        }
        this.f61427b.setBridgePort(Integer.valueOf(i10));
        return this.f61427b;
    }

    public LiveData<k<BridgePortBean>> g() {
        return this.f61426a;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f61424c;
    }

    public z<BridgePortBean> h() {
        return postRequestForGet(r.f56332j8, null, BridgePortBean.class, new b(this), (g<Throwable>) null, f61425d, this.f61426a).N1();
    }

    public a k(int i10) {
        return postRequestForSet(r.f56344k8, new BridgePortBean(i10), Boolean.class, BridgePortBean.class, Boolean.TRUE, (Callable) null, new a(this, i10), (o) null, f61425d, this.f61426a).t0();
    }
}
