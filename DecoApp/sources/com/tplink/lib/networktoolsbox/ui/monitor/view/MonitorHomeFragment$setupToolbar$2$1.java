package com.tplink.lib.networktoolsbox.ui.monitor.view;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorHomeFragment$setupToolbar$2$1", f = "MonitorHomeFragment.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
final class MonitorHomeFragment$setupToolbar$2$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ int $verticalOffsetAbs;
    int label;
    final /* synthetic */ MonitorHomeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorHomeFragment$setupToolbar$2$1(MonitorHomeFragment monitorHomeFragment, int i10, c<? super MonitorHomeFragment$setupToolbar$2$1> cVar) {
        super(2, cVar);
        this.this$0 = monitorHomeFragment;
        this.$verticalOffsetAbs = i10;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MonitorHomeFragment$setupToolbar$2$1(this.this$0, this.$verticalOffsetAbs, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((MonitorHomeFragment$setupToolbar$2$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Channel Q0 = this.this$0.Z0();
            Integer f10 = a.f(this.$verticalOffsetAbs);
            this.label = 1;
            if (Q0.send(f10, this) == h10) {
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
