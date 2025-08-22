package com.tplink.design.text;

import android.widget.TextView;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPTextFieldStrengthTextIndicator$initAccessibility$1$1 extends Lambda implements a<String> {
    final /* synthetic */ TextView $item;
    final /* synthetic */ TPTextFieldStrengthTextIndicator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPTextFieldStrengthTextIndicator$initAccessibility$1$1(TPTextFieldStrengthTextIndicator tPTextFieldStrengthTextIndicator, TextView textView) {
        super(0);
        this.this$0 = tPTextFieldStrengthTextIndicator;
        this.$item = textView;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return g.u(new String[]{this.this$0.J(this.$item).toString(), this.this$0.I(this.$item).toString()}, (Boolean) null, 2, (Object) null);
    }
}
