package com.tplink.lib.networktoolsbox.ui.monitor.view;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MonitorHomeFragment$initView$2 extends Lambda implements a<String> {
    final /* synthetic */ MonitorHomeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorHomeFragment$initView$2(MonitorHomeFragment monitorHomeFragment) {
        super(0);
        this.this$0 = monitorHomeFragment;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.r.tools_activate_to_expand_wifi_information);
        f0.o(string, "getString(R.string.tools…_expand_wifi_information)");
        return string;
    }
}
