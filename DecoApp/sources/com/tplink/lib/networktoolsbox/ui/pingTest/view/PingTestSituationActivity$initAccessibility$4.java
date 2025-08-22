package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PingTestSituationActivity$initAccessibility$4 extends Lambda implements a<String> {
    final /* synthetic */ PingTestSituationActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestSituationActivity$initAccessibility$4(PingTestSituationActivity pingTestSituationActivity) {
        super(0);
        this.this$0 = pingTestSituationActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String obj = PingTestSituationActivity.a3(this.this$0).f66534z.getText().toString();
        String string = this.this$0.getString(c.r.tools_wifi_interfer_ada_testing);
        f0.o(string, "getString(R.string.tools…ifi_interfer_ada_testing)");
        String u10 = g.u(new String[]{PingTestSituationActivity.a3(this.this$0).A.getText().toString(), u.k2(obj, "-", string, false, 4, (Object) null)}, (Boolean) null, 2, (Object) null);
        String string2 = this.this$0.getString(c.r.tools_ping_test_ada_percent);
        f0.o(string2, "getString(R.string.tools_ping_test_ada_percent)");
        return u.k2(u10, "%", string2, false, 4, (Object) null);
    }
}
