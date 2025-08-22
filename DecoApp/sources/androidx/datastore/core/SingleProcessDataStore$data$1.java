package androidx.datastore.core;

import androidx.datastore.core.SingleProcessDataStore;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H@"}, d2 = {"T", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1", f = "SingleProcessDataStore.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
final class SingleProcessDataStore$data$1 extends SuspendLambda implements p<FlowCollector<? super T>, c<? super d1>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SingleProcessDataStore<T> this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H@"}, d2 = {"T", "Landroidx/datastore/core/j;", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", f = "SingleProcessDataStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.datastore.core.SingleProcessDataStore$data$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<j<T>, c<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull j<T> jVar, @Nullable c<? super Boolean> cVar) {
            return ((AnonymousClass1) create(jVar, cVar)).invokeSuspend(d1.f92397a);
        }

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            AnonymousClass1 r02 = new AnonymousClass1(jVar, cVar);
            r02.L$0 = obj;
            return r02;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = b.h();
            if (this.label == 0) {
                d0.n(obj);
                j<T> jVar = (j) this.L$0;
                j<T> jVar2 = jVar;
                boolean z10 = false;
                if (!(jVar2 instanceof b) && !(jVar2 instanceof f) && jVar == jVar2) {
                    z10 = true;
                }
                return a.a(z10);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$data$1(SingleProcessDataStore<T> singleProcessDataStore, c<? super SingleProcessDataStore$data$1> cVar) {
        super(2, cVar);
        this.this$0 = singleProcessDataStore;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        SingleProcessDataStore$data$1 singleProcessDataStore$data$1 = new SingleProcessDataStore$data$1(this.this$0, cVar);
        singleProcessDataStore$data$1.L$0 = obj;
        return singleProcessDataStore$data$1;
    }

    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super T> flowCollector, @Nullable c<? super d1> cVar) {
        return ((SingleProcessDataStore$data$1) create(flowCollector, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            final j jVar = (j) this.this$0.f10380h.getValue();
            if (!(jVar instanceof b)) {
                this.this$0.f10382j.e(new SingleProcessDataStore.b.a(jVar));
            }
            SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1 singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1 = new SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1(FlowKt.dropWhile(this.this$0.f10380h, new AnonymousClass1((c<? super AnonymousClass1>) null)));
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1, (c<? super d1>) this) == h10) {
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
