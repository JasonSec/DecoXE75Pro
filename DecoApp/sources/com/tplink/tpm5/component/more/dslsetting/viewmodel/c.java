package com.tplink.tpm5.component.more.dslsetting.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.resource.lifecycle.d;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.dslsetting.repository.bo.DSLSettingBean;
import com.tplink.tpm5.component.more.dslsetting.repository.e;
import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingActivity;
import org.jetbrains.annotations.NotNull;

public class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f62649e = ((e) t.a(this.f60585c, e.class));
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final SingleLiveEvent2<Void> f62650f = new SingleLiveEvent2<>();

    class a extends d<DSLSettingBean> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ DSLSettingBean f62651e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(DSLSettingBean dSLSettingBean, Bundle bundle, DSLSettingBean dSLSettingBean2) {
            super(dSLSettingBean, bundle);
            this.f62651e = dSLSettingBean2;
        }

        /* renamed from: a */
        public void accept(@Nullable Throwable th2) throws Exception {
            super.accept(th2);
            p.t().x2(this.f62651e, false);
            c.this.f62650f.n(null);
        }
    }

    public c(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean o(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    public void f() {
        this.f62649e.i().subscribe();
    }

    public LiveData<k<DSLSettingBean>> g() {
        return this.f62649e.j();
    }

    public LiveData<Boolean> h() {
        return r0.b(this.f60585c.w(), new a(this));
    }

    public LiveData<Void> i() {
        return this.f62650f;
    }

    public boolean j() {
        return this.f60585c.z2();
    }

    public boolean k() {
        return this.f60585c.p3();
    }

    public boolean l() {
        return this.f60585c.o0();
    }

    public boolean m() {
        return !this.f60585c.G();
    }

    public boolean n() {
        return this.f60585c.P();
    }

    public void q(DSLSettingBean dSLSettingBean) {
        this.f62649e.o(dSLSettingBean).L0(new b(dSLSettingBean), new a(dSLSettingBean, com.tplink.tpm5.component.core.lifecycle.c.f60602a.b(getApplication().getString(R.string.common_save_failed), getApplication().getString(R.string.common_go_to_settings), DSLSettingActivity.class), dSLSettingBean));
    }
}
