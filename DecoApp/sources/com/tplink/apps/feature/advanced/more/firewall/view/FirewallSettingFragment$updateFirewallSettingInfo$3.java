package com.tplink.apps.feature.advanced.more.firewall.view;

import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class FirewallSettingFragment$updateFirewallSettingInfo$3 extends Lambda implements a<String> {
    final /* synthetic */ h4.a $info;
    final /* synthetic */ FirewallSettingFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FirewallSettingFragment$updateFirewallSettingInfo$3(FirewallSettingFragment firewallSettingFragment, h4.a aVar) {
        super(0);
        this.this$0 = firewallSettingFragment;
        this.$info = aVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        int i10;
        FirewallSettingFragment firewallSettingFragment;
        String[] strArr = new String[2];
        strArr[0] = FirewallSettingFragment.z1(this.this$0).f33710o.getTitle().getText().toString();
        if (this.$info.h()) {
            firewallSettingFragment = this.this$0;
            i10 = c.g.mp_ad_firewall_allowed_no_space;
        } else {
            firewallSettingFragment = this.this$0;
            i10 = c.g.mp_ad_firewall_blocked_no_space;
        }
        String string = firewallSettingFragment.getString(i10);
        f0.o(string, "if (info.wanPing) {\n    …_space)\n                }");
        strArr[1] = string;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
