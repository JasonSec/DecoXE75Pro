package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import com.alibaba.android.arouter.utils.b;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpActivity$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ PublicIpLookUpActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpActivity$initAccessibility$1(PublicIpLookUpActivity publicIpLookUpActivity) {
        super(0);
        this.this$0 = publicIpLookUpActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String obj = PublicIpLookUpActivity.X2(this.this$0).f66606o.getText().toString();
        String string = this.this$0.getString(c.r.tools_accessibility_dot);
        f0.o(string, "getString(R.string.tools_accessibility_dot)");
        return u.k2(obj, b.f17338h, string, false, 4, (Object) null);
    }
}
