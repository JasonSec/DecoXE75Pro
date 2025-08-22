package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/b2;", "a", "()Lcom/tplink/apps/feature/security/norton/view/b2;"}, k = 3, mv = {1, 7, 1})
final class NortonTabFragment$verticalSpaceItemDecoration$2 extends Lambda implements a<b2> {
    final /* synthetic */ NortonTabFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NortonTabFragment$verticalSpaceItemDecoration$2(NortonTabFragment nortonTabFragment) {
        super(0);
        this.this$0 = nortonTabFragment;
    }

    @NotNull
    /* renamed from: a */
    public final b2 invoke() {
        Context requireContext = this.this$0.requireContext();
        f0.o(requireContext, "requireContext()");
        return new b2(requireContext, 12.0f);
    }
}
