package com.tplink.apps.feature.security.norton.adapter;

import com.tplink.apps.feature.security.norton.adapter.NortonRiskEncryptionIndicatorAdapter;
import com.tplink.apps.feature.security.norton.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class NortonRiskEncryptionIndicatorAdapter$onBindViewHolder$1$3 extends Lambda implements a<String> {
    final /* synthetic */ NortonRiskEncryptionIndicatorAdapter.a $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NortonRiskEncryptionIndicatorAdapter$onBindViewHolder$1$3(NortonRiskEncryptionIndicatorAdapter.a aVar) {
        super(0);
        this.$holder = aVar;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$holder.S().f51764c.getContext().getString(c.g.mp_hs_security_norton_ada_activate_to_chage);
        f0.o(string, "holder.itemBinding.encry…on_ada_activate_to_chage)");
        return string;
    }
}
