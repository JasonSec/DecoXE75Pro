package com.tplink.tpm5.component.more.datasetting.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.o;

public class b extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<DataSettingBean>> f62326a = new f0<>();

    protected b(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DataSettingBean j(DataSettingBean dataSettingBean, Boolean bool) throws Exception {
        return dataSettingBean;
    }

    public z<DataSettingBean> f() {
        return postRequestForGet(h(), null, DataSettingBean.class, this.f62326a).N1();
    }

    public LiveData<k<DataSettingBean>> g() {
        return this.f62326a;
    }

    /* access modifiers changed from: protected */
    public short h() {
        return r.J3;
    }

    /* access modifiers changed from: protected */
    public short i() {
        return r.K3;
    }

    public a k(DataSettingBean dataSettingBean) {
        return postRequestForSet(i(), dataSettingBean, Boolean.class, DataSettingBean.class, Boolean.TRUE, (Callable) null, new a(dataSettingBean), (o) null, (String) null, this.f62326a).t0();
    }
}
