package com.tplink.apps.network.cloud.basic.repo.device;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "<anonymous parameter 0>", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceAccountInfoLazily$1 extends Lambda implements l<String, Boolean> {
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getDeviceAccountInfoLazily$1(TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@Nullable String str) {
        return Boolean.valueOf(this.this$0.isCloudAvailable());
    }
}
