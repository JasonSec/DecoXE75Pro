package com.tplink.tpm5.component.more.wan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.google.android.gms.common.Scopes;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanProfilesListResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanInfoResult;
import com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanProfilesListResult;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010-\u001a\u00020+¢\u0006\u0004\b=\u0010>J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000bH\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0016J\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0010H\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0014\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\r0\u0010H\u0016J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010 \u001a\u00020\u0005H\u0016J\b\u0010!\u001a\u00020\u0012H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020\u0012H\u0016J\b\u0010%\u001a\u00020\u0012H\u0016J\b\u0010&\u001a\u00020\u0012H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020\u0012H\u0016J\b\u0010)\u001a\u00020\u0012H\u0016J\b\u0010*\u001a\u00020\u0012H\u0016R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010,R#\u00103\u001a\n /*\u0004\u0018\u00010.0.8BX\u0002¢\u0006\f\n\u0004\b\u0017\u00100\u001a\u0004\b1\u00102R#\u00107\u001a\n /*\u0004\u0018\u000104048BX\u0002¢\u0006\f\n\u0004\b#\u00100\u001a\u0004\b5\u00106R#\u0010<\u001a\n /*\u0004\u0018\u000108088BX\u0002¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/repository/TopoVoIPMultiWanRepository;", "Lcom/tplink/tpm5/component/more/wan/repository/TopoInternetConnectionRepository;", "Lu4/a;", "", "throwable", "", "k", "", "profileType", "Lcom/tplink/apps/data/internet/wan/model/e;", "H", "Landroidx/lifecycle/LiveData;", "m", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "O", "Lio/reactivex/z;", "C", "", "enable", "profileId", "Lio/reactivex/a;", "n", "g", "profile", "Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "x", "t", "M", "Lcom/tplink/apps/data/internet/wan/model/a;", "a", "y", "j", "N", "I", "h", "A", "f", "S", "s", "w", "G", "v", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/v0;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "m0", "()Lcom/tplink/tpm5/component/more/voip/scaffold/repository/v0;", "telephonyRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "j0", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "Lcom/tplink/tpm5/component/more/wan/repository/s;", "i", "n0", "()Lcom/tplink/tpm5/component/more/wan/repository/s;", "wanRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoVoIPMultiWanRepository extends TopoInternetConnectionRepository implements u4.a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final c f70422f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f70423g = r.a(new TopoVoIPMultiWanRepository$telephonyRepository$2(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f70424h = r.a(new TopoVoIPMultiWanRepository$clientRepository$2(this));
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f70425i = r.a(new TopoVoIPMultiWanRepository$wanRepository$2(this));

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
            r10 = com.tplink.tpm5.component.more.wan.repository.r0.a(r10);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.internet.wan.model.e apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult> r10) {
            /*
                r9 = this;
                com.tplink.apps.extensions.resource.k r10 = (com.tplink.apps.extensions.resource.k) r10
                java.lang.Object r10 = r10.c()
                com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult r10 = (com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult) r10
                if (r10 == 0) goto L_0x0010
                com.tplink.apps.data.internet.wan.model.e r10 = com.tplink.tpm5.component.more.wan.repository.r0.a(r10)
                if (r10 != 0) goto L_0x001f
            L_0x0010:
                com.tplink.apps.data.internet.wan.model.e r10 = new com.tplink.apps.data.internet.wan.model.e
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 63
                r8 = 0
                r0 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            L_0x001f:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.repository.TopoVoIPMultiWanRepository.a.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {
        public final List<? extends InternetMultiWanProfile> apply(k<MultiWanProfilesListResult> kVar) {
            List<MultiWanProfileBean> profileList;
            MultiWanProfilesListResult multiWanProfilesListResult = (MultiWanProfilesListResult) kVar.c();
            if (multiWanProfilesListResult == null || (profileList = multiWanProfilesListResult.getProfileList()) == null) {
                return new ArrayList();
            }
            f0.o(profileList, "profileList");
            Iterable<MultiWanProfileBean> iterable = profileList;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (MultiWanProfileBean multiWanProfileBean : iterable) {
                f0.o(multiWanProfileBean, "item");
                InternetMultiWanProfile q10 = gj.a.q(multiWanProfileBean);
                ProfileInfo profileInfo = q10.getProfileInfo();
                if (profileInfo != null) {
                    profileInfo.setProfileType("internet");
                }
                arrayList.add(q10);
            }
            return arrayList;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoVoIPMultiWanRepository(@NotNull c cVar) {
        super(cVar);
        f0.p(cVar, "networkContext");
        this.f70422f = cVar;
    }

    /* access modifiers changed from: private */
    public static final ProfileInfo i0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInfo) lVar.invoke(obj);
    }

    private final k0 j0() {
        return (k0) this.f70424h.getValue();
    }

    /* access modifiers changed from: private */
    public static final e k0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List l0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    private final v0 m0() {
        return (v0) this.f70423g.getValue();
    }

    private final s n0() {
        return (s) this.f70425i.getValue();
    }

    public boolean A() {
        return this.f70422f.B2();
    }

    @NotNull
    public z<e> C() {
        z<R> map = m0().l0().map(new q0(TopoVoIPMultiWanRepository$getInternetMultiWanInfo$1.f70427a));
        f0.o(map, "telephonyRepository.voIP…tMultiWanInfo()\n        }");
        return map;
    }

    public boolean G() {
        return this.f70422f.Y5();
    }

    @Nullable
    public e H(@Nullable String str) {
        if (f0.g(str, "internet")) {
            MultiWanInfoResult S = n0().S();
            if (S != null) {
                return gj.a.p(S);
            }
            return null;
        }
        VoIPMultiWanInfoResult n02 = m0().n0();
        if (n02 != null) {
            return r0.a(n02);
        }
        return null;
    }

    public boolean I() {
        return this.f70422f.b3();
    }

    @NotNull
    public io.reactivex.a M(@NotNull String str) {
        f0.p(str, "profileId");
        io.reactivex.a Q = m0().Q(new InternetProfileInfoBean(str));
        f0.o(Q, "telephonyRepository.dele…ofileInfoBean(profileId))");
        return Q;
    }

    public boolean N() {
        return this.f70422f.T5();
    }

    @NotNull
    public LiveData<List<InternetMultiWanProfile>> O() {
        LiveData<k<MultiWanProfilesListResult>> P = n0().P();
        f0.o(P, "wanRepository.internetMultiWanProfilesData");
        LiveData<List<InternetMultiWanProfile>> b10 = r0.b(P, new b());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean S() {
        return this.f70422f.a9();
    }

    @NotNull
    public z<List<com.tplink.apps.data.internet.wan.model.a>> a() {
        List<ClientBean> u02 = j0().u0();
        f0.o(u02, "clientRepository.clients");
        Iterable<ClientBean> iterable = u02;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (ClientBean clientBean : iterable) {
            f0.o(clientBean, "it");
            arrayList.add(gj.a.a(clientBean));
        }
        z<List<com.tplink.apps.data.internet.wan.model.a>> just = z.just(arrayList);
        f0.o(just, "just(clientRepository.cl…  .map { it.asClient() })");
        return just;
    }

    public boolean f() {
        return this.f70422f.G6();
    }

    @NotNull
    public z<List<InternetMultiWanProfile>> g() {
        z<R> map = n0().O().map(new p0(TopoVoIPMultiWanRepository$getInternetMultiWanProfiles$1.f70428a));
        f0.o(map, "wanRepository.internetMu…e\n            }\n        }");
        return map;
    }

    public boolean h() {
        return this.f70422f.C2();
    }

    public int j() {
        VoIPMultiWanProfilesListResult voIPMultiWanProfilesListResult;
        k f10 = m0().p0().f();
        if (f10 == null || (voIPMultiWanProfilesListResult = (VoIPMultiWanProfilesListResult) f10.c()) == null) {
            return 0;
        }
        return voIPMultiWanProfilesListResult.getProfileCountMax();
    }

    public int k(@Nullable Throwable th2) {
        if (th2 == null || !(th2 instanceof TMPException)) {
            return 1;
        }
        return f0.a((TMPException) th2);
    }

    @NotNull
    public LiveData<e> m() {
        LiveData<k<VoIPMultiWanInfoResult>> m02 = m0().m0();
        f0.o(m02, "telephonyRepository.voIPMultiWanInfoData");
        LiveData<e> b10 = r0.b(m02, new a());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public io.reactivex.a n(boolean z10, @Nullable String str) {
        io.reactivex.a w10 = io.reactivex.a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    public boolean s() {
        return this.f70422f.I8();
    }

    @NotNull
    public io.reactivex.a t(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
        f0.p(internetMultiWanProfile, Scopes.PROFILE);
        io.reactivex.a g12 = m0().g1(r0.e(internetMultiWanProfile));
        f0.o(g12, "telephonyRepository.modi…oIPMultiWanProfileBean())");
        return g12;
    }

    public boolean v() {
        return false;
    }

    public boolean w() {
        return this.f70422f.a6();
    }

    @NotNull
    public z<ProfileInfo> x(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
        f0.p(internetMultiWanProfile, Scopes.PROFILE);
        z<R> map = m0().M(r0.e(internetMultiWanProfile)).map(new o0(TopoVoIPMultiWanRepository$addInternetMultiWanProfile$1.f70426a));
        f0.o(map, "telephonyRepository.addV…ap { it.asProfileInfo() }");
        return map;
    }

    @NotNull
    public List<InternetMultiWanProfile> y() {
        return CollectionsKt__CollectionsKt.F();
    }
}
