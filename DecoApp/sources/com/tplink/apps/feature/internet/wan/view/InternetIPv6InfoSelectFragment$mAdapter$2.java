package com.tplink.apps.feature.internet.wan.view;

import android.content.Context;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import q7.e;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lq7/e;", "a", "()Lq7/e;"}, k = 3, mv = {1, 7, 1})
final class InternetIPv6InfoSelectFragment$mAdapter$2 extends Lambda implements a<e> {
    final /* synthetic */ InternetIPv6InfoSelectFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InternetIPv6InfoSelectFragment$mAdapter$2(InternetIPv6InfoSelectFragment internetIPv6InfoSelectFragment) {
        super(0);
        this.this$0 = internetIPv6InfoSelectFragment;
    }

    @NotNull
    /* renamed from: a */
    public final e invoke() {
        Context requireContext = this.this$0.requireContext();
        f0.o(requireContext, "requireContext()");
        return new e(requireContext);
    }
}
