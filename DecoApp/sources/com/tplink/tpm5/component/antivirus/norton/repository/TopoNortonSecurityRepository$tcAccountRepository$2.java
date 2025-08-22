package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/account/TcMFAIntegratedRepository;", "a", "()Lcom/tplink/apps/network/cloud/basic/repo/account/TcMFAIntegratedRepository;"}, k = 3, mv = {1, 7, 1})
final class TopoNortonSecurityRepository$tcAccountRepository$2 extends Lambda implements a<TcMFAIntegratedRepository> {
    final /* synthetic */ TopoNortonSecurityRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNortonSecurityRepository$tcAccountRepository$2(TopoNortonSecurityRepository topoNortonSecurityRepository) {
        super(0);
        this.this$0 = topoNortonSecurityRepository;
    }

    @NotNull
    /* renamed from: a */
    public final TcMFAIntegratedRepository invoke() {
        com.tplink.cloud.core.repository.a a10 = c.c(this.this$0.f59810d.f44350a).a(TcMFAIntegratedRepository.class);
        f0.o(a10, "of(networkContext.accoun…edRepository::class.java)");
        return (TcMFAIntegratedRepository) a10;
    }
}
