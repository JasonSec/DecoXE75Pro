package com.tplink.lib.networktoolsbox.common.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.annotation.RequiresApi;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.ui.camera_detection.view.CameraDetectionActivity;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.SpeedTestActivity;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity;
import ec.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.Koin;
import org.koin.core.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0017\u0010\u0018JT\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0003J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/h;", "Lorg/koin/core/a;", "Landroid/content/Context;", "context", "", "id", "", "iconResId", "shortLabel", "rank", "Ljava/lang/Class;", "cls", "category", "action", "label", "Landroid/content/pm/ShortcutInfo;", "a", "moduleType", "c", "", "enable", "Lkotlin/d1;", "b", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class h implements org.koin.core.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f54088a = new a((u) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f54089b = "from";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f54090c = "shortcut";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f54091d = "category";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final String f54092e = "action";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f54093f = "label";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/h$a;", "", "", "ACTION", "Ljava/lang/String;", "CATEGORY", "FROM", "FROM_SHORTCUT", "LABEL", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @RequiresApi(api = 25)
    private final ShortcutInfo a(Context context, String str, int i10, String str2, int i11, Class<?> cls, String str3, String str4, String str5) {
        Intent intent = new Intent(context, cls);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(67108864);
        intent.putExtra("from", f54090c);
        intent.putExtra("category", str3);
        intent.putExtra(f54092e, str4);
        intent.putExtra("label", str5);
        ShortcutInfo a10 = new ShortcutInfo.Builder(context, str).setIcon(Icon.createWithResource(context, i10)).setShortLabel(str2).setLongLabel(str2).setIntent(intent).setRank(i11).build();
        f0.o(a10, "Builder(context, id)\n   …ank)\n            .build()");
        return a10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c6, code lost:
        kotlin.jvm.internal.f0.o(r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ca, code lost:
        return "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String c(java.lang.String r4) {
        /*
            r3 = this;
            org.koin.core.Koin r0 = r3.getKoin()
            org.koin.core.scope.Scope r0 = r0.y()
            java.lang.Class<android.app.Application> r1 = android.app.Application.class
            kotlin.reflect.d r1 = kotlin.jvm.internal.n0.d(r1)
            r2 = 0
            java.lang.Object r0 = r0.t(r1, r2, r2)
            android.app.Application r0 = (android.app.Application) r0
            int r1 = r4.hashCode()
            switch(r1) {
                case -1367751899: goto L_0x00b5;
                case -1181248900: goto L_0x00a3;
                case -486195641: goto L_0x0091;
                case 3367: goto L_0x007f;
                case 107855: goto L_0x006d;
                case 3441010: goto L_0x005a;
                case 3446913: goto L_0x0046;
                case 109641799: goto L_0x0032;
                case 570403127: goto L_0x001e;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x00ca
        L_0x001e:
            java.lang.String r1 = "interfer"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0028
            goto L_0x00ca
        L_0x0028:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_channel_analysis
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…_module_channel_analysis)"
            goto L_0x00c6
        L_0x0032:
            java.lang.String r1 = "speed"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x003c
            goto L_0x00ca
        L_0x003c:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_test_speed
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…anding_module_test_speed)"
            goto L_0x00c6
        L_0x0046:
            java.lang.String r1 = "port"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0050
            goto L_0x00ca
        L_0x0050:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_open_port
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…landing_module_open_port)"
            goto L_0x00c6
        L_0x005a:
            java.lang.String r1 = "ping"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0064
            goto L_0x00ca
        L_0x0064:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_ping_test
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…landing_module_ping_test)"
            goto L_0x00c6
        L_0x006d:
            java.lang.String r1 = "mac"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0076
            goto L_0x00ca
        L_0x0076:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_mac_lookup
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…anding_module_mac_lookup)"
            goto L_0x00c6
        L_0x007f:
            java.lang.String r1 = "ip"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0088
            goto L_0x00ca
        L_0x0088:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_public_ip
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…landing_module_public_ip)"
            goto L_0x00c6
        L_0x0091:
            java.lang.String r1 = "wifi_diagnosis"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x009a
            goto L_0x00ca
        L_0x009a:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_shortcut_wifi_diagnosis
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…_shortcut_wifi_diagnosis)"
            goto L_0x00c6
        L_0x00a3:
            java.lang.String r1 = "terminal"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x00ac
            goto L_0x00ca
        L_0x00ac:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_scan_devices
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…ding_module_scan_devices)"
            goto L_0x00c6
        L_0x00b5:
            java.lang.String r1 = "camera"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x00be
            goto L_0x00ca
        L_0x00be:
            int r4 = com.tplink.lib.networktoolsbox.c.r.tools_landing_module_detect_camera
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r0 = "context.getString(R.stri…ing_module_detect_camera)"
        L_0x00c6:
            kotlin.jvm.internal.f0.o(r4, r0)
            goto L_0x00cc
        L_0x00ca:
            java.lang.String r4 = ""
        L_0x00cc:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.h.c(java.lang.String):java.lang.String");
    }

    public final void b(@NotNull Context context, boolean z10) {
        f0.p(context, "context");
        if (Build.VERSION.SDK_INT >= 25) {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (z10) {
                Context context2 = context;
                ShortcutInfo a10 = a(context2, ModuleType.MODULE_TYPE.CAMERA, c.n.tools_ic_scan_camera, c(ModuleType.MODULE_TYPE.CAMERA), 3, CameraDetectionActivity.class, "CategoryToolBoxEntry", "ActionEntry", a.c.f66033k);
                ShortcutInfo a11 = a(context2, ModuleType.MODULE_TYPE.SPEED_TEST, c.n.tools_ic_speed_test, c(ModuleType.MODULE_TYPE.SPEED_TEST), 2, SpeedTestActivity.class, "CategoryToolBoxEntry", "ActionEntry", a.c.f66031j);
                ShortcutInfo a12 = a(context, ModuleType.MODULE_TYPE.WIFI_DIAGNOSIS, c.n.tools_ic_wifi_diagnosis, c(ModuleType.MODULE_TYPE.WIFI_DIAGNOSIS), 1, WirelessExamineActivity.class, "CategoryToolBoxEntry", "ActionEntry", a.c.f66029i);
                if (NetworkToolsBox.Companion.d()) {
                    boolean unused = shortcutManager.setDynamicShortcuts(CollectionsKt__CollectionsKt.M(a10, a11, a12));
                    return;
                }
                boolean unused2 = shortcutManager.setDynamicShortcuts(CollectionsKt__CollectionsKt.M(a10, a12));
                return;
            }
            shortcutManager.removeAllDynamicShortcuts();
        }
    }

    @NotNull
    public Koin getKoin() {
        return a.C0728a.a(this);
    }
}
