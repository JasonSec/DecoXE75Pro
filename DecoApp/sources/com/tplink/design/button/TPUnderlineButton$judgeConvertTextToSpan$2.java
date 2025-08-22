package com.tplink.design.button;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pb.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPUnderlineButton$judgeConvertTextToSpan$2 extends Lambda implements a<String> {
    final /* synthetic */ TPUnderlineButton this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPUnderlineButton$judgeConvertTextToSpan$2(TPUnderlineButton tPUnderlineButton) {
        super(0);
        this.this$0 = tPUnderlineButton;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getContext().getString(b.o.tpds_open_browser_tips);
        f0.o(string, "context.getString(R.string.tpds_open_browser_tips)");
        return string;
    }
}
