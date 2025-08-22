package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.content.Context;
import com.tplink.tpm5.R;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ClientManagerAdapter$setAccessibility$3 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientManagerAdapter$setAccessibility$3(Context context) {
        super(0);
        this.$context = context;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$context.getString(R.string.ada_vpn_delete_client_hint);
        f0.o(string, "context.getString(R.stri…a_vpn_delete_client_hint)");
        return string;
    }
}
