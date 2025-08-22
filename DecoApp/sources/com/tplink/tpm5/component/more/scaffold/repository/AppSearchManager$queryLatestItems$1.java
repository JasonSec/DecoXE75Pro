package com.tplink.tpm5.component.more.scaffold.repository;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager", f = "AppSearchManager.kt", i = {0, 0, 0}, l = {121, 132}, m = "queryLatestItems", n = {"this", "query", "networkId"}, s = {"L$0", "L$1", "L$2"})
final class AppSearchManager$queryLatestItems$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSearchManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppSearchManager$queryLatestItems$1(AppSearchManager appSearchManager, c<? super AppSearchManager$queryLatestItems$1> cVar) {
        super(cVar);
        this.this$0 = appSearchManager;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.l((String) null, (String) null, this);
    }
}
