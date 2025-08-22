package com.tplink.apps.feature.security.norton.view;

import com.tplink.apps.data.security.norton.model.c;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MacAddressLookupActivity$showTestResult$1$1 extends Lambda implements a<String> {
    final /* synthetic */ c $macLookupResult;
    final /* synthetic */ MacAddressLookupActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacAddressLookupActivity$showTestResult$1$1(MacAddressLookupActivity macAddressLookupActivity, c cVar) {
        super(0);
        this.this$0 = macAddressLookupActivity;
        this.$macLookupResult = cVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.g.mp_hs_security_norton_mac_lookup_mac_address);
        f0.o(string, "getString(R.string.mp_hs…n_mac_lookup_mac_address)");
        return g.u(new String[]{string, this.$macLookupResult.f()}, (Boolean) null, 2, (Object) null);
    }
}
