package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.Postcard;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/DiscoverCardAdapter;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/DiscoverCardAdapter;"}, k = 3, mv = {1, 7, 1})
final class DiscoverFragment$adapter$2 extends Lambda implements a<DiscoverCardAdapter> {
    final /* synthetic */ DiscoverFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DiscoverFragment$adapter$2(DiscoverFragment discoverFragment) {
        super(0);
        this.this$0 = discoverFragment;
    }

    @NotNull
    /* renamed from: a */
    public final DiscoverCardAdapter invoke() {
        final DiscoverFragment discoverFragment = this.this$0;
        return new DiscoverCardAdapter(new l<TipsCardItem, d1>() {

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* renamed from: com.tplink.lib.networktoolsbox.ui.monitor.view.DiscoverFragment$adapter$2$1$a */
            public /* synthetic */ class a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f54412a;

                /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
                /* JADX WARNING: Failed to process nested try/catch */
                /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
                static {
                    /*
                        com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType[] r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                        r2 = 1
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                    L_0x0010:
                        com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.SPEED_TEST     // Catch:{ NoSuchFieldError -> 0x0019 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                        r2 = 2
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                    L_0x0019:
                        com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.WIFI_EXAM     // Catch:{ NoSuchFieldError -> 0x0022 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                        r2 = 3
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                    L_0x0022:
                        com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN_DISCOVER     // Catch:{ NoSuchFieldError -> 0x002b }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                        r2 = 4
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                    L_0x002b:
                        f54412a = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.view.DiscoverFragment$adapter$2.AnonymousClass1.a.<clinit>():void");
                }
            }

            public final void a(@NotNull TipsCardItem tipsCardItem) {
                com.alibaba.android.arouter.launcher.a aVar;
                String str;
                Postcard postcard;
                int i10;
                FragmentActivity fragmentActivity;
                f0.p(tipsCardItem, "it");
                int i11 = a.f54412a[tipsCardItem.getType().ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        postcard = com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.SpeedTest.PAGER_MAIN);
                        fragmentActivity = discoverFragment.requireActivity();
                        i10 = 2000;
                    } else if (i11 == 3) {
                        postcard = com.alibaba.android.arouter.launcher.a.j().d("/wifi/Main");
                        fragmentActivity = discoverFragment.requireActivity();
                        i10 = 1000;
                    } else if (i11 == 4) {
                        aVar = com.alibaba.android.arouter.launcher.a.j();
                        str = RouterActivityPath.VPN.PAGER_MAIN;
                    } else {
                        return;
                    }
                    postcard.navigation((Activity) fragmentActivity, i10);
                    return;
                }
                aVar = com.alibaba.android.arouter.launcher.a.j();
                str = RouterActivityPath.CameraDevice.PAGER_MAIN;
                aVar.d(str).navigation();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((TipsCardItem) obj);
                return d1.f92397a;
            }
        });
    }
}
