package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import cb.f;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.module.n;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.ui.monitor.model.Detail;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import gm.p;
import java.util.ArrayList;
import java.util.List;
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

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "Lkotlin/collections/ArrayList;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getExamineHistory$2", f = "WifiRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WifiRepository$getExamineHistory$2 extends SuspendLambda implements p<CoroutineScope, c<? super GeneralResponse<ArrayList<ExamineResult>>>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ WifiRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiRepository$getExamineHistory$2(Context context, WifiRepository wifiRepository, c<? super WifiRepository$getExamineHistory$2> cVar) {
        super(2, cVar);
        this.$context = context;
        this.this$0 = wifiRepository;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WifiRepository$getExamineHistory$2(this.$context, this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super GeneralResponse<ArrayList<ExamineResult>>> cVar) {
        return ((WifiRepository$getExamineHistory$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            List<StorageRecordMessage> m10 = new n(this.$context).m(new StorageRecordMessage(a.g(0), f.f35649d, "Examine", f.f35658m, ""));
            ArrayList arrayList = new ArrayList();
            for (StorageRecordMessage next : m10) {
                try {
                    ExamineResult examineResult = (ExamineResult) this.this$0.getGson().n(next.record, ExamineResult.class);
                    if (examineResult != null) {
                        a.a(arrayList.add(ExamineResult.copy$default(examineResult, next.f45012id, (String) null, 0.0f, (Detail) null, 0, 30, (Object) null)));
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return new GeneralResponse().getDefaultSuccessResponse(arrayList);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
