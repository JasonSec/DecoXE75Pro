package com.tplink.apps.network.cloud.nbu.repo.cvm;

import ee.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lee/a;", "it", "", "a", "(Lee/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class NbuCvmIntegratedRepository$getAppNocCertificate$1 extends Lambda implements l<a, Boolean> {
    final /* synthetic */ NbuCvmIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuCvmIntegratedRepository$getAppNocCertificate$1(NbuCvmIntegratedRepository nbuCvmIntegratedRepository) {
        super(1);
        this.this$0 = nbuCvmIntegratedRepository;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull a aVar) {
        f0.p(aVar, "it");
        return Boolean.valueOf(aVar.k() && f0.g(aVar.g().getUserToken(), this.this$0.mAccountContext.d().getToken()));
    }
}
