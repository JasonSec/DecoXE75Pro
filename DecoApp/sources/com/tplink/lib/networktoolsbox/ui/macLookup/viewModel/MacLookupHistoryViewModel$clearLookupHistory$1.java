package com.tplink.lib.networktoolsbox.ui.macLookup.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.macLookup.viewModel.MacLookupHistoryViewModel$clearLookupHistory$1", f = "MacLookupHistoryViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
final class MacLookupHistoryViewModel$clearLookupHistory$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ MacLookupHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupHistoryViewModel$clearLookupHistory$1(MacLookupHistoryViewModel macLookupHistoryViewModel, c<? super MacLookupHistoryViewModel$clearLookupHistory$1> cVar) {
        super(2, cVar);
        this.this$0 = macLookupHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MacLookupHistoryViewModel$clearLookupHistory$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((MacLookupHistoryViewModel$clearLookupHistory$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDataBaseStorageRepo$p = this.this$0.dataBaseStorageRepo;
            this.label = 1;
            obj = access$getDataBaseStorageRepo$p.clearHistory(MacLookupViewModel.MAC_LOOKUP_HISTORY_TYPE, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.originalHistoryList.clear();
            this.this$0.historyMap.clear();
            this.this$0.historyList.n(this.this$0.originalHistoryList);
        }
        return d1.f92397a;
    }
}
