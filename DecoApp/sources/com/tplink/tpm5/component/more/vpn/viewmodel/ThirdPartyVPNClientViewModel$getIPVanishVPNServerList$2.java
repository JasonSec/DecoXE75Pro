package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishServerBean;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishServerResult;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardResult;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishServerResult;", "it", "Lio/reactivex/e0;", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;", "kotlin.jvm.PlatformType", "c", "(Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishServerResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getIPVanishVPNServerList$2 extends Lambda implements l<IPVanishServerResult, e0<? extends IPVanishWireGuardResult>> {
    final /* synthetic */ String $accessToken;
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((ThirdPartyServerBean) t10).getDisplayName(), ((ThirdPartyServerBean) t11).getDisplayName());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$getIPVanishVPNServerList$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, String str) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
        this.$accessToken = str;
    }

    /* access modifiers changed from: private */
    public static final void d(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ArrayList arrayList) {
        f0.p(thirdPartyVPNClientViewModel, "this$0");
        f0.p(arrayList, "$result");
        thirdPartyVPNClientViewModel.W.n(arrayList);
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends IPVanishWireGuardResult> invoke(@NotNull IPVanishServerResult iPVanishServerResult) {
        f0.p(iPVanishServerResult, "it");
        HashMap hashMap = new HashMap();
        for (IPVanishServerBean next : iPVanishServerResult.getServers()) {
            String str = next.getCountry() + " - " + next.getCity();
            IPVanishServerBean iPVanishServerBean = (IPVanishServerBean) hashMap.get(str);
            if (iPVanishServerBean == null || iPVanishServerBean.getCapacity() < next.getCapacity()) {
                hashMap.put(str, next);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (IPVanishServerBean iPVanishServerBean2 : hashMap.values()) {
            String displayCountry = new Locale("en", iPVanishServerBean2.getCountry()).getDisplayCountry();
            if (displayCountry == null) {
                displayCountry = iPVanishServerBean2.getCountry();
            }
            ThirdPartyServerBean thirdPartyServerBean = r4;
            ThirdPartyServerBean thirdPartyServerBean2 = new ThirdPartyServerBean(0, displayCountry, (String) null, iPVanishServerBean2.getCity(), (String) null, iPVanishServerBean2.getName(), 0.0f, 0, 0, 469, (u) null);
            arrayList.add(thirdPartyServerBean);
        }
        if (arrayList.size() > 1) {
            y.n0(arrayList, new a());
        }
        String[] f32 = this.this$0.f3();
        MeshVPNClientRepository c02 = this.this$0.c0();
        String str2 = this.$accessToken;
        String connectionName = ((ThirdPartyServerBean) arrayList.get(0)).getConnectionName();
        if (connectionName == null) {
            connectionName = "";
        }
        String str3 = f32[1];
        String uuid = UUID.randomUUID().toString();
        f0.o(uuid, "randomUUID().toString()");
        z<IPVanishWireGuardResult> doOnComplete = c02.K(str2, connectionName, str3, uuid).doOnComplete(new k1(this.this$0, arrayList));
        final ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel = this.this$0;
        return doOnComplete.doOnError(new l1(new l<Throwable, d1>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return d1.f92397a;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
                r4 = r4.e();
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke(java.lang.Throwable r4) {
                /*
                    r3 = this;
                    boolean r0 = r4 instanceof retrofit2.HttpException
                    if (r0 == 0) goto L_0x0046
                    com.google.gson.Gson r0 = rd.b.a()
                    retrofit2.HttpException r4 = (retrofit2.HttpException) r4
                    retrofit2.s r4 = r4.response()
                    if (r4 == 0) goto L_0x001b
                    okhttp3.e0 r4 = r4.e()
                    if (r4 == 0) goto L_0x001b
                    byte[] r4 = r4.c()
                    goto L_0x001c
                L_0x001b:
                    r4 = 0
                L_0x001c:
                    if (r4 != 0) goto L_0x0021
                    r4 = 0
                    byte[] r4 = new byte[r4]
                L_0x0021:
                    java.lang.String r1 = new java.lang.String
                    java.nio.charset.Charset r2 = kotlin.text.d.f92868b
                    r1.<init>(r4, r2)
                    java.lang.Class<com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult> r4 = com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult.class
                    java.lang.Object r4 = r0.n(r1, r4)
                    com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult r4 = (com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult) r4
                    com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r0 = r3
                    com.tplink.apps.extensions.livedata.SingleLiveEvent2 r0 = r0.S
                    if (r4 == 0) goto L_0x003d
                    int r4 = r4.getCode()
                    goto L_0x003e
                L_0x003d:
                    r4 = -1
                L_0x003e:
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    r0.n(r4)
                    goto L_0x0054
                L_0x0046:
                    com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r4 = r3
                    com.tplink.base.lib.b r4 = r4.W
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r4.n(r0)
                L_0x0054:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel$getIPVanishVPNServerList$2.AnonymousClass3.invoke(java.lang.Throwable):void");
            }
        }));
    }
}
