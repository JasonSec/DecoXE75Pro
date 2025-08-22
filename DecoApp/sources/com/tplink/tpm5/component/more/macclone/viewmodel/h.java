package com.tplink.tpm5.component.more.macclone.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.resource.lifecycle.d;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.macclone.repository.e;
import com.tplink.tpm5.component.more.macclone.view.MacCloneSettingActivity;
import org.jetbrains.annotations.NotNull;

public class h extends com.tplink.tpm5.component.core.h {

    /* renamed from: e  reason: collision with root package name */
    private final e f63809e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private MacCloneBean f63810f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final SingleLiveEvent2<Void> f63811g = new SingleLiveEvent2<>();

    class a extends d<MacCloneBean> {
        a(MacCloneBean macCloneBean, Bundle bundle) {
            super(macCloneBean, bundle);
        }

        /* renamed from: a */
        public void accept(@Nullable Throwable th2) throws Exception {
            super.accept(th2);
            h.this.f63811g.n(null);
        }
    }

    public h(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public void l(MacCloneBean macCloneBean) {
        this.f63810f = macCloneBean;
        if (macCloneBean != null) {
            p.t().V2(this.f60585c, macCloneBean.isEnable());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k s(k kVar) {
        MacCloneBean macCloneBean = kVar == null ? null : (MacCloneBean) kVar.c();
        if (macCloneBean != null) {
            l(macCloneBean);
        }
        return kVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(EnumMacCloneMode enumMacCloneMode, MacCloneBean macCloneBean, Throwable th2) throws Exception {
        p.t().C3(false, enumMacCloneMode);
        new a(macCloneBean, com.tplink.tpm5.component.core.lifecycle.c.f60602a.b(getApplication().getString(R.string.common_save_failed), getApplication().getString(R.string.common_go_to_settings), MacCloneSettingActivity.class));
    }

    public void h() {
        this.f63809e.i().subscribe();
    }

    public void i() {
        this.f63809e.k().subscribe(new d(this));
    }

    public LiveData<k<MacCloneBean>> j() {
        return r0.b(this.f63809e.l(), new g(this));
    }

    public LiveData<Void> k() {
        return this.f63811g;
    }

    public boolean m() {
        return this.f60585c.G();
    }

    public boolean n(String str) {
        MacCloneBean macCloneBean = this.f63810f;
        if (macCloneBean == null || macCloneBean.getMode() == EnumMacCloneMode.CONNECTED_DEVICE) {
            return true;
        }
        return this.f63810f.getMode() == EnumMacCloneMode.CUSTOM && str != null && !str.equals(this.f63810f.getMac());
    }

    public boolean o() {
        return this.f60585c.o0();
    }

    public boolean p() {
        return this.f60585c.Z5();
    }

    public boolean q() {
        return this.f60585c.P();
    }

    public boolean r(boolean z10, EnumMacCloneMode enumMacCloneMode, String str) {
        MacCloneBean macCloneBean = this.f63810f;
        return macCloneBean == null ? z10 : macCloneBean.isEnable() != z10 || (z10 && (enumMacCloneMode != this.f63810f.getMode() || (str != null && !str.equalsIgnoreCase(this.f63810f.getMac()))));
    }

    public void v(MacCloneBean macCloneBean, EnumMacCloneMode enumMacCloneMode) {
        this.f63809e.q(macCloneBean).M(new e(enumMacCloneMode)).O(new f(this, enumMacCloneMode, macCloneBean)).J0();
    }
}
