package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpActivity$initAccessibility$3 extends Lambda implements a<String> {
    final /* synthetic */ PublicIpLookUpActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpActivity$initAccessibility$3(PublicIpLookUpActivity publicIpLookUpActivity) {
        super(0);
        this.this$0 = publicIpLookUpActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.r.tools_accessibility_internet_service_provider);
        f0.o(string, "getString(R.string.tools…nternet_service_provider)");
        return g.u(new String[]{string, PublicIpLookUpActivity.X2(this.this$0).f66608q.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
