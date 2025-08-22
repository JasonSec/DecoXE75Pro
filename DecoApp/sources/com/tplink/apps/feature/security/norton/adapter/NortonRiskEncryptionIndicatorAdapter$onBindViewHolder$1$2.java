package com.tplink.apps.feature.security.norton.adapter;

import com.tplink.apps.feature.security.norton.adapter.NortonRiskEncryptionIndicatorAdapter;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.more.wan.b;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class NortonRiskEncryptionIndicatorAdapter$onBindViewHolder$1$2 extends Lambda implements a<String> {
    final /* synthetic */ NortonRiskEncryptionIndicatorAdapter.a $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NortonRiskEncryptionIndicatorAdapter$onBindViewHolder$1$2(NortonRiskEncryptionIndicatorAdapter.a aVar) {
        super(0);
        this.$holder = aVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String u10 = g.u(new String[]{this.$holder.S().f51767f.getText().toString(), this.$holder.S().f51765d.getText().toString()}, (Boolean) null, 2, (Object) null);
        String string = this.$holder.S().getRoot().getContext().getString(c.g.mp_hs_security_norton_ada_unit_ghz);
        f0.o(string, "holder.itemBinding.root.…rity_norton_ada_unit_ghz)");
        String string2 = this.$holder.S().getRoot().getContext().getString(c.g.mp_hs_security_norton_ada_unit_ghz_full_name);
        f0.o(string2, "holder.itemBinding.root.…n_ada_unit_ghz_full_name)");
        String k22 = u.k2(u10, string, string2, false, 4, (Object) null);
        return u.k2(k22, b.K, ' ' + this.$holder.S().getRoot().getContext().getString(c.g.mp_hs_security_norton_ada_or) + ' ', false, 4, (Object) null);
    }
}
