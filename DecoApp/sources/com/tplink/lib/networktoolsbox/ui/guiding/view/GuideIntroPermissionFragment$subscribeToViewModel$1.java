package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.widget.ImageView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class GuideIntroPermissionFragment$subscribeToViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ GuideIntroPermissionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GuideIntroPermissionFragment$subscribeToViewModel$1(GuideIntroPermissionFragment guideIntroPermissionFragment) {
        super(1);
        this.this$0 = guideIntroPermissionFragment;
    }

    public final void a(Boolean bool) {
        ImageView imageView = GuideIntroPermissionFragment.J0(this.this$0).f66822b;
        f0.o(bool, "it");
        imageView.setEnabled(bool.booleanValue());
        GuideIntroPermissionFragment.J0(this.this$0).f66822b.setAlpha(bool.booleanValue() ? 1.0f : 0.3f);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
