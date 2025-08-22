package com.tplink.lib.networktoolsbox.common.base;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.y;
import gm.a;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "T", "Lt1/c;", "Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class BaseActivity$askLocationPermission$2 extends Lambda implements a<d1> {
    final /* synthetic */ a<d1> $errorBlock;
    final /* synthetic */ BaseActivity<T> this$0;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0002*\u00020\u0003H@"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "T", "Lt1/c;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.base.BaseActivity$askLocationPermission$2$1", f = "BaseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.tplink.lib.networktoolsbox.common.base.BaseActivity$askLocationPermission$2$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
        int label;

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            return new AnonymousClass1(aVar, cVar);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
            return ((AnonymousClass1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = b.h();
            if (this.label == 0) {
                d0.n(obj);
                a<d1> aVar = aVar;
                if (aVar != null) {
                    aVar.invoke();
                }
                return d1.f92397a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseActivity$askLocationPermission$2(BaseActivity<T> baseActivity, a<d1> aVar) {
        super(0);
        this.this$0 = baseActivity;
        this.$errorBlock = aVar;
    }

    public final void invoke() {
        LifecycleCoroutineScope a10 = y.a(this.this$0);
        final a<d1> aVar = this.$errorBlock;
        Job unused = BuildersKt__Builders_commonKt.launch$default(a10, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1((c<? super AnonymousClass1>) null), 3, (Object) null);
    }
}
