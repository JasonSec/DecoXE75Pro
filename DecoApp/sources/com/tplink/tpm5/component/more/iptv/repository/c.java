package com.tplink.tpm5.component.more.iptv.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVMode;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType;
import com.tplink.tpm5.component.more.iptv.repository.bo.IPTVBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class c extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f63529c = "AdvancedV2Model";

    /* renamed from: d  reason: collision with root package name */
    private static final String f63530d = "mIPTVInfo";

    /* renamed from: a  reason: collision with root package name */
    private IPTVBean f63531a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<IPTVBean>> f63532b = new f0<>();

    protected c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVBean k(boolean z10, EnumIPTVType enumIPTVType, EnumIPTVMode enumIPTVMode, Integer num, Integer num2, Boolean bool) throws Exception {
        return m(z10, enumIPTVType, enumIPTVMode, num, num2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVBean l(IPTVBean iPTVBean) throws Exception {
        this.f63531a = iPTVBean;
        return iPTVBean;
    }

    private IPTVBean m(boolean z10, EnumIPTVType enumIPTVType, EnumIPTVMode enumIPTVMode, Integer num, Integer num2) {
        IPTVBean iPTVBean = this.f63531a;
        if (iPTVBean == null) {
            this.f63531a = new IPTVBean(z10, enumIPTVType, enumIPTVMode, num, num2);
        } else {
            iPTVBean.setEnable(z10);
            this.f63531a.setType(enumIPTVType);
            if (enumIPTVMode != null) {
                this.f63531a.setMode(enumIPTVMode.getMode());
                this.f63531a.setVlanId(enumIPTVMode.getVlanId());
                this.f63531a.setVlanPriority(enumIPTVMode.getVlanPriority());
            }
            if (num != null) {
                this.f63531a.setVlanId(num);
            }
            if (num2 != null) {
                this.f63531a.setVlanPriority(num2);
            }
        }
        return this.f63531a;
    }

    public a g(boolean z10, EnumIPTVType enumIPTVType, EnumIPTVMode enumIPTVMode, Integer num, Integer num2) {
        return postRequestForSet(r.f56326j2, new IPTVBean(z10, enumIPTVType, enumIPTVMode, num, num2), Boolean.class, IPTVBean.class, Boolean.TRUE, (Callable) null, new b(this, z10, enumIPTVType, enumIPTVMode, num, num2), (o) null, f63530d, this.f63532b).N1().ignoreElements();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f63529c;
    }

    public IPTVBean h() {
        return this.f63531a;
    }

    public z<IPTVBean> i() {
        return postRequestForGet(r.f56314i2, null, IPTVBean.class, new a(this), (g<Throwable>) null, f63530d, this.f63532b).N1();
    }

    public LiveData<k<IPTVBean>> j() {
        return this.f63532b;
    }
}
