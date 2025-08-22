package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel;
import gm.a;
import gm.l;
import ic.s;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\n\u001a\u00020\u0003H\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u0003H\u0014R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/s;", "Lkotlin/d1;", "U2", "S2", "Landroid/os/Bundle;", "savedInstanceState", "Q2", "e2", "onStart", "", "O1", "Z1", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "W", "Lkotlin/p;", "R2", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "mViewModel", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/wifiInterfer/Main")
public final class WifiInterferActivity extends BaseActivity<s> {
    @NotNull
    private final p W = r.a(new WifiInterferActivity$mViewModel$2(this));

    /* access modifiers changed from: private */
    public final WifiInterferViewModel R2() {
        return (WifiInterferViewModel) this.W.getValue();
    }

    private final void S2() {
        R2().getStatusBarColor().j(this, new a(new WifiInterferActivity$observeChangeStatusBar$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void T2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void U2() {
        super.y2(WifiInterferActivity$observeWifiChange$1.f54833a, new WifiInterferActivity$observeWifiChange$2(this), new WifiInterferActivity$observeWifiChange$3(this), WifiInterferActivity$observeWifiChange$4.f54834a);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (R2().getStartApTest()) {
            Boolean f10 = R2().getApTestComplete().f();
            f0.m(f10);
            if (!f10.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: Q2 */
    public s t1(@Nullable Bundle bundle) {
        s c10 = s.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(TpToolsErrMsg.Companion, this, TpToolsErrorCode.ERROR_CODE_WIFI_INTERFERE_TEST_QUIT, new WifiInterferActivity$onPageDataChanged$msg$1(this), (a) null, 8, (Object) null);
        q.f54007a.s(this, b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        S2();
        U2();
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        R2().getCurrentSsid();
    }
}
