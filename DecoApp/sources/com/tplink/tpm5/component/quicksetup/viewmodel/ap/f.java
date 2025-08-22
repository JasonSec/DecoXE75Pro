package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.abtest.NbuAbTestIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.abtest.m;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.Objects;

public class f extends a {

    /* renamed from: g  reason: collision with root package name */
    private final m f78575g = ((m) c.c(this.f60392b).a(NbuAbTestIntegratedRepository.class));

    /* renamed from: h  reason: collision with root package name */
    private final n f78576h = ((n) c.c(this.f60392b).a(NbuBillingIntegratedRepository.class));

    /* renamed from: i  reason: collision with root package name */
    private final MeshNetworkManager f78577i = ((MeshNetworkManager) c.a(this.f60392b, MeshNetworkManager.class));

    /* renamed from: j  reason: collision with root package name */
    private final TCDeviceRepository f78578j = ((TCDeviceRepository) c.c(this.f60392b).a(TCDeviceRepository.class));

    /* renamed from: k  reason: collision with root package name */
    private boolean f78579k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f78580l = false;

    public f(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    private void i(String str, com.tplink.libtpnetwork.mesh.context.c cVar) {
        this.f78575g.F0(str, ExtensionsKt.h(cVar)).subscribeOn(b.d()).subscribe(new a(this));
    }

    private void j(String str) {
        this.f78578j.I(str).subscribeOn(b.d()).subscribe(new e(this));
    }

    private String k() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return (meshOnboardingCriteria == null || meshOnboardingCriteria.getMasterResult() == null) ? "" : this.f78671f.getMasterResult().getMasterDeviceId();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean n() throws Exception {
        return Boolean.valueOf(Objects.isNull(this.f78576h.e().f()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 o(Boolean bool) throws Exception {
        return bool.booleanValue() ? this.f78576h.f() : z.just(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(com.tplink.libtpnetwork.mesh.context.c cVar, String str, Object obj) throws Exception {
        if (ExtensionsKt.A(cVar)) {
            i(str, cVar);
            j(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(AbTestInfoResult abTestInfoResult) throws Exception {
        this.f78579k = abTestInfoResult != null && abTestInfoResult.isSupportFreeTrial();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(CloudResult cloudResult) throws Exception {
        this.f78580l = cloudResult.getErrorCode() == 0;
    }

    public void h(com.tplink.libtpnetwork.mesh.context.c cVar) {
        String k10 = k();
        if (this.f78577i.V2() && !TextUtils.isEmpty(k10)) {
            z.fromCallable(new b(this)).flatMap(new c(this)).doOnNext(new d(this, cVar, k10)).subscribeOn(b.d()).subscribe();
        }
    }

    public boolean l() {
        return Objects.equals(this.f78575g.p(), k()) && this.f78575g.l1() != null && this.f78575g.l1().isSupportFreeTrial();
    }

    public boolean m() {
        return this.f78579k && this.f78580l;
    }
}
