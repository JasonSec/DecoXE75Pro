package com.tplink.tpm5.component.smart.client.repository;

import android.content.Context;
import ck.a;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import com.tplink.apps.network.matter.exception.MatterActionException;
import com.tplink.libtpnetwork.matter.repository.MatterActionRepository;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterPaaListResult;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.smart.client.repository.bo.params.MatterFetchCompleteParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.MatterNotifyCommissionParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.MatterParingCodeParams;
import com.tplink.tpm5.component.smart.client.repository.bo.result.MatterFetchCompleteResult;
import com.tplink.tpm5.component.smart.client.repository.bo.result.MatterParingCodeResult;
import com.tplink.tpm5.component.smart.client.repository.bo.result.PairingCodeItem;
import gm.l;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\r\u001a\u00020\fJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0011\u001a\u00020\u0010J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\fJ\u0016\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u001eJ\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001d2\u0006\u0010\u001c\u001a\u00020\fJ\u0016\u0010$\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\"J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001d2\u0006\u0010\u001c\u001a\u00020\fJ\u0016\u0010'\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\b\u001a\u00020%J\u0010\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020\fJ\u0010\u0010,\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\fJ\u0006\u0010-\u001a\u00020 R\u0016\u00100\u001a\u0004\u0018\u00010\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002XD¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002XD¢\u0006\u0006\n\u0004\b5\u00103R0\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000507j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005`88\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006H"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/MeshMatterRepository;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "", "nodeId", "Lio/reactivex/z;", "Lck/a;", "E", "Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterParingCodeResult;", "result", "", "t", "D", "", "iotNodeId", "", "s", "Lcom/tplink/tpm5/component/smart/client/repository/bo/params/MatterFetchCompleteParams;", "params", "Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterFetchCompleteResult;", "m", "w", "o", "discriminator", "Landroid/content/Context;", "context", "hasShortDiscriminator", "Lva/d;", "n", "cacheKey", "Lio/reactivex/q;", "Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "p", "Lkotlin/d1;", "A", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "q", "B", "Lcom/tplink/nbu/bean/matter/MatterPaaListResult;", "r", "C", "manualCode", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "u", "qrcode", "v", "z", "a", "Ljava/lang/String;", "TAG", "", "b", "I", "VALID_TIME_GAP_FOR_CACHE", "c", "MILLISECONDS_UNIT", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "mPairingCodeMap", "Lcom/tplink/libtpnetwork/matter/repository/MatterActionRepository;", "e", "Lcom/tplink/libtpnetwork/matter/repository/MatterActionRepository;", "mMatterActionRepository", "Lcom/tplink/apps/network/matter/repository/MatterActionRepository;", "f", "Lcom/tplink/apps/network/matter/repository/MatterActionRepository;", "mSdkMatterActionRepository", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class MeshMatterRepository extends d {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final String f79054a = n0.d(MeshMatterRepository.class).t();

    /* renamed from: b  reason: collision with root package name */
    private final int f79055b = 180000;

    /* renamed from: c  reason: collision with root package name */
    private final int f79056c = 1000;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<Long, a> f79057d = new HashMap<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final MatterActionRepository f79058e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final com.tplink.apps.network.matter.repository.MatterActionRepository f79059f;

    public MeshMatterRepository(@Nullable c cVar) {
        super(cVar);
        f0.m(cVar);
        this.f79058e = (MatterActionRepository) com.tplink.apps.network.cloud.c.a(cVar.f44350a, MatterActionRepository.class);
        this.f79059f = new com.tplink.apps.network.matter.repository.MatterActionRepository();
    }

    private final a D(long j10) {
        String str;
        String str2;
        a aVar = this.f79057d.get(Long.valueOf(j10));
        if (aVar == null) {
            return null;
        }
        long d10 = aVar.d();
        if (d10 <= 0 || d10 < System.currentTimeMillis()) {
            str = this.f79054a;
            str2 = "tryGetPairingCodeFromCache:not cache";
        } else if (d10 - System.currentTimeMillis() < ((long) this.f79055b)) {
            str = this.f79054a;
            str2 = "tryGetPairingCodeFromCache:will expired in 3 min , judge it invalid";
        } else {
            td.a.l(this.f79054a, "tryGetPairingCodeFromCache:cache valid");
            aVar.f(true);
            return aVar;
        }
        td.a.l(str, str2);
        return null;
    }

    /* access modifiers changed from: private */
    public final z<a> E(long j10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.tplink.libtpnetwork.utils.c.g(j10));
        z<R> onErrorResumeNext = postRequestForGet(r.f56420r7, new MatterParingCodeParams(arrayList), MatterParingCodeResult.class).N1().map(new s(new MeshMatterRepository$tryGetPairingCodeFromNet$1(this, j10))).defaultIfEmpty(new ArrayList()).flatMap(new t(new MeshMatterRepository$tryGetPairingCodeFromNet$2(j10))).onErrorResumeNext(new u());
        f0.o(onErrorResumeNext, "private fun tryGetPairin…   )\n            })\n    }");
        return onErrorResumeNext;
    }

    /* access modifiers changed from: private */
    public static final List F(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final z H(Throwable th2) {
        f0.p(th2, "throwable");
        return z.error((Throwable) new MatterActionException(1014, "No available pairing code", th2));
    }

    /* access modifiers changed from: private */
    public final List<a> t(long j10, MatterParingCodeResult matterParingCodeResult) {
        List<PairingCodeItem> codeList = matterParingCodeResult.getCodeList();
        if (codeList == null || codeList.isEmpty()) {
            td.a.l(this.f79054a, "parseNetworkResult: invalid data");
            return new ArrayList();
        }
        td.a.l(this.f79054a, "save result to cache");
        int i10 = 0;
        PairingCodeItem pairingCodeItem = null;
        for (PairingCodeItem next : codeList) {
            if (com.tplink.libtpnetwork.utils.c.c(next.getMatterIotNodeId()) == j10) {
                i10 = next.getRemaingTime();
                pairingCodeItem = next;
            }
        }
        long currentTimeMillis = ((long) (i10 * this.f79056c)) + System.currentTimeMillis();
        String str = this.f79054a;
        td.a.l(str, "expiredTimeStamp: " + currentTimeMillis);
        if (pairingCodeItem == null || currentTimeMillis <= 0) {
            return new ArrayList();
        }
        a aVar = new a(Long.valueOf(j10), pairingCodeItem.getPairingCode(), pairingCodeItem.getQrCode(), currentTimeMillis, false);
        this.f79057d.put(Long.valueOf(j10), aVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        td.a.l(this.f79054a, "post valid list");
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final a x(MeshMatterRepository meshMatterRepository, long j10) {
        f0.p(meshMatterRepository, "this$0");
        a D = meshMatterRepository.D(j10);
        return D == null ? new a(-1L, "", "", -1, true) : D;
    }

    /* access modifiers changed from: private */
    public static final e0 y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    public final void A(@NotNull String str, @NotNull MatterNodeIdResult matterNodeIdResult) {
        f0.p(str, "cacheKey");
        f0.p(matterNodeIdResult, "result");
        this.f79058e.v2(str, matterNodeIdResult);
    }

    public final void B(@NotNull String str, @NotNull MatterICACResult matterICACResult) {
        f0.p(str, "cacheKey");
        f0.p(matterICACResult, "result");
        this.f79058e.w2(str, matterICACResult);
    }

    public final void C(@NotNull String str, @NotNull MatterPaaListResult matterPaaListResult) {
        f0.p(str, "cacheKey");
        f0.p(matterPaaListResult, "result");
        this.f79058e.x2(str, matterPaaListResult);
    }

    @NotNull
    public final z<MatterFetchCompleteResult> m(@NotNull MatterFetchCompleteParams matterFetchCompleteParams) {
        f0.p(matterFetchCompleteParams, "params");
        z<R> N1 = postRequestForGet(r.f56409q7, matterFetchCompleteParams, MatterFetchCompleteResult.class).N1();
        f0.o(N1, "postRequestForGet(\n     …\n        ).toObservable()");
        return N1;
    }

    @NotNull
    public final z<va.d> n(long j10, @NotNull Context context, boolean z10) {
        f0.p(context, "context");
        return this.f79059f.s(j10, context, z10);
    }

    public final long o(long j10) {
        a aVar = this.f79057d.get(Long.valueOf(j10));
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    @NotNull
    public final q<MatterNodeIdResult> p(@NotNull String str) {
        f0.p(str, "cacheKey");
        return this.f79058e.s2(str);
    }

    @NotNull
    public final q<MatterICACResult> q(@NotNull String str) {
        f0.p(str, "cacheKey");
        return this.f79058e.t2(str);
    }

    @NotNull
    public final q<MatterPaaListResult> r(@NotNull String str) {
        f0.p(str, "cacheKey");
        return this.f79058e.u2(str);
    }

    @NotNull
    public final z<Boolean> s(@NotNull String str) {
        f0.p(str, "iotNodeId");
        z<R> N1 = postRequestForSet(r.f56398p7, new MatterNotifyCommissionParams(str, "success", true), Boolean.class).N1();
        f0.o(N1, "postRequestForSet(\n     …\n        ).toObservable()");
        return N1;
    }

    @Nullable
    public final IotMatterInfoBean u(@NotNull String str) {
        f0.p(str, "manualCode");
        return this.f79059f.y(str);
    }

    @Nullable
    public final IotMatterInfoBean v(@NotNull String str) {
        f0.p(str, a.c.F3);
        return this.f79059f.z(str);
    }

    @NotNull
    public final z<ck.a> w(long j10) {
        td.a.l(this.f79054a, "requestPairingCode");
        z<ck.a> subscribeOn = z.fromCallable(new v(this, j10)).flatMap(new w(new MeshMatterRepository$requestPairingCode$2(j10, this))).subscribeOn(b.d());
        f0.o(subscribeOn, "fun requestPairingCode(i…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    public final void z() {
        this.f79059f.B();
    }
}
