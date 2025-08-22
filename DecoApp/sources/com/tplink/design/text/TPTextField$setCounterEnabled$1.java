package com.tplink.design.text;

import android.text.Editable;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPTextField$setCounterEnabled$1 extends Lambda implements a<String> {
    final /* synthetic */ TPTextField this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPTextField$setCounterEnabled$1(TPTextField tPTextField) {
        super(0);
        this.this$0 = tPTextField;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        Editable editable;
        String string = this.this$0.context.getString(b.o.tpds_textfield_input_counter_label1);
        f0.o(string, "context.getString(R.stri…eld_input_counter_label1)");
        TextInputLayout.f lengthCounter = this.this$0.getLengthCounter();
        if (this.this$0.getEditText() == null) {
            editable = null;
        } else {
            EditText editText = this.this$0.getEditText();
            f0.m(editText);
            editable = editText.getText();
        }
        int a10 = lengthCounter.a(editable);
        String string2 = this.this$0.context.getString(b.o.tpds_textfield_input_counter_label2, new Object[]{Integer.valueOf(a10), Integer.valueOf(this.this$0.getCounterMaxLength())});
        f0.o(string2, "context.getString(R.stri…Length, counterMaxLength)");
        if (a10 > this.this$0.getCounterMaxLength()) {
            String string3 = this.this$0.context.getString(b.o.tpds_textfield_input_counter_label3);
            f0.o(string3, "context.getString(R.stri…eld_input_counter_label3)");
            return g.u(new String[]{string, string2, string3}, (Boolean) null, 2, (Object) null);
        }
        return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
    }
}
