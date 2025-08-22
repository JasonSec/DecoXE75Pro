package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import android.app.Application;
import com.tplink.lib.networktoolsbox.common.repository.WifiInterferRepository;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel$saveAPTestData$1", f = "WifiInterferViewModel.kt", i = {}, l = {864}, m = "invokeSuspend", n = {}, s = {})
final class WifiInterferViewModel$saveAPTestData$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ ApTestResult $result;
    int label;
    final /* synthetic */ WifiInterferViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferViewModel$saveAPTestData$1(WifiInterferViewModel wifiInterferViewModel, ApTestResult apTestResult, c<? super WifiInterferViewModel$saveAPTestData$1> cVar) {
        super(2, cVar);
        this.this$0 = wifiInterferViewModel;
        this.$result = apTestResult;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WifiInterferViewModel$saveAPTestData$1(this.this$0, this.$result, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WifiInterferViewModel$saveAPTestData$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            WifiInterferRepository access$getWifiInterferRepository$p = this.this$0.wifiInterferRepository;
            Application access$getContext$p = this.this$0.context;
            ApTestResult apTestResult = this.$result;
            this.label = 1;
            if (access$getWifiInterferRepository$p.saveInterferHistory(access$getContext$p, apTestResult, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return d1.f92397a;
    }
}
