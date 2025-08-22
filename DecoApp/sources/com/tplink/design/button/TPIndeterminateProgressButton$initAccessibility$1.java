package com.tplink.design.button;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPIndeterminateProgressButton$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ TPIndeterminateProgressButton this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPIndeterminateProgressButton$initAccessibility$1(TPIndeterminateProgressButton tPIndeterminateProgressButton) {
        super(0);
        this.this$0 = tPIndeterminateProgressButton;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        boolean z10 = true;
        if (!(this.this$0.M.getVisibility() == 0)) {
            return this.this$0.getLabelText();
        }
        CharSequence contentDescription = this.this$0.getContentDescription();
        if (!(contentDescription == null || contentDescription.length() == 0)) {
            z10 = false;
        }
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.this$0;
        return z10 ? String.valueOf(tPIndeterminateProgressButton.getButtonText()) : tPIndeterminateProgressButton.getContentDescription().toString();
    }
}
