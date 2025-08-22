package com.tplink.apps.network.cloud.basic.repo.device;

import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "deviceID", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceAccountInfoLazily$2 extends Lambda implements l<String, e0<? extends Object>> {
    final /* synthetic */ boolean $isDeviceOwner;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getDeviceAccountInfoLazily$2(boolean z10, TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        super(1);
        this.$isDeviceOwner = z10;
        this.this$0 = tcDeviceIntegratedRepository;
    }

    /* renamed from: a */
    public final e0<? extends Object> invoke(@Nullable String str) {
        return this.$isDeviceOwner ? this.this$0.I(str) : this.this$0.X1(str);
    }
}
