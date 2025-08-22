package com.tplink.lib.networktoolsbox.common.repository;

import com.google.gson.Gson;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.module.n;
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

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository$updateHistory$2", f = "DataBaseStorageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DataBaseStorageRepository$updateHistory$2 extends SuspendLambda implements p<CoroutineScope, c<? super Boolean>, Object> {
    final /* synthetic */ long $id;
    final /* synthetic */ T $record;
    final /* synthetic */ String $recordType;
    int label;
    final /* synthetic */ DataBaseStorageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DataBaseStorageRepository$updateHistory$2(DataBaseStorageRepository dataBaseStorageRepository, long j10, String str, T t10, c<? super DataBaseStorageRepository$updateHistory$2> cVar) {
        super(2, cVar);
        this.this$0 = dataBaseStorageRepository;
        this.$id = j10;
        this.$recordType = str;
        this.$record = t10;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new DataBaseStorageRepository$updateHistory$2(this.this$0, this.$id, this.$recordType, this.$record, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super Boolean> cVar) {
        return ((DataBaseStorageRepository$updateHistory$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            return a.a(new n(this.this$0.getContext()).B(new Gson().z(new StorageRecordMessage(a.g(this.$id), this.this$0.getMODULE_NAME(), this.this$0.getTOOL_NAME(), this.$recordType, new Gson().z(this.$record)))));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
