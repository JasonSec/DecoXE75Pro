package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PingTestSituationActivity$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ PingTestSituationActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestSituationActivity$initAccessibility$1(PingTestSituationActivity pingTestSituationActivity) {
        super(0);
        this.this$0 = pingTestSituationActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String obj = PingTestSituationActivity.a3(this.this$0).f66532x.getText().toString();
        String string = this.this$0.getString(c.r.tools_wifi_interfer_ada_milliseconds);
        f0.o(string, "getString(R.string.tools…nterfer_ada_milliseconds)");
        String k22 = u.k2(obj, "ms", string, false, 4, (Object) null);
        String string2 = this.this$0.getString(c.r.tools_wifi_interfer_ada_testing);
        f0.o(string2, "getString(R.string.tools…ifi_interfer_ada_testing)");
        return g.u(new String[]{PingTestSituationActivity.a3(this.this$0).f66533y.getText().toString(), u.k2(k22, "-", string2, false, 4, (Object) null)}, (Boolean) null, 2, (Object) null);
    }
}
