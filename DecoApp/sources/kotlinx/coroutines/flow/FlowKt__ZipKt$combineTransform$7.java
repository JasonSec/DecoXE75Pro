package kotlinx.coroutines.flow;

import gm.a;
import gm.p;
import gm.q;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H@"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7", f = "Zip.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
public final class FlowKt__ZipKt$combineTransform$7 extends SuspendLambda implements p<FlowCollector<? super R>, c<? super d1>, Object> {
    final /* synthetic */ Flow<T>[] $flowArray;
    final /* synthetic */ q<FlowCollector<? super R>, T[], c<? super d1>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H@"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2", f = "Zip.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2  reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements q<FlowCollector<? super R>, T[], c<? super d1>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super R> flowCollector, @NotNull T[] tArr, @Nullable c<? super d1> cVar) {
            AnonymousClass2 r02 = new AnonymousClass2(r3, cVar);
            r02.L$0 = flowCollector;
            r02.L$1 = tArr;
            return r02.invokeSuspend(d1.f92397a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object h10 = b.h();
            int i10 = this.label;
            if (i10 == 0) {
                d0.n(obj);
                q<FlowCollector<? super R>, T[], c<? super d1>, Object> qVar = r3;
                this.L$0 = null;
                this.label = 1;
                if (qVar.invoke((FlowCollector) this.L$0, (Object[]) this.L$1, this) == h10) {
                    return h10;
                }
            } else if (i10 == 1) {
                d0.n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return d1.f92397a;
        }

        @Nullable
        public final Object invokeSuspend$$forInline(@NotNull Object obj) {
            r3.invoke((FlowCollector) this.L$0, (Object[]) this.L$1, this);
            return d1.f92397a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__ZipKt$combineTransform$7(Flow<T>[] flowArr, q<? super FlowCollector<? super R>, ? super T[], ? super c<? super d1>, ? extends Object> qVar, c<? super FlowKt__ZipKt$combineTransform$7> cVar) {
        super(2, cVar);
        this.$flowArray = flowArr;
        this.$transform = qVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        FlowKt__ZipKt$combineTransform$7 flowKt__ZipKt$combineTransform$7 = new FlowKt__ZipKt$combineTransform$7(this.$flowArray, this.$transform, cVar);
        flowKt__ZipKt$combineTransform$7.L$0 = obj;
        return flowKt__ZipKt$combineTransform$7;
    }

    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super R> flowCollector, @Nullable c<? super d1> cVar) {
        return ((FlowKt__ZipKt$combineTransform$7) create(flowCollector, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Flow<T>[] flowArr = this.$flowArray;
            f0.w();
            final Flow<T>[] flowArr2 = this.$flowArray;
            AnonymousClass1 r32 = new a<T[]>() {
                @Nullable
                public final T[] invoke() {
                    int length = r2.length;
                    f0.y(0, "T?");
                    return new Object[length];
                }
            };
            f0.w();
            final q<FlowCollector<? super R>, T[], c<? super d1>, Object> qVar = this.$transform;
            AnonymousClass2 r42 = new AnonymousClass2((c<? super AnonymousClass2>) null);
            this.label = 1;
            if (CombineKt.combineInternal((FlowCollector) this.L$0, flowArr, r32, r42, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return d1.f92397a;
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        Flow<T>[] flowArr = this.$flowArray;
        f0.w();
        final Flow<T>[] flowArr2 = this.$flowArray;
        AnonymousClass1 r12 = new a<T[]>() {
            @Nullable
            public final T[] invoke() {
                int length = flowArr2.length;
                f0.y(0, "T?");
                return new Object[length];
            }
        };
        f0.w();
        final q<FlowCollector<? super R>, T[], c<? super d1>, Object> qVar = this.$transform;
        AnonymousClass2 r22 = new AnonymousClass2((c<? super AnonymousClass2>) null);
        c0.e(0);
        CombineKt.combineInternal((FlowCollector) this.L$0, flowArr, r12, r22, this);
        c0.e(1);
        return d1.f92397a;
    }
}
