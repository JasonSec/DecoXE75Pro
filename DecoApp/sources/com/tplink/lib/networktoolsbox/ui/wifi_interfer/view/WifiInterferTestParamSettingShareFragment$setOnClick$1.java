package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.y;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment$setOnClick$1", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferTestParamSettingShareFragment$setOnClick$1 implements TPTopBar.c {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ WifiInterferTestParamSettingShareFragment f54865a;

    WifiInterferTestParamSettingShareFragment$setOnClick$1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment) {
        this.f54865a = wifiInterferTestParamSettingShareFragment;
    }

    public void a() {
        this.f54865a.T0();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y.a(this.f54865a), (CoroutineContext) null, (CoroutineStart) null, new WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1(this.f54865a, (c<? super WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1>) null), 3, (Object) null);
    }

    public void b() {
        TPTextField tPTextField = WifiInterferTestParamSettingShareFragment.Q0(this.f54865a).f66908j;
        f0.o(tPTextField, "mViewBinding.etSignalTimes");
        ExtensionKt.H(tPTextField);
        FragmentActivity activity = this.f54865a.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }
}
