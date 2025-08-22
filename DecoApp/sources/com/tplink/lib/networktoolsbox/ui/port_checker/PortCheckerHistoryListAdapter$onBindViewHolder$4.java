package com.tplink.lib.networktoolsbox.ui.port_checker;

import com.alibaba.android.arouter.utils.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortCheckHistoryItem;
import gm.a;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PortCheckerHistoryListAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ PortCheckHistoryItem $item;
    final /* synthetic */ TPTwoLineItemView $itemView;
    final /* synthetic */ PortCheckerHistoryListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryListAdapter$onBindViewHolder$4(PortCheckerHistoryListAdapter portCheckerHistoryListAdapter, PortCheckHistoryItem portCheckHistoryItem, TPTwoLineItemView tPTwoLineItemView) {
        super(0);
        this.this$0 = portCheckerHistoryListAdapter;
        this.$item = portCheckHistoryItem;
        this.$itemView = tPTwoLineItemView;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String str2;
        if (Pattern.compile(this.this$0.f54563c).matcher(this.$item.getHostName()).matches()) {
            String string = this.$itemView.getContext().getString(c.r.tools_ip_lookup_ip_address);
            f0.o(string, "itemView.context.getStri…ols_ip_lookup_ip_address)");
            String t10 = g.t(new String[]{string, this.$item.getHostName()}, Boolean.TRUE);
            str = u.k2(t10, b.f17338h, ' ' + this.$itemView.getContext().getString(c.r.tools_accessibility_dot) + ' ', false, 4, (Object) null);
        } else {
            str = this.$item.getHostName();
        }
        if (StringsKt__StringsKt.V2(this.$item.getOpenPortsStr(), b.f17338h, false, 2, (Object) null)) {
            str2 = this.$item.getOpenPortsStr();
        } else {
            String string2 = this.$itemView.getContext().getString(c.r.tools_port_checker_ada_port);
            f0.o(string2, "itemView.context.getStri…ls_port_checker_ada_port)");
            str2 = g.t(new String[]{string2, this.$item.getOpenPortsStr()}, Boolean.TRUE);
        }
        return g.u(new String[]{str, str2}, (Boolean) null, 2, (Object) null);
    }
}
