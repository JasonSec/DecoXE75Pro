package com.tplink.apps.feature.security.norton.adapter;

import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import p8.f;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpHistoryAdapter$onBindViewHolder$3 extends Lambda implements a<String> {
    final /* synthetic */ f $item;
    final /* synthetic */ PublicIpLookUpHistoryAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryAdapter$onBindViewHolder$3(PublicIpLookUpHistoryAdapter publicIpLookUpHistoryAdapter, f fVar) {
        super(0);
        this.this$0 = publicIpLookUpHistoryAdapter;
        this.$item = fVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[6];
        String string = this.this$0.f39660c.getString(c.g.mp_hs_security_norton_ada_ip_address);
        f0.o(string, "context.getString(R.stri…ty_norton_ada_ip_address)");
        strArr[0] = string;
        strArr[1] = this.this$0.o(this.$item.g());
        String string2 = this.this$0.f39660c.getString(c.g.mp_hs_security_norton_mac_lookup_location);
        f0.o(string2, "context.getString(R.stri…rton_mac_lookup_location)");
        strArr[2] = string2;
        PublicIpLookUpHistoryAdapter publicIpLookUpHistoryAdapter = this.this$0;
        String i10 = this.$item.i();
        String str = "";
        if (i10 == null) {
            i10 = str;
        }
        strArr[3] = publicIpLookUpHistoryAdapter.o(i10);
        String string3 = this.this$0.f39660c.getString(c.g.mp_hs_security_norton_public_ip_lookup_internet_provider);
        f0.o(string3, "context.getString(R.stri…lookup_internet_provider)");
        strArr[4] = string3;
        PublicIpLookUpHistoryAdapter publicIpLookUpHistoryAdapter2 = this.this$0;
        String h10 = this.$item.h();
        if (h10 != null) {
            str = h10;
        }
        strArr[5] = publicIpLookUpHistoryAdapter2.o(str);
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
