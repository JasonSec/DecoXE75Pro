package gj;

import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Info;
import com.tplink.apps.data.internet.wan.model.IPv4Lan;
import com.tplink.apps.data.internet.wan.model.IPv4Wan;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.IPv6Lan;
import com.tplink.apps.data.internet.wan.model.IPv6Wan;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.ServiceInfo;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import com.tplink.tpm5.component.more.wan.repository.bo.VlanInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanInfoResult;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t\u001a\n\u0010\u000e\u001a\u00020\r*\u00020\f\u001a\n\u0010\u0011\u001a\u00020\u0010*\u00020\u000f\u001a\n\u0010\u0014\u001a\u00020\u0013*\u00020\u0012\u001a\n\u0010\u0017\u001a\u00020\u0016*\u00020\u0015\u001a\n\u0010\u001a\u001a\u00020\u0019*\u00020\u0018\u001a\n\u0010\u001d\u001a\u00020\u001c*\u00020\u001b\u001a\n\u0010 \u001a\u00020\u001f*\u00020\u001e\u001a\n\u0010#\u001a\u00020\"*\u00020!\u001a\n\u0010&\u001a\u00020%*\u00020$\u001a\n\u0010)\u001a\u00020(*\u00020'\u001a\n\u0010*\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010+\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010,\u001a\u00020\t*\u00020\n\u001a\n\u0010-\u001a\u00020\f*\u00020\r\u001a\n\u0010.\u001a\u00020\u000f*\u00020\u0010\u001a\n\u0010/\u001a\u00020\u0012*\u00020\u0013\u001a\n\u00100\u001a\u00020\u0015*\u00020\u0016\u001a\n\u00101\u001a\u00020\u0018*\u00020\u0019\u001a\n\u00102\u001a\u00020\u001b*\u00020\u001c\u001a\n\u00103\u001a\u00020\u001e*\u00020\u001f\u001a\n\u00104\u001a\u00020!*\u00020\"\u001a\n\u00105\u001a\u00020$*\u00020%\u001a\n\u00106\u001a\u00020'*\u00020(\u001a\n\u00109\u001a\u000208*\u000207\u001a\u000e\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:\u001a\u000e\u0010?\u001a\u00020>2\u0006\u0010;\u001a\u00020:\u001a\u000e\u0010A\u001a\u00020@2\u0006\u0010;\u001a\u00020:\u001a\u000e\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020:\u001a\f\u0010E\u001a\u0004\u0018\u00010:*\u00020<\u001a\n\u0010F\u001a\u00020:*\u00020@\u001a\n\u0010G\u001a\u00020:*\u00020>\u001a\n\u0010H\u001a\u00020:*\u00020C\u001a\u0012\u0010L\u001a\u00020K*\u00020\u000f2\u0006\u0010J\u001a\u00020I\u001a\u0012\u0010N\u001a\u00020M*\u00020!2\u0006\u0010J\u001a\u00020I¨\u0006O"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/repository/bo/result/MultiWanInfoResult;", "Lcom/tplink/apps/data/internet/wan/model/e;", "p", "Lcom/tplink/tpm5/component/more/wan/repository/bo/MultiWanProfileBean;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "q", "Lcom/tplink/tpm5/component/more/wan/repository/bo/InternetProfileInfoBean;", "Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "u", "Lcom/tplink/tpm5/component/more/wan/repository/bo/VlanInfoBean;", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "A", "Lcom/tplink/tpm5/component/more/macclone/repository/bo/MacCloneBean;", "Lcom/tplink/apps/data/internet/wan/model/MacClone;", "s", "Lcom/tplink/tpm5/component/more/wan/repository/bo/result/WanIPv4Result;", "Lcom/tplink/apps/data/internet/wan/model/IPv4Info;", "e", "Lcom/tplink/tpm5/component/more/wan/repository/bo/base/IPv4WanBean;", "Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "h", "Lcom/tplink/tpm5/component/more/wan/repository/bo/base/IPInfoBean;", "Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "b", "Lcom/tplink/tpm5/component/more/wan/repository/bo/base/UserInfoBean;", "Lcom/tplink/apps/data/internet/wan/model/UserInfo;", "y", "Lcom/tplink/tpm5/component/more/wan/repository/bo/base/ServiceInfoBean;", "Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;", "w", "Lcom/tplink/tpm5/component/more/wan/repository/bo/base/IPv4LanBean;", "Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;", "f", "Lcom/tplink/tpm5/component/more/wan/repository/bo/result/WanIPv6Result;", "Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "k", "Lcom/tplink/tpm5/component/more/wan/repository/bo/base/IPv6WanBean;", "Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;", "n", "Lcom/tplink/tpm5/component/more/wan/repository/bo/base/IPv6LanBean;", "Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;", "l", "r", "v", "B", "t", "C", "i", "c", "z", "x", "g", "D", "o", "m", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "Lcom/tplink/apps/data/internet/wan/model/a;", "a", "", "typeStr", "Lcom/tplink/tpm5/component/more/wan/repository/bo/EnumWanConnectType;", "G", "Lcom/tplink/tpm5/component/more/wan/repository/bo/EnumIPv6AddressType;", "E", "Lcom/tplink/tpm5/component/more/wan/repository/bo/EnumWanAssignedType;", "F", "mode", "Lcom/tplink/tpm5/component/more/macclone/repository/bo/EnumMacCloneMode;", "H", "L", "K", "J", "I", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/apps/data/internet/wan/model/b;", "d", "Lcom/tplink/apps/data/internet/wan/model/c;", "j", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: gj.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0538a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f80368a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f80369b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f80370c;

        /* renamed from: d  reason: collision with root package name */
        public static final /* synthetic */ int[] f80371d;

        /* JADX WARNING: Can't wrap try/catch for region: R(47:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|(2:29|30)|31|33|34|35|36|37|38|(2:39|40)|41|43|44|45|46|47|48|49|50|51|53|54|(2:55|56)|57|59) */
        /* JADX WARNING: Can't wrap try/catch for region: R(49:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|(2:29|30)|31|33|34|35|36|37|38|(2:39|40)|41|43|44|45|46|47|48|49|50|51|53|54|55|56|57|59) */
        /* JADX WARNING: Can't wrap try/catch for region: R(50:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|(2:29|30)|31|33|34|35|36|37|38|39|40|41|43|44|45|46|47|48|49|50|51|53|54|55|56|57|59) */
        /* JADX WARNING: Can't wrap try/catch for region: R(51:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|(2:29|30)|31|33|34|35|36|37|38|39|40|41|43|44|45|46|47|48|49|50|51|53|54|55|56|57|59) */
        /* JADX WARNING: Can't wrap try/catch for region: R(52:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|33|34|35|36|37|38|39|40|41|43|44|45|46|47|48|49|50|51|53|54|55|56|57|59) */
        /* JADX WARNING: Can't wrap try/catch for region: R(53:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|33|34|35|36|37|38|39|40|41|43|44|45|46|47|48|49|50|51|53|54|55|56|57|59) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x002b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0089 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0091 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x0099 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00b2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00ba */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00c2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00db */
        static {
            /*
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV4     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.STATIC_IP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V4     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV6     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V6     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r6 = 5
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6TOIPV4     // Catch:{ NoSuchFieldError -> 0x003d }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r6 = 6
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.BRIDGE     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r6 = 7
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r6 = 8
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP     // Catch:{ NoSuchFieldError -> 0x005a }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r6 = 9
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r6 = 10
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.V6_PLUS     // Catch:{ NoSuchFieldError -> 0x006e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r6 = 11
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.OCN     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r6 = 12
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                f80368a = r0
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.DHCPV6     // Catch:{ NoSuchFieldError -> 0x0089 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0089 }
                r0[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0089 }
            L_0x0089:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.RDNSS     // Catch:{ NoSuchFieldError -> 0x0091 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0091 }
                r0[r5] = r2     // Catch:{ NoSuchFieldError -> 0x0091 }
            L_0x0091:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.SLAAC     // Catch:{ NoSuchFieldError -> 0x0099 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0099 }
                r0[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0099 }
            L_0x0099:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.ND_PROXY     // Catch:{ NoSuchFieldError -> 0x00a1 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a1 }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x00a1 }
            L_0x00a1:
                f80369b = r0
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.AUTO     // Catch:{ NoSuchFieldError -> 0x00b2 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b2 }
                r0[r5] = r1     // Catch:{ NoSuchFieldError -> 0x00b2 }
            L_0x00b2:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.NON_ADDRESS     // Catch:{ NoSuchFieldError -> 0x00ba }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ba }
                r0[r5] = r2     // Catch:{ NoSuchFieldError -> 0x00ba }
            L_0x00ba:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.STATELESS     // Catch:{ NoSuchFieldError -> 0x00c2 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c2 }
                r0[r5] = r3     // Catch:{ NoSuchFieldError -> 0x00c2 }
            L_0x00c2:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r3 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.STATEFUL     // Catch:{ NoSuchFieldError -> 0x00ca }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ca }
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x00ca }
            L_0x00ca:
                f80370c = r0
                com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode[] r0 = com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode r3 = com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode.CUSTOM     // Catch:{ NoSuchFieldError -> 0x00db }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00db }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x00db }
            L_0x00db:
                com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode r1 = com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode.CONNECTED_DEVICE     // Catch:{ NoSuchFieldError -> 0x00e3 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e3 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e3 }
            L_0x00e3:
                f80371d = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gj.a.C0538a.<clinit>():void");
        }
    }

    @NotNull
    public static final VlanInfo A(@NotNull VlanInfoBean vlanInfoBean) {
        f0.p(vlanInfoBean, "<this>");
        return new VlanInfo(Boolean.valueOf(vlanInfoBean.isEnable()), vlanInfoBean.getVlanId(), vlanInfoBean.getPriority(), vlanInfoBean.getEnableQTag(), vlanInfoBean.getSupportQTag());
    }

    @NotNull
    public static final VlanInfoBean B(@NotNull VlanInfo vlanInfo) {
        f0.p(vlanInfo, "<this>");
        Boolean enable = vlanInfo.getEnable();
        return new VlanInfoBean(enable != null ? enable.booleanValue() : false, vlanInfo.getId(), vlanInfo.getPriority(), vlanInfo.getEnableTagQ(), vlanInfo.getSupportTagQ());
    }

    @NotNull
    public static final WanIPv4Result C(@NotNull IPv4Info iPv4Info) {
        f0.p(iPv4Info, "<this>");
        IPv4Wan wanInfo = iPv4Info.getWanInfo();
        IPv4LanBean iPv4LanBean = null;
        IPv4WanBean i10 = wanInfo != null ? i(wanInfo) : null;
        IPv4Lan lanInfo = iPv4Info.getLanInfo();
        if (lanInfo != null) {
            iPv4LanBean = g(lanInfo);
        }
        return new WanIPv4Result(i10, iPv4LanBean);
    }

    @NotNull
    public static final WanIPv6Result D(@NotNull IPv6Info iPv6Info) {
        f0.p(iPv6Info, "<this>");
        Boolean enable = iPv6Info.getEnable();
        boolean booleanValue = enable != null ? enable.booleanValue() : false;
        IPv6Wan wanInfo = iPv6Info.getWanInfo();
        IPv6LanBean iPv6LanBean = null;
        IPv6WanBean o10 = wanInfo != null ? o(wanInfo) : null;
        IPv6Lan lanInfo = iPv6Info.getLanInfo();
        if (lanInfo != null) {
            iPv6LanBean = m(lanInfo);
        }
        return new WanIPv6Result(booleanValue, o10, iPv6LanBean);
    }

    @NotNull
    public static final EnumIPv6AddressType E(@NotNull String str) {
        f0.p(str, "typeStr");
        int hashCode = str.hashCode();
        if (hashCode != -2085177942) {
            if (hashCode != -475279230) {
                if (hashCode == 1318204236 && str.equals("stateful")) {
                    return EnumIPv6AddressType.STATEFUL;
                }
            } else if (str.equals("non_address")) {
                return EnumIPv6AddressType.NON_ADDRESS;
            }
        } else if (str.equals("stateless")) {
            return EnumIPv6AddressType.STATELESS;
        }
        return EnumIPv6AddressType.AUTO;
    }

    @NotNull
    public static final EnumWanAssignedType F(@NotNull String str) {
        f0.p(str, "typeStr");
        int hashCode = str.hashCode();
        if (hashCode != -1332945359) {
            if (hashCode != 108369884) {
                if (hashCode == 109518666 && str.equals("slaac")) {
                    return EnumWanAssignedType.SLAAC;
                }
            } else if (str.equals("rdnss")) {
                return EnumWanAssignedType.RDNSS;
            }
        } else if (str.equals("dhcpv6")) {
            return EnumWanAssignedType.DHCPV6;
        }
        return EnumWanAssignedType.ND_PROXY;
    }

    @NotNull
    public static final EnumWanConnectType G(@NotNull String str) {
        f0.p(str, "typeStr");
        switch (str.hashCode()) {
            case -2081758056:
                if (str.equals("static_ip")) {
                    return EnumWanConnectType.STATIC_IP;
                }
                break;
            case -1380801655:
                if (str.equals("bridge")) {
                    return EnumWanConnectType.BRIDGE;
                }
                break;
            case -1322525251:
                if (str.equals("dslite")) {
                    return EnumWanConnectType.DS_LITE;
                }
                break;
            case -1011595271:
                if (str.equals("v6_plus")) {
                    return EnumWanConnectType.V6_PLUS;
                }
                break;
            case -365495994:
                if (str.equals("pppoev6")) {
                    return EnumWanConnectType.PPPOE_V6;
                }
                break;
            case -285428441:
                boolean equals = str.equals("dynamic_ip");
                break;
            case 109850:
                if (str.equals("ocn")) {
                    return EnumWanConnectType.OCN;
                }
                break;
            case 1723683:
                if (str.equals("6to4")) {
                    return EnumWanConnectType.IPV6TOIPV4;
                }
                break;
            case 3269186:
                if (str.equals("l2tp")) {
                    return EnumWanConnectType.L2TP;
                }
                break;
            case 3447932:
                if (str.equals("pptp")) {
                    return EnumWanConnectType.PPTP;
                }
                break;
            case 106882118:
                if (str.equals("pppoe")) {
                    return EnumWanConnectType.PPPOE_V4;
                }
                break;
            case 581178855:
                if (str.equals("dynamic_ipv6")) {
                    return EnumWanConnectType.DYNAMIC_IPV6;
                }
                break;
        }
        return EnumWanConnectType.DYNAMIC_IPV4;
    }

    @NotNull
    public static final EnumMacCloneMode H(@NotNull String str) {
        f0.p(str, "mode");
        return f0.g(str, "custom") ? EnumMacCloneMode.CUSTOM : EnumMacCloneMode.CONNECTED_DEVICE;
    }

    @NotNull
    public static final String I(@NotNull EnumMacCloneMode enumMacCloneMode) {
        f0.p(enumMacCloneMode, "<this>");
        int i10 = C0538a.f80371d[enumMacCloneMode.ordinal()];
        if (i10 == 1) {
            return "custom";
        }
        if (i10 == 2) {
            return "connected_device";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final String J(@NotNull EnumIPv6AddressType enumIPv6AddressType) {
        f0.p(enumIPv6AddressType, "<this>");
        int i10 = C0538a.f80370c[enumIPv6AddressType.ordinal()];
        if (i10 == 1) {
            return "auto";
        }
        if (i10 == 2) {
            return "non_address";
        }
        if (i10 == 3) {
            return "stateless";
        }
        if (i10 == 4) {
            return "stateful";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final String K(@NotNull EnumWanAssignedType enumWanAssignedType) {
        f0.p(enumWanAssignedType, "<this>");
        int i10 = C0538a.f80369b[enumWanAssignedType.ordinal()];
        if (i10 == 1) {
            return "dhcpv6";
        }
        if (i10 == 2) {
            return "rdnss";
        }
        if (i10 == 3) {
            return "slaac";
        }
        if (i10 == 4) {
            return "nd_proxy";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public static final String L(@NotNull EnumWanConnectType enumWanConnectType) {
        f0.p(enumWanConnectType, "<this>");
        switch (C0538a.f80368a[enumWanConnectType.ordinal()]) {
            case 1:
                return "dynamic_ip";
            case 2:
                return "static_ip";
            case 3:
                return "pppoe";
            case 4:
                return "dynamic_ipv6";
            case 5:
                return "pppoev6";
            case 6:
                return "6to4";
            case 7:
                return "bridge";
            case 8:
                return "l2tp";
            case 9:
                return "pptp";
            case 10:
                return "dslite";
            case 11:
                return "v6_plus";
            case 12:
                return "ocn";
            default:
                return null;
        }
    }

    @NotNull
    public static final com.tplink.apps.data.internet.wan.model.a a(@NotNull ClientBean clientBean) {
        f0.p(clientBean, "<this>");
        String mac = clientBean.getMac();
        f0.o(mac, "mac");
        String name = clientBean.getName();
        f0.o(name, "name");
        boolean isOnline = clientBean.isOnline();
        String clientType = clientBean.getClientType();
        return new com.tplink.apps.data.internet.wan.model.a(mac, name, isOnline ? b.q(clientType) : b.r(clientType));
    }

    @NotNull
    public static final IPInfo b(@NotNull IPInfoBean iPInfoBean) {
        f0.p(iPInfoBean, "<this>");
        return new IPInfo(iPInfoBean.getIp(), iPInfoBean.getMask(), iPInfoBean.getGateway(), iPInfoBean.getPrimaryDNS(), iPInfoBean.getSecondaryDNS(), iPInfoBean.getTunnelAddress(), iPInfoBean.getDns());
    }

    @NotNull
    public static final IPInfoBean c(@NotNull IPInfo iPInfo) {
        f0.p(iPInfo, "<this>");
        return new IPInfoBean(iPInfo.getIp(), iPInfo.getMask(), iPInfo.getGateway(), iPInfo.getPrimaryDNS(), iPInfo.getSecondaryDNS(), iPInfo.getTunnelAddress(), iPInfo.getDns());
    }

    @NotNull
    public static final com.tplink.apps.data.internet.wan.model.b d(@NotNull WanIPv4Result wanIPv4Result, @NotNull c cVar) {
        f0.p(wanIPv4Result, "<this>");
        f0.p(cVar, "networkContext");
        boolean z10 = true;
        Boolean valueOf = Boolean.valueOf(!cVar.W4());
        if (!cVar.X4() && !cVar.G()) {
            z10 = false;
        }
        Boolean valueOf2 = Boolean.valueOf(z10);
        Boolean valueOf3 = Boolean.valueOf(cVar.P());
        IPv4WanBean iPv4WanBean = wanIPv4Result.getIPv4WanBean();
        IPv4Wan h10 = iPv4WanBean != null ? h(iPv4WanBean) : null;
        IPv4LanBean iPv4LanBean = wanIPv4Result.getIPv4LanBean();
        return new com.tplink.apps.data.internet.wan.model.b(valueOf, valueOf2, valueOf3, h10, iPv4LanBean != null ? f(iPv4LanBean) : null);
    }

    @NotNull
    public static final IPv4Info e(@NotNull WanIPv4Result wanIPv4Result) {
        f0.p(wanIPv4Result, "<this>");
        IPv4WanBean iPv4WanBean = wanIPv4Result.getIPv4WanBean();
        IPv4Lan iPv4Lan = null;
        IPv4Wan h10 = iPv4WanBean != null ? h(iPv4WanBean) : null;
        IPv4LanBean iPv4LanBean = wanIPv4Result.getIPv4LanBean();
        if (iPv4LanBean != null) {
            iPv4Lan = f(iPv4LanBean);
        }
        return new IPv4Info(h10, iPv4Lan);
    }

    @NotNull
    public static final IPv4Lan f(@NotNull IPv4LanBean iPv4LanBean) {
        f0.p(iPv4LanBean, "<this>");
        IPInfoBean ipInfoBean = iPv4LanBean.getIpInfoBean();
        return new IPv4Lan(ipInfoBean != null ? b(ipInfoBean) : null);
    }

    @NotNull
    public static final IPv4LanBean g(@NotNull IPv4Lan iPv4Lan) {
        f0.p(iPv4Lan, "<this>");
        IPInfo ipInfo = iPv4Lan.getIpInfo();
        return new IPv4LanBean(ipInfo != null ? c(ipInfo) : null);
    }

    @NotNull
    public static final IPv4Wan h(@NotNull IPv4WanBean iPv4WanBean) {
        f0.p(iPv4WanBean, "<this>");
        EnumWanConnectType wanConnectType = iPv4WanBean.getWanConnectType();
        IPInfo iPInfo = null;
        String L = wanConnectType != null ? L(wanConnectType) : null;
        IPInfoBean ipInfoBean = iPv4WanBean.getIpInfoBean();
        IPInfo b10 = ipInfoBean != null ? b(ipInfoBean) : null;
        Boolean valueOf = Boolean.valueOf(iPv4WanBean.isEnablePing());
        Boolean valueOf2 = Boolean.valueOf(iPv4WanBean.isAutoDns());
        UserInfoBean userInfoBean = iPv4WanBean.getUserInfoBean();
        UserInfo y10 = userInfoBean != null ? y(userInfoBean) : null;
        ServiceInfoBean serviceInfoBean = iPv4WanBean.getServiceInfoBean();
        ServiceInfo w10 = serviceInfoBean != null ? w(serviceInfoBean) : null;
        EnumWanConnectType secondaryConnection = iPv4WanBean.getSecondaryConnection();
        String L2 = secondaryConnection != null ? L(secondaryConnection) : null;
        IPInfoBean connectionInfo = iPv4WanBean.getConnectionInfo();
        IPInfo b11 = connectionInfo != null ? b(connectionInfo) : null;
        IPInfoBean ipInfoBean1 = iPv4WanBean.getIpInfoBean1();
        IPInfo b12 = ipInfoBean1 != null ? b(ipInfoBean1) : null;
        IPInfoBean ipInfoBean2 = iPv4WanBean.getIpInfoBean2();
        if (ipInfoBean2 != null) {
            iPInfo = b(ipInfoBean2);
        }
        return new IPv4Wan(L, b10, valueOf, valueOf2, y10, w10, L2, b11, b12, iPInfo, iPv4WanBean.getAftrType(), iPv4WanBean.getAftrName(), iPv4WanBean.getSupportMtuSize(), iPv4WanBean.getMtuSize());
    }

    @NotNull
    public static final IPv4WanBean i(@NotNull IPv4Wan iPv4Wan) {
        EnumWanConnectType enumWanConnectType;
        f0.p(iPv4Wan, "<this>");
        String wanConnectType = iPv4Wan.getWanConnectType();
        IPInfoBean iPInfoBean = null;
        EnumWanConnectType G = wanConnectType != null ? G(wanConnectType) : null;
        IPInfo ipInfo = iPv4Wan.getIpInfo();
        IPInfoBean c10 = ipInfo != null ? c(ipInfo) : null;
        Boolean isEnablePing = iPv4Wan.isEnablePing();
        Boolean isEnableAutoDNS = iPv4Wan.isEnableAutoDNS();
        UserInfo userInfo = iPv4Wan.getUserInfo();
        UserInfoBean z10 = userInfo != null ? z(userInfo) : null;
        ServiceInfo serviceInfo = iPv4Wan.getServiceInfo();
        ServiceInfoBean x10 = serviceInfo != null ? x(serviceInfo) : null;
        if (iPv4Wan.getSecondaryConnection() != null) {
            String secondaryConnection = iPv4Wan.getSecondaryConnection();
            f0.m(secondaryConnection);
            enumWanConnectType = G(secondaryConnection);
        } else {
            enumWanConnectType = null;
        }
        IPInfo connectionInfo = iPv4Wan.getConnectionInfo();
        IPInfoBean c11 = connectionInfo != null ? c(connectionInfo) : null;
        IPInfo ipInfo1 = iPv4Wan.getIpInfo1();
        IPInfoBean c12 = ipInfo1 != null ? c(ipInfo1) : null;
        IPInfo ipInfo2 = iPv4Wan.getIpInfo2();
        if (ipInfo2 != null) {
            iPInfoBean = c(ipInfo2);
        }
        return new IPv4WanBean(G, c10, isEnablePing, isEnableAutoDNS, z10, x10, enumWanConnectType, c11, c12, iPInfoBean, iPv4Wan.getAftrType(), iPv4Wan.getAftrName(), iPv4Wan.getSupportMtuSize(), iPv4Wan.getMtuSize());
    }

    @NotNull
    public static final com.tplink.apps.data.internet.wan.model.c j(@NotNull WanIPv6Result wanIPv6Result, @NotNull c cVar) {
        f0.p(wanIPv6Result, "<this>");
        f0.p(cVar, "networkContext");
        boolean z10 = true;
        Boolean valueOf = Boolean.valueOf(!cVar.Y4());
        if (!cVar.Z4() && !cVar.G()) {
            z10 = false;
        }
        Boolean valueOf2 = Boolean.valueOf(z10);
        Boolean valueOf3 = Boolean.valueOf(cVar.P());
        Boolean valueOf4 = Boolean.valueOf(wanIPv6Result.isEnableIPv6());
        IPv6WanBean iPv6WanBean = wanIPv6Result.getIPv6WanBean();
        IPv6Wan n10 = iPv6WanBean != null ? n(iPv6WanBean) : null;
        IPv6LanBean iPv6LanBean = wanIPv6Result.getIPv6LanBean();
        return new com.tplink.apps.data.internet.wan.model.c(valueOf, valueOf2, valueOf3, valueOf4, n10, iPv6LanBean != null ? l(iPv6LanBean) : null);
    }

    @NotNull
    public static final IPv6Info k(@NotNull WanIPv6Result wanIPv6Result) {
        f0.p(wanIPv6Result, "<this>");
        Boolean valueOf = Boolean.valueOf(wanIPv6Result.isEnableIPv6());
        IPv6WanBean iPv6WanBean = wanIPv6Result.getIPv6WanBean();
        IPv6Lan iPv6Lan = null;
        IPv6Wan n10 = iPv6WanBean != null ? n(iPv6WanBean) : null;
        IPv6LanBean iPv6LanBean = wanIPv6Result.getIPv6LanBean();
        if (iPv6LanBean != null) {
            iPv6Lan = l(iPv6LanBean);
        }
        return new IPv6Info(valueOf, n10, iPv6Lan);
    }

    @NotNull
    public static final IPv6Lan l(@NotNull IPv6LanBean iPv6LanBean) {
        f0.p(iPv6LanBean, "<this>");
        String ip2 = iPv6LanBean.getIp();
        String prefix = iPv6LanBean.getPrefix();
        EnumWanAssignedType assignedType = iPv6LanBean.getAssignedType();
        return new IPv6Lan(ip2, prefix, assignedType != null ? K(assignedType) : null);
    }

    @NotNull
    public static final IPv6LanBean m(@NotNull IPv6Lan iPv6Lan) {
        f0.p(iPv6Lan, "<this>");
        String ip2 = iPv6Lan.getIp();
        String prefix = iPv6Lan.getPrefix();
        String assignedType = iPv6Lan.getAssignedType();
        if (assignedType == null) {
            assignedType = "";
        }
        return new IPv6LanBean(ip2, prefix, F(assignedType));
    }

    @NotNull
    public static final IPv6Wan n(@NotNull IPv6WanBean iPv6WanBean) {
        f0.p(iPv6WanBean, "<this>");
        EnumWanConnectType wanConnectType = iPv6WanBean.getWanConnectType();
        String L = wanConnectType != null ? L(wanConnectType) : null;
        IPInfoBean ipInfoBean = iPv6WanBean.getIpInfoBean();
        IPInfo b10 = ipInfoBean != null ? b(ipInfoBean) : null;
        EnumIPv6AddressType addressType = iPv6WanBean.getAddressType();
        String J = addressType != null ? J(addressType) : null;
        Boolean valueOf = Boolean.valueOf(iPv6WanBean.isAutoDNS());
        Boolean valueOf2 = Boolean.valueOf(iPv6WanBean.isShareIPv4UserInfo());
        UserInfoBean userInfoBean = iPv6WanBean.getUserInfoBean();
        UserInfo y10 = userInfoBean != null ? y(userInfoBean) : null;
        Boolean enablePrefixDelegation = iPv6WanBean.getEnablePrefixDelegation();
        ServiceInfoBean serviceInfoBean = iPv6WanBean.getServiceInfoBean();
        return new IPv6Wan(L, b10, J, valueOf, valueOf2, y10, enablePrefixDelegation, serviceInfoBean != null ? w(serviceInfoBean) : null);
    }

    @NotNull
    public static final IPv6WanBean o(@NotNull IPv6Wan iPv6Wan) {
        f0.p(iPv6Wan, "<this>");
        String wanConnectType = iPv6Wan.getWanConnectType();
        String str = "";
        if (wanConnectType == null) {
            wanConnectType = str;
        }
        EnumWanConnectType G = G(wanConnectType);
        IPInfo ipInfo = iPv6Wan.getIpInfo();
        IPInfoBean c10 = ipInfo != null ? c(ipInfo) : null;
        String addressType = iPv6Wan.getAddressType();
        if (addressType != null) {
            str = addressType;
        }
        EnumIPv6AddressType E = E(str);
        Boolean isEnableAutoDNS = iPv6Wan.isEnableAutoDNS();
        Boolean isEnableShareIPv4UserInfo = iPv6Wan.isEnableShareIPv4UserInfo();
        UserInfo userInfo = iPv6Wan.getUserInfo();
        UserInfoBean z10 = userInfo != null ? z(userInfo) : null;
        Boolean enablePrefixDelegation = iPv6Wan.getEnablePrefixDelegation();
        ServiceInfo serviceInfo = iPv6Wan.getServiceInfo();
        return new IPv6WanBean(G, c10, E, isEnableAutoDNS, isEnableShareIPv4UserInfo, z10, enablePrefixDelegation, serviceInfo != null ? x(serviceInfo) : null);
    }

    @NotNull
    public static final e p(@NotNull MultiWanInfoResult multiWanInfoResult) {
        f0.p(multiWanInfoResult, "<this>");
        List<String> supportIPv4DialType = multiWanInfoResult.getSupportIPv4DialType();
        List<String> supportIPv6DialType = multiWanInfoResult.getSupportIPv6DialType();
        MultiWanProfileBean wanInfo = multiWanInfoResult.getWanInfo();
        return new e(true, supportIPv4DialType, supportIPv6DialType, wanInfo != null ? q(wanInfo) : null, false, (Integer) null, 48, (u) null);
    }

    @NotNull
    public static final InternetMultiWanProfile q(@NotNull MultiWanProfileBean multiWanProfileBean) {
        f0.p(multiWanProfileBean, "<this>");
        InternetProfileInfoBean profileInfo = multiWanProfileBean.getProfileInfo();
        ProfileInfo u10 = profileInfo != null ? u(profileInfo) : null;
        VlanInfoBean vlanInfo = multiWanProfileBean.getVlanInfo();
        VlanInfo A = vlanInfo != null ? A(vlanInfo) : null;
        MacCloneBean macCloneBean = multiWanProfileBean.getMacCloneBean();
        MacClone s10 = macCloneBean != null ? s(macCloneBean) : null;
        WanIPv4Result ipv4Info = multiWanProfileBean.getIpv4Info();
        IPv4Info e10 = ipv4Info != null ? e(ipv4Info) : null;
        WanIPv6Result ipv6Info = multiWanProfileBean.getIpv6Info();
        return new InternetMultiWanProfile(u10, A, s10, e10, ipv6Info != null ? k(ipv6Info) : null, (IPTVInfo) null, 32, (u) null);
    }

    @NotNull
    public static final MultiWanProfileBean r(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
        f0.p(internetMultiWanProfile, "<this>");
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        InternetProfileInfoBean v10 = profileInfo != null ? v(profileInfo) : null;
        VlanInfo vlanInfo = internetMultiWanProfile.getVlanInfo();
        VlanInfoBean B = vlanInfo != null ? B(vlanInfo) : null;
        MacClone macClone = internetMultiWanProfile.getMacClone();
        MacCloneBean t10 = macClone != null ? t(macClone) : null;
        IPv4Info ipv4Info = internetMultiWanProfile.getIpv4Info();
        WanIPv4Result C = ipv4Info != null ? C(ipv4Info) : null;
        IPv6Info ipv6Info = internetMultiWanProfile.getIpv6Info();
        return new MultiWanProfileBean(v10, B, t10, C, ipv6Info != null ? D(ipv6Info) : null);
    }

    @NotNull
    public static final MacClone s(@NotNull MacCloneBean macCloneBean) {
        f0.p(macCloneBean, "<this>");
        Boolean valueOf = Boolean.valueOf(macCloneBean.isEnable());
        EnumMacCloneMode mode = macCloneBean.getMode();
        return new MacClone(valueOf, mode != null ? I(mode) : null, macCloneBean.getMac());
    }

    @NotNull
    public static final MacCloneBean t(@NotNull MacClone macClone) {
        f0.p(macClone, "<this>");
        Boolean enable = macClone.getEnable();
        boolean booleanValue = enable != null ? enable.booleanValue() : false;
        String mode = macClone.getMode();
        return new MacCloneBean(booleanValue, mode != null ? H(mode) : null, macClone.getMac());
    }

    @NotNull
    public static final ProfileInfo u(@NotNull InternetProfileInfoBean internetProfileInfoBean) {
        f0.p(internetProfileInfoBean, "<this>");
        return new ProfileInfo(internetProfileInfoBean.getProfileId(), internetProfileInfoBean.getProfileName(), internetProfileInfoBean.getIspType(), (String) null, 8, (u) null);
    }

    @NotNull
    public static final InternetProfileInfoBean v(@NotNull ProfileInfo profileInfo) {
        f0.p(profileInfo, "<this>");
        return new InternetProfileInfoBean(profileInfo.getProfileId(), profileInfo.getProfileName(), profileInfo.getIspType());
    }

    @NotNull
    public static final ServiceInfo w(@NotNull ServiceInfoBean serviceInfoBean) {
        f0.p(serviceInfoBean, "<this>");
        return new ServiceInfo(Boolean.valueOf(serviceInfoBean.isEnable()), serviceInfoBean.getServiceName(), serviceInfoBean.getServerName());
    }

    @NotNull
    public static final ServiceInfoBean x(@NotNull ServiceInfo serviceInfo) {
        f0.p(serviceInfo, "<this>");
        Boolean enable = serviceInfo.getEnable();
        return new ServiceInfoBean(enable != null ? enable.booleanValue() : false, serviceInfo.getServiceName(), serviceInfo.getServerName());
    }

    @NotNull
    public static final UserInfo y(@NotNull UserInfoBean userInfoBean) {
        f0.p(userInfoBean, "<this>");
        return new UserInfo(userInfoBean.getUsername(), userInfoBean.getPassword(), userInfoBean.getVpnServer());
    }

    @NotNull
    public static final UserInfoBean z(@NotNull UserInfo userInfo) {
        f0.p(userInfo, "<this>");
        return new UserInfoBean(userInfo.getUsername(), userInfo.getPassword(), userInfo.getVpnServer());
    }
}
