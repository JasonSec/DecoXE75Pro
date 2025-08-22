package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord;
import gm.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestHistoryViewModel$deleteHistoryItem$1", f = "SpeedTestHistoryViewModel.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestHistoryViewModel$deleteHistoryItem$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ SpeedTestHistoryItem $item;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SpeedTestHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryViewModel$deleteHistoryItem$1(SpeedTestHistoryViewModel speedTestHistoryViewModel, SpeedTestHistoryItem speedTestHistoryItem, c<? super SpeedTestHistoryViewModel$deleteHistoryItem$1> cVar) {
        super(2, cVar);
        this.this$0 = speedTestHistoryViewModel;
        this.$item = speedTestHistoryItem;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SpeedTestHistoryViewModel$deleteHistoryItem$1(this.this$0, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SpeedTestHistoryViewModel$deleteHistoryItem$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SpeedTestHistoryViewModel speedTestHistoryViewModel;
        Iterator it2;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            ArrayList arrayList = new ArrayList();
            Set<Map.Entry> entrySet = this.this$0.historyMap.entrySet();
            f0.o(entrySet, "historyMap.entries");
            SpeedTestHistoryItem speedTestHistoryItem = this.$item;
            for (Map.Entry entry : entrySet) {
                if (f0.g(((SpeedTestRecord) entry.getValue()).getSsid(), speedTestHistoryItem.getSsid())) {
                    arrayList.add(entry.getKey());
                }
            }
            speedTestHistoryViewModel = this.this$0;
            it2 = arrayList.iterator();
        } else if (i10 == 1) {
            it2 = (Iterator) this.L$1;
            speedTestHistoryViewModel = (SpeedTestHistoryViewModel) this.L$0;
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it2.hasNext()) {
            long longValue = ((Number) it2.next()).longValue();
            DataBaseStorageRepository access$getDataBaseRepo$p = speedTestHistoryViewModel.dataBaseRepo;
            this.L$0 = speedTestHistoryViewModel;
            this.L$1 = it2;
            this.label = 1;
            if (access$getDataBaseRepo$p.deleteHistoryItem(longValue, SpeedTestHistoryViewModel.SPEED_TEST_HISTORY_TYPE, this) == h10) {
                return h10;
            }
        }
        this.this$0.getSpeedTestHistory();
        return d1.f92397a;
    }
}
