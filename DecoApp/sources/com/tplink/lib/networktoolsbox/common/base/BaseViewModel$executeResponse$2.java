package com.tplink.lib.networktoolsbox.common.base;

import android.app.Application;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import gm.p;
import gm.q;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import td.a;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.base.BaseViewModel$executeResponse$2", f = "BaseViewModel.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
final class BaseViewModel$executeResponse$2 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ GeneralResponse<T> $response;
    final /* synthetic */ q<CoroutineScope, T, c<? super d1>, Object> $success;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseViewModel$executeResponse$2(GeneralResponse<T> generalResponse, BaseViewModel baseViewModel, q<? super CoroutineScope, ? super T, ? super c<? super d1>, ? extends Object> qVar, c<? super BaseViewModel$executeResponse$2> cVar) {
        super(2, cVar);
        this.$response = generalResponse;
        this.this$0 = baseViewModel;
        this.$success = qVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        BaseViewModel$executeResponse$2 baseViewModel$executeResponse$2 = new BaseViewModel$executeResponse$2(this.$response, this.this$0, this.$success, cVar);
        baseViewModel$executeResponse$2.L$0 = obj;
        return baseViewModel$executeResponse$2;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((BaseViewModel$executeResponse$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            a.e("OkHttp", this.$response + kl.a.f87086c + this.$response.getError_code());
            if (this.$response.isSuccess()) {
                T result = this.$response.getResult();
                if (result == null) {
                    return null;
                }
                q<CoroutineScope, T, c<? super d1>, Object> qVar = this.$success;
                this.label = 1;
                if (qVar.invoke(coroutineScope, result, this) == h10) {
                    return h10;
                }
            } else {
                TpToolsErrMsg.a aVar = TpToolsErrMsg.Companion;
                Application application = this.this$0.getApplication();
                f0.o(application, "getApplication()");
                throw TpToolsErrMsg.a.b(aVar, application, TpToolsErrorCode.Companion.fromCode(this.$response.getError_code()), (gm.a) null, (gm.a) null, 12, (Object) null);
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return d1.f92397a;
    }
}
