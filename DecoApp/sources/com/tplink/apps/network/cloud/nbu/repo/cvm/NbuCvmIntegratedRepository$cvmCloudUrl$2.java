package com.tplink.apps.network.cloud.nbu.repo.cvm;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class NbuCvmIntegratedRepository$cvmCloudUrl$2 extends Lambda implements a<String> {
    final /* synthetic */ NbuCvmIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuCvmIntegratedRepository$cvmCloudUrl$2(NbuCvmIntegratedRepository nbuCvmIntegratedRepository) {
        super(0);
        this.this$0 = nbuCvmIntegratedRepository;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        Object obj = this.this$0.mAccountContext.i().i().get(NbuCvmIntegratedRepository.f43942k);
        if (obj == null) {
            obj = "";
        }
        return obj.toString();
    }
}
