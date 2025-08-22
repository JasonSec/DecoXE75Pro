package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import android.app.Application;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.ui.monitor.model.Detail;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import com.tplink.libtpwifi.d;
import gm.p;
import java.util.ArrayList;
import java.util.Iterator;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel$getHistoryList$1", f = "WirelessExamineHistoryViewModel.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
final class WirelessExamineHistoryViewModel$getHistoryList$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ WirelessExamineHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineHistoryViewModel$getHistoryList$1(WirelessExamineHistoryViewModel wirelessExamineHistoryViewModel, c<? super WirelessExamineHistoryViewModel$getHistoryList$1> cVar) {
        super(2, cVar);
        this.this$0 = wirelessExamineHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WirelessExamineHistoryViewModel$getHistoryList$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WirelessExamineHistoryViewModel$getHistoryList$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            WifiRepository access$getWifiRepository$p = this.this$0.wifiRepository;
            Application access$getContext$p = this.this$0.context;
            this.label = 1;
            obj = access$getWifiRepository$p.getExamineHistory(access$getContext$p, this);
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
            WirelessExamineHistoryViewModel wirelessExamineHistoryViewModel = this.this$0;
            wirelessExamineHistoryViewModel.originalHistoryList.clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ExamineResult examineResult = (ExamineResult) it2.next();
                String ssid = examineResult.getSsid();
                String string = ((ssid == null || ssid.length() == 0) || f0.g(examineResult.getSsid(), d.f57313a) || f0.g(examineResult.getSsid(), wirelessExamineHistoryViewModel.getString(c.r.tools_network_scanner_current_wifi))) ? wirelessExamineHistoryViewModel.getString(c.r.tools_unknown_ssid) : examineResult.getSsid();
                ArrayList access$getOriginalHistoryList$p = wirelessExamineHistoryViewModel.originalHistoryList;
                f0.o(examineResult, "item");
                access$getOriginalHistoryList$p.add(ExamineResult.copy$default(examineResult, (Long) null, string, 0.0f, (Detail) null, 0, 29, (Object) null));
            }
            wirelessExamineHistoryViewModel.historyList.n(wirelessExamineHistoryViewModel.originalHistoryList);
        }
        return d1.f92397a;
    }
}
