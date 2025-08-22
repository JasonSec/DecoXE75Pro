package com.tplink.lib.networktoolsbox.ui.monitor.view;

import ec.a;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorHomeFragment$setupToolbar$3", f = "MonitorHomeFragment.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
final class MonitorHomeFragment$setupToolbar$3 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ MonitorHomeFragment this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(ILkotlin/coroutines/c;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
    static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public static final a<T> f54429a = new a<>();

        a() {
        }

        @Nullable
        public final Object a(int i10, @NotNull c<? super d1> cVar) {
            if (i10 == 0) {
                td.a.c("channelFlow 0");
                sk.c.k().v(a.b.f65999e, a.C0487a.f65981s, a.c.f66046w);
            }
            return d1.f92397a;
        }

        public /* bridge */ /* synthetic */ Object emit(Object obj, c cVar) {
            return a(((Number) obj).intValue(), cVar);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorHomeFragment$setupToolbar$3(MonitorHomeFragment monitorHomeFragment, c<? super MonitorHomeFragment$setupToolbar$3> cVar) {
        super(2, cVar);
        this.this$0 = monitorHomeFragment;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MonitorHomeFragment$setupToolbar$3(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((MonitorHomeFragment$setupToolbar$3) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Flow distinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.receiveAsFlow(this.this$0.Z0()));
            a<T> aVar = a.f54429a;
            this.label = 1;
            if (distinctUntilChanged.collect(aVar, this) == h10) {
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
