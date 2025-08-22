package com.tplink.tpm5.component.smart.repository;

import com.tplink.cloud.repository.f;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/repository/TssAccountRepository;", "kotlin.jvm.PlatformType", "a", "()Lcom/tplink/tpm5/component/smart/tss/repository/TssAccountRepository;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$mTssCloudRepository$2 extends Lambda implements a<TssAccountRepository> {
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$mTssCloudRepository$2(TopoIotClientConnectRepository topoIotClientConnectRepository) {
        super(0);
        this.this$0 = topoIotClientConnectRepository;
    }

    /* renamed from: a */
    public final TssAccountRepository invoke() {
        return (TssAccountRepository) f.a(this.this$0.f79209b.f44350a, TssAccountRepository.class);
    }
}
