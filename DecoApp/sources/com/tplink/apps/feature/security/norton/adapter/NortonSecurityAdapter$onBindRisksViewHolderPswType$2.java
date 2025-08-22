package com.tplink.apps.feature.security.norton.adapter;

import com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class NortonSecurityAdapter$onBindRisksViewHolderPswType$2 extends Lambda implements a<String> {
    final /* synthetic */ NortonSecurityAdapter.f $it;
    final /* synthetic */ String $tempStr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NortonSecurityAdapter$onBindRisksViewHolderPswType$2(NortonSecurityAdapter.f fVar, String str) {
        super(0);
        this.$it = fVar;
        this.$tempStr = str;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String u10 = g.u(new String[]{this.$tempStr, this.$it.S().f51785d.getVisibility() == 8 ? "" : this.$it.S().f51785d.getText().toString(), this.$it.S().f51783b.getText().toString()}, (Boolean) null, 2, (Object) null);
        String string = this.$it.S().f51786e.getContext().getString(c.g.mp_hs_security_norton_ada_unit_ghz);
        f0.o(string, "it.itemBinding.risksCcv.…rity_norton_ada_unit_ghz)");
        String string2 = this.$it.S().f51786e.getContext().getString(c.g.mp_hs_security_norton_ada_unit_ghz_full_name);
        f0.o(string2, "it.itemBinding.risksCcv.…n_ada_unit_ghz_full_name)");
        return u.k2(u10, string, string2, false, 4, (Object) null);
    }
}
