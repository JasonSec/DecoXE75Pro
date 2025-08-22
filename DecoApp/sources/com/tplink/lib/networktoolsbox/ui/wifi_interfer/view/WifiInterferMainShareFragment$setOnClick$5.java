package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import androidx.lifecycle.y;
import com.tplink.design.topbar.TPTopBar;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferMainShareFragment$setOnClick$5", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferMainShareFragment$setOnClick$5 implements TPTopBar.c {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ WifiInterferMainShareFragment f54851a;

    WifiInterferMainShareFragment$setOnClick$5(WifiInterferMainShareFragment wifiInterferMainShareFragment) {
        this.f54851a = wifiInterferMainShareFragment;
    }

    public void a() {
        if (!this.f54851a.R0().isAdded()) {
            this.f54851a.Z0();
        }
    }

    public void b() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y.a(this.f54851a), (CoroutineContext) null, (CoroutineStart) null, new WifiInterferMainShareFragment$setOnClick$5$onStartOptionClick$1(this.f54851a, (c<? super WifiInterferMainShareFragment$setOnClick$5$onStartOptionClick$1>) null), 3, (Object) null);
    }
}
