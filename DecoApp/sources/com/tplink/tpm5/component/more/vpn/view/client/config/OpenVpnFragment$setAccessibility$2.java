package com.tplink.tpm5.component.more.vpn.view.client.config;

import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class OpenVpnFragment$setAccessibility$2 extends Lambda implements a<String> {
    final /* synthetic */ OpenVpnFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OpenVpnFragment$setAccessibility$2(OpenVpnFragment openVpnFragment) {
        super(0);
        this.this$0 = openVpnFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(R.string.vpn_client_config_file_text);
        f0.o(string, "getString(R.string.vpn_client_config_file_text)");
        return g.u(new String[]{string, OpenVpnFragment.Y4(this.this$0).f85352c.getTitle().getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
