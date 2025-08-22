package com.tplink.tpm5.component.more.vpn.adapter.client;

import com.tplink.tpm5.R;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyServerConfigAdapter$setUploadViewAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ ThirdPartyServerConfigAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyServerConfigAdapter$setUploadViewAccessibility$1(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter) {
        super(0);
        this.this$0 = thirdPartyServerConfigAdapter;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return this.this$0.f69297a.getString(R.string.ada_vpn_upload_config_file);
    }
}
