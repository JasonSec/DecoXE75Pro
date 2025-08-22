package com.tplink.lib.networktoolsbox.ui.ipLookUp;

import android.content.Context;
import com.alibaba.android.arouter.utils.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.PublicIpLookupListAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookupListAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PublicIpLookupListAdapter.b $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookupListAdapter$onBindViewHolder$4(Context context, PublicIpLookupListAdapter.b bVar) {
        super(0);
        this.$context = context;
        this.$holder = bVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$context.getString(c.r.tools_advanced_ip);
        f0.o(string, "context.getString(R.string.tools_advanced_ip)");
        String obj = this.$holder.S().getText().toString();
        String string2 = this.$context.getString(c.r.tools_accessibility_dot);
        f0.o(string2, "context.getString(R.stri….tools_accessibility_dot)");
        String string3 = this.$context.getString(c.r.tools_ip_lookup_location);
        f0.o(string3, "context.getString(R.stri…tools_ip_lookup_location)");
        String string4 = this.$context.getString(c.r.tools_accessibility_internet_service_provider);
        f0.o(string4, "context.getString(R.stri…nternet_service_provider)");
        return g.u(new String[]{string, u.k2(obj, b.f17338h, string2, false, 4, (Object) null), string3, u.k2(this.$holder.U().getText().toString(), "-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, false, 4, (Object) null), string4, this.$holder.T().getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
