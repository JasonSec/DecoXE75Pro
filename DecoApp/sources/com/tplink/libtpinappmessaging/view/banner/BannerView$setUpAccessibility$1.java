package com.tplink.libtpinappmessaging.view.banner;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yc.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
final class BannerView$setUpAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ BannerView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BannerView$setUpAccessibility$1(BannerView bannerView) {
        super(0);
        this.this$0 = bannerView;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getContext().getString(b.n.iac_ada_common_close);
        f0.o(string, "context.getString(R.string.iac_ada_common_close)");
        return string;
    }
}
