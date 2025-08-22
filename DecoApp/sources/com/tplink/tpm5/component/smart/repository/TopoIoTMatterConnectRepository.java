package com.tplink.tpm5.component.smart.repository;

import ae.j;
import android.content.Context;
import com.tplink.apps.data.iot.onboarding.model.f;
import com.tplink.apps.data.iot.onboarding.repository.AbstractIoTMatterConnectRepository;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterPaaListResult;
import com.tplink.tpm5.component.smart.client.repository.MeshMatterRepository;
import com.tplink.tpm5.component.smart.client.repository.bo.params.MatterFetchCompleteParams;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.android.schedulers.a;
import io.reactivex.q;
import io.reactivex.z;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import va.d;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010/\u001a\u00020,\u0012\u0006\u00103\u001a\u000200\u0012\u0006\u00107\u001a\u000204¢\u0006\u0004\bB\u0010CJ\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0002H\u0014J\b\u0010\u0015\u001a\u00020\u0002H\u0014J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\u0017\u001a\u00020\u0002H\u0014J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0014J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0014J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0014J\u001a\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020#H\u0016J\u0018\u0010&\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001aH\u0014J\u0018\u0010'\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\fH\u0014J\u0018\u0010(\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001dH\u0014J&\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0006H\u0014R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b8\u00109R#\u0010A\u001a\n <*\u0004\u0018\u00010;0;8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIoTMatterConnectRepository;", "Lcom/tplink/apps/data/iot/onboarding/repository/AbstractIoTMatterConnectRepository;", "", "token", "f1", "matterIotNodeId", "", "replaceIotProtocol", "Lio/reactivex/z;", "Lcom/tplink/apps/data/iot/onboarding/model/f;", "b0", "publicKey", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "i0", "r0", "", "discriminator", "hasShortDiscriminator", "Lva/d;", "e", "s0", "t0", "x0", "y0", "cacheKey", "Lio/reactivex/q;", "Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "F0", "G0", "Lcom/tplink/nbu/bean/matter/MatterPaaListResult;", "H0", "code", "isQrcode", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "c", "Lkotlin/d1;", "g", "result", "R0", "S0", "T0", "state", "appSkipCommissionComplete", "U0", "Landroid/content/Context;", "s", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "t", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lae/j;", "u", "Lae/j;", "matterApi", "v", "Ljava/lang/String;", "USER_TOKEN_FORMAT", "Lcom/tplink/tpm5/component/smart/client/repository/MeshMatterRepository;", "kotlin.jvm.PlatformType", "w", "Lkotlin/p;", "g1", "()Lcom/tplink/tpm5/component/smart/client/repository/MeshMatterRepository;", "ispMatterRepository", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;Lae/j;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIoTMatterConnectRepository extends AbstractIoTMatterConnectRepository {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final Context f79179s;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final c f79180t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final j f79181u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final String f79182v = "ut|%s";
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final p f79183w = r.a(new TopoIoTMatterConnectRepository$ispMatterRepository$2(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoIoTMatterConnectRepository(@ApplicationContext @NotNull Context context, @NotNull c cVar, @NotNull j jVar) {
        super(jVar);
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        f0.p(jVar, "matterApi");
        this.f79179s = context;
        this.f79180t = cVar;
        this.f79181u = jVar;
    }

    /* access modifiers changed from: private */
    public static final f e1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (f) lVar.invoke(obj);
    }

    private final String f1(String str) {
        if (str == null) {
            return "";
        }
        s0 s0Var = s0.f92571a;
        String format = String.format(this.f79182v, Arrays.copyOf(new Object[]{str}, 1));
        f0.o(format, "format(format, *args)");
        return format;
    }

    private final MeshMatterRepository g1() {
        return (MeshMatterRepository) this.f79183w.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public q<MatterNodeIdResult> F0(@NotNull String str) {
        f0.p(str, "cacheKey");
        return g1().p(str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public q<MatterICACResult> G0(@NotNull String str) {
        f0.p(str, "cacheKey");
        return g1().q(str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public q<MatterPaaListResult> H0(@NotNull String str) {
        f0.p(str, "cacheKey");
        return g1().r(str);
    }

    /* access modifiers changed from: protected */
    public void R0(@NotNull String str, @NotNull MatterNodeIdResult matterNodeIdResult) {
        f0.p(str, "cacheKey");
        f0.p(matterNodeIdResult, "result");
        g1().A(str, matterNodeIdResult);
    }

    /* access modifiers changed from: protected */
    public void S0(@NotNull String str, @NotNull MatterICACResult matterICACResult) {
        f0.p(str, "cacheKey");
        f0.p(matterICACResult, "result");
        g1().B(str, matterICACResult);
    }

    /* access modifiers changed from: protected */
    public void T0(@NotNull String str, @NotNull MatterPaaListResult matterPaaListResult) {
        f0.p(str, "cacheKey");
        f0.p(matterPaaListResult, "result");
        g1().C(str, matterPaaListResult);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<Boolean> U0(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "matterIotNodeId");
        f0.p(str2, "state");
        return g1().s(str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<f> b0(@NotNull String str, boolean z10) {
        f0.p(str, "matterIotNodeId");
        z<R> map = g1().m(new MatterFetchCompleteParams(str, z10)).map(new z(TopoIoTMatterConnectRepository$fetchCommissionResult$1.f79184a));
        f0.o(map, "ispMatterRepository.fetc…hCompleteInfo()\n        }");
        return map;
    }

    @Nullable
    public IotMatterInfoBean c(@NotNull String str, boolean z10) {
        f0.p(str, e.f17505f);
        return z10 ? g1().v(str) : g1().u(str);
    }

    @NotNull
    public z<d> e(long j10, boolean z10) {
        z<d> observeOn = g1().n(j10, this.f79179s, z10).observeOn(a.c());
        f0.o(observeOn, "ispMatterRepository.find…dSchedulers.mainThread())");
        return observeOn;
    }

    public void g() {
        g1().z();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<MatterICACResult> i0(@NotNull String str) {
        f0.p(str, "publicKey");
        z<MatterICACResult> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<String> r0() {
        z<String> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String s0() {
        String d10 = this.f79180t.f44350a.i().d();
        f0.o(d10, "networkContext.accountCo…nvironment().getAppName()");
        return d10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String t0() {
        return id.a.f67010g;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String x0() {
        return f1(this.f79180t.f44350a.d().getToken());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String y0() {
        String v10 = this.f79180t.f44350a.i().v();
        f0.o(v10, "networkContext.accountCo…Environment().getTermID()");
        return v10;
    }
}
