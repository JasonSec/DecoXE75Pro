package com.tplink.apps.feature.lan.ip.lanip.view;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.data.lan.ip.lanip.model.e;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class LanSettingsApFragment$subscribeViewModel$1 extends Lambda implements l<k<e>, d1> {
    final /* synthetic */ LanSettingsApFragment this$0;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f32156a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.ERROR     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f32156a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApFragment$subscribeViewModel$1.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanSettingsApFragment$subscribeViewModel$1(LanSettingsApFragment lanSettingsApFragment) {
        super(1);
        this.this$0 = lanSettingsApFragment;
    }

    public final void a(k<e> kVar) {
        if (a.f32156a[kVar.e().ordinal()] != 1) {
            this.this$0.E1(kVar.c());
            return;
        }
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        String string = this.this$0.getString(c.k.common_failed);
        f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
        ConstraintLayout b10 = LanSettingsApFragment.v1(this.this$0).getRoot();
        f0.o(b10, "viewBinding.root");
        companion.h(string, b10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
