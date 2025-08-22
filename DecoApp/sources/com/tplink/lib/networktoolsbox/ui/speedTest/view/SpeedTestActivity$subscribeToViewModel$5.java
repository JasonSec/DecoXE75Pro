package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import com.tplink.design.dialog.b;
import com.tplink.lib.networktoolsbox.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class SpeedTestActivity$subscribeToViewModel$5 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ SpeedTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestActivity$subscribeToViewModel$5(SpeedTestActivity speedTestActivity) {
        super(1);
        this.this$0 = speedTestActivity;
    }

    public final void a(Integer num) {
        if (num != null && num.intValue() == 0) {
            SpeedTestActivity.g3(this.this$0).f66650y.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).A.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66651z.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66627b.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66639n.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).E.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66632g.setVisibility(4);
        } else if (num != null && num.intValue() == 1) {
            if (!this.this$0.t3().isTesting()) {
                SpeedTestActivity.g3(this.this$0).f66650y.setVisibility(0);
                SpeedTestActivity.g3(this.this$0).A.setText(this.this$0.t3().getServerName());
                SpeedTestActivity.g3(this.this$0).A.setVisibility(0);
                SpeedTestActivity.g3(this.this$0).f66651z.setText(this.this$0.t3().getServerDetail());
                SpeedTestActivity.g3(this.this$0).f66651z.setVisibility(0);
                SpeedTestActivity.g3(this.this$0).f66627b.setVisibility(0);
                SpeedTestActivity.g3(this.this$0).f66639n.setVisibility(8);
                SpeedTestActivity.g3(this.this$0).E.setVisibility(0);
                SpeedTestActivity.g3(this.this$0).f66632g.setVisibility(0);
                SpeedTestActivity.g3(this.this$0).f66627b.setEnabled(true);
                SpeedTestActivity.g3(this.this$0).f66627b.setText(this.this$0.getText(c.r.tools_speed_test_go));
            }
        } else if (num != null && num.intValue() == 2) {
            SpeedTestActivity.g3(this.this$0).f66650y.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).A.setText(this.this$0.getString(c.r.tools_speed_test_finding_server));
            SpeedTestActivity.g3(this.this$0).A.setVisibility(0);
            SpeedTestActivity.g3(this.this$0).f66651z.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66627b.setVisibility(0);
            SpeedTestActivity.g3(this.this$0).f66639n.setVisibility(0);
            SpeedTestActivity.g3(this.this$0).E.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66632g.setVisibility(8);
            SpeedTestActivity.g3(this.this$0).f66627b.setEnabled(false);
            SpeedTestActivity.g3(this.this$0).f66627b.setText((CharSequence) null);
        } else if (num != null && num.intValue() == 3) {
            SpeedTestActivity.g3(this.this$0).f66650y.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).A.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66651z.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66639n.setVisibility(8);
            SpeedTestActivity.g3(this.this$0).E.setVisibility(4);
            SpeedTestActivity.g3(this.this$0).f66632g.setVisibility(8);
            if (!this.this$0.t3().isTesting()) {
                SpeedTestActivity.g3(this.this$0).f66627b.setVisibility(0);
                SpeedTestActivity.g3(this.this$0).f66627b.setEnabled(true);
                SpeedTestActivity.g3(this.this$0).f66627b.setText(this.this$0.getString(c.r.tools_billing_try_again));
            }
            b.f46261a.u(this.this$0, Integer.valueOf(c.r.tools_common_failed), (CharSequence) null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
