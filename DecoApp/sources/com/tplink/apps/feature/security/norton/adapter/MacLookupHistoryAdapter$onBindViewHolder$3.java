package com.tplink.apps.feature.security.norton.adapter;

import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MacLookupHistoryAdapter$onBindViewHolder$3 extends Lambda implements a<String> {
    final /* synthetic */ p8.a $item;
    final /* synthetic */ MacLookupHistoryAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupHistoryAdapter$onBindViewHolder$3(MacLookupHistoryAdapter macLookupHistoryAdapter, p8.a aVar) {
        super(0);
        this.this$0 = macLookupHistoryAdapter;
        this.$item = aVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[6];
        String string = this.this$0.f39617c.getString(c.g.mp_hs_security_norton_mac_lookup_mac_address);
        f0.o(string, "context.getString(R.stri…n_mac_lookup_mac_address)");
        strArr[0] = string;
        strArr[1] = this.$item.g();
        String string2 = this.this$0.f39617c.getString(c.g.mp_hs_security_norton_mac_lookup_manufacture);
        f0.o(string2, "context.getString(R.stri…n_mac_lookup_manufacture)");
        strArr[2] = string2;
        MacLookupHistoryAdapter macLookupHistoryAdapter = this.this$0;
        String i10 = this.$item.i();
        String str = "";
        if (i10 == null) {
            i10 = str;
        }
        strArr[3] = macLookupHistoryAdapter.o(i10);
        String string3 = this.this$0.f39617c.getString(c.g.mp_hs_security_norton_mac_lookup_location);
        f0.o(string3, "context.getString(R.stri…rton_mac_lookup_location)");
        strArr[4] = string3;
        MacLookupHistoryAdapter macLookupHistoryAdapter2 = this.this$0;
        String j10 = this.$item.j();
        if (j10 != null) {
            str = j10;
        }
        strArr[5] = macLookupHistoryAdapter2.o(str);
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
