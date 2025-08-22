package com.tplink.lib.networktoolsbox.common.utils;

import android.content.Context;
import com.tplink.base.entity.wireless.wirelessdata.DeviceData;
import com.tplink.lib.networktoolsbox.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/f;", "", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f54087a = new a((u) null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/f$a;", "", "", "type", "Landroid/content/Context;", "context", "", "a", "(Ljava/lang/Integer;Landroid/content/Context;)Ljava/lang/String;", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceData;", "device", "", "b", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final String a(@Nullable Integer num, @NotNull Context context) {
            f0.p(context, "context");
            if (num != null && num.intValue() == 3) {
                return "AP";
            }
            if (num != null && num.intValue() == 4) {
                return "CPE";
            }
            if (num != null && num.intValue() == 7) {
                return "DECOMPILER";
            }
            if (num != null && num.intValue() == 5) {
                return "IPC";
            }
            if (num != null && num.intValue() == 6) {
                return "NVR";
            }
            if (num != null && num.intValue() == 9) {
                return "PHONE";
            }
            if (num != null && num.intValue() == 8) {
                return "RCU";
            }
            if (num == null || num.intValue() != 1) {
                if (num != null && num.intValue() == 2) {
                    return "SWITCHBOARD";
                }
                if (num != null && num.intValue() == 11) {
                    return "COMPUTER";
                }
                if (num != null && num.intValue() == 10) {
                    return "REPEATER";
                }
                if (num != null && num.intValue() == 20) {
                    return "SMARTPLUGSWITCH";
                }
                if (num != null && num.intValue() == 21) {
                    return "RANGEEXTENDER";
                }
                if (num != null && num.intValue() == 22) {
                    return "SMARTBULB";
                }
                if (num != null && num.intValue() == 25) {
                    return "HUB";
                }
                if (num != null && num.intValue() == 24) {
                    return "IPCAMERA";
                }
                if (num == null || num.intValue() != 23) {
                    if (num != null && num.intValue() == 30) {
                        return "SMART.TAPOPLUG";
                    }
                    if (num != null && num.intValue() == 31) {
                        return "SMART.TAPOBULB";
                    }
                    if (num != null && num.intValue() == 32) {
                        return "SMART.IPCAMERA";
                    }
                    String string = context.getString(c.r.tools_unknown);
                    f0.o(string, "context.getString(R.string.tools_unknown)");
                    return string;
                }
            }
            return "ROUTER";
        }

        public final boolean b(@NotNull DeviceData deviceData) {
            f0.p(deviceData, com.tplink.tpm5.component.quicksetup.view.common.c.N);
            int i10 = deviceData.deviceType;
            if (i10 == 5 || i10 == 24 || i10 == 32) {
                return true;
            }
            return deviceData.isSuspiciousCamera;
        }
    }
}
