package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import androidx.lifecycle.f0;
import gm.p;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "it", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel$increatePercentByPoll$2", f = "WirelessExamineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WirelessExamineViewModel$increatePercentByPoll$2 extends SuspendLambda implements p<Integer, c<? super d1>, Object> {
    int label;
    final /* synthetic */ WirelessExamineViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineViewModel$increatePercentByPoll$2(WirelessExamineViewModel wirelessExamineViewModel, c<? super WirelessExamineViewModel$increatePercentByPoll$2> cVar) {
        super(2, cVar);
        this.this$0 = wirelessExamineViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WirelessExamineViewModel$increatePercentByPoll$2(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(int i10, @Nullable c<? super d1> cVar) {
        return ((WirelessExamineViewModel$increatePercentByPoll$2) create(Integer.valueOf(i10), cVar)).invokeSuspend(d1.f92397a);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (c<? super d1>) (c) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            Pair pair = (Pair) this.this$0.progress.f();
            f0 access$getProgress$p = this.this$0.progress;
            kotlin.jvm.internal.f0.m(pair);
            access$getProgress$p.n(Pair.copy$default(pair, a.f(((Number) pair.getFirst()).intValue() + 1), (Object) null, 2, (Object) null));
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
