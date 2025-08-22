package com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import gm.p;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel.PublicIpLookUpHistoryViewModel$deleteHistoryItem$1", f = "PublicIpLookUpHistoryViewModel.kt", i = {0}, l = {97}, m = "invokeSuspend", n = {"id"}, s = {"L$0"})
final class PublicIpLookUpHistoryViewModel$deleteHistoryItem$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ PublicIpLookupResult $item;
    Object L$0;
    int label;
    final /* synthetic */ PublicIpLookUpHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryViewModel$deleteHistoryItem$1(PublicIpLookUpHistoryViewModel publicIpLookUpHistoryViewModel, PublicIpLookupResult publicIpLookupResult, c<? super PublicIpLookUpHistoryViewModel$deleteHistoryItem$1> cVar) {
        super(2, cVar);
        this.this$0 = publicIpLookUpHistoryViewModel;
        this.$item = publicIpLookupResult;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PublicIpLookUpHistoryViewModel$deleteHistoryItem$1(this.this$0, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PublicIpLookUpHistoryViewModel$deleteHistoryItem$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref.LongRef longRef;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = -1;
            Set<Map.Entry> entrySet = this.this$0.historyMap.entrySet();
            f0.o(entrySet, "historyMap.entries");
            PublicIpLookupResult publicIpLookupResult = this.$item;
            for (Map.Entry entry : entrySet) {
                if (f0.g(((PublicIpLookupResult) entry.getValue()).getIp(), publicIpLookupResult.getIp())) {
                    Object key = entry.getKey();
                    f0.o(key, "it.key");
                    longRef2.element = ((Number) key).longValue();
                }
            }
            if (longRef2.element >= 0) {
                DataBaseStorageRepository access$getStorageRepo$p = this.this$0.storageRepo;
                long j10 = longRef2.element;
                this.L$0 = longRef2;
                this.label = 1;
                Object deleteHistoryItem = access$getStorageRepo$p.deleteHistoryItem(j10, PublicIpLookUpHistoryViewModel.PUBLIC_IP_LOOKUP_HISTORY_TYPE, this);
                if (deleteHistoryItem == h10) {
                    return h10;
                }
                longRef = longRef2;
                obj = deleteHistoryItem;
            }
            return d1.f92397a;
        } else if (i10 == 1) {
            longRef = (Ref.LongRef) this.L$0;
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.originalHistoryList.remove(this.$item);
            this.this$0.historyMap.remove(a.g(longRef.element));
            this.this$0.historyList.n(this.this$0.originalHistoryList);
        }
        return d1.f92397a;
    }
}
