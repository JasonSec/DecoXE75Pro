package com.tplink.tpm5.component.more.dmz.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.alibaba.android.arouter.utils.f;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.dmz.repository.bo.DMZSetting;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<DMZSetting>> f62535a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private DMZSetting f62536b;

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DMZSetting l(DMZSetting dMZSetting) throws Exception {
        DMZSetting dMZSetting2;
        if (f.d(dMZSetting.getIp()) && (dMZSetting2 = this.f62536b) != null) {
            dMZSetting.setIp(dMZSetting2.getIp());
        }
        return dMZSetting;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DMZSetting m(DMZSetting dMZSetting, Boolean bool) throws Exception {
        return p(dMZSetting);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DMZSetting n(Throwable th2) throws Exception {
        return this.f62536b;
    }

    /* access modifiers changed from: private */
    public DMZSetting p(DMZSetting dMZSetting) {
        if (this.f62536b == null) {
            this.f62536b = new DMZSetting();
        }
        if (dMZSetting != null) {
            this.f62536b.setEnable(dMZSetting.isEnable());
            if (!f.d(dMZSetting.getIp())) {
                this.f62536b.setIp(dMZSetting.getIp());
            }
        }
        return this.f62536b;
    }

    public DMZSetting i() {
        return this.f62536b;
    }

    public LiveData<k<DMZSetting>> j() {
        return this.f62535a;
    }

    public z<DMZSetting> k() {
        return postRequestForGet(r.f56261d9, null, DMZSetting.class, new a(this), (g<Throwable>) null, (String) null, this.f62535a).N1();
    }

    public a o(DMZSetting dMZSetting) {
        return postRequestForSet(r.f56273e9, dMZSetting, Boolean.class, DMZSetting.class, Boolean.TRUE, new b(this, dMZSetting), new c(this, dMZSetting), new d(this), (String) null, this.f62535a).t0();
    }
}
