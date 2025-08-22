package com.tplink.tpm5.component.more.scaffold.repository;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager", f = "AppSearchManager.kt", i = {0}, l = {161, 162}, m = "querySupportLocales", n = {"this"}, s = {"L$0"})
final class AppSearchManager$querySupportLocales$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSearchManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppSearchManager$querySupportLocales$1(AppSearchManager appSearchManager, c<? super AppSearchManager$querySupportLocales$1> cVar) {
        super(cVar);
        this.this$0 = appSearchManager;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m(this);
    }
}
