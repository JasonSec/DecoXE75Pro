package com.tplink.design.button;

import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPUnderlineButton$judgeConvertTextToSpan$1 extends Lambda implements a<String> {
    final /* synthetic */ TPUnderlineButton this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPUnderlineButton$judgeConvertTextToSpan$1(TPUnderlineButton tPUnderlineButton) {
        super(0);
        this.this$0 = tPUnderlineButton;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String[] strArr = new String[2];
        CharSequence contentDescription = this.this$0.getContentDescription();
        if (contentDescription == null || (str = contentDescription.toString()) == null) {
            str = this.this$0.getText().toString();
        }
        strArr[0] = str;
        strArr[1] = this.this$0.getVisitedState();
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
