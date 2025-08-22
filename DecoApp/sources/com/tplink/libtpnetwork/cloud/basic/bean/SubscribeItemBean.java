package com.tplink.libtpnetwork.cloud.basic.bean;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SubscribeItemBean implements Serializable {
    private static final int SUBSCRIBE_NO_NEW_CLIENT = 8190;
    private static final int SUBSCRIBE_TYPE_ALL = 8191;
    private static final int SUBSCRIBE_TYPE_BIT1 = 1;
    private static final int SUBSCRIBE_TYPE_BIT10 = 512;
    private static final int SUBSCRIBE_TYPE_BIT11 = 1024;
    private static final int SUBSCRIBE_TYPE_BIT12 = 2048;
    private static final int SUBSCRIBE_TYPE_BIT13 = 4096;
    private static final int SUBSCRIBE_TYPE_BIT2 = 2;
    private static final int SUBSCRIBE_TYPE_BIT3 = 4;
    private static final int SUBSCRIBE_TYPE_BIT4 = 8;
    private static final int SUBSCRIBE_TYPE_BIT5 = 16;
    private static final int SUBSCRIBE_TYPE_BIT6 = 32;
    private static final int SUBSCRIBE_TYPE_BIT7 = 64;
    private static final int SUBSCRIBE_TYPE_BIT8 = 128;
    private static final int SUBSCRIBE_TYPE_BIT9 = 256;
    private String deviceId;
    private int subscribeBit;

    /* renamed from: com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType[] r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType = r0
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.ALL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.NEW_CLIENT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.AUTO_UPGRADE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.BACKUP_ALERT     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.TRIGGER_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.CAMERA_SECURITY     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = $SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean.AnonymousClass1.<clinit>():void");
        }
    }

    public SubscribeItemBean() {
    }

    public SubscribeItemBean(String str, int i10) {
        this.deviceId = str;
        this.subscribeBit = i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addSubscribeFunc(com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x005f
            int[] r0 = com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean.AnonymousClass1.$SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x004f;
                case 2: goto L_0x004a;
                case 3: goto L_0x0045;
                case 4: goto L_0x0040;
                case 5: goto L_0x0040;
                case 6: goto L_0x003b;
                case 7: goto L_0x0036;
                case 8: goto L_0x0031;
                case 9: goto L_0x002c;
                case 10: goto L_0x0027;
                case 11: goto L_0x0022;
                case 12: goto L_0x001d;
                case 13: goto L_0x0018;
                case 14: goto L_0x0013;
                case 15: goto L_0x000e;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0055
        L_0x000e:
            int r0 = r2.subscribeBit
            r0 = r0 | 4096(0x1000, float:5.74E-42)
            goto L_0x0053
        L_0x0013:
            int r0 = r2.subscribeBit
            r0 = r0 | 2048(0x800, float:2.87E-42)
            goto L_0x0053
        L_0x0018:
            int r0 = r2.subscribeBit
            r0 = r0 | 1024(0x400, float:1.435E-42)
            goto L_0x0053
        L_0x001d:
            int r0 = r2.subscribeBit
            r0 = r0 | 512(0x200, float:7.175E-43)
            goto L_0x0053
        L_0x0022:
            int r0 = r2.subscribeBit
            r0 = r0 | 256(0x100, float:3.59E-43)
            goto L_0x0053
        L_0x0027:
            int r0 = r2.subscribeBit
            r0 = r0 | 128(0x80, float:1.794E-43)
            goto L_0x0053
        L_0x002c:
            int r0 = r2.subscribeBit
            r0 = r0 | 64
            goto L_0x0053
        L_0x0031:
            int r0 = r2.subscribeBit
            r0 = r0 | 32
            goto L_0x0053
        L_0x0036:
            int r0 = r2.subscribeBit
            r0 = r0 | 16
            goto L_0x0053
        L_0x003b:
            int r0 = r2.subscribeBit
            r0 = r0 | 8
            goto L_0x0053
        L_0x0040:
            int r0 = r2.subscribeBit
            r0 = r0 | 4
            goto L_0x0053
        L_0x0045:
            int r0 = r2.subscribeBit
            r0 = r0 | 2
            goto L_0x0053
        L_0x004a:
            int r0 = r2.subscribeBit
            r0 = r0 | 1
            goto L_0x0053
        L_0x004f:
            int r0 = r2.subscribeBit
            r0 = r0 | 8191(0x1fff, float:1.1478E-41)
        L_0x0053:
            r2.subscribeBit = r0
        L_0x0055:
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.DECO_NEW_FIRMWARE
            if (r0 != r3) goto L_0x005f
            int r3 = r2.subscribeBit
            r3 = r3 | 4
            r2.subscribeBit = r3
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean.addSubscribeFunc(com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType):void");
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getNonSubscribeBit() {
        return (~this.subscribeBit) & SUBSCRIBE_TYPE_ALL;
    }

    public int getSubscribeBit() {
        return this.subscribeBit;
    }

    public boolean isSubscribeAccessControl() {
        return (this.subscribeBit & 4096) == 4096;
    }

    public boolean isSubscribeAll() {
        return (this.subscribeBit & SUBSCRIBE_TYPE_ALL) == SUBSCRIBE_TYPE_ALL;
    }

    public boolean isSubscribeAutoUpgrade() {
        return (this.subscribeBit & 128) == 128;
    }

    public boolean isSubscribeBackupAlert() {
        return (this.subscribeBit & 512) == 512;
    }

    public boolean isSubscribeCameraSecurity() {
        return (this.subscribeBit & 2048) == 2048;
    }

    public boolean isSubscribeIotClientAlert() {
        return (this.subscribeBit & 64) == 64;
    }

    public boolean isSubscribeMonthlyReport() {
        return (this.subscribeBit & 2) == 2;
    }

    public boolean isSubscribeNewClientNotify() {
        return (this.subscribeBit & 1) == 1;
    }

    public boolean isSubscribeNewFirmware() {
        return (this.subscribeBit & 4) == 4;
    }

    public boolean isSubscribeParentInsight() {
        return (this.subscribeBit & 32) == 32;
    }

    public boolean isSubscribeSecurityAlert() {
        return (this.subscribeBit & 16) == 16;
    }

    public boolean isSubscribeSecurityDbUpdate() {
        return (this.subscribeBit & 8) == 8;
    }

    public boolean isSubscribeTrigger() {
        return (this.subscribeBit & 1024) == 1024;
    }

    public boolean isSubscribeUsageAlert() {
        return (this.subscribeBit & 256) == 256;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void removeSubscribeFunc(com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x005f
            int[] r0 = com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean.AnonymousClass1.$SwitchMap$com$tplink$libtpnetwork$cloud$basic$bean$EnumMsgSubscribeType
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x004f;
                case 2: goto L_0x004a;
                case 3: goto L_0x0045;
                case 4: goto L_0x0040;
                case 5: goto L_0x0040;
                case 6: goto L_0x003b;
                case 7: goto L_0x0036;
                case 8: goto L_0x0031;
                case 9: goto L_0x002c;
                case 10: goto L_0x0027;
                case 11: goto L_0x0022;
                case 12: goto L_0x001d;
                case 13: goto L_0x0018;
                case 14: goto L_0x0013;
                case 15: goto L_0x000e;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0055
        L_0x000e:
            int r0 = r2.subscribeBit
            r0 = r0 & -4097(0xffffffffffffefff, float:NaN)
            goto L_0x0053
        L_0x0013:
            int r0 = r2.subscribeBit
            r0 = r0 & -2049(0xfffffffffffff7ff, float:NaN)
            goto L_0x0053
        L_0x0018:
            int r0 = r2.subscribeBit
            r0 = r0 & -1025(0xfffffffffffffbff, float:NaN)
            goto L_0x0053
        L_0x001d:
            int r0 = r2.subscribeBit
            r0 = r0 & -513(0xfffffffffffffdff, float:NaN)
            goto L_0x0053
        L_0x0022:
            int r0 = r2.subscribeBit
            r0 = r0 & -257(0xfffffffffffffeff, float:NaN)
            goto L_0x0053
        L_0x0027:
            int r0 = r2.subscribeBit
            r0 = r0 & -129(0xffffffffffffff7f, float:NaN)
            goto L_0x0053
        L_0x002c:
            int r0 = r2.subscribeBit
            r0 = r0 & -65
            goto L_0x0053
        L_0x0031:
            int r0 = r2.subscribeBit
            r0 = r0 & -33
            goto L_0x0053
        L_0x0036:
            int r0 = r2.subscribeBit
            r0 = r0 & -17
            goto L_0x0053
        L_0x003b:
            int r0 = r2.subscribeBit
            r0 = r0 & -9
            goto L_0x0053
        L_0x0040:
            int r0 = r2.subscribeBit
            r0 = r0 & -5
            goto L_0x0053
        L_0x0045:
            int r0 = r2.subscribeBit
            r0 = r0 & -3
            goto L_0x0053
        L_0x004a:
            int r0 = r2.subscribeBit
            r0 = r0 & -2
            goto L_0x0053
        L_0x004f:
            int r0 = r2.subscribeBit
            r0 = r0 & -8192(0xffffffffffffe000, float:NaN)
        L_0x0053:
            r2.subscribeBit = r0
        L_0x0055:
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.DECO_NEW_FIRMWARE
            if (r0 != r3) goto L_0x005f
            int r3 = r2.subscribeBit
            r3 = r3 & -5
            r2.subscribeBit = r3
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean.removeSubscribeFunc(com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType):void");
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setSubscribeBit(int i10) {
        this.subscribeBit = i10;
    }

    public void setSubscribeNoNewClient() {
        this.subscribeBit = 0 | SUBSCRIBE_NO_NEW_CLIENT;
    }

    public List<String> toSubscribeList() {
        EnumMsgSubscribeType enumMsgSubscribeType;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.deviceId)) {
            if (isSubscribeAll()) {
                enumMsgSubscribeType = EnumMsgSubscribeType.ALL;
            } else {
                if (isSubscribeNewClientNotify()) {
                    arrayList.add(EnumMsgSubscribeType.NEW_CLIENT_NOTIFY.getName());
                }
                if (isSubscribeMonthlyReport()) {
                    arrayList.add(EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY.getName());
                }
                if (isSubscribeNewFirmware()) {
                    arrayList.add(EnumMsgSubscribeType.DECO_NEW_FIRMWARE.getName());
                    arrayList.add(EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD.getName());
                    arrayList.add(EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD_FAILED.getName());
                }
                if (isSubscribeSecurityDbUpdate()) {
                    arrayList.add(EnumMsgSubscribeType.SECURITY_DATABASE_UPDATE.getName());
                }
                if (isSubscribeSecurityAlert()) {
                    arrayList.add(EnumMsgSubscribeType.SECURITY_ALERT.getName());
                }
                if (isSubscribeParentInsight()) {
                    arrayList.add(EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE.getName());
                }
                if (isSubscribeIotClientAlert()) {
                    arrayList.add(EnumMsgSubscribeType.IOT_CLIENT_ALERT.getName());
                }
                if (isSubscribeAutoUpgrade()) {
                    arrayList.add(EnumMsgSubscribeType.AUTO_UPGRADE.getName());
                }
                if (isSubscribeUsageAlert()) {
                    arrayList.add(EnumMsgSubscribeType.USAGE_ALERT.getName());
                }
                if (isSubscribeBackupAlert()) {
                    arrayList.add(EnumMsgSubscribeType.BACKUP_ALERT.getName());
                }
                if (isSubscribeTrigger()) {
                    arrayList.add(EnumMsgSubscribeType.TRIGGER_NOTIFICATION.getName());
                }
                if (isSubscribeCameraSecurity()) {
                    arrayList.add(EnumMsgSubscribeType.CAMERA_SECURITY.getName());
                }
                if (isSubscribeAccessControl()) {
                    enumMsgSubscribeType = EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY;
                }
            }
            arrayList.add(enumMsgSubscribeType.getName());
        }
        return arrayList;
    }
}
