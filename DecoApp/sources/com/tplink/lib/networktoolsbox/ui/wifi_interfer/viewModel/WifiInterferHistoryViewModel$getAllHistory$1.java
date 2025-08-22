package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import android.app.Application;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.WifiInterferRepository;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.InterferResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.WifiInterferModelKt;
import ec.a;
import gm.p;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferHistoryViewModel$getAllHistory$1", f = "WifiInterferHistoryViewModel.kt", i = {}, l = {332}, m = "invokeSuspend", n = {}, s = {})
final class WifiInterferHistoryViewModel$getAllHistory$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ WifiInterferHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferHistoryViewModel$getAllHistory$1(WifiInterferHistoryViewModel wifiInterferHistoryViewModel, c<? super WifiInterferHistoryViewModel$getAllHistory$1> cVar) {
        super(2, cVar);
        this.this$0 = wifiInterferHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WifiInterferHistoryViewModel$getAllHistory$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WifiInterferHistoryViewModel$getAllHistory$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            WifiInterferRepository access$getWifiInterferRepository$p = this.this$0.wifiInterferRepository;
            Application access$getContext$p = this.this$0.context;
            this.label = 1;
            obj = access$getWifiInterferRepository$p.getInterferHistory(access$getContext$p, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ArrayList arrayList = (ArrayList) ((GeneralResponse) obj).getResult();
        if (arrayList != null) {
            WifiInterferHistoryViewModel wifiInterferHistoryViewModel = this.this$0;
            wifiInterferHistoryViewModel.originalHistoryList.clear();
            ArrayList access$getOriginalHistoryList$p = wifiInterferHistoryViewModel.originalHistoryList;
            ArrayList arrayList2 = new ArrayList();
            for (Object next : arrayList) {
                if (f0.g(((InterferResult) next).getTestType(), WifiInterferModelKt.INTERFER_TEST_AP)) {
                    arrayList2.add(next);
                }
            }
            access$getOriginalHistoryList$p.addAll(arrayList2);
            wifiInterferHistoryViewModel.historyList.q(wifiInterferHistoryViewModel.originalHistoryList);
            sk.c.k().w(a.b.f66001g, "ActionHistoryEnter", "HistoryCount", kotlin.coroutines.jvm.internal.a.g((long) wifiInterferHistoryViewModel.originalHistoryList.size()));
        }
        return d1.f92397a;
    }
}
