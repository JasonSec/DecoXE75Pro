package com.tplink.lib.networktoolsbox.ui.guiding.view;

import com.tplink.lib.networktoolsbox.ui.guiding.model.PrivacyItem;
import gm.a;
import gm.p;
import java.util.ArrayList;
import jc.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljc/b;", "a", "()Ljc/b;"}, k = 3, mv = {1, 7, 1})
final class GuideIntroPrivacyFragment$adapter$2 extends Lambda implements a<b> {
    final /* synthetic */ GuideIntroPrivacyFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GuideIntroPrivacyFragment$adapter$2(GuideIntroPrivacyFragment guideIntroPrivacyFragment) {
        super(0);
        this.this$0 = guideIntroPrivacyFragment;
    }

    @NotNull
    /* renamed from: a */
    public final b invoke() {
        ArrayList<PrivacyItem> privacyItemList = this.this$0.Q0().getPrivacyItemList();
        final GuideIntroPrivacyFragment guideIntroPrivacyFragment = this.this$0;
        return new b(privacyItemList, new p<Boolean, Integer, d1>() {
            public final void a(boolean z10, int i10) {
                guideIntroPrivacyFragment.Q0().getPrivacyItemList().get(i10).setChecked(z10);
                guideIntroPrivacyFragment.Q0().getAgreeAndContinueBtnEnable().q(Boolean.valueOf(guideIntroPrivacyFragment.Q0().getPrivacyItemList().get(0).getChecked()));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Boolean) obj).booleanValue(), ((Number) obj2).intValue());
                return d1.f92397a;
            }
        });
    }
}
