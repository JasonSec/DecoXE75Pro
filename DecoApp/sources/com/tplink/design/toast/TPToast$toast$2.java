package com.tplink.design.toast;

import android.widget.Toast;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/widget/Toast;", "a", "()Landroid/widget/Toast;"}, k = 3, mv = {1, 7, 1})
final class TPToast$toast$2 extends Lambda implements a<Toast> {
    final /* synthetic */ TPToast this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPToast$toast$2(TPToast tPToast) {
        super(0);
        this.this$0 = tPToast;
    }

    @NotNull
    /* renamed from: a */
    public final Toast invoke() {
        return new Toast(this.this$0.g());
    }
}
