package com.tplink.tpm5.component.more.wan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPMultiWanProfileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanProfilesListResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0016J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\bH\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R#\u0010\u001d\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/tpm5/component/more/wan/repository/TopoVoIPProfileRepository;", "Lz6/a;", "Lcom/tplink/apps/data/voip/model/a;", "a", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "b", "Lio/reactivex/z;", "h", "e", "c", "profileBean", "Lio/reactivex/a;", "i", "", "throwable", "", "g", "f", "d", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/v0;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "m", "()Lcom/tplink/tpm5/component/more/voip/scaffold/repository/v0;", "telephonyRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoVoIPProfileRepository implements z6.a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f70429a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f70430b = r.a(new TopoVoIPProfileRepository$telephonyRepository$2(this));

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
            r3 = com.tplink.tpm5.component.more.wan.repository.r0.f(r3);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.voip.model.a apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult> r3) {
            /*
                r2 = this;
                com.tplink.apps.extensions.resource.k r3 = (com.tplink.apps.extensions.resource.k) r3
                java.lang.Object r3 = r3.c()
                com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult r3 = (com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult) r3
                if (r3 == 0) goto L_0x0010
                com.tplink.apps.data.voip.model.a r3 = com.tplink.tpm5.component.more.wan.repository.r0.f(r3)
                if (r3 != 0) goto L_0x0017
            L_0x0010:
                com.tplink.apps.data.voip.model.a r3 = new com.tplink.apps.data.voip.model.a
                r0 = 3
                r1 = 0
                r3.<init>(r1, r1, r0, r1)
            L_0x0017:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.repository.TopoVoIPProfileRepository.a.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {
        public final List<? extends InternetMultiWanProfile> apply(k<VoIPMultiWanProfilesListResult> kVar) {
            List<VoIPMultiWanProfileBean> profileList;
            VoIPMultiWanProfilesListResult voIPMultiWanProfilesListResult = (VoIPMultiWanProfilesListResult) kVar.c();
            if (voIPMultiWanProfilesListResult == null || (profileList = voIPMultiWanProfilesListResult.getProfileList()) == null) {
                return new ArrayList();
            }
            f0.o(profileList, "profileList");
            Iterable<VoIPMultiWanProfileBean> iterable = profileList;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (VoIPMultiWanProfileBean voIPMultiWanProfileBean : iterable) {
                f0.o(voIPMultiWanProfileBean, "item");
                InternetMultiWanProfile b10 = r0.b(voIPMultiWanProfileBean);
                ProfileInfo profileInfo = b10.getProfileInfo();
                if (profileInfo != null) {
                    profileInfo.setProfileType("voip");
                }
                arrayList.add(b10);
            }
            return arrayList;
        }
    }

    public TopoVoIPProfileRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f70429a = cVar;
    }

    private final v0 m() {
        return (v0) this.f70430b.getValue();
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.voip.model.a n(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.voip.model.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List o(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.tpm5.component.more.wan.repository.r0.f(r0);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.apps.data.voip.model.a a() {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.voip.scaffold.repository.v0 r0 = r3.m()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult r0 = r0.n0()
            if (r0 == 0) goto L_0x0010
            com.tplink.apps.data.voip.model.a r0 = com.tplink.tpm5.component.more.wan.repository.r0.f(r0)
            if (r0 != 0) goto L_0x0017
        L_0x0010:
            com.tplink.apps.data.voip.model.a r0 = new com.tplink.apps.data.voip.model.a
            r1 = 3
            r2 = 0
            r0.<init>(r2, r2, r1, r2)
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.repository.TopoVoIPProfileRepository.a():com.tplink.apps.data.voip.model.a");
    }

    @NotNull
    public LiveData<List<InternetMultiWanProfile>> b() {
        LiveData<k<VoIPMultiWanProfilesListResult>> p02 = m().p0();
        f0.o(p02, "telephonyRepository.voIPMultiWanProfilesData");
        LiveData<List<InternetMultiWanProfile>> b10 = r0.b(p02, new b());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public z<com.tplink.apps.data.voip.model.a> c() {
        z<R> map = m().l0().map(new u0(TopoVoIPProfileRepository$getVoIPMultiWanInfo$1.f70431a));
        f0.o(map, "telephonyRepository.voIP…IPProfileBean()\n        }");
        return map;
    }

    public boolean d() {
        return this.f70429a.G();
    }

    @NotNull
    public LiveData<com.tplink.apps.data.voip.model.a> e() {
        LiveData<k<VoIPMultiWanInfoResult>> m02 = m().m0();
        f0.o(m02, "telephonyRepository.voIPMultiWanInfoData");
        LiveData<com.tplink.apps.data.voip.model.a> b10 = r0.b(m02, new a());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean f(@Nullable Throwable th2) {
        return th2 != null && (th2 instanceof TMPException) && ((TMPException) th2).getErrCode() == -6031;
    }

    public boolean g(@Nullable Throwable th2) {
        return th2 != null && (th2 instanceof TMPException) && ((TMPException) th2).getErrCode() == -6030;
    }

    @NotNull
    public z<List<InternetMultiWanProfile>> h() {
        z<R> map = m().o0().map(new t0(TopoVoIPProfileRepository$getVoIPMultiWanProfiles$1.f70432a));
        f0.o(map, "telephonyRepository.voIP…e\n            }\n        }");
        return map;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r2 = r2.getProfileInfo();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.reactivex.a i(@org.jetbrains.annotations.NotNull com.tplink.apps.data.voip.model.a r6) {
        /*
            r5 = this;
            java.lang.String r0 = "profileBean"
            kotlin.jvm.internal.f0.p(r6, r0)
            com.tplink.tpm5.component.more.voip.scaffold.repository.v0 r0 = r5.m()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPProfileInfoBean r1 = new com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPProfileInfoBean
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = r6.e()
            r3 = 0
            if (r2 == 0) goto L_0x001d
            com.tplink.apps.data.internet.wan.model.ProfileInfo r2 = r2.getProfileInfo()
            if (r2 == 0) goto L_0x001d
            java.lang.String r2 = r2.getProfileId()
            goto L_0x001e
        L_0x001d:
            r2 = r3
        L_0x001e:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r6.e()
            if (r4 == 0) goto L_0x002f
            com.tplink.apps.data.internet.wan.model.ProfileInfo r4 = r4.getProfileInfo()
            if (r4 == 0) goto L_0x002f
            java.lang.String r4 = r4.getProfileName()
            goto L_0x0030
        L_0x002f:
            r4 = r3
        L_0x0030:
            java.lang.String r6 = r6.f()
            r1.<init>(r2, r4, r6, r3)
            io.reactivex.a r6 = r0.v1(r1)
            java.lang.String r0 = "telephonyRepository.setV…l\n            )\n        )"
            kotlin.jvm.internal.f0.o(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.repository.TopoVoIPProfileRepository.i(com.tplink.apps.data.voip.model.a):io.reactivex.a");
    }
}
