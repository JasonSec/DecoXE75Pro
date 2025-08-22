package com.tplink.lib.networktoolsbox.ui.port_checker.viewModel;

import androidx.collection.a;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortCheckRecord;
import ec.a;
import gm.p;
import java.util.ArrayList;
import java.util.Collection;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.port_checker.viewModel.PortCheckerHistoryViewModel$getHistoryList$1", f = "PortCheckerHistoryViewModel.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
final class PortCheckerHistoryViewModel$getHistoryList$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ ArrayList<PortCheckRecord> $recordList;
    int label;
    final /* synthetic */ PortCheckerHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryViewModel$getHistoryList$1(PortCheckerHistoryViewModel portCheckerHistoryViewModel, ArrayList<PortCheckRecord> arrayList, c<? super PortCheckerHistoryViewModel$getHistoryList$1> cVar) {
        super(2, cVar);
        this.this$0 = portCheckerHistoryViewModel;
        this.$recordList = arrayList;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PortCheckerHistoryViewModel$getHistoryList$1(this.this$0, this.$recordList, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PortCheckerHistoryViewModel$getHistoryList$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDataBaseStorageRepo$p = this.this$0.dataBaseStorageRepo;
            this.label = 1;
            obj = access$getDataBaseStorageRepo$p.getHistory(PortCheckerHistoryViewModel.PORT_CHECK_HISTORY_TYPE, PortCheckRecord.class, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a aVar = (a) ((GeneralResponse) obj).getResult();
        if (aVar != null) {
            PortCheckerHistoryViewModel portCheckerHistoryViewModel = this.this$0;
            ArrayList<PortCheckRecord> arrayList = this.$recordList;
            portCheckerHistoryViewModel.historyMap = aVar;
            portCheckerHistoryViewModel.originalHistoryItemList.clear();
            Collection values = aVar.values();
            f0.o(values, "it.values");
            arrayList.addAll(CollectionsKt___CollectionsKt.S4(values));
            Iterator<PortCheckRecord> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                PortCheckRecord next = it2.next();
                ArrayList access$getOriginalHistoryItemList$p = portCheckerHistoryViewModel.originalHistoryItemList;
                f0.o(next, "record");
                access$getOriginalHistoryItemList$p.add(portCheckerHistoryViewModel.convertToHistoryItem(next));
            }
            portCheckerHistoryViewModel.historyItemList.n(portCheckerHistoryViewModel.originalHistoryItemList);
            sk.c.k().w(a.b.f66007m, "ActionHistoryEnter", "HistoryCount", kotlin.coroutines.jvm.internal.a.g((long) portCheckerHistoryViewModel.originalHistoryItemList.size()));
        }
        return d1.f92397a;
    }
}
