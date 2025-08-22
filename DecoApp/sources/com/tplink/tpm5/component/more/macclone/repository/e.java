package com.tplink.tpm5.component.more.macclone.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneClientListResult;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: d  reason: collision with root package name */
    private static final String f63771d = "AdvancedV2Model";

    /* renamed from: e  reason: collision with root package name */
    private static final String f63772e = "mMacCloneInfo";

    /* renamed from: a  reason: collision with root package name */
    private MacCloneBean f63773a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<MacCloneBean>> f63774b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<MacCloneClientListResult>> f63775c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MacCloneBean m(MacCloneBean macCloneBean) throws Exception {
        this.f63773a = macCloneBean;
        return macCloneBean;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ MacCloneBean n(MacCloneBean macCloneBean) throws Exception {
        return macCloneBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MacCloneBean o(MacCloneBean macCloneBean, Boolean bool) throws Exception {
        return r(macCloneBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MacCloneBean p(Throwable th2) throws Exception {
        return this.f63773a;
    }

    private MacCloneBean r(MacCloneBean macCloneBean) {
        this.f63773a = macCloneBean;
        return macCloneBean;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f63771d;
    }

    public z<MacCloneClientListResult> i() {
        return postRequestForGet((short) r.f56360m2, null, MacCloneClientListResult.class, this.f63775c).N1();
    }

    public LiveData<k<MacCloneClientListResult>> j() {
        return this.f63775c;
    }

    public z<MacCloneBean> k() {
        return postRequestForGet(r.f56338k2, null, MacCloneBean.class, new d(this), (g<Throwable>) null, f63772e, this.f63774b).N1();
    }

    public LiveData<k<MacCloneBean>> l() {
        return this.f63774b;
    }

    public a q(MacCloneBean macCloneBean) {
        return postRequestForSet(r.f56349l2, macCloneBean, Boolean.class, MacCloneBean.class, Boolean.TRUE, new a(macCloneBean), new b(this, macCloneBean), new c(this), f63772e, this.f63774b).t0();
    }
}
