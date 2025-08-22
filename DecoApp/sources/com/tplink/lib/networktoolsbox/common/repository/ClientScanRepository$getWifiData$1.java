package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository", f = "ClientScanRepository.kt", i = {}, l = {51}, m = "getWifiData", n = {}, s = {})
final class ClientScanRepository$getWifiData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ClientScanRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientScanRepository$getWifiData$1(ClientScanRepository clientScanRepository, c<? super ClientScanRepository$getWifiData$1> cVar) {
        super(cVar);
        this.this$0 = clientScanRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getWifiData((Context) null, this);
    }
}
