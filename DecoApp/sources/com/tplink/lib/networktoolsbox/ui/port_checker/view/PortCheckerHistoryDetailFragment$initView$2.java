package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import com.alibaba.android.arouter.utils.b;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PortCheckerHistoryDetailFragment$initView$2 extends Lambda implements a<String> {
    final /* synthetic */ PortCheckerHistoryDetailFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryDetailFragment$initView$2(PortCheckerHistoryDetailFragment portCheckerHistoryDetailFragment) {
        super(0);
        this.this$0 = portCheckerHistoryDetailFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (!Pattern.compile(this.this$0.f54580i).matcher(PortCheckerHistoryDetailFragment.J0(this.this$0).f66540f.getTitleView().getText().toString()).matches()) {
            return PortCheckerHistoryDetailFragment.J0(this.this$0).f66540f.getTitleView().getText().toString();
        }
        String obj = PortCheckerHistoryDetailFragment.J0(this.this$0).f66540f.getTitleView().getText().toString();
        return u.k2(obj, b.f17338h, ' ' + this.this$0.getString(c.r.tools_accessibility_dot) + ' ', false, 4, (Object) null);
    }
}
