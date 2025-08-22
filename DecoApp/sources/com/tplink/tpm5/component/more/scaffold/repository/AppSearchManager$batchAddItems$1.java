package com.tplink.tpm5.component.more.scaffold.repository;

import com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager", f = "AppSearchManager.kt", i = {0, 0}, l = {90, 93}, m = "batchAddItems", n = {"this", "items"}, s = {"L$0", "L$1"})
final class AppSearchManager$batchAddItems$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSearchManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppSearchManager$batchAddItems$1(AppSearchManager appSearchManager, c<? super AppSearchManager$batchAddItems$1> cVar) {
        super(cVar);
        this.this$0 = appSearchManager;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g((List<SearchModule>) null, this);
    }
}
