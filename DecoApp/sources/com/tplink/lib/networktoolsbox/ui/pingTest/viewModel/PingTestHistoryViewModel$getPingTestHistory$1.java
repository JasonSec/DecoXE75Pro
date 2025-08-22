package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import androidx.collection.a;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestHistoryItem;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestRecord;
import gm.p;
import java.util.ArrayList;
import java.util.Map;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestHistoryViewModel$getPingTestHistory$1", f = "PingTestHistoryViewModel.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
final class PingTestHistoryViewModel$getPingTestHistory$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ PingTestHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestHistoryViewModel$getPingTestHistory$1(PingTestHistoryViewModel pingTestHistoryViewModel, c<? super PingTestHistoryViewModel$getPingTestHistory$1> cVar) {
        super(2, cVar);
        this.this$0 = pingTestHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PingTestHistoryViewModel$getPingTestHistory$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PingTestHistoryViewModel$getPingTestHistory$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        a aVar;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDataBaseStorageRepository$p = this.this$0.dataBaseStorageRepository;
            this.label = 1;
            obj = access$getDataBaseStorageRepository$p.getHistory(PingTestViewModel.PING_TEST_HISTORY_TYPE, PingTestRecord.class, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GeneralResponse generalResponse = (GeneralResponse) obj;
        if (generalResponse.isSuccess() && (aVar = (a) generalResponse.getResult()) != null) {
            PingTestHistoryViewModel pingTestHistoryViewModel = this.this$0;
            ArrayList<PingTestHistoryItem> arrayList = new ArrayList<>();
            for (Map.Entry entry : aVar.entrySet()) {
                Object key = entry.getKey();
                f0.o(key, "entry.key");
                long longValue = ((Number) key).longValue();
                Object value = entry.getValue();
                f0.o(value, "entry.value");
                arrayList.add(pingTestHistoryViewModel.convertToHistoryItem(longValue, (PingTestRecord) value));
            }
            if (arrayList.size() > 1) {
                y.n0(arrayList, new PingTestHistoryViewModel$getPingTestHistory$1$invokeSuspend$lambda$4$$inlined$sortByDescending$1());
            }
            PingTestHistoryItem pingTestHistoryItem = null;
            for (PingTestHistoryItem pingTestHistoryItem2 : arrayList) {
                if (pingTestHistoryItem != null) {
                    pingTestHistoryItem2.setShowYear(!f0.g(pingTestHistoryItem2.getYear(), pingTestHistoryItem.getYear()));
                }
                pingTestHistoryItem = pingTestHistoryItem2;
            }
            if (!arrayList.isEmpty()) {
                ((PingTestHistoryItem) CollectionsKt___CollectionsKt.k3(arrayList)).setShowBottomLine(false);
            }
            pingTestHistoryViewModel.getOriginalHistoryList().clear();
            pingTestHistoryViewModel.getOriginalHistoryList().addAll(arrayList);
            pingTestHistoryViewModel.historyList.q(pingTestHistoryViewModel.getOriginalHistoryList());
        }
        this.this$0.showEmptyView.q(kotlin.coroutines.jvm.internal.a.a(this.this$0.getOriginalHistoryList().isEmpty()));
        return d1.f92397a;
    }
}
