package com.tplink.lib.networktoolsbox.ui.monitor.viewModel;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1", f = "MonitorViewModel.kt", i = {0, 0, 1, 2}, l = {647, 661, 676, 683, 683}, m = "invokeSuspend", n = {"wifiInfoReq", "connectionIpInfo", "connectionIpInfo", "connectionIpInfo"}, s = {"L$0", "L$1", "L$0", "L$0"})
final class MonitorViewModel$getWifiNetworkInfo$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MonitorViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorViewModel$getWifiNetworkInfo$1(MonitorViewModel monitorViewModel, c<? super MonitorViewModel$getWifiNetworkInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = monitorViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        MonitorViewModel$getWifiNetworkInfo$1 monitorViewModel$getWifiNetworkInfo$1 = new MonitorViewModel$getWifiNetworkInfo$1(this.this$0, cVar);
        monitorViewModel$getWifiNetworkInfo$1.L$0 = obj;
        return monitorViewModel$getWifiNetworkInfo$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((MonitorViewModel$getWifiNetworkInfo$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01d5 A[Catch:{ Exception -> 0x0033 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01e1 A[Catch:{ Exception -> 0x0033 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x020c A[Catch:{ Exception -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0211 A[Catch:{ Exception -> 0x0033 }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.Object r0 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r1.label
            r3 = 5
            r4 = 4
            r5 = 3
            java.lang.String r6 = "it.ip"
            r7 = 0
            r8 = 1
            r9 = 2
            r10 = 0
            if (r2 == 0) goto L_0x005c
            if (r2 == r8) goto L_0x004e
            if (r2 == r9) goto L_0x0043
            if (r2 == r5) goto L_0x0036
            if (r2 == r4) goto L_0x002c
            if (r2 != r3) goto L_0x0024
            kotlin.d0.n(r20)     // Catch:{ Exception -> 0x0033 }
            r2 = r20
            goto L_0x01e2
        L_0x0024:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002c:
            kotlin.d0.n(r20)     // Catch:{ Exception -> 0x0033 }
            r2 = r20
            goto L_0x01d6
        L_0x0033:
            r0 = move-exception
            goto L_0x02b9
        L_0x0036:
            java.lang.Object r2 = r1.L$1
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r2 = (com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel) r2
            java.lang.Object r5 = r1.L$0
            kotlinx.coroutines.Deferred r5 = (kotlinx.coroutines.Deferred) r5
            kotlin.d0.n(r20)
            goto L_0x01ab
        L_0x0043:
            java.lang.Object r2 = r1.L$0
            kotlinx.coroutines.Deferred r2 = (kotlinx.coroutines.Deferred) r2
            kotlin.d0.n(r20)
            r3 = r20
            goto L_0x012e
        L_0x004e:
            java.lang.Object r2 = r1.L$1
            kotlinx.coroutines.Deferred r2 = (kotlinx.coroutines.Deferred) r2
            java.lang.Object r11 = r1.L$0
            kotlinx.coroutines.Deferred r11 = (kotlinx.coroutines.Deferred) r11
            kotlin.d0.n(r20)
            r3 = r20
            goto L_0x00ae
        L_0x005c:
            kotlin.d0.n(r20)
            java.lang.Object r2 = r1.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            r12 = 0
            r13 = 0
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1$netInfoReq$1 r14 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1$netInfoReq$1
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r11 = r1.this$0
            r14.<init>(r11, r10)
            r15 = 3
            r16 = 0
            r11 = r2
            kotlinx.coroutines.Deferred r15 = kotlinx.coroutines.BuildersKt__Builders_commonKt.async$default(r11, r12, r13, r14, r15, r16)
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1$wifiInfoReq$1 r14 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1$wifiInfoReq$1
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r11 = r1.this$0
            r14.<init>(r11, r10)
            r16 = 3
            r17 = 0
            r11 = r2
            r3 = r15
            r15 = r16
            r16 = r17
            kotlinx.coroutines.Deferred r15 = kotlinx.coroutines.BuildersKt__Builders_commonKt.async$default(r11, r12, r13, r14, r15, r16)
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1 r14 = new com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r11 = r1.this$0
            r14.<init>(r11, r10)
            r16 = 3
            r11 = r2
            r2 = r15
            r15 = r16
            r16 = r17
            kotlinx.coroutines.Deferred r11 = kotlinx.coroutines.BuildersKt__Builders_commonKt.async$default(r11, r12, r13, r14, r15, r16)
            r1.L$0 = r2
            r1.L$1 = r11
            r1.label = r8
            java.lang.Object r3 = r3.await(r1)
            if (r3 != r0) goto L_0x00a9
            return r0
        L_0x00a9:
            r18 = r11
            r11 = r2
            r2 = r18
        L_0x00ae:
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r3 = (com.tplink.lib.networktoolsbox.common.model.GeneralResponse) r3
            boolean r12 = r3.isSuccess()
            if (r12 == 0) goto L_0x0121
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.Object r3 = r3.getResult()
            com.tplink.base.entity.wireless.wirelessdata.NetworkData r3 = (com.tplink.base.entity.wireless.wirelessdata.NetworkData) r3
            if (r3 == 0) goto L_0x0118
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r13 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem
            int r14 = com.tplink.lib.networktoolsbox.c.r.tools_common_wifi_info_ip
            java.lang.String r15 = r3.f45020ip
            kotlin.jvm.internal.f0.o(r15, r6)
            r13.<init>(r14, r15)
            r12.add(r13)
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r13 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem
            int r14 = com.tplink.lib.networktoolsbox.c.r.tools_common_gateway
            java.lang.String r15 = r3.gateway
            java.lang.String r4 = "it.gateway"
            kotlin.jvm.internal.f0.o(r15, r4)
            r13.<init>(r14, r15)
            r12.add(r13)
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r4 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem
            int r13 = com.tplink.lib.networktoolsbox.c.r.tools_common_public_ip
            java.lang.String r14 = "-"
            r4.<init>(r13, r14)
            r12.add(r4)
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r4 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem
            int r13 = com.tplink.lib.networktoolsbox.c.r.tools_common_dns
            java.lang.String r3 = r3.dns
            java.lang.String r15 = "it.dns"
            kotlin.jvm.internal.f0.o(r3, r15)
            r4.<init>(r13, r3)
            r12.add(r4)
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r3 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_common_carrier
            r3.<init>(r4, r14)
            r12.add(r3)
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r3 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_ip_lookup_location
            r3.<init>(r4, r14)
            boolean r3 = r12.add(r3)
            kotlin.coroutines.jvm.internal.a.a(r3)
        L_0x0118:
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r3 = r1.this$0
            androidx.lifecycle.f0 r3 = r3.getWifiInfoList()
            r3.q(r12)
        L_0x0121:
            r1.L$0 = r2
            r1.L$1 = r10
            r1.label = r9
            java.lang.Object r3 = r11.await(r1)
            if (r3 != r0) goto L_0x012e
            return r0
        L_0x012e:
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r3 = (com.tplink.lib.networktoolsbox.common.model.GeneralResponse) r3
            boolean r4 = r3.isSuccess()
            if (r4 == 0) goto L_0x01c8
            java.lang.Object r4 = r3.getResult()
            if (r4 != 0) goto L_0x0187
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r4 = r1.this$0
            androidx.lifecycle.f0 r4 = r4.getWifiName()
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r11 = r1.this$0
            int r12 = com.tplink.lib.networktoolsbox.c.r.tools_not_connect_to_wifi
            java.lang.String r11 = r11.getString(r12)
            r4.q(r11)
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r4 = r1.this$0
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r4 = r4.getDiagnosisInfo()
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r11 = r1.this$0
            int r12 = com.tplink.lib.networktoolsbox.c.r.tools_not_connect_last_diagnosis
            java.lang.String r11 = r11.getString(r12)
            r4.setLastDiagnosisTimeStr(r11)
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r4 = r1.this$0
            com.tplink.lib.networktoolsbox.ui.monitor.model.DiagnosisInfo r4 = r4.getDiagnosisInfo()
            r4.setWifiRating(r7)
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r4 = r1.this$0
            androidx.lifecycle.f0 r4 = r4.getWifiConnectAndIsDiagnosed()
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r11 = r1.this$0
            androidx.lifecycle.f0 r11 = r11.getWifiConnectAndIsDiagnosed()
            java.lang.Object r11 = r11.f()
            kotlin.jvm.internal.f0.m(r11)
            kotlin.Pair r11 = (kotlin.Pair) r11
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.a.a(r7)
            kotlin.Pair r11 = kotlin.Pair.copy$default(r11, r12, r10, r9, r10)
            r4.q(r11)
        L_0x0187:
            java.lang.Object r3 = r3.getResult()
            com.tplink.base.entity.wireless.wirelessdata.WiFiData r3 = (com.tplink.base.entity.wireless.wirelessdata.WiFiData) r3
            if (r3 == 0) goto L_0x01c8
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r4 = r1.this$0
            androidx.lifecycle.f0 r11 = r4.getWifiName()
            java.lang.String r3 = r3.getSsid()
            r11.q(r3)
            r1.L$0 = r2
            r1.L$1 = r4
            r1.label = r5
            java.lang.Object r3 = r4.getExamineHistory(r1)
            if (r3 != r0) goto L_0x01a9
            return r0
        L_0x01a9:
            r5 = r2
            r2 = r4
        L_0x01ab:
            androidx.lifecycle.f0 r3 = r2.getWifiConnectAndIsDiagnosed()
            androidx.lifecycle.f0 r2 = r2.getWifiConnectAndIsDiagnosed()
            java.lang.Object r2 = r2.f()
            kotlin.jvm.internal.f0.m(r2)
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.a.a(r8)
            kotlin.Pair r2 = kotlin.Pair.copy$default(r2, r4, r10, r9, r10)
            r3.q(r2)
            r2 = r5
        L_0x01c8:
            r1.L$0 = r10     // Catch:{ Exception -> 0x0033 }
            r1.L$1 = r10     // Catch:{ Exception -> 0x0033 }
            r3 = 4
            r1.label = r3     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r2 = r2.await(r1)     // Catch:{ Exception -> 0x0033 }
            if (r2 != r0) goto L_0x01d6
            return r0
        L_0x01d6:
            io.reactivex.e0 r2 = (io.reactivex.e0) r2     // Catch:{ Exception -> 0x0033 }
            r3 = 5
            r1.label = r3     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r2 = kotlinx.coroutines.rx2.RxAwaitKt.awaitFirstOrNull(r2, r1)     // Catch:{ Exception -> 0x0033 }
            if (r2 != r0) goto L_0x01e2
            return r0
        L_0x01e2:
            com.tplink.cloud.bean.common.CloudResult r2 = (com.tplink.cloud.bean.common.CloudResult) r2     // Catch:{ Exception -> 0x0033 }
            if (r2 == 0) goto L_0x02c2
            java.lang.Object r0 = r2.getResult()     // Catch:{ Exception -> 0x0033 }
            com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult r0 = (com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult) r0     // Catch:{ Exception -> 0x0033 }
            if (r0 == 0) goto L_0x02c2
            com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel r2 = r1.this$0     // Catch:{ Exception -> 0x0033 }
            com.tplink.lib.networktoolsbox.common.repository.CloudRepository r3 = r2.cloudRepo     // Catch:{ Exception -> 0x0033 }
            r3.setConnectionIpInfo(r0)     // Catch:{ Exception -> 0x0033 }
            androidx.lifecycle.f0 r3 = r2.getWifiInfoList()     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r3 = r3.f()     // Catch:{ Exception -> 0x0033 }
            kotlin.jvm.internal.f0.m(r3)     // Catch:{ Exception -> 0x0033 }
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r3 = r3.clone()     // Catch:{ Exception -> 0x0033 }
            boolean r4 = r3 instanceof java.util.ArrayList     // Catch:{ Exception -> 0x0033 }
            if (r4 == 0) goto L_0x020f
            r10 = r3
            java.util.ArrayList r10 = (java.util.ArrayList) r10     // Catch:{ Exception -> 0x0033 }
        L_0x020f:
            if (r10 == 0) goto L_0x02c2
            int r3 = r10.size()     // Catch:{ Exception -> 0x0033 }
            if (r3 <= r9) goto L_0x022c
            r10.remove(r9)     // Catch:{ Exception -> 0x0033 }
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r3 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem     // Catch:{ Exception -> 0x0033 }
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_common_public_ip     // Catch:{ Exception -> 0x0033 }
            java.lang.String r5 = r0.getIp()     // Catch:{ Exception -> 0x0033 }
            kotlin.jvm.internal.f0.o(r5, r6)     // Catch:{ Exception -> 0x0033 }
            r3.<init>(r4, r5)     // Catch:{ Exception -> 0x0033 }
            r10.add(r9, r3)     // Catch:{ Exception -> 0x0033 }
            goto L_0x023d
        L_0x022c:
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r3 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem     // Catch:{ Exception -> 0x0033 }
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_common_public_ip     // Catch:{ Exception -> 0x0033 }
            java.lang.String r5 = r0.getIp()     // Catch:{ Exception -> 0x0033 }
            kotlin.jvm.internal.f0.o(r5, r6)     // Catch:{ Exception -> 0x0033 }
            r3.<init>(r4, r5)     // Catch:{ Exception -> 0x0033 }
            r10.add(r3)     // Catch:{ Exception -> 0x0033 }
        L_0x023d:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ Exception -> 0x0033 }
            r3.<init>()     // Catch:{ Exception -> 0x0033 }
            java.util.Iterator r4 = r10.iterator()     // Catch:{ Exception -> 0x0033 }
        L_0x0246:
            boolean r5 = r4.hasNext()     // Catch:{ Exception -> 0x0033 }
            if (r5 == 0) goto L_0x026c
            java.lang.Object r5 = r4.next()     // Catch:{ Exception -> 0x0033 }
            r6 = r5
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r6 = (com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem) r6     // Catch:{ Exception -> 0x0033 }
            int r9 = r6.getTitle()     // Catch:{ Exception -> 0x0033 }
            int r10 = com.tplink.lib.networktoolsbox.c.r.tools_common_carrier     // Catch:{ Exception -> 0x0033 }
            if (r9 == r10) goto L_0x0265
            int r6 = r6.getTitle()     // Catch:{ Exception -> 0x0033 }
            int r9 = com.tplink.lib.networktoolsbox.c.r.tools_ip_lookup_location     // Catch:{ Exception -> 0x0033 }
            if (r6 == r9) goto L_0x0265
            r6 = r8
            goto L_0x0266
        L_0x0265:
            r6 = r7
        L_0x0266:
            if (r6 == 0) goto L_0x0246
            r3.add(r5)     // Catch:{ Exception -> 0x0033 }
            goto L_0x0246
        L_0x026c:
            java.util.List r3 = kotlin.collections.CollectionsKt___CollectionsKt.T5(r3)     // Catch:{ Exception -> 0x0033 }
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r4 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem     // Catch:{ Exception -> 0x0033 }
            int r5 = com.tplink.lib.networktoolsbox.c.r.tools_common_carrier     // Catch:{ Exception -> 0x0033 }
            java.lang.String r6 = r0.getTelecomCarrier()     // Catch:{ Exception -> 0x0033 }
            java.lang.String r9 = "it.telecomCarrier"
            kotlin.jvm.internal.f0.o(r6, r9)     // Catch:{ Exception -> 0x0033 }
            r4.<init>(r5, r6)     // Catch:{ Exception -> 0x0033 }
            r3.add(r4)     // Catch:{ Exception -> 0x0033 }
            com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem r4 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem     // Catch:{ Exception -> 0x0033 }
            int r5 = com.tplink.lib.networktoolsbox.c.r.tools_ip_lookup_location     // Catch:{ Exception -> 0x0033 }
            java.lang.String r6 = r0.getCity()     // Catch:{ Exception -> 0x0033 }
            if (r6 == 0) goto L_0x0293
            int r6 = r6.length()     // Catch:{ Exception -> 0x0033 }
            if (r6 != 0) goto L_0x0294
        L_0x0293:
            r7 = r8
        L_0x0294:
            if (r7 == 0) goto L_0x029b
            java.lang.String r0 = r0.getRegion()     // Catch:{ Exception -> 0x0033 }
            goto L_0x029f
        L_0x029b:
            java.lang.String r0 = r0.getCity()     // Catch:{ Exception -> 0x0033 }
        L_0x029f:
            java.lang.String r6 = "if (it.city.isNullOrEmpt…                        }"
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ Exception -> 0x0033 }
            r4.<init>(r5, r0)     // Catch:{ Exception -> 0x0033 }
            r3.add(r4)     // Catch:{ Exception -> 0x0033 }
            androidx.lifecycle.f0 r0 = r2.getWifiInfoList()     // Catch:{ Exception -> 0x0033 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ Exception -> 0x0033 }
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ Exception -> 0x0033 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0033 }
            r0.q(r2)     // Catch:{ Exception -> 0x0033 }
            goto L_0x02c2
        L_0x02b9:
            java.lang.String r2 = "hxw"
            java.lang.String r0 = r0.toString()
            td.a.g(r2, r0)
        L_0x02c2:
            kotlin.d1 r0 = kotlin.d1.f92397a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
