package com.tplink.apps.feature.nat.portforwarding.view;

import com.tplink.apps.feature.nat.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PortForwardingEditActivity$setTitleSpannableString$3 extends Lambda implements a<String> {
    final /* synthetic */ PortForwardingEditActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortForwardingEditActivity$setTitleSpannableString$3(PortForwardingEditActivity portForwardingEditActivity) {
        super(0);
        this.this$0 = portForwardingEditActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return this.this$0.getString(c.e.mp_wl_port_forwarding_ports_tips);
    }
}
