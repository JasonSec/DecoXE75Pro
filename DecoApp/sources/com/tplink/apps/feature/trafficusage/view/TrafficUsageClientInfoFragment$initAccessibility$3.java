package com.tplink.apps.feature.trafficusage.view;

import android.widget.TextView;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$initAccessibility$3 extends Lambda implements a<String> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$initAccessibility$3(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(0);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        TextView textView = TrafficUsageClientInfoFragment.k2(this.this$0).H.f52073d;
        f0.o(textView, "viewBinding.topBar.topBarSubtitle");
        if (!(textView.getVisibility() == 0)) {
            return TrafficUsageClientInfoFragment.k2(this.this$0).H.f52074e.getText().toString();
        }
        return g.u(new String[]{TrafficUsageClientInfoFragment.k2(this.this$0).H.f52073d.getText().toString(), TrafficUsageClientInfoFragment.k2(this.this$0).H.f52074e.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
