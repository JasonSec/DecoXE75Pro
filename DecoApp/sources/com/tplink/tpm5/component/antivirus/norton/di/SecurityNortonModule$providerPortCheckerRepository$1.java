package com.tplink.tpm5.component.antivirus.norton.di;

import com.tplink.apps.data.security.norton.repository.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.antivirus.norton.repository.TopoPortCheckerRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/data/security/norton/repository/d;", "a", "()Lcom/tplink/apps/data/security/norton/repository/d;"}, k = 3, mv = {1, 7, 1})
final class SecurityNortonModule$providerPortCheckerRepository$1 extends Lambda implements a<d> {
    final /* synthetic */ c $meshNetworkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SecurityNortonModule$providerPortCheckerRepository$1(c cVar) {
        super(0);
        this.$meshNetworkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final d invoke() {
        return new TopoPortCheckerRepository(this.$meshNetworkContext);
    }
}
