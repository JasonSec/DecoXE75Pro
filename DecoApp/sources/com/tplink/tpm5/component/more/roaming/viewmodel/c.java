package com.tplink.tpm5.component.more.roaming.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.resource.lifecycle.d;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.roaming.repository.bo.FastRoamingBean;
import com.tplink.tpm5.component.more.roaming.repository.e;
import com.tplink.tpm5.component.more.roaming.view.FastRoamingActivity;
import org.jetbrains.annotations.NotNull;

public class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f64621e = ((e) t.a(this.f60585c, e.class));
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final SingleLiveEvent2<Void> f64622f = new SingleLiveEvent2<>();

    class a extends d<FastRoamingBean> {
        a(FastRoamingBean fastRoamingBean, Bundle bundle) {
            super(fastRoamingBean, bundle);
        }

        /* renamed from: a */
        public void accept(@Nullable Throwable th2) throws Exception {
            super.accept(th2);
            c.this.f64622f.n(null);
        }
    }

    public c(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(boolean z10, Throwable th2) throws Exception {
        new a(new FastRoamingBean(Boolean.valueOf(z10)), com.tplink.tpm5.component.core.lifecycle.c.f60602a.b(getApplication().getString(R.string.common_save_failed), getApplication().getString(R.string.common_go_to_settings), FastRoamingActivity.class));
        p.t().E2(z10, false);
    }

    public void f() {
        this.f64621e.i().subscribe();
    }

    public LiveData<k<Boolean>> g() {
        return this.f64621e.j();
    }

    public LiveData<Void> h() {
        return this.f64622f;
    }

    public boolean i() {
        return this.f60585c.N0();
    }

    public boolean j() {
        return this.f60585c.x3();
    }

    public void m(boolean z10) {
        this.f64621e.p(Boolean.valueOf(z10)).M(new a(z10)).O(new b(this, z10)).J0();
    }
}
