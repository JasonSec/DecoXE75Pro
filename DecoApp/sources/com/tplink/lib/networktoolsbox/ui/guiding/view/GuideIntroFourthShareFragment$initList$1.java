package com.tplink.lib.networktoolsbox.ui.guiding.view;

import com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/guiding/model/GuideListItem;", "Lkotlin/collections/ArrayList;", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class GuideIntroFourthShareFragment$initList$1 extends Lambda implements l<ArrayList<GuideListItem>, d1> {
    final /* synthetic */ GuideIntroFourthShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GuideIntroFourthShareFragment$initList$1(GuideIntroFourthShareFragment guideIntroFourthShareFragment) {
        super(1);
        this.this$0 = guideIntroFourthShareFragment;
    }

    public final void a(@NotNull ArrayList<GuideListItem> arrayList) {
        f0.p(arrayList, "it");
        this.this$0.M0().updateConcernsItemList(arrayList);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}
