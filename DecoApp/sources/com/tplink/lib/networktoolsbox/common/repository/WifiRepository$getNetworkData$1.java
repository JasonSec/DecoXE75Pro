package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.WifiRepository", f = "WifiRepository.kt", i = {}, l = {58}, m = "getNetworkData", n = {}, s = {})
final class WifiRepository$getNetworkData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WifiRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiRepository$getNetworkData$1(WifiRepository wifiRepository, c<? super WifiRepository$getNetworkData$1> cVar) {
        super(cVar);
        this.this$0 = wifiRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getNetworkData((Context) null, this);
    }
}
