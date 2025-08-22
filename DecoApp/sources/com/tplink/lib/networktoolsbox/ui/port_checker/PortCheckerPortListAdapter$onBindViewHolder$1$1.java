package com.tplink.lib.networktoolsbox.ui.port_checker;

import android.content.Context;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortInfoItem;
import com.tplink.tpm5.component.more.wan.b;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PortCheckerPortListAdapter$onBindViewHolder$1$1 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PortInfoItem $item;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerPortListAdapter$onBindViewHolder$1$1(Context context, PortInfoItem portInfoItem) {
        super(0);
        this.$context = context;
        this.$item = portInfoItem;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String string = this.$context.getString(c.r.tools_port_checker_ada_port);
        f0.o(string, "context.getString(R.stri…ls_port_checker_ada_port)");
        String t10 = g.t(new String[]{string, this.$item.getPortName()}, Boolean.TRUE);
        if (f0.g(this.$item.getPortDesc(), "--")) {
            str = this.$context.getString(c.r.common_unknown);
        } else {
            String k22 = u.k2(this.$item.getPortDesc(), "...", "", false, 4, (Object) null);
            str = u.k2(k22, b.K, ' ' + this.$context.getString(c.r.tools_port_checker_ada_or) + ' ', false, 4, (Object) null);
        }
        f0.o(str, "if (item.portDesc == \"--…                        }");
        return g.u(new String[]{t10, str}, (Boolean) null, 2, (Object) null);
    }
}
