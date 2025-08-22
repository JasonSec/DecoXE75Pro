package com.tplink.apps.feature.nat.scaffold.view;

import com.tplink.apps.extensions.resource.k;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/nat/scaffold/model/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class NatActivity$subscribeToViewModel$1 extends Lambda implements l<k<com.tplink.apps.data.nat.scaffold.model.a>, d1> {
    final /* synthetic */ NatActivity this$0;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f33028a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f33028a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.scaffold.view.NatActivity$subscribeToViewModel$1.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NatActivity$subscribeToViewModel$1(NatActivity natActivity) {
        super(1);
        this.this$0 = natActivity;
    }

    public final void a(k<com.tplink.apps.data.nat.scaffold.model.a> kVar) {
        int i10 = a.f33028a[kVar.e().ordinal()];
        if (i10 == 1) {
            NatActivity.n2(this.this$0).f35317b.getActionSwitch().setStateLoading(true);
        } else if (i10 != 2) {
            NatActivity.n2(this.this$0).f35317b.getActionSwitch().setStateLoading(false);
            this.this$0.w2();
        } else {
            NatActivity.n2(this.this$0).f35317b.getActionSwitch().setStateLoading(false);
        }
        NatActivity natActivity = this.this$0;
        com.tplink.apps.data.nat.scaffold.model.a c10 = kVar.c();
        natActivity.B2(c10 != null ? c10.f() : null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
