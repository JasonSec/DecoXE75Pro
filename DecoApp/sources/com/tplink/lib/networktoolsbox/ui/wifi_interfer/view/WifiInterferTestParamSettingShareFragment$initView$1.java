package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.content.res.Resources;
import androidx.core.content.res.h;
import com.tplink.lib.networktoolsbox.c;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.WifiInterferTestParamSettingShareFragment$initView$1", f = "WifiInterferTestParamSettingShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WifiInterferTestParamSettingShareFragment$initView$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ WifiInterferTestParamSettingShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferTestParamSettingShareFragment$initView$1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, c<? super WifiInterferTestParamSettingShareFragment$initView$1> cVar) {
        super(2, cVar);
        this.this$0 = wifiInterferTestParamSettingShareFragment;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WifiInterferTestParamSettingShareFragment$initView$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WifiInterferTestParamSettingShareFragment$initView$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            this.this$0.U0().getStatusBarColor().q(a.f(h.e(this.this$0.getResources(), c.f.tools_common_background, (Resources.Theme) null)));
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
