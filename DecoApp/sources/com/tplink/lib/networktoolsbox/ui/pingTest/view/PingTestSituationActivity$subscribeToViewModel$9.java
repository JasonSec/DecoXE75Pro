package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import com.tplink.lib.networktoolsbox.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PingTestSituationActivity$subscribeToViewModel$9 extends Lambda implements l<String, d1> {
    final /* synthetic */ Ref.ObjectRef<String> $pingLocation;
    final /* synthetic */ PingTestSituationActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestSituationActivity$subscribeToViewModel$9(Ref.ObjectRef<String> objectRef, PingTestSituationActivity pingTestSituationActivity) {
        super(1);
        this.$pingLocation = objectRef;
        this.this$0 = pingTestSituationActivity;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return d1.f92397a;
    }

    public final void invoke(String str) {
        Ref.ObjectRef<String> objectRef = this.$pingLocation;
        if (objectRef.element == null) {
            objectRef.element = str;
            PingTestSituationActivity pingTestSituationActivity = this.this$0;
            PingTestSituationActivity pingTestSituationActivity2 = this.this$0;
            int i10 = c.r.tools_ping_test_ada_server_address;
            String string = pingTestSituationActivity2.getString(i10);
            f0.o(string, "getString(R.string.tools…_test_ada_server_address)");
            pingTestSituationActivity.b3(pingTestSituationActivity.e3(), (String) this.$pingLocation.element, string);
            PingTestSituationActivity pingTestSituationActivity3 = this.this$0;
            String string2 = this.this$0.getString(i10);
            f0.o(string2, "getString(R.string.tools…_test_ada_server_address)");
            pingTestSituationActivity3.b3(pingTestSituationActivity3.f3(), (String) this.$pingLocation.element, string2);
        }
    }
}
