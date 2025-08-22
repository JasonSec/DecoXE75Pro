package com.tplink.apps.architecture;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt1/c;", "T", "", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class BaseMvvmFragment$navigationAction$2 extends Lambda implements a<String> {
    final /* synthetic */ BaseMvvmFragment<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseMvvmFragment$navigationAction$2(BaseMvvmFragment<T> baseMvvmFragment) {
        super(0);
        this.this$0 = baseMvvmFragment;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        return this.this$0.requireContext().getPackageName() + ".apps.intent.action.VIEW";
    }
}
