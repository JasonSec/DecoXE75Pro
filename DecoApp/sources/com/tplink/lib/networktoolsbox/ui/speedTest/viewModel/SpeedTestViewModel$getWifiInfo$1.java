package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$getWifiInfo$1", f = "SpeedTestViewModel.kt", i = {0}, l = {345, 359}, m = "invokeSuspend", n = {"connectionIpInfo"}, s = {"L$0"})
final class SpeedTestViewModel$getWifiInfo$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SpeedTestViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestViewModel$getWifiInfo$1(SpeedTestViewModel speedTestViewModel, c<? super SpeedTestViewModel$getWifiInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = speedTestViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        SpeedTestViewModel$getWifiInfo$1 speedTestViewModel$getWifiInfo$1 = new SpeedTestViewModel$getWifiInfo$1(this.this$0, cVar);
        speedTestViewModel$getWifiInfo$1.L$0 = obj;
        return speedTestViewModel$getWifiInfo$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SpeedTestViewModel$getWifiInfo$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ConnectionIpInfoResult connectionIpInfoResult;
        Deferred deferred;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Deferred async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new SpeedTestViewModel$getWifiInfo$1$wifiInfoReq$1(this.this$0, (c<? super SpeedTestViewModel$getWifiInfo$1$wifiInfoReq$1>) null), 3, (Object) null);
            Deferred async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1(this.this$0, (c<? super SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1>) null), 3, (Object) null);
            this.L$0 = async$default2;
            this.label = 1;
            Object await = async$default.await(this);
            if (await == h10) {
                return h10;
            }
            Object obj2 = await;
            deferred = async$default2;
            obj = obj2;
        } else if (i10 == 1) {
            deferred = (Deferred) this.L$0;
            d0.n(obj);
        } else if (i10 == 2) {
            d0.n(obj);
            CloudResult cloudResult = (CloudResult) obj;
            if (!(cloudResult == null || (connectionIpInfoResult = (ConnectionIpInfoResult) cloudResult.getResult()) == null)) {
                this.this$0.getBestServer(connectionIpInfoResult);
            }
            return d1.f92397a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GeneralResponse generalResponse = (GeneralResponse) obj;
        if (generalResponse.isSuccess()) {
            if (generalResponse.getResult() == null) {
                SpeedTestViewModel speedTestViewModel = this.this$0;
                speedTestViewModel.setWifiName(speedTestViewModel.getString(c.r.tools_network_scanner_no_wifi_connected));
                this.this$0.wifiConnect.n(a.a(false));
            }
            WiFiData wiFiData = (WiFiData) generalResponse.getResult();
            if (wiFiData != null) {
                SpeedTestViewModel speedTestViewModel2 = this.this$0;
                speedTestViewModel2.testServerLayoutStatus.n(a.f(2));
                String ssid = wiFiData.getSsid();
                f0.o(ssid, "it.ssid");
                speedTestViewModel2.setWifiName(ssid);
                speedTestViewModel2.wifiConnect.n(a.a(true));
            }
        }
        this.L$0 = null;
        this.label = 2;
        obj = deferred.await(this);
        if (obj == h10) {
            return h10;
        }
        CloudResult cloudResult2 = (CloudResult) obj;
        this.this$0.getBestServer(connectionIpInfoResult);
        return d1.f92397a;
    }
}
