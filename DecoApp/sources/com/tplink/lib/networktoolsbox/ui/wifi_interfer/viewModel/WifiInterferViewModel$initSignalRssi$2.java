package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import androidx.lifecycle.x;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestInfo;
import gm.a;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WifiInterferViewModel$initSignalRssi$2 extends Lambda implements a<d1> {
    final /* synthetic */ x $lifecycleOwner;
    final /* synthetic */ a<d1> $successBlock;
    final /* synthetic */ WifiInterferViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferViewModel$initSignalRssi$2(WifiInterferViewModel wifiInterferViewModel, x xVar, a<d1> aVar) {
        super(0);
        this.this$0 = wifiInterferViewModel;
        this.$lifecycleOwner = xVar;
        this.$successBlock = aVar;
    }

    public final void invoke() {
        Iterator it2 = this.this$0.signalRssiArray.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            f0.o(num, "item");
            i10 += num.intValue();
        }
        WifiInterferViewModel wifiInterferViewModel = this.this$0;
        wifiInterferViewModel.averageSignalRssi = Float.parseFloat(String.valueOf(new BigDecimal((double) (((float) i10) / ((float) wifiInterferViewModel.signalRssiArray.size()))).setScale(1, 4).floatValue()));
        ApTestInfo access$getOriginApTestInfo$p = this.this$0.originApTestInfo;
        s0 s0Var = s0.f92571a;
        String format = String.format(this.this$0.getString(c.r.tools_ap_signal), Arrays.copyOf(new Object[]{String.valueOf(this.this$0.averageSignalRssi)}, 1));
        f0.o(format, "format(format, *args)");
        access$getOriginApTestInfo$p.setSignal(format);
        final WifiInterferViewModel wifiInterferViewModel2 = this.this$0;
        x xVar = this.$lifecycleOwner;
        final a<d1> aVar = this.$successBlock;
        wifiInterferViewModel2.startApInterferTest(xVar, new a<d1>() {
            public final void invoke() {
                wifiInterferViewModel2.apTestComplete.q(Boolean.TRUE);
                ApTestInfo access$getOriginApTestInfo$p = wifiInterferViewModel2.originApTestInfo;
                WifiInterferViewModel wifiInterferViewModel = wifiInterferViewModel2;
                s0 s0Var = s0.f92571a;
                String format = String.format(wifiInterferViewModel.getString(c.r.tools_ap_iden_channel_interfer), Arrays.copyOf(new Object[]{Integer.valueOf(wifiInterferViewModel.apTestIdenResult.size())}, 1));
                f0.o(format, "format(format, *args)");
                access$getOriginApTestInfo$p.setCoChannel(format);
                String format2 = String.format(wifiInterferViewModel.getString(c.r.tools_ap_adj_channel_interfer), Arrays.copyOf(new Object[]{Integer.valueOf(wifiInterferViewModel.apTestAdjResult.size())}, 1));
                f0.o(format2, "format(format, *args)");
                access$getOriginApTestInfo$p.setAdjChannel(format2);
                wifiInterferViewModel2.apTestInfo.n(wifiInterferViewModel2.originApTestInfo);
                wifiInterferViewModel2.getWirelessModule().V();
                wifiInterferViewModel2.saveAPTestData();
                a<d1> aVar = aVar;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        });
    }
}
