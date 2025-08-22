package com.tplink.libtpinappmessaging.view;

import android.content.Context;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import yc.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
final class ModalDialogFragment$onCreateView$4 extends Lambda implements a<String> {
    final /* synthetic */ ModalDialogFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ModalDialogFragment$onCreateView$4(ModalDialogFragment modalDialogFragment) {
        super(0);
        this.this$0 = modalDialogFragment;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        Context context = this.this$0.getContext();
        String string = context != null ? context.getString(b.n.iac_ada_common_close) : null;
        return string == null ? "" : string;
    }
}
