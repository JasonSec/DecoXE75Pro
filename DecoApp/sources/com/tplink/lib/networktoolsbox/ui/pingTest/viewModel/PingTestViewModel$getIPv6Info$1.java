package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.result.IpLocationResult;
import gm.p;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.rx2.RxAwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestViewModel$getIPv6Info$1", f = "PingTestViewModel.kt", i = {}, l = {432}, m = "invokeSuspend", n = {}, s = {})
final class PingTestViewModel$getIPv6Info$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ String $ip;
    int label;
    final /* synthetic */ PingTestViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestViewModel$getIPv6Info$1(PingTestViewModel pingTestViewModel, String str, c<? super PingTestViewModel$getIPv6Info$1> cVar) {
        super(2, cVar);
        this.this$0 = pingTestViewModel;
        this.$ip = str;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PingTestViewModel$getIPv6Info$1(this.this$0, this.$ip, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PingTestViewModel$getIPv6Info$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        boolean z10 = true;
        if (i10 == 0) {
            d0.n(obj);
            z<CloudResult<IpLocationResult>> ipLocation = this.this$0.cloudRepo.getIpLocation(this.$ip);
            this.label = 1;
            obj = RxAwaitKt.awaitSingle(ipLocation, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        IpLocationResult ipLocationResult = (IpLocationResult) ((CloudResult) obj).getResult();
        if (ipLocationResult != null) {
            PingTestViewModel pingTestViewModel = this.this$0;
            String region = ipLocationResult.getRegion();
            String city = ipLocationResult.getCity();
            f0.o(city, "it.city");
            if (city.length() != 0) {
                z10 = false;
            }
            if (!z10) {
                region = region + ", " + ipLocationResult.getCity();
            }
            pingTestViewModel.ipLocation.n(region);
            pingTestViewModel.ipISP.n(ipLocationResult.getTelecomCarrier());
        }
        return d1.f92397a;
    }
}
