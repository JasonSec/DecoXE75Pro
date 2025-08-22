package com.tplink.libtpinappmessaging.view.banner;

import com.tplink.libtpinappmessaging.accessibility.IACAccessibilityUtilsKt;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import gm.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yc.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
final class BannerView$showBanner$1$1$1 extends Lambda implements a<String> {
    final /* synthetic */ List<BannerMaterial> $dataList;
    final /* synthetic */ Banner $this_apply;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BannerView$showBanner$1$1$1(Banner banner, List<? extends BannerMaterial> list) {
        super(0);
        this.$this_apply = banner;
        this.$dataList = list;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$this_apply.getContext().getString(b.n.iac_banner_ada_page_control);
        f0.o(string, "context.getString(R.stri…_banner_ada_page_control)");
        String string2 = this.$this_apply.getContext().getString(b.n.iac_banner_ada_current_page, new Object[]{Integer.valueOf(this.$this_apply.getCurrentItem()), Integer.valueOf(this.$dataList.size())});
        f0.o(string2, "context.getString(R.stri…rrentItem, dataList.size)");
        return IACAccessibilityUtilsKt.l(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
    }
}
