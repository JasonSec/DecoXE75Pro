package com.tplink.apps.feature.advanced.more.firewall.view;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.tplink.apps.feature.advanced.more.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/text/SpannableStringBuilder;", "a", "()Landroid/text/SpannableStringBuilder;"}, k = 3, mv = {1, 7, 1})
final class FirewallSettingFragment$spannableStringBlockedWAN$2 extends Lambda implements a<SpannableStringBuilder> {
    final /* synthetic */ FirewallSettingFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FirewallSettingFragment$spannableStringBlockedWAN$2(FirewallSettingFragment firewallSettingFragment) {
        super(0);
        this.this$0 = firewallSettingFragment;
    }

    @Nullable
    /* renamed from: a */
    public final SpannableStringBuilder invoke() {
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context requireContext = this.this$0.requireContext();
        f0.o(requireContext, "requireContext()");
        String string = this.this$0.getString(c.g.mp_ad_firewall_blocked);
        f0.o(string, "getString(R.string.mp_ad_firewall_blocked)");
        return H.z(requireContext, string, c.b.mp_ad_shape_green_dot, true);
    }
}
