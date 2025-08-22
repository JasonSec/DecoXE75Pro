package com.tplink.tpm5.component.parentalcontrol.scaffold.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.parentalcontrol.scaffold.repository.bo.HomeCareServerInfoBean;
import io.reactivex.disposables.b;
import io.reactivex.z;

@Deprecated
public class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f75680c = "HomeCareModel";

    /* renamed from: d  reason: collision with root package name */
    private static final String f75681d = "mLocalHomeCareInfoBean";

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f75682a = false;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<HomeCareServerInfoBean>> f75683b = new f0<>();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ HomeCareServerInfoBean j(HomeCareServerInfoBean homeCareServerInfoBean) throws Exception {
        return homeCareServerInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Throwable th2) throws Exception {
        this.f75682a = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(b bVar) throws Exception {
        this.f75682a = true;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f75680c;
    }

    public LiveData<k<HomeCareServerInfoBean>> h() {
        return this.f75683b;
    }

    public z<HomeCareServerInfoBean> i() {
        return postRequestForGet(r.Q2, null, HomeCareServerInfoBean.class, new a(), new b(this), f75681d, this.f75683b).U(new c(this)).N1();
    }

    public z<HomeCareServerInfoBean> m() {
        return this.f75682a ? z.empty() : i();
    }
}
