package com.tplink.tpm5.component.more.vpn.view.server.detail;

import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class WireGuardAccountConfigFragment$initView$3 extends Lambda implements a<String> {
    final /* synthetic */ WireGuardAccountConfigFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WireGuardAccountConfigFragment$initView$3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment) {
        super(0);
        this.this$0 = wireGuardAccountConfigFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(R.string.accessibility_contents_of_config_file);
        f0.o(string, "getString(R.string.acces…_contents_of_config_file)");
        String string2 = this.this$0.getString(R.string.accessibility_visible_text);
        f0.o(string2, "getString(R.string.accessibility_visible_text)");
        return g.u(new String[]{string, this.this$0.f70001b2, string2}, (Boolean) null, 2, (Object) null);
    }
}
