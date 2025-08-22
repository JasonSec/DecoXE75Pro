package com.tplink.lib.networktoolsbox.common.repository;

import androidx.collection.a;
import com.google.gson.Gson;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.module.n;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import gm.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Landroidx/collection/a;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository$getHistory$2", f = "DataBaseStorageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DataBaseStorageRepository$getHistory$2 extends SuspendLambda implements p<CoroutineScope, c<? super GeneralResponse<a<Long, T>>>, Object> {
    final /* synthetic */ Class<T> $clz;
    final /* synthetic */ String $recordType;
    int label;
    final /* synthetic */ DataBaseStorageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DataBaseStorageRepository$getHistory$2(DataBaseStorageRepository dataBaseStorageRepository, String str, Class<T> cls, c<? super DataBaseStorageRepository$getHistory$2> cVar) {
        super(2, cVar);
        this.this$0 = dataBaseStorageRepository;
        this.$recordType = str;
        this.$clz = cls;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new DataBaseStorageRepository$getHistory$2(this.this$0, this.$recordType, this.$clz, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super GeneralResponse<a<Long, T>>> cVar) {
        return ((DataBaseStorageRepository$getHistory$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            List<StorageRecordMessage> m10 = new n(this.this$0.getContext()).m(new StorageRecordMessage(kotlin.coroutines.jvm.internal.a.g(0), this.this$0.getMODULE_NAME(), this.this$0.getTOOL_NAME(), this.$recordType, ""));
            a aVar = new a();
            for (StorageRecordMessage next : m10) {
                try {
                    T n10 = new Gson().n(next.record, this.$clz);
                    if (n10 != null) {
                        aVar.put(next.f45012id, n10);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return new GeneralResponse().getDefaultSuccessResponse(aVar);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
