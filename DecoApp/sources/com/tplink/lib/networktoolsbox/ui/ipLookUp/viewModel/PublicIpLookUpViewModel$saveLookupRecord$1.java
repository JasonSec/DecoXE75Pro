package com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel.PublicIpLookUpViewModel$saveLookupRecord$1", f = "PublicIpLookUpViewModel.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
final class PublicIpLookUpViewModel$saveLookupRecord$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ PublicIpLookupResult $lookupResult;
    int label;
    final /* synthetic */ PublicIpLookUpViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpViewModel$saveLookupRecord$1(PublicIpLookUpViewModel publicIpLookUpViewModel, PublicIpLookupResult publicIpLookupResult, c<? super PublicIpLookUpViewModel$saveLookupRecord$1> cVar) {
        super(2, cVar);
        this.this$0 = publicIpLookUpViewModel;
        this.$lookupResult = publicIpLookupResult;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PublicIpLookUpViewModel$saveLookupRecord$1(this.this$0, this.$lookupResult, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PublicIpLookUpViewModel$saveLookupRecord$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getStorageRepo$p = this.this$0.storageRepo;
            PublicIpLookupResult publicIpLookupResult = this.$lookupResult;
            this.label = 1;
            if (access$getStorageRepo$p.saveHistory(PublicIpLookUpHistoryViewModel.PUBLIC_IP_LOOKUP_HISTORY_TYPE, publicIpLookupResult, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return d1.f92397a;
    }
}
