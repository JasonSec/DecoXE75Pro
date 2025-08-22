package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import android.content.Context;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import gm.l;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.n0;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel$getCurrentWifiInfo$1", f = "WirelessExamineViewModel.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
final class WirelessExamineViewModel$getCurrentWifiInfo$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ l<WiFiData, d1> $successBlock;
    int label;
    final /* synthetic */ WirelessExamineViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineViewModel$getCurrentWifiInfo$1(WirelessExamineViewModel wirelessExamineViewModel, l<? super WiFiData, d1> lVar, c<? super WirelessExamineViewModel$getCurrentWifiInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = wirelessExamineViewModel;
        this.$successBlock = lVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WirelessExamineViewModel$getCurrentWifiInfo$1(this.this$0, this.$successBlock, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WirelessExamineViewModel$getCurrentWifiInfo$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            this.label = 1;
            obj = ((WifiRepository) this.this$0.getKoin().y().t(n0.d(WifiRepository.class), (a) null, (gm.a<tp.a>) null)).getWifiData((Context) this.this$0.getKoin().y().t(n0.d(Context.class), (a) null, (gm.a<tp.a>) null), this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object result = ((GeneralResponse) obj).getResult();
        l<WiFiData, d1> lVar = this.$successBlock;
        WiFiData wiFiData = (WiFiData) result;
        if (lVar != null) {
            lVar.invoke(wiFiData);
        }
        return d1.f92397a;
    }
}
