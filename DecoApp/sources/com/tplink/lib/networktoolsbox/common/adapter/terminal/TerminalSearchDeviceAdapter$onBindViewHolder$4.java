package com.tplink.lib.networktoolsbox.common.adapter.terminal;

import android.content.Context;
import com.alibaba.android.arouter.utils.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.terminal.TerminalSearchDeviceAdapter;
import com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem;
import com.tplink.lib.networktoolsbox.common.utils.f;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TerminalSearchDeviceAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ TerminalItem $scanDevice;
    final /* synthetic */ TerminalSearchDeviceAdapter.b $viewHolder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TerminalSearchDeviceAdapter$onBindViewHolder$4(TerminalSearchDeviceAdapter.b bVar, TerminalItem terminalItem) {
        super(0);
        this.$viewHolder = bVar;
        this.$scanDevice = terminalItem;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$viewHolder.f13134a.getContext().getString(c.r.tools_advanced_ip);
        f0.o(string, "viewHolder.itemView.cont…string.tools_advanced_ip)");
        String obj = this.$viewHolder.S().getContent().getText().toString();
        String string2 = this.$viewHolder.f13134a.getContext().getString(c.r.tools_accessibility_dot);
        f0.o(string2, "viewHolder.itemView.cont….tools_accessibility_dot)");
        f.a aVar = f.f54087a;
        Integer valueOf = Integer.valueOf(this.$scanDevice.getType());
        Context context = this.$viewHolder.f13134a.getContext();
        f0.o(context, "viewHolder.itemView.context");
        return g.u(new String[]{this.$viewHolder.S().getTitle().getText().toString(), string, u.k2(obj, b.f17338h, string2, false, 4, (Object) null), aVar.a(valueOf, context), u.k2(this.$viewHolder.S().getDetail().getText().toString(), "-", "", false, 4, (Object) null)}, (Boolean) null, 2, (Object) null);
    }
}
