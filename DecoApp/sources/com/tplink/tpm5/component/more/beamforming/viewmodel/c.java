package com.tplink.tpm5.component.more.beamforming.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean;
import com.tplink.tpm5.component.more.beamforming.repository.e;
import com.tplink.tpm5.component.more.beamforming.view.BeamformingActivity;
import com.tplink.tpm5.component.more.ofdma.repository.d;
import org.jetbrains.annotations.NotNull;

public class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f61408e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private final d f61409f = ((d) t.a(this.f60585c, d.class));
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final SingleLiveEvent2<Void> f61410g = new SingleLiveEvent2<>();

    class a extends com.tplink.libtpnetwork.resource.lifecycle.d<BeamformingBean> {
        a(BeamformingBean beamformingBean, Bundle bundle) {
            super(beamformingBean, bundle);
        }

        /* renamed from: a */
        public void accept(@Nullable Throwable th2) throws Exception {
            super.accept(th2);
            c.this.f61410g.n(null);
        }
    }

    public c(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(boolean z10) throws Exception {
        if (!z10 && k()) {
            this.f61409f.h().subscribe();
        }
        p.t().U1(z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(boolean z10, Throwable th2) throws Exception {
        new a(new BeamformingBean(z10), com.tplink.tpm5.component.core.lifecycle.c.f60602a.b(getApplication().getString(R.string.common_save_failed), getApplication().getString(R.string.common_go_to_settings), BeamformingActivity.class));
        p.t().U1(z10, false);
    }

    public void f(boolean z10) {
        this.f61408e.i(z10).L0(new a(this, z10), new b(this, z10));
    }

    public void g() {
        this.f61408e.j().subscribe();
    }

    public LiveData<k<BeamformingBean>> h() {
        return this.f61408e.k();
    }

    public LiveData<Void> i() {
        return this.f61410g;
    }

    public boolean j() {
        return this.f60585c.F1();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r0 = (com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean) r2.f61409f.i().f().c();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean k() {
        /*
            r2 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r2.f60585c
            boolean r0 = r0.y6()
            r1 = 0
            if (r0 == 0) goto L_0x0030
            com.tplink.tpm5.component.more.ofdma.repository.d r0 = r2.f61409f
            androidx.lifecycle.LiveData r0 = r0.i()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x0030
            com.tplink.tpm5.component.more.ofdma.repository.d r0 = r2.f61409f
            androidx.lifecycle.LiveData r0 = r0.i()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean r0 = (com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean) r0
            if (r0 == 0) goto L_0x0030
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto L_0x0030
            r1 = 1
        L_0x0030:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.beamforming.viewmodel.c.k():boolean");
    }
}
