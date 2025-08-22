package com.tplink.tpm5.component.more.easymesh.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f62668c = "EASY_MESH";

    /* renamed from: d  reason: collision with root package name */
    private static final String f62669d = "EXTRA_TAG_EASY_MESH";

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<EasyMeshInfoBean>> f62670a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final EasyMeshInfoBean f62671b = new EasyMeshInfoBean();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EasyMeshInfoBean j(EasyMeshInfoBean easyMeshInfoBean, Boolean bool) throws Exception {
        return m(easyMeshInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EasyMeshInfoBean k(Throwable th2) throws Exception {
        return this.f62671b;
    }

    /* access modifiers changed from: private */
    public EasyMeshInfoBean m(EasyMeshInfoBean easyMeshInfoBean) {
        this.f62671b.setEnable(easyMeshInfoBean.isEnable());
        return this.f62671b;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f62668c;
    }

    public LiveData<k<EasyMeshInfoBean>> h() {
        return this.f62670a;
    }

    public z<EasyMeshInfoBean> i() {
        return postRequestForGet(r.R8, null, EasyMeshInfoBean.class, new c(this), (g<Throwable>) null, f62669d, this.f62670a).N1();
    }

    public a l(EasyMeshInfoBean easyMeshInfoBean) {
        return postRequestForSet(r.S8, easyMeshInfoBean, Boolean.class, EasyMeshInfoBean.class, Boolean.TRUE, (Callable) null, new a(this, easyMeshInfoBean), new b(this), f62669d, this.f62670a).t0();
    }
}
