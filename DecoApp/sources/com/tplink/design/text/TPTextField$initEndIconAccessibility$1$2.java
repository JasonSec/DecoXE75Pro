package com.tplink.design.text;

import android.content.Context;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPTextField$initEndIconAccessibility$1$2 extends Lambda implements a<String> {
    final /* synthetic */ TPTextField this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPTextField$initEndIconAccessibility$1$2(TPTextField tPTextField) {
        super(0);
        this.this$0 = tPTextField;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        int i10;
        Context context;
        if (1 == this.this$0.getEndIconMode()) {
            if (this.this$0.endIconView.isChecked()) {
                context = this.this$0.context;
                i10 = b.o.tpds_textfield_passwd_hide;
            } else {
                context = this.this$0.context;
                i10 = b.o.tpds_textfield_passwd_show;
            }
        } else if (2 != this.this$0.getEndIconMode()) {
            return this.this$0.endIconView.getContentDescription().toString();
        } else {
            context = this.this$0.context;
            i10 = b.o.tpds_textfield_input_clear;
        }
        return context.getString(i10);
    }
}
