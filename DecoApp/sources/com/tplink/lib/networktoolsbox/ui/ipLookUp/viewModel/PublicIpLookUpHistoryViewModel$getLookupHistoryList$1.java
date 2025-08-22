package com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel;

import androidx.collection.a;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import ec.a;
import gm.p;
import java.util.ArrayList;
import java.util.Map;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel.PublicIpLookUpHistoryViewModel$getLookupHistoryList$1", f = "PublicIpLookUpHistoryViewModel.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
final class PublicIpLookUpHistoryViewModel$getLookupHistoryList$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ PublicIpLookUpHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryViewModel$getLookupHistoryList$1(PublicIpLookUpHistoryViewModel publicIpLookUpHistoryViewModel, c<? super PublicIpLookUpHistoryViewModel$getLookupHistoryList$1> cVar) {
        super(2, cVar);
        this.this$0 = publicIpLookUpHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PublicIpLookUpHistoryViewModel$getLookupHistoryList$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PublicIpLookUpHistoryViewModel$getLookupHistoryList$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getStorageRepo$p = this.this$0.storageRepo;
            this.label = 1;
            obj = access$getStorageRepo$p.getHistory(PublicIpLookUpHistoryViewModel.PUBLIC_IP_LOOKUP_HISTORY_TYPE, PublicIpLookupResult.class, this);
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
            PublicIpLookUpHistoryViewModel publicIpLookUpHistoryViewModel = this.this$0;
            publicIpLookUpHistoryViewModel.historyMap = aVar;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry value : aVar.entrySet()) {
                arrayList.add((PublicIpLookupResult) value.getValue());
            }
            publicIpLookUpHistoryViewModel.originalHistoryList.clear();
            publicIpLookUpHistoryViewModel.originalHistoryList.addAll(CollectionsKt___CollectionsKt.S4(arrayList));
            publicIpLookUpHistoryViewModel.historyList.n(publicIpLookUpHistoryViewModel.originalHistoryList);
            sk.c.k().w(a.b.f66004j, "ActionHistoryEnter", "HistoryCount", kotlin.coroutines.jvm.internal.a.g((long) publicIpLookUpHistoryViewModel.originalHistoryList.size()));
        }
        return d1.f92397a;
    }
}
