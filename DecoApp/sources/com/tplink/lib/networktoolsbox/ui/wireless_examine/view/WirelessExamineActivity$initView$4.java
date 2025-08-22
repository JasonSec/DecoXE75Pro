package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$initView$4 extends Lambda implements a<String> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$initView$4(WirelessExamineActivity wirelessExamineActivity) {
        super(0);
        this.this$0 = wirelessExamineActivity;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.r.tools_open_in_google_play_store);
        f0.o(string, "getString(R.string.tools…pen_in_google_play_store)");
        return string;
    }
}
