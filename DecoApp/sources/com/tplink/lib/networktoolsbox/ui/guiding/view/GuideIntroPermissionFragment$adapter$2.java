package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.content.Context;
import com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter;
import com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem;
import gm.a;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "a", "()Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;"}, k = 3, mv = {1, 7, 1})
final class GuideIntroPermissionFragment$adapter$2 extends Lambda implements a<GuidePlacesListAdapter> {
    final /* synthetic */ GuideIntroPermissionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GuideIntroPermissionFragment$adapter$2(GuideIntroPermissionFragment guideIntroPermissionFragment) {
        super(0);
        this.this$0 = guideIntroPermissionFragment;
    }

    @NotNull
    /* renamed from: a */
    public final GuidePlacesListAdapter invoke() {
        Context requireContext = this.this$0.requireContext();
        f0.o(requireContext, "requireContext()");
        ArrayList<GuideListItem> permissionItemList = this.this$0.P0().getPermissionItemList();
        final GuideIntroPermissionFragment guideIntroPermissionFragment = this.this$0;
        return new GuidePlacesListAdapter(requireContext, permissionItemList, new l<ArrayList<GuideListItem>, d1>() {
            public final void a(@NotNull ArrayList<GuideListItem> arrayList) {
                f0.p(arrayList, "it");
                guideIntroPermissionFragment.P0().updatePermissionItemList(arrayList);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ArrayList) obj);
                return d1.f92397a;
            }
        });
    }
}
