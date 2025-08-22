package com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository;

import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.data.parentalcontrols.onthego.repository.OnTheGoIntegratedCloudRepository;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import com.tplink.tpm5.component.account.iac.g;
import id.a;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b/\u00100J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0014J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0014J(\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n0\t2\u0006\u0010\b\u001a\u00020\u0004H\u0014J(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0014J\u0018\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0015H\u0014J\u0010\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0016J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010 \u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0016J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\t2\u0006\u0010\b\u001a\u00020\u0004H\u0014J\u001a\u0010$\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010!H\u0014R\u0014\u0010(\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/onthego/repository/TopoOnTheGoRepository;", "Lcom/tplink/apps/data/parentalcontrols/onthego/repository/OnTheGoIntegratedCloudRepository;", "", "k", "", "S0", "f1", "g1", "cacheKey", "Lio/reactivex/q;", "Landroidx/core/util/n;", "Lcom/tplink/nbu/bean/kidshield/ServiceVersionInfo;", "", "Lcom/tplink/apps/data/parentalcontrols/onthego/model/ProfileSummaryBean;", "I1", "serviceVersionInfo", "profileList", "Lkotlin/d1;", "V1", "terminalId", "Lio/reactivex/z;", "", "J1", "timestamp", "W1", "Landroidx/lifecycle/LiveData;", "J", "Lcom/tplink/apps/data/parentalcontrols/onthego/model/a;", "o", "p", "()Ljava/lang/Boolean;", "lastCanaryInfoBean", "h", "Lcom/tplink/nbu/bean/kidshield/TerminalLocationBean;", "K1", "terminalLocation", "X1", "Lcom/tplink/libtpnetwork/mesh/context/c;", "A", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/parentalcontrol/avira/onthego/repository/NbuKidShieldCloudRepository;", "B", "Lkotlin/p;", "b2", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/onthego/repository/NbuKidShieldCloudRepository;", "kidShieldCloudRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoOnTheGoRepository extends OnTheGoIntegratedCloudRepository {
    /* access modifiers changed from: private */
    @NotNull
    public final c A;
    @NotNull
    private final p B = r.a(new TopoOnTheGoRepository$kidShieldCloudRepository$2(this));

    /* JADX WARNING: Illegal instructions before constructor call */
    @javax.inject.Inject
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TopoOnTheGoRepository(@org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.context.c r3) {
        /*
            r2 = this;
            java.lang.String r0 = "networkContext"
            kotlin.jvm.internal.f0.p(r3, r0)
            mb.d r0 = r3.f44350a
            java.lang.Class<com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.NbuKidShieldCloudRepository> r1 = com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.NbuKidShieldCloudRepository.class
            com.tplink.cloud.repository.e r0 = com.tplink.apps.network.cloud.c.a(r0, r1)
            com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.NbuKidShieldCloudRepository r0 = (com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.NbuKidShieldCloudRepository) r0
            ae.l r0 = r0.N2()
            java.lang.String r1 = "create(\n        networkC…lass.java\n    ).parentApi"
            kotlin.jvm.internal.f0.o(r0, r1)
            r2.<init>(r0)
            r2.A = r3
            com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.TopoOnTheGoRepository$kidShieldCloudRepository$2 r3 = new com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.TopoOnTheGoRepository$kidShieldCloudRepository$2
            r3.<init>(r2)
            kotlin.p r3 = kotlin.r.a(r3)
            r2.B = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.TopoOnTheGoRepository.<init>(com.tplink.libtpnetwork.mesh.context.c):void");
    }

    private final NbuKidShieldCloudRepository b2() {
        return (NbuKidShieldCloudRepository) this.B.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public q<n<ServiceVersionInfo, List<ProfileSummaryBean>>> I1(@NotNull String str) {
        f0.p(str, "cacheKey");
        q<n<ServiceVersionInfo, List<ProfileSummaryBean>>> W2 = b2().W2(str);
        f0.o(W2, "kidShieldCloudRepository…ShieldDataCache(cacheKey)");
        return W2;
    }

    @NotNull
    public LiveData<Boolean> J() {
        LiveData<Boolean> K2 = b2().K2();
        f0.o(K2, "kidShieldCloudRepository.isCanaryUserStatus");
        return K2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<Long> J1(@NotNull String str) {
        f0.p(str, "terminalId");
        z<Long> Y2 = b2().Y2(str);
        f0.o(Y2, "kidShieldCloudRepository…ListTimestamp(terminalId)");
        return Y2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public q<TerminalLocationBean> K1(@NotNull String str) {
        f0.p(str, "cacheKey");
        q<TerminalLocationBean> X2 = b2().X2(str);
        f0.o(X2, "kidShieldCloudRepository…alLocationCache(cacheKey)");
        return X2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String S0() {
        return a.f67020q;
    }

    /* access modifiers changed from: protected */
    public void V1(@NotNull String str, @Nullable ServiceVersionInfo serviceVersionInfo, @NotNull List<? extends ProfileSummaryBean> list) {
        f0.p(str, "cacheKey");
        f0.p(list, "profileList");
        b2().b3(str, serviceVersionInfo, list);
    }

    /* access modifiers changed from: protected */
    public void W1(@NotNull String str, long j10) {
        f0.p(str, "terminalId");
        b2().d3(str, j10);
    }

    /* access modifiers changed from: protected */
    public void X1(@NotNull String str, @Nullable TerminalLocationBean terminalLocationBean) {
        f0.p(str, "cacheKey");
        b2().c3(str, terminalLocationBean);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String f1() {
        return this.A.B();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String g1() {
        return this.A.x();
    }

    public void h(@Nullable com.tplink.apps.data.parentalcontrols.onthego.model.a aVar) {
        g.h(aVar);
    }

    public boolean k() {
        return this.A.L6();
    }

    @NotNull
    public LiveData<com.tplink.apps.data.parentalcontrols.onthego.model.a> o() {
        LiveData<com.tplink.apps.data.parentalcontrols.onthego.model.a> L2 = b2().L2();
        f0.o(L2, "kidShieldCloudRepository.lastCanaryInfo");
        return L2;
    }

    @Nullable
    public Boolean p() {
        return Boolean.TRUE;
    }
}
