package com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel;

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

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel.PublicIpLookUpHistoryViewModel$clearLookupHistory$1$result$1", f = "PublicIpLookUpHistoryViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
final class PublicIpLookUpHistoryViewModel$clearLookupHistory$1$result$1 extends SuspendLambda implements p<CoroutineScope, c<? super Boolean>, Object> {
    int label;
    final /* synthetic */ PublicIpLookUpHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryViewModel$clearLookupHistory$1$result$1(PublicIpLookUpHistoryViewModel publicIpLookUpHistoryViewModel, c<? super PublicIpLookUpHistoryViewModel$clearLookupHistory$1$result$1> cVar) {
        super(2, cVar);
        this.this$0 = publicIpLookUpHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PublicIpLookUpHistoryViewModel$clearLookupHistory$1$result$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super Boolean> cVar) {
        return ((PublicIpLookUpHistoryViewModel$clearLookupHistory$1$result$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getStorageRepo$p = this.this$0.storageRepo;
            this.label = 1;
            obj = access$getStorageRepo$p.clearHistory(PublicIpLookUpHistoryViewModel.PUBLIC_IP_LOOKUP_HISTORY_TYPE, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
