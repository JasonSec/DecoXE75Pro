package com.tplink.tpm5.component.more.dslsetting.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.dslsetting.repository.bo.DSLSettingBean;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private DSLSettingBean f62623a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<DSLSettingBean>> f62624b = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DSLSettingBean k(DSLSettingBean dSLSettingBean) throws Exception {
        this.f62623a = dSLSettingBean;
        return dSLSettingBean;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DSLSettingBean l(DSLSettingBean dSLSettingBean) throws Exception {
        return dSLSettingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DSLSettingBean m(DSLSettingBean dSLSettingBean, Boolean bool) throws Exception {
        this.f62623a = dSLSettingBean;
        return dSLSettingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DSLSettingBean n(Throwable th2) throws Exception {
        return this.f62623a;
    }

    public z<DSLSettingBean> i() {
        return postRequestForGet(r.f56417r4, null, DSLSettingBean.class, new d(this), (g<Throwable>) null, (String) null, this.f62624b).N1();
    }

    public LiveData<k<DSLSettingBean>> j() {
        return this.f62624b;
    }

    public a o(DSLSettingBean dSLSettingBean) {
        return postRequestForSet(r.f56428s4, dSLSettingBean, Boolean.class, DSLSettingBean.class, Boolean.TRUE, new a(dSLSettingBean), new b(this, dSLSettingBean), new c(this), (String) null, this.f62624b).t0();
    }
}
