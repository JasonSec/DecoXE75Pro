package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.EncryptionMode;
import com.tplink.apps.data.security.norton.model.PswStrengthLevel;
import com.tplink.apps.data.security.norton.model.WirelessType;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0006\u001a\f\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\b\u001a\u0018\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f*\u00020\u000b\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0006*\u00020\u000b¨\u0006\u000f"}, d2 = {"", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "f", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessHostBean;", "Lcom/tplink/apps/data/security/norton/model/EncryptionMode;", "d", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessGuestBean;", "c", "Lcom/tplink/tpm5/util/extensions/PwdLUDSScoreUtil$Level;", "Lcom/tplink/apps/data/security/norton/model/PswStrengthLevel;", "e", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessInfoBean;", "Landroid/util/Pair;", "b", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class e {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59847a;

        static {
            int[] iArr = new int[PwdLUDSScoreUtil.Level.values().length];
            try {
                iArr[PwdLUDSScoreUtil.Level.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f59847a = iArr;
        }
    }

    @Nullable
    public static final WirelessGuestBean a(@NotNull WirelessInfoBean wirelessInfoBean) {
        WirelessBandBean bandOn60G;
        f0.p(wirelessInfoBean, "<this>");
        WirelessBandBean bandOn2G4 = wirelessInfoBean.getBandOn2G4();
        boolean z10 = true;
        if (bandOn2G4 != null && bandOn2G4.isGuestEnable()) {
            bandOn60G = wirelessInfoBean.getBandOn2G4();
        } else {
            WirelessBandBean bandOn5G1 = wirelessInfoBean.getBandOn5G1();
            if (bandOn5G1 != null && bandOn5G1.isGuestEnable()) {
                bandOn60G = wirelessInfoBean.getBandOn5G1();
            } else {
                WirelessBandBean bandOn5G2 = wirelessInfoBean.getBandOn5G2();
                if (bandOn5G2 != null && bandOn5G2.isGuestEnable()) {
                    bandOn60G = wirelessInfoBean.getBandOn5G2();
                } else {
                    WirelessBandBean bandOn60G2 = wirelessInfoBean.getBandOn60G();
                    if (bandOn60G2 == null || !bandOn60G2.isGuestEnable()) {
                        z10 = false;
                    }
                    if (!z10) {
                        return null;
                    }
                    bandOn60G = wirelessInfoBean.getBandOn60G();
                }
            }
        }
        return bandOn60G.getGuest();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r0 = r0.getHost();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.util.Pair<java.lang.String, com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean> b(@org.jetbrains.annotations.NotNull com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r4, r0)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn2G4()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001b
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.isEnable()
            if (r0 != r1) goto L_0x001b
            r0 = r1
            goto L_0x001c
        L_0x001b:
            r0 = r2
        L_0x001c:
            if (r0 == 0) goto L_0x006c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn5G1()
            if (r0 == 0) goto L_0x0032
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x0032
            boolean r0 = r0.isEnable()
            if (r0 != r1) goto L_0x0032
            r0 = r1
            goto L_0x0033
        L_0x0032:
            r0 = r2
        L_0x0033:
            if (r0 != 0) goto L_0x005c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn5G2()
            if (r0 == 0) goto L_0x0048
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x0048
            boolean r0 = r0.isEnable()
            if (r0 != r1) goto L_0x0048
            goto L_0x0049
        L_0x0048:
            r1 = r2
        L_0x0049:
            if (r1 == 0) goto L_0x004c
            goto L_0x005c
        L_0x004c:
            android.util.Pair r0 = new android.util.Pair
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r4.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r4 = r4.getHost()
            java.lang.String r1 = "2G"
            r0.<init>(r1, r4)
            goto L_0x00b8
        L_0x005c:
            android.util.Pair r0 = new android.util.Pair
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r4.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r4 = r4.getHost()
            java.lang.String r1 = "BOTH"
            r0.<init>(r1, r4)
            goto L_0x00b8
        L_0x006c:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn5G1()
            if (r0 == 0) goto L_0x0080
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x0080
            boolean r0 = r0.isEnable()
            if (r0 != r1) goto L_0x0080
            r0 = r1
            goto L_0x0081
        L_0x0080:
            r0 = r2
        L_0x0081:
            java.lang.String r3 = "5G"
            if (r0 == 0) goto L_0x0093
            android.util.Pair r0 = new android.util.Pair
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r4.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r4 = r4.getHost()
            r0.<init>(r3, r4)
            goto L_0x00b8
        L_0x0093:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn5G2()
            if (r0 == 0) goto L_0x00a6
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x00a6
            boolean r0 = r0.isEnable()
            if (r0 != r1) goto L_0x00a6
            goto L_0x00a7
        L_0x00a6:
            r1 = r2
        L_0x00a7:
            if (r1 == 0) goto L_0x00b7
            android.util.Pair r0 = new android.util.Pair
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r4.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r4 = r4.getHost()
            r0.<init>(r3, r4)
            goto L_0x00b8
        L_0x00b7:
            r0 = 0
        L_0x00b8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.norton.repository.e.b(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):android.util.Pair");
    }

    @NotNull
    public static final EncryptionMode c(@NotNull WirelessGuestBean wirelessGuestBean) {
        f0.p(wirelessGuestBean, "<this>");
        String encryptionMode = wirelessGuestBean.getEncryptionMode();
        if (encryptionMode != null) {
            switch (encryptionMode.hashCode()) {
                case 110461:
                    if (encryptionMode.equals("owe")) {
                        return EncryptionMode.WPA3_OWE;
                    }
                    break;
                case 3387192:
                    boolean equals = encryptionMode.equals("none");
                    break;
                case 3655818:
                    if (encryptionMode.equals("wpa2")) {
                        return EncryptionMode.WPA2;
                    }
                    break;
                case 3655819:
                    if (encryptionMode.equals("wpa3")) {
                        return EncryptionMode.WPA3;
                    }
                    break;
                case 381799463:
                    if (encryptionMode.equals("wpa2+wpa")) {
                        return EncryptionMode.WPA_WPA2;
                    }
                    break;
            }
        }
        return EncryptionMode.NONE;
    }

    @NotNull
    public static final EncryptionMode d(@NotNull WirelessHostBean wirelessHostBean) {
        f0.p(wirelessHostBean, "<this>");
        String encryptionMode = wirelessHostBean.getEncryptionMode();
        if (encryptionMode != null) {
            switch (encryptionMode.hashCode()) {
                case 110461:
                    if (encryptionMode.equals("owe")) {
                        return EncryptionMode.WPA3_OWE;
                    }
                    break;
                case 3387192:
                    boolean equals = encryptionMode.equals("none");
                    break;
                case 3655818:
                    if (encryptionMode.equals("wpa2")) {
                        return EncryptionMode.WPA2;
                    }
                    break;
                case 3655819:
                    if (encryptionMode.equals("wpa3")) {
                        return EncryptionMode.WPA3;
                    }
                    break;
                case 381799463:
                    if (encryptionMode.equals("wpa2+wpa")) {
                        return EncryptionMode.WPA_WPA2;
                    }
                    break;
            }
        }
        return EncryptionMode.NONE;
    }

    @Nullable
    public static final PswStrengthLevel e(@NotNull PwdLUDSScoreUtil.Level level) {
        f0.p(level, "<this>");
        if (a.f59847a[level.ordinal()] == 1) {
            return PswStrengthLevel.POOR;
        }
        return null;
    }

    @Nullable
    public static final WirelessType f(@NotNull String str) {
        f0.p(str, "<this>");
        int hashCode = str.hashCode();
        if (hashCode != 1621) {
            if (hashCode != 1714) {
                if (hashCode == 2044801 && str.equals("BOTH")) {
                    return WirelessType._SMART_24G_5G;
                }
            } else if (str.equals("5G")) {
                return WirelessType._5G;
            }
        } else if (str.equals("2G")) {
            return WirelessType._24G;
        }
        return null;
    }
}
