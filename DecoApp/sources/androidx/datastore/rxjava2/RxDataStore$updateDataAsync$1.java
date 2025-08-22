package androidx.datastore.rxjava2;

import androidx.datastore.core.d;
import gm.p;
import io.reactivex.i0;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.rx2.RxAwaitKt;
import ol.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"", "T", "Lkotlinx/coroutines/CoroutineScope;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "androidx.datastore.rxjava2.RxDataStore$updateDataAsync$1", f = "RxDataStore.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
final class RxDataStore$updateDataAsync$1 extends SuspendLambda implements p<CoroutineScope, c<? super T>, Object> {
    final /* synthetic */ o<T, i0<T>> $transform;
    int label;
    final /* synthetic */ RxDataStore<T> this$0;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H@"}, d2 = {"", "T", "it", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.rxjava2.RxDataStore$updateDataAsync$1$1", f = "RxDataStore.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.datastore.rxjava2.RxDataStore$updateDataAsync$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<T, c<? super T>, Object> {
        /* synthetic */ Object L$0;
        int label;

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            AnonymousClass1 r02 = new AnonymousClass1(oVar, cVar);
            r02.L$0 = obj;
            return r02;
        }

        @Nullable
        public final Object invoke(@NotNull T t10, @Nullable c<? super T> cVar) {
            return ((AnonymousClass1) create(t10, cVar)).invokeSuspend(d1.f92397a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object h10 = b.h();
            int i10 = this.label;
            if (i10 == 0) {
                d0.n(obj);
                i0<T> apply = oVar.apply(this.L$0);
                f0.o(apply, "transform.apply(it)");
                this.label = 1;
                obj = RxAwaitKt.await(apply, this);
                if (obj == h10) {
                    return h10;
                }
            } else if (i10 == 1) {
                d0.n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f0.o(obj, "transform.apply(it).await()");
            return obj;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RxDataStore$updateDataAsync$1(RxDataStore<T> rxDataStore, o<T, i0<T>> oVar, c<? super RxDataStore$updateDataAsync$1> cVar) {
        super(2, cVar);
        this.this$0 = rxDataStore;
        this.$transform = oVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new RxDataStore$updateDataAsync$1(this.this$0, this.$transform, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super T> cVar) {
        return ((RxDataStore$updateDataAsync$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            d a10 = this.this$0.f10968a;
            final o<T, i0<T>> oVar = this.$transform;
            AnonymousClass1 r12 = new AnonymousClass1((c<? super AnonymousClass1>) null);
            this.label = 1;
            obj = a10.a(r12, this);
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
