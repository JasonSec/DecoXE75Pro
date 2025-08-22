package com.tplink.lib.networktoolsbox.ui.monitor.view;

import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MonitorShareFragment$setEduCardOnClick$5 extends Lambda implements gm.a<String> {
    final /* synthetic */ MonitorShareFragment this$0;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54439a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType[] r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.WIFI_EXAM     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f54439a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorShareFragment$setEduCardOnClick$5.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorShareFragment$setEduCardOnClick$5(MonitorShareFragment monitorShareFragment) {
        super(0);
        this.this$0 = monitorShareFragment;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        TipsCardType tipsCardType;
        String str;
        String str2;
        TipsCardItem eduCardItem = this.this$0.S0().getEduCardItem();
        if (eduCardItem == null || (tipsCardType = eduCardItem.getType()) == null) {
            tipsCardType = TipsCardType.CAMERA_DETECT;
        }
        int i10 = a.f54439a[tipsCardType.ordinal()];
        if (i10 == 1) {
            str2 = this.this$0.getString(c.r.tools_activate_to_start_wifi_diagnostics);
            str = "{\n                      …cs)\n                    }";
        } else if (i10 != 2) {
            str2 = this.this$0.getString(c.r.tools_activate_to_close_tip);
            str = "{\n                      …ip)\n                    }";
        } else {
            str2 = this.this$0.getString(c.r.tools_activate_to_detect_camera);
            str = "{\n                      …ra)\n                    }";
        }
        f0.o(str2, str);
        return str2;
    }
}
