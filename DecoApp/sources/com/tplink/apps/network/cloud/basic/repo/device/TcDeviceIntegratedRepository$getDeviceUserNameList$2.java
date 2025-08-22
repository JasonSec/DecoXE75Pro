package com.tplink.apps.network.cloud.basic.repo.device;

import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0000 \u0003*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceUserNameList$2 extends Lambda implements l<String, List<? extends String>> {
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getDeviceUserNameList$2(TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
    }

    /* renamed from: a */
    public final List<String> invoke(@NotNull String str) {
        f0.p(str, "it");
        return this.this$0.h4(str);
    }
}
