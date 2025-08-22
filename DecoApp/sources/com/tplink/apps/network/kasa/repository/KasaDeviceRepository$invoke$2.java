package com.tplink.apps.network.kasa.repository;

import com.tplink.apps.network.kasa.base.protocol.Request;
import com.tplink.apps.network.kasa.base.response.AndroidResponseHandler;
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
@DebugMetadata(c = "com.tplink.apps.network.kasa.repository.KasaDeviceRepository$invoke$2", f = "KasaDeviceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class KasaDeviceRepository$invoke$2 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ Request $request;
    final /* synthetic */ AndroidResponseHandler $responseHandler;
    int label;
    final /* synthetic */ KasaDeviceRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KasaDeviceRepository$invoke$2(KasaDeviceRepository kasaDeviceRepository, Request request, AndroidResponseHandler androidResponseHandler, c<? super KasaDeviceRepository$invoke$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaDeviceRepository;
        this.$request = request;
        this.$responseHandler = androidResponseHandler;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new KasaDeviceRepository$invoke$2(this.this$0, this.$request, this.$responseHandler, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((KasaDeviceRepository$invoke$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            this.this$0.f44249b.h(this.$request, this.$responseHandler);
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
