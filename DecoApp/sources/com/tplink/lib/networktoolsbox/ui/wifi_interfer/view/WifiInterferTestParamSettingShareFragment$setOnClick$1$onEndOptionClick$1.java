package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import androidx.fragment.app.FragmentActivity;
import com.tplink.design.text.TPTextField;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1", f = "WifiInterferTestParamSettingShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ WifiInterferTestParamSettingShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, c<? super WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1> cVar) {
        super(2, cVar);
        this.this$0 = wifiInterferTestParamSettingShareFragment;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WifiInterferTestParamSettingShareFragment$setOnClick$1$onEndOptionClick$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            if (!this.this$0.U0().getSignalValid()) {
                return d1.f92397a;
            }
            if (this.this$0.U0().getCoChannelInterfer() && (!this.this$0.U0().getCoSignalValid() || !this.this$0.U0().getCoChannelValid())) {
                return d1.f92397a;
            }
            if (this.this$0.U0().getAdjChannelInterfer() && (!this.this$0.U0().getAdjSignalValid() || !this.this$0.U0().getAdjChannelValid())) {
                return d1.f92397a;
            }
            TPTextField tPTextField = WifiInterferTestParamSettingShareFragment.Q0(this.this$0).f66908j;
            f0.o(tPTextField, "mViewBinding.etSignalTimes");
            ExtensionKt.H(tPTextField);
            this.this$0.U0().saveApInterferSettingParam();
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
