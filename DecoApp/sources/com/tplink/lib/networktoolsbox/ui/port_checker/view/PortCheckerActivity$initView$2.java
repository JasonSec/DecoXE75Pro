package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import com.alibaba.android.arouter.utils.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PortCheckerActivity$initView$2 extends Lambda implements a<String> {
    final /* synthetic */ PortCheckerActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerActivity$initView$2(PortCheckerActivity portCheckerActivity) {
        super(0);
        this.this$0 = portCheckerActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (!Pattern.compile(this.this$0.Z).matcher(PortCheckerActivity.c3(this.this$0).f66580n.getText().toString()).matches()) {
            return PortCheckerActivity.c3(this.this$0).f66580n.getText().toString();
        }
        String string = this.this$0.getString(c.r.tools_ip_lookup_ip_address);
        f0.o(string, "getString(R.string.tools_ip_lookup_ip_address)");
        String t10 = g.t(new String[]{string, PortCheckerActivity.c3(this.this$0).f66580n.getText().toString()}, Boolean.TRUE);
        return u.k2(t10, b.f17338h, ' ' + this.this$0.getString(c.r.tools_accessibility_dot) + ' ', false, 4, (Object) null);
    }
}
