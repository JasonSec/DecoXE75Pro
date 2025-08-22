package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import cb.f;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.module.n;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.WifiRepository$saveExamineHistory$2", f = "WifiRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WifiRepository$saveExamineHistory$2 extends SuspendLambda implements p<CoroutineScope, c<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ExamineResult $result;
    int label;
    final /* synthetic */ WifiRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiRepository$saveExamineHistory$2(Context context, WifiRepository wifiRepository, ExamineResult examineResult, c<? super WifiRepository$saveExamineHistory$2> cVar) {
        super(2, cVar);
        this.$context = context;
        this.this$0 = wifiRepository;
        this.$result = examineResult;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WifiRepository$saveExamineHistory$2(this.$context, this.this$0, this.$result, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super Boolean> cVar) {
        return ((WifiRepository$saveExamineHistory$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            return a.a(new n(this.$context).u(new StorageRecordMessage(a.g(0), f.f35649d, "Examine", f.f35658m, this.this$0.getGson().z(this.$result))));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
