package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import com.alibaba.android.arouter.utils.b;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PortCheckerActivity$initView$3 extends Lambda implements a<String> {
    final /* synthetic */ PortCheckerActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerActivity$initView$3(PortCheckerActivity portCheckerActivity) {
        super(0);
        this.this$0 = portCheckerActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return u.k2(PortCheckerActivity.c3(this.this$0).f66579m.getText().toString(), b.f17338h, "", false, 4, (Object) null);
    }
}
