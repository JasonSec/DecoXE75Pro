package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import android.app.Application;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestInfo;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel$getCurrentSsid$1", f = "WifiInterferViewModel.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
final class WifiInterferViewModel$getCurrentSsid$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ WifiInterferViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferViewModel$getCurrentSsid$1(WifiInterferViewModel wifiInterferViewModel, c<? super WifiInterferViewModel$getCurrentSsid$1> cVar) {
        super(2, cVar);
        this.this$0 = wifiInterferViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WifiInterferViewModel$getCurrentSsid$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WifiInterferViewModel$getCurrentSsid$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            WifiRepository access$getWifiRepository$p = this.this$0.wifiRepository;
            Application access$getContext$p = this.this$0.context;
            this.label = 1;
            obj = access$getWifiRepository$p.getWifiData(access$getContext$p, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((GeneralResponse) obj).getResult() == null) {
            this.this$0.isWifiAvailable.q(a.a(false));
        } else {
            this.this$0.isWifiAvailable.q(a.a(true));
            ApTestInfo access$getOriginApTestInfo$p = this.this$0.originApTestInfo;
            WiFiData wifiData = this.this$0.wifiRepository.getWifiData();
            String str = null;
            access$getOriginApTestInfo$p.setSsid(wifiData != null ? wifiData.getSsid() : null);
            ApTestInfo access$getOriginApTestInfo$p2 = this.this$0.originApTestInfo;
            WiFiData wifiData2 = this.this$0.wifiRepository.getWifiData();
            if (wifiData2 != null) {
                str = wifiData2.getBssid();
            }
            access$getOriginApTestInfo$p2.setMac(str);
            this.this$0.apTestInfo.n(this.this$0.originApTestInfo);
        }
        return d1.f92397a;
    }
}
