package com.tplink.apps.feature.security.norton.adapter;

import com.tplink.apps.feature.security.norton.adapter.NortonRiskPswIndicatorAdapter;
import com.tplink.apps.feature.security.norton.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class NortonRiskPswIndicatorAdapter$onBindViewHolder$1$3 extends Lambda implements a<String> {
    final /* synthetic */ NortonRiskPswIndicatorAdapter.a $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NortonRiskPswIndicatorAdapter$onBindViewHolder$1$3(NortonRiskPswIndicatorAdapter.a aVar) {
        super(0);
        this.$holder = aVar;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$holder.S().f51778d.getContext().getString(c.g.mp_hs_security_norton_ada_activate_to_chage);
        f0.o(string, "holder.itemBinding.pswIn…on_ada_activate_to_chage)");
        return string;
    }
}
