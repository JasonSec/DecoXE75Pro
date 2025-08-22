package com.tplink.tpm5.component.more.systemtime.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.systemtime.repository.bo.SystemTimeBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;

public class c extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<SystemTimeBean>> f65403a = new f0<>();

    protected c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SystemTimeBean i(k kVar, SystemTimeBean systemTimeBean, Boolean bool) throws Exception {
        if (!(kVar == null || kVar.c() == null)) {
            systemTimeBean.setTime(((SystemTimeBean) kVar.c()).getTime());
        }
        return systemTimeBean;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SystemTimeBean j(k kVar, Throwable th2) throws Exception {
        if (kVar == null || kVar.c() == null) {
            return null;
        }
        return (SystemTimeBean) kVar.c();
    }

    public z<SystemTimeBean> g() {
        return postRequestForGet((short) r.f56220a4, null, SystemTimeBean.class, this.f65403a).N1();
    }

    public LiveData<k<SystemTimeBean>> h() {
        return this.f65403a;
    }

    public a k(SystemTimeBean systemTimeBean) {
        k f10 = this.f65403a.f();
        return postRequestForSet(r.f56232b4, systemTimeBean, Boolean.class, SystemTimeBean.class, Boolean.TRUE, (Callable) null, new a(f10, systemTimeBean), new b(f10), (String) null, this.f65403a).t0();
    }
}
