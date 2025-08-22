package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.module.n;
import com.tplink.lib.networktoolsbox.ui.guiding.model.GuideHistory;
import gm.p;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.GuidingRepository$saveUserConfig$2", f = "GuidingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class GuidingRepository$saveUserConfig$2 extends SuspendLambda implements p<CoroutineScope, c<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ GuidingRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GuidingRepository$saveUserConfig$2(GuidingRepository guidingRepository, Context context, c<? super GuidingRepository$saveUserConfig$2> cVar) {
        super(2, cVar);
        this.this$0 = guidingRepository;
        this.$context = context;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new GuidingRepository$saveUserConfig$2(this.this$0, this.$context, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super Boolean> cVar) {
        return ((GuidingRepository$saveUserConfig$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.this$0.getConcerns());
            arrayList.addAll(this.this$0.getPlaces());
            return a.a(new n(this.$context).u(new StorageRecordMessage(a.g(0), "Guide", "Guide", "Concerns_places", this.this$0.getGson().z(new GuideHistory(arrayList)))));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
