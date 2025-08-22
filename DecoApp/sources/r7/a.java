package r7;

import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\bQ\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\f\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a$\u0010\n\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u0001\u001a\u0012\u0010\r\u001a\u00020\t*\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0001\"\u0014\u0010\u0010\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u0002\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u000f\"\u0014\u0010\u0016\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f\"\u0014\u0010\u0017\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u000f\"\u0014\u0010\u0019\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u000f\"\u0014\u0010\u001b\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u000f\"\u0014\u0010\u001d\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u000f\"\u0014\u0010\u001f\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u000f\"\u0014\u0010!\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b \u0010\u000f\"\u0014\u0010#\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\"\u0010\u000f\"\u0014\u0010%\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b$\u0010\u000f\"\u0014\u0010'\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b&\u0010\u000f\"\u0014\u0010)\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b(\u0010\u000f\"\u0014\u0010+\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b*\u0010\u000f\"\u0014\u0010-\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b,\u0010\u000f\"\u0014\u0010/\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b.\u0010\u000f\"\u0014\u00101\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b0\u0010\u000f\"\u0014\u00103\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b2\u0010\u000f\"\u0014\u00105\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b4\u0010\u000f\"\u0014\u00107\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b6\u0010\u000f\"\u0014\u00109\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b8\u0010\u000f\"\u0014\u0010;\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b:\u0010\u000f\"\u0014\u0010=\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b<\u0010\u000f\"\u0014\u0010?\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b>\u0010\u000f\"\u0014\u0010A\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b@\u0010\u000f\"\u0014\u0010C\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bB\u0010\u000f\"\u0014\u0010E\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bD\u0010\u000f\"\u0014\u0010G\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bF\u0010\u000f\"\u0014\u0010I\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bH\u0010\u000f\"\u0014\u0010K\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bJ\u0010\u000f\"\u0014\u0010M\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bL\u0010\u000f\"\u0014\u0010N\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000f\"\u0014\u0010P\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bO\u0010\u000f\"\u0014\u0010R\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bQ\u0010\u000f\"\u0014\u0010T\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bS\u0010\u000f\"\u0014\u0010V\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bU\u0010\u000f\"\u0014\u0010X\u001a\u00020\u00018\u0006XT¢\u0006\u0006\n\u0004\bW\u0010\u000f\"\u0014\u0010[\u001a\u00020\u00008\u0006XT¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"", "", "d", "c", "a", "Landroidx/recyclerview/widget/RecyclerView$a0;", "currentPosition", "count", "firstPosition", "Lkotlin/d1;", "e", "", "isVisible", "g", "b", "I", "PRI_DNS_INVALID", "SEC_DNS_INVALID", "STATIC_IP_INVALID", "SUBNET_MASK_INVALID", "DEF_GATEWAY_INVALID", "f", "STATIC_PRI_DNS_INVALID", "STATIC_SEC_DNS_INVALID", "h", "USERNAME_INVALID", "i", "PASSWORD_INVALID", "j", "PRI_DNS_6_INVALID", "k", "SEC_DNS_6_INVALID", "l", "USERNAME_6_INVALID", "m", "PASSWORD_6_INVALID", "n", "VPN_USERNAME_INVALID", "o", "VPN_PASSWORD_INVALID", "p", "VPN_SERVER_NAME_INVALID", "q", "VPN_STATIC_IP_INVALID", "r", "VPN_SUBNET_MASK_INVALID", "s", "VPN_DEF_GATEWAY_INVALID", "t", "VPN_STATIC_PRI_DNS_INVALID", "u", "VPN_STATIC_SEC_DNS_INVALID", "v", "STATIC_IP_INVALID_LAN_CONFLICT", "w", "VPN_STATIC_IP_INVALID_LAN_CONFLICT", "x", "DS_LITE_AFTR_NAME_INVALID", "y", "STATIC_PRI_DNS_INVALID_LAN_CONFLICT", "z", "STATIC_ALTERNATE_DNS_INVALID_LAN_CONFLICT", "A", "AUTO_PRI_DNS_INVALID_LAN_CONFLICT", "B", "AUTO_ALTERNATE_DNS_INVALID_LAN_CONFLICT", "C", "SEC_STATIC_PRI_DNS_INVALID_LAN_CONFLICT", "D", "SEC_STATIC_ALTERNATE_DNS_INVALID_LAN_CONFLICT", "E", "STATIC_PRI_ALTERNATE_DNS_INVALID_CONFLICT", "F", "AUTO_PRI_ALTERNATE_DNS_INVALID_CONFLICT", "G", "SEC_STATIC_PRI_ALTERNATE_DNS_INVALID_CONFLICT", "H", "MTU_SIZE_OUT_OF_RANGE", "VLAN_PRIORITY_RANGE_START", "J", "VLAN_PRIORITY_RANGE_END", "K", "VLAN_ID_RANGE_START", "L", "VLAN_ID_RANGE_END", "M", "PROFILE_NAME_COUNT_RANGE_START", "N", "PROFILE_NAME_COUNT_RANGE_END", "O", "Ljava/lang/String;", "DEFAULT_PSW_INVISIBLE_VALUE", "internet_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final int A = 27;
    public static final int B = 28;
    public static final int C = 29;
    public static final int D = 30;
    public static final int E = 31;
    public static final int F = 32;
    public static final int G = 33;
    public static final int H = 34;
    public static final int I = 0;
    public static final int J = 7;
    public static final int K = 1;
    public static final int L = 4094;
    public static final int M = 1;
    public static final int N = 64;
    @NotNull
    public static final String O = "********";

    /* renamed from: a  reason: collision with root package name */
    public static final int f34749a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f34750b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f34751c = 3;

    /* renamed from: d  reason: collision with root package name */
    public static final int f34752d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f34753e = 5;

    /* renamed from: f  reason: collision with root package name */
    public static final int f34754f = 6;

    /* renamed from: g  reason: collision with root package name */
    public static final int f34755g = 7;

    /* renamed from: h  reason: collision with root package name */
    public static final int f34756h = 8;

    /* renamed from: i  reason: collision with root package name */
    public static final int f34757i = 9;

    /* renamed from: j  reason: collision with root package name */
    public static final int f34758j = 10;

    /* renamed from: k  reason: collision with root package name */
    public static final int f34759k = 11;

    /* renamed from: l  reason: collision with root package name */
    public static final int f34760l = 12;

    /* renamed from: m  reason: collision with root package name */
    public static final int f34761m = 13;

    /* renamed from: n  reason: collision with root package name */
    public static final int f34762n = 14;

    /* renamed from: o  reason: collision with root package name */
    public static final int f34763o = 15;

    /* renamed from: p  reason: collision with root package name */
    public static final int f34764p = 16;

    /* renamed from: q  reason: collision with root package name */
    public static final int f34765q = 17;

    /* renamed from: r  reason: collision with root package name */
    public static final int f34766r = 18;

    /* renamed from: s  reason: collision with root package name */
    public static final int f34767s = 19;

    /* renamed from: t  reason: collision with root package name */
    public static final int f34768t = 20;

    /* renamed from: u  reason: collision with root package name */
    public static final int f34769u = 21;

    /* renamed from: v  reason: collision with root package name */
    public static final int f34770v = 22;

    /* renamed from: w  reason: collision with root package name */
    public static final int f34771w = 23;

    /* renamed from: x  reason: collision with root package name */
    public static final int f34772x = 24;

    /* renamed from: y  reason: collision with root package name */
    public static final int f34773y = 25;

    /* renamed from: z  reason: collision with root package name */
    public static final int f34774z = 26;

    public static final int a(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1332945359:
                    if (str.equals("dhcpv6")) {
                        return c.d.mp_wl_ipv6_assigned_type_dhcpv6;
                    }
                    break;
                case -181626203:
                    if (str.equals("nd_proxy")) {
                        return c.d.mp_wl_ipv6_assigned_type_nd_proxy;
                    }
                    break;
                case 108369884:
                    if (str.equals("rdnss")) {
                        return c.d.mp_wl_ipv6_assigned_type_slaac_rdnss;
                    }
                    break;
                case 109518666:
                    if (str.equals("slaac")) {
                        return c.d.mp_wl_ipv6_assigned_type_slaac_stateless_dhcp;
                    }
                    break;
            }
        }
        return c.k.common_no_info;
    }

    public static final int b(int i10) {
        if (i10 == 8848) {
            return c.d.mp_wl_ipv6_pppoe_username_empty;
        }
        switch (i10) {
            case 2:
                return c.d.mp_wl_internet_error_used_for_voip;
            case 3:
                return c.d.mp_wl_internet_error_used_for_iptv;
            case 4:
                return c.d.mp_wl_internet_error_reached_limit;
            case 5:
            case 9:
                return c.d.mp_wl_internet_error_name_existed;
            case 6:
            case 10:
                return c.d.mp_wl_internet_error_vlan_existed;
            case 7:
            case 11:
                return c.d.mp_wl_internet_error_mac_existed;
            case 8:
            case 12:
                return c.d.mp_wl_internet_error_vlan_closed;
            default:
                return c.k.common_save_failed;
        }
    }

    public static final int c(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2085177942:
                    if (str.equals("stateless")) {
                        return c.d.mp_wl_stateless;
                    }
                    break;
                case -475279230:
                    if (str.equals("non_address")) {
                        return c.d.mp_wl_non_address;
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return c.d.mp_wl_auto;
                    }
                    break;
                case 1318204236:
                    if (str.equals("stateful")) {
                        return c.d.mp_wl_stateful;
                    }
                    break;
            }
        }
        return c.k.common_no_info;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0059, code lost:
        if (r1.equals("dynamic_ip") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0065, code lost:
        if (r1.equals("pppoev6") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        return com.tplink.apps.feature.internet.c.d.mp_wl_dynamic_ip;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        return com.tplink.apps.feature.internet.c.d.mp_wl_pppoe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        if (r1.equals("dynamic_ipv6") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r1.equals("pppoe") == false) goto L_0x009b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int d(@org.jetbrains.annotations.Nullable java.lang.String r1) {
        /*
            if (r1 == 0) goto L_0x009b
            int r0 = r1.hashCode()
            switch(r0) {
                case -2081758056: goto L_0x008f;
                case -1380801655: goto L_0x0083;
                case -1322525251: goto L_0x0077;
                case -1011595271: goto L_0x006b;
                case -365495994: goto L_0x005f;
                case -285428441: goto L_0x0053;
                case 109850: goto L_0x0047;
                case 1723683: goto L_0x003b;
                case 3269186: goto L_0x002d;
                case 3447932: goto L_0x001f;
                case 106882118: goto L_0x0015;
                case 581178855: goto L_0x000b;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x009b
        L_0x000b:
            java.lang.String r0 = "dynamic_ipv6"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x005c
            goto L_0x009b
        L_0x0015:
            java.lang.String r0 = "pppoe"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0068
            goto L_0x009b
        L_0x001f:
            java.lang.String r0 = "pptp"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0029
            goto L_0x009b
        L_0x0029:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_pptp
            goto L_0x009d
        L_0x002d:
            java.lang.String r0 = "l2tp"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0037
            goto L_0x009b
        L_0x0037:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_l2tp
            goto L_0x009d
        L_0x003b:
            java.lang.String r0 = "6to4"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0044
            goto L_0x009b
        L_0x0044:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv6_to_ipv4
            goto L_0x009d
        L_0x0047:
            java.lang.String r0 = "ocn"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0050
            goto L_0x009b
        L_0x0050:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_ocn
            goto L_0x009d
        L_0x0053:
            java.lang.String r0 = "dynamic_ip"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x005c
            goto L_0x009b
        L_0x005c:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_dynamic_ip
            goto L_0x009d
        L_0x005f:
            java.lang.String r0 = "pppoev6"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0068
            goto L_0x009b
        L_0x0068:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_pppoe
            goto L_0x009d
        L_0x006b:
            java.lang.String r0 = "v6_plus"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0074
            goto L_0x009b
        L_0x0074:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_v6_plus
            goto L_0x009d
        L_0x0077:
            java.lang.String r0 = "dslite"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0080
            goto L_0x009b
        L_0x0080:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_dslite
            goto L_0x009d
        L_0x0083:
            java.lang.String r0 = "bridge"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x008c
            goto L_0x009b
        L_0x008c:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_bridge
            goto L_0x009d
        L_0x008f:
            java.lang.String r0 = "static_ip"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0098
            goto L_0x009b
        L_0x0098:
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_static_ip
            goto L_0x009d
        L_0x009b:
            int r1 = com.tplink.apps.design.c.k.common_no_info
        L_0x009d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r7.a.d(java.lang.String):int");
    }

    public static final void e(@NotNull RecyclerView.a0 a0Var, int i10, int i11, int i12) {
        f0.p(a0Var, "<this>");
        b7.a.o(a0Var, i10, i11, i12);
        a0Var.f13134a.getBackground().setTint(ContextCompat.getColor(a0Var.f13134a.getContext(), b.e.tpds_color_bottom_sheet_card_background));
    }

    public static /* synthetic */ void f(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        e(a0Var, i10, i11, i12);
    }

    public static final void g(@NotNull RecyclerView.a0 a0Var, boolean z10) {
        int i10;
        f0.p(a0Var, "<this>");
        ViewGroup.LayoutParams layoutParams = a0Var.f13134a.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.m mVar = (RecyclerView.m) layoutParams;
        if (z10) {
            mVar.height = -2;
            i10 = -1;
        } else {
            i10 = 0;
            mVar.height = 0;
        }
        mVar.width = i10;
        a0Var.f13134a.setLayoutParams(mVar);
    }
}
