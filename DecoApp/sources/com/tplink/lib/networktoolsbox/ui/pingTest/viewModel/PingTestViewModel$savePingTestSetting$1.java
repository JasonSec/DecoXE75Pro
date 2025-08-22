package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestSetting;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestViewModel$savePingTestSetting$1", f = "PingTestViewModel.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
final class PingTestViewModel$savePingTestSetting$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ PingTestSetting $pingTestSetting;
    final /* synthetic */ Ref.BooleanRef $result;
    Object L$0;
    int label;
    final /* synthetic */ PingTestViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestViewModel$savePingTestSetting$1(Ref.BooleanRef booleanRef, PingTestViewModel pingTestViewModel, PingTestSetting pingTestSetting, c<? super PingTestViewModel$savePingTestSetting$1> cVar) {
        super(2, cVar);
        this.$result = booleanRef;
        this.this$0 = pingTestViewModel;
        this.$pingTestSetting = pingTestSetting;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PingTestViewModel$savePingTestSetting$1(this.$result, this.this$0, this.$pingTestSetting, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PingTestViewModel$savePingTestSetting$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref.BooleanRef booleanRef;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Ref.BooleanRef booleanRef2 = this.$result;
            StorageRepository access$getStorageRepository$p = this.this$0.storageRepository;
            PingTestSetting pingTestSetting = this.$pingTestSetting;
            this.L$0 = booleanRef2;
            this.label = 1;
            Object savePingTestSetting = access$getStorageRepository$p.savePingTestSetting(pingTestSetting, this);
            if (savePingTestSetting == h10) {
                return h10;
            }
            booleanRef = booleanRef2;
            obj = savePingTestSetting;
        } else if (i10 == 1) {
            booleanRef = (Ref.BooleanRef) this.L$0;
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        booleanRef.element = ((Boolean) obj).booleanValue();
        return d1.f92397a;
    }
}
