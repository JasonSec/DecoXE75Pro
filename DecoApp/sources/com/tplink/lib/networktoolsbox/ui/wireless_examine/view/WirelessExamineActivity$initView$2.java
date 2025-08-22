package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.text.TextUtils;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$initView$2 extends Lambda implements a<String> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$initView$2(WirelessExamineActivity wirelessExamineActivity) {
        super(0);
        this.this$0 = wirelessExamineActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (!TextUtils.isEmpty(WirelessExamineActivity.C3(this.this$0).E.getText().toString())) {
            return this.this$0.getString(c.r.tools_common_gateway);
        }
        WirelessExamineActivity wirelessExamineActivity = this.this$0;
        return wirelessExamineActivity.getString(c.r.tools_common_is_being_pinged, new Object[]{wirelessExamineActivity.getString(c.r.tools_common_gateway)});
    }
}
