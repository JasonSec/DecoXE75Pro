package com.tplink.tpm5.component.more.smartdhcp.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.smartdhcp.repository.bo.SmartDHCPBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private SmartDHCPBean f64931a = new SmartDHCPBean();

    /* renamed from: b  reason: collision with root package name */
    private SmartDHCPBean f64932b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<SmartDHCPBean>> f64933c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmartDHCPBean m(long j10, Boolean bool) throws Exception {
        r(j10);
        return this.f64931a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SmartDHCPBean n(long j10, Throwable th2) throws Exception {
        return o(j10);
    }

    private SmartDHCPBean o(long j10) {
        SmartDHCPBean smartDHCPBean = this.f64932b;
        if (smartDHCPBean == null || j10 < smartDHCPBean.getTimestamp()) {
            return null;
        }
        this.f64932b.setEnable(this.f64931a.isEnable());
        this.f64932b.setTimestamp(this.f64931a.getTimestamp());
        return this.f64932b;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public SmartDHCPBean l(long j10, boolean z10) {
        if (this.f64932b == null) {
            this.f64932b = new SmartDHCPBean();
        }
        this.f64932b.setTimestamp(j10);
        this.f64932b.setEnable(z10);
        return this.f64932b;
    }

    /* access modifiers changed from: private */
    public SmartDHCPBean q(SmartDHCPBean smartDHCPBean) {
        this.f64931a = smartDHCPBean;
        this.f64932b = (SmartDHCPBean) a.a(smartDHCPBean);
        return this.f64931a;
    }

    private void r(long j10) {
        SmartDHCPBean smartDHCPBean;
        if (this.f64931a == null) {
            smartDHCPBean = new SmartDHCPBean(this.f64932b.isEnable());
            this.f64931a = smartDHCPBean;
        } else if (j10 >= this.f64932b.getTimestamp()) {
            this.f64931a.setEnable(this.f64932b.isEnable());
            smartDHCPBean = this.f64931a;
        } else {
            return;
        }
        smartDHCPBean.setTimestamp(this.f64932b.getTimestamp());
    }

    public io.reactivex.a i(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return postRequestForSet(r.f56359m1, new SmartDHCPBean(z10), Boolean.class, SmartDHCPBean.class, Boolean.TRUE, new b(this, currentTimeMillis, z10), new c(this, currentTimeMillis), new d(this, currentTimeMillis), (String) null, this.f64933c).t0();
    }

    public z<SmartDHCPBean> j() {
        return postRequestForGet(r.f56348l1, null, SmartDHCPBean.class, new a(this), (g<Throwable>) null, (String) null, this.f64933c).N1();
    }

    public LiveData<k<SmartDHCPBean>> k() {
        return this.f64933c;
    }
}
