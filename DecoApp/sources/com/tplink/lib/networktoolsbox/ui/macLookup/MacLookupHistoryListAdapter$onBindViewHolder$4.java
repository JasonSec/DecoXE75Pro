package com.tplink.lib.networktoolsbox.ui.macLookup;

import android.content.Context;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.macLookup.MacLookupHistoryListAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MacLookupHistoryListAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MacLookupHistoryListAdapter.b $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupHistoryListAdapter$onBindViewHolder$4(Context context, MacLookupHistoryListAdapter.b bVar) {
        super(0);
        this.$context = context;
        this.$holder = bVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$context.getString(c.r.tools_accessibility_first_six_digits_of_mac);
        f0.o(string, "context.getString(R.stri…_first_six_digits_of_mac)");
        String string2 = this.$context.getString(c.r.tools_mac_lookup_manufacture);
        f0.o(string2, "context.getString(R.stri…s_mac_lookup_manufacture)");
        String obj = this.$holder.U().getText().toString();
        String string3 = this.$context.getString(c.r.tools_accessibility_incorporated);
        f0.o(string3, "context.getString(R.stri…cessibility_incorporated)");
        String string4 = this.$context.getString(c.r.tools_mac_lookup_manufacture_location);
        f0.o(string4, "context.getString(R.stri…kup_manufacture_location)");
        return g.u(new String[]{string, this.$holder.T().getText().toString(), string2, u.k2(obj, "Inc", string3, false, 4, (Object) null), string4, u.k2(this.$holder.S().getText().toString(), AppInfo.f17638o, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, false, 4, (Object) null)}, (Boolean) null, 2, (Object) null);
    }
}
