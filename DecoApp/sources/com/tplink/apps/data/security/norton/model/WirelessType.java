package com.tplink.apps.data.security.norton.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/WirelessType;", "", "(Ljava/lang/String;I)V", "toString", "", "_24G", "_5G", "_5G1", "_5G2", "_GUEST", "_SMART_24G_5G", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum WirelessType {
    _24G,
    _5G,
    _5G1,
    _5G2,
    _GUEST,
    _SMART_24G_5G;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f29179a = null;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.apps.data.security.norton.model.WirelessType[] r0 = com.tplink.apps.data.security.norton.model.WirelessType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._24G     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._5G     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._5G1     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._5G2     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._GUEST     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f29179a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.norton.model.WirelessType.a.<clinit>():void");
        }
    }

    @NotNull
    public String toString() {
        int i10 = a.f29179a[ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "Smart" : "Guest" : "5GV2" : "5GV1" : "5G" : "2G";
    }
}
