package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.base.module.w;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$data$1", f = "ClientScanRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ClientScanRepository$getWifiData$data$1 extends SuspendLambda implements p<CoroutineScope, c<? super WiFiData>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientScanRepository$getWifiData$data$1(Context context, c<? super ClientScanRepository$getWifiData$data$1> cVar) {
        super(2, cVar);
        this.$context = context;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new ClientScanRepository$getWifiData$data$1(this.$context, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super WiFiData> cVar) {
        return ((ClientScanRepository$getWifiData$data$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            return new w(this.$context).I();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
