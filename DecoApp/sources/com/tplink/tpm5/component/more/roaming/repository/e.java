package com.tplink.tpm5.component.more.roaming.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.roaming.repository.bo.FastRoamingBean;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private boolean f64606a = true;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<Boolean>> f64607b = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean l(FastRoamingBean fastRoamingBean) throws Exception {
        boolean booleanValue = fastRoamingBean.getEnable().booleanValue();
        this.f64606a = booleanValue;
        return Boolean.valueOf(booleanValue);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean m(Boolean bool) throws Exception {
        boolean booleanValue = bool.booleanValue();
        this.f64606a = booleanValue;
        return Boolean.valueOf(booleanValue);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean n(Boolean bool) throws Exception {
        return Boolean.valueOf(this.f64606a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean o(Throwable th2) throws Exception {
        boolean z10 = !this.f64606a;
        this.f64606a = z10;
        return Boolean.valueOf(z10);
    }

    public z<Boolean> i() {
        return postRequestForGet(r.F1, null, FastRoamingBean.class, Boolean.class, new d(this), (g<Throwable>) null, (String) null, this.f64607b).N1();
    }

    public LiveData<k<Boolean>> j() {
        return this.f64607b;
    }

    public boolean k() {
        return this.f64606a;
    }

    public a p(Boolean bool) {
        return postRequestForSet(r.G1, new FastRoamingBean(bool), Boolean.class, Boolean.class, Boolean.TRUE, new a(this, bool), new b(this), new c(this), (String) null, this.f64607b).t0();
    }
}
