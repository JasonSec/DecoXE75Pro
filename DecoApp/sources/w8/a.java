package w8;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.tpm5.component.more.wan.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;
import pb.b;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0016\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u001a\u0014\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u001a\u0014\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\r\u001a\f\u0010\u0013\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\u0015\u0010\u0014\u001a\u00020\u0001*\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\b\u001a\f\u0010\u001b\u001a\u00020\u0001*\u0004\u0018\u00010\u001a\u001a\u0012\u0010\u001c\u001a\u00020\b*\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0005\u001a\u0012\u0010\u001e\u001a\u00020\b*\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0005\u001a\u0012\u0010\u001f\u001a\u00020\b*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0005¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "", "b", "subCategory", "g", "Landroid/content/Context;", "Lcom/tplink/apps/data/iot/client/model/network/SimpleLinkedDeviceBean;", "linkedDeviceBean", "", "a", "", "Lcom/tplink/apps/data/iot/client/model/EnumIoTClientConnectionType;", "connectionTypes", "", "h", "Landroid/view/MenuItem;", "loading", "Lkotlin/d1;", "l", "c", "f", "(Ljava/lang/Integer;)I", "context", "fileName", "Lorg/libpag/PAGFile;", "i", "Lcom/tplink/apps/data/smartaction/model/shortcut/EnumSceneAvatar;", "e", "j", "Li5/a;", "k", "d", "management_release"}, k = 2, mv = {1, 7, 1})
public final class a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: w8.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0424a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f52655a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f52656b;

        /* JADX WARNING: Can't wrap try/catch for region: R(72:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|(2:83|84)|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(73:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|(2:83|84)|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(74:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|(2:83|84)|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(75:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|(2:83|84)|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(76:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|(2:83|84)|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(77:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|(2:83|84)|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(78:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|(2:83|84)|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(79:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|87) */
        /* JADX WARNING: Can't wrap try/catch for region: R(80:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|87) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0057 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x005f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0067 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x006f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x0077 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x007f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0087 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0091 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x009b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00a5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00af */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00b9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00cd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00d7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00e1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x00eb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x00f5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x00ff */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0109 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x0113 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x011d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x0127 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x0131 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:79:0x013b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:81:0x0145 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:83:0x014f */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r3 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r4 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r5 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r6 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                r6 = 6
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r7 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x003d }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                r7 = 7
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r8 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f52655a = r0
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar[] r0 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r8 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.GAME     // Catch:{ NoSuchFieldError -> 0x0057 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0057 }
                r0[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0057 }
            L_0x0057:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MUSIC     // Catch:{ NoSuchFieldError -> 0x005f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005f }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005f }
            L_0x005f:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MOVIE     // Catch:{ NoSuchFieldError -> 0x0067 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0067 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0067 }
            L_0x0067:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DINNING     // Catch:{ NoSuchFieldError -> 0x006f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.READING     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.ARRIVE_HOME     // Catch:{ NoSuchFieldError -> 0x007f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x007f }
            L_0x007f:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LEAVE_HOME     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DAY     // Catch:{ NoSuchFieldError -> 0x0091 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0091 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0091 }
            L_0x0091:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SPORTS     // Catch:{ NoSuchFieldError -> 0x009b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009b }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009b }
            L_0x009b:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SLEEP     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NIGHT     // Catch:{ NoSuchFieldError -> 0x00af }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00af }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00af }
            L_0x00af:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PARTY     // Catch:{ NoSuchFieldError -> 0x00b9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b9 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b9 }
            L_0x00b9:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_ON     // Catch:{ NoSuchFieldError -> 0x00c3 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c3 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c3 }
            L_0x00c3:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_OFF     // Catch:{ NoSuchFieldError -> 0x00cd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cd }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cd }
            L_0x00cd:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIGHT     // Catch:{ NoSuchFieldError -> 0x00d7 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d7 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d7 }
            L_0x00d7:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOCK     // Catch:{ NoSuchFieldError -> 0x00e1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e1 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e1 }
            L_0x00e1:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PLUG     // Catch:{ NoSuchFieldError -> 0x00eb }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00eb }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00eb }
            L_0x00eb:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.OUTLET     // Catch:{ NoSuchFieldError -> 0x00f5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f5 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f5 }
            L_0x00f5:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SWITCH     // Catch:{ NoSuchFieldError -> 0x00ff }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ff }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00ff }
            L_0x00ff:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0109 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0109 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0109 }
            L_0x0109:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0113 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0113 }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0113 }
            L_0x0113:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COOKING     // Catch:{ NoSuchFieldError -> 0x011d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x011d }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x011d }
            L_0x011d:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COFFEE     // Catch:{ NoSuchFieldError -> 0x0127 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0127 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0127 }
            L_0x0127:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DRINK     // Catch:{ NoSuchFieldError -> 0x0131 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0131 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0131 }
            L_0x0131:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIKE     // Catch:{ NoSuchFieldError -> 0x013b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x013b }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x013b }
            L_0x013b:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIVING_ROOM     // Catch:{ NoSuchFieldError -> 0x0145 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0145 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0145 }
            L_0x0145:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.HIGH_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x014f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x014f }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x014f }
            L_0x014f:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOW_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x0159 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0159 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0159 }
            L_0x0159:
                f52656b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: w8.a.C0424a.<clinit>():void");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d9  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.Nullable com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r6, r0)
            if (r7 == 0) goto L_0x0116
            java.util.List r7 = r7.getConnectionType()
            if (r7 == 0) goto L_0x0116
            boolean r0 = h(r7)
            if (r0 == 0) goto L_0x00f1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_4
            boolean r1 = r7.contains(r1)
            java.lang.String r2 = "/"
            if (r1 == 0) goto L_0x002e
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_2_4
            java.lang.String r1 = r6.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L_0x002e:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5_1
            boolean r3 = r7.contains(r1)
            if (r3 == 0) goto L_0x005f
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5_2
            boolean r3 = r7.contains(r3)
            if (r3 == 0) goto L_0x005f
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_multi
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            int r4 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_5_1
            java.lang.String r4 = r6.getString(r4)
            r5 = 0
            r3[r5] = r4
            int r4 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_5_2
            java.lang.String r4 = r6.getString(r4)
            r5 = 1
            r3[r5] = r4
            java.lang.String r1 = r6.getString(r1, r3)
            java.lang.String r3 = "getString(\n             …_2)\n                    )"
            kotlin.jvm.internal.f0.o(r1, r3)
            goto L_0x007b
        L_0x005f:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5
            boolean r3 = r7.contains(r3)
            if (r3 != 0) goto L_0x0075
            boolean r1 = r7.contains(r1)
            if (r1 != 0) goto L_0x0075
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5_2
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto L_0x0081
        L_0x0075:
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_5
            java.lang.String r1 = r6.getString(r1)
        L_0x007b:
            r0.append(r1)
            r0.append(r2)
        L_0x0081:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND6
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto L_0x0095
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_6
            java.lang.String r1 = r6.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L_0x0095:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_BAND5
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_2_5
            java.lang.String r1 = r6.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L_0x00a9:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_BAND6
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto L_0x00bd
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_2_6
            java.lang.String r1 = r6.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L_0x00bd:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5_BAND6
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto L_0x00d1
            int r1 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_5_6
            java.lang.String r1 = r6.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L_0x00d1:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_BAND5_BAND6
            boolean r7 = r7.contains(r1)
            if (r7 == 0) goto L_0x00e5
            int r7 = com.tplink.apps.feature.smart.management.c.h.mp_iot_wireless_band_2_5_6
            java.lang.String r6 = r6.getString(r7)
            r0.append(r6)
            r0.append(r2)
        L_0x00e5:
            int r6 = r0.lastIndexOf(r2)
            r0.deleteCharAt(r6)
            java.lang.String r6 = r0.toString()
            goto L_0x0117
        L_0x00f1:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r0 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.WIRED
            boolean r0 = r7.contains(r0)
            if (r0 == 0) goto L_0x0100
            int r7 = com.tplink.apps.feature.smart.management.c.h.mp_iot_sub_page_iot_detail_connect_type_wired
        L_0x00fb:
            java.lang.String r6 = r6.getString(r7)
            goto L_0x0117
        L_0x0100:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r0 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.ZIGBEE
            boolean r0 = r7.contains(r0)
            if (r0 == 0) goto L_0x010b
            int r7 = com.tplink.apps.feature.smart.management.c.h.mp_iot_sub_page_iot_detail_connect_type_zigbee
            goto L_0x00fb
        L_0x010b:
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r0 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BLUETOOTH
            boolean r7 = r7.contains(r0)
            if (r7 == 0) goto L_0x0116
            int r7 = com.tplink.apps.feature.smart.management.c.h.mp_iot_sub_page_iot_detail_connect_type_bluetooth
            goto L_0x00fb
        L_0x0116:
            r6 = 0
        L_0x0117:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.a.a(android.content.Context, com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0051, code lost:
        if ((r2 & 96) == 96) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int b(@org.jetbrains.annotations.Nullable com.tplink.apps.data.iot.client.model.base.IotClientBean r2) {
        /*
            if (r2 != 0) goto L_0x0005
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_light
            return r2
        L_0x0005:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = r2.getCategory()
            if (r0 != 0) goto L_0x000e
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_light
            return r2
        L_0x000e:
            int[] r1 = w8.a.C0424a.f52655a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L_0x003a;
                case 2: goto L_0x0037;
                case 3: goto L_0x0034;
                case 4: goto L_0x0022;
                case 5: goto L_0x001f;
                case 6: goto L_0x001c;
                default: goto L_0x0019;
            }
        L_0x0019:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_light
            return r2
        L_0x001c:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_light
            return r2
        L_0x001f:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_light_strip
            return r2
        L_0x0022:
            java.lang.Integer r2 = r2.getSubcategory()
            int r2 = r2.intValue()
            r2 = r2 & 4
            if (r2 <= 0) goto L_0x0031
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_plug
            goto L_0x0087
        L_0x0031:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_switch
            goto L_0x0087
        L_0x0034:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_occupancy_tag
            goto L_0x0087
        L_0x0037:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_lock
            goto L_0x0087
        L_0x003a:
            java.lang.Integer r2 = r2.getSubcategory()
            if (r2 != 0) goto L_0x0043
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_common_sensor
            return r2
        L_0x0043:
            int r2 = r2.intValue()
            int r0 = g(r2)
            r1 = 1
            if (r0 <= r1) goto L_0x0059
            r0 = 96
            r2 = r2 & r0
            if (r2 != r0) goto L_0x0056
        L_0x0053:
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_cosmoke_sensor
            goto L_0x0087
        L_0x0056:
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_common_sensor
            goto L_0x0087
        L_0x0059:
            r0 = r2 & 2
            if (r0 <= 0) goto L_0x0060
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_motion_sensor
            goto L_0x0087
        L_0x0060:
            r0 = r2 & 4
            if (r0 <= 0) goto L_0x0067
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_contact_sensor
            goto L_0x0087
        L_0x0067:
            r0 = r2 & 8
            if (r0 <= 0) goto L_0x006e
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_fire_sensor
            goto L_0x0087
        L_0x006e:
            r0 = r2 & 16
            if (r0 <= 0) goto L_0x0075
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_water_sensor
            goto L_0x0087
        L_0x0075:
            r0 = r2 & 32
            if (r0 <= 0) goto L_0x007c
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_smoke_sensor
            goto L_0x0087
        L_0x007c:
            r0 = r2 & 64
            if (r0 <= 0) goto L_0x0081
            goto L_0x0053
        L_0x0081:
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 <= 0) goto L_0x0056
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_iot_smart_temperature_sensor
        L_0x0087:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.a.b(com.tplink.apps.data.iot.client.model.base.IotClientBean):int");
    }

    public static final int c(@Nullable IotClientBean iotClientBean) {
        if (iotClientBean == null) {
            return c.C0344c.mp_iot_svg_network_list_light;
        }
        EnumIotCategoryType category = iotClientBean.getCategory();
        if (category == null) {
            return c.C0344c.mp_iot_svg_network_list_light;
        }
        switch (C0424a.f52655a[category.ordinal()]) {
            case 1:
                return f(iotClientBean.getSubcategory());
            case 2:
                return c.C0344c.mp_iot_svg_network_lock;
            case 3:
                return c.C0344c.mp_iot_svg_network_occupancy_tag;
            case 4:
                return (iotClientBean.getSubcategory().intValue() & 4) > 0 ? c.C0344c.mp_iot_svg_network_switch_plug_outlet : c.C0344c.mp_iot_svg_network_smart_switch;
            case 5:
                return c.C0344c.mp_iot_svg_network_list_light_strip;
            case 7:
                return c.C0344c.mp_iot_svg_network_thermostat;
            default:
                return c.C0344c.mp_iot_svg_network_list_light;
        }
    }

    @NotNull
    public static final String d(int i10, @NotNull Context context) {
        f0.p(context, "context");
        if (i10 < 60) {
            int i11 = c.k.common_placeholder_within_blank;
            Object[] objArr = new Object[2];
            objArr[0] = String.valueOf(i10);
            objArr[1] = context.getString(i10 > 1 ? c.k.common_unit_seconds : c.k.common_unit_second);
            String string = context.getString(i11, objArr);
            f0.o(string, "context.getString(\n     …on_unit_second)\n        )");
            return string;
        } else if (i10 < 3600) {
            int i12 = i10 / 60;
            int i13 = c.k.common_placeholder_within_blank;
            Object[] objArr2 = new Object[2];
            objArr2[0] = String.valueOf(i12);
            objArr2[1] = context.getString(i12 > 1 ? c.k.common_minutes : c.k.common_minute);
            String string2 = context.getString(i13, objArr2);
            f0.o(string2, "context.getString(\n     ….common_minute)\n        )");
            return string2;
        } else if (i10 < 86400) {
            int i14 = i10 / 3600;
            int i15 = (i10 % 3600) / 60;
            int i16 = c.k.common_placeholder_within_blank;
            Object[] objArr3 = new Object[2];
            objArr3[0] = String.valueOf(i14);
            objArr3[1] = context.getString(i14 > 1 ? c.k.common_hours : c.h.mp_iot_unit_hour);
            String string3 = context.getString(i16, objArr3);
            f0.o(string3, "context.getString(\n     …_iot_unit_hour)\n        )");
            Object[] objArr4 = new Object[2];
            objArr4[0] = String.valueOf(i15);
            objArr4[1] = context.getString(i15 > 1 ? c.k.common_minutes : c.k.common_minute);
            String string4 = context.getString(i16, objArr4);
            f0.o(string4, "context.getString(\n     ….common_minute)\n        )");
            if (i15 <= 0) {
                return string3;
            }
            String string5 = context.getString(i16, new Object[]{string3, string4});
            f0.o(string5, "{\n            context.ge…e\n            )\n        }");
            return string5;
        } else {
            int i17 = i10 / 86400;
            int i18 = (i10 % 86400) / 3600;
            String string6 = context.getString(i17 > 1 ? c.h.mp_iot_days_unit : c.h.mp_iot_day_unit, new Object[]{String.valueOf(i17)});
            f0.o(string6, "context.getString(\n     …days.toString()\n        )");
            int i19 = c.k.common_placeholder_within_blank;
            Object[] objArr5 = new Object[2];
            objArr5[0] = String.valueOf(i18);
            objArr5[1] = context.getString(i18 > 1 ? c.k.common_hours : c.h.mp_iot_unit_hour);
            String string7 = context.getString(i19, objArr5);
            f0.o(string7, "context.getString(\n     …_iot_unit_hour)\n        )");
            if (i18 <= 0) {
                return string6;
            }
            String string8 = context.getString(i19, new Object[]{string6, string7});
            f0.o(string8, "{\n            context.ge…e\n            )\n        }");
            return string8;
        }
    }

    public static final int e(@Nullable EnumSceneAvatar enumSceneAvatar) {
        int i10 = c.C0344c.mp_iot_svg_smart_shortcut_common;
        if (enumSceneAvatar == null) {
            return i10;
        }
        switch (C0424a.f52656b[enumSceneAvatar.ordinal()]) {
            case 1:
                return c.C0344c.mp_iot_svg_smart_shortcut_game;
            case 2:
                return c.C0344c.mp_iot_svg_smart_shortcut_music;
            case 3:
                return c.C0344c.mp_iot_svg_smart_shortcut_movie;
            case 4:
                return c.C0344c.mp_iot_svg_smart_shortcut_dining;
            case 5:
                return c.C0344c.mp_iot_svg_smart_shortcut_reading;
            case 6:
                return c.C0344c.mp_iot_svg_smart_shortcut_arrive_home;
            case 7:
                return c.C0344c.mp_iot_svg_smart_shortcut_leave_home;
            case 8:
                return c.C0344c.mp_iot_svg_smart_shortcut_daylight;
            case 9:
                return c.C0344c.mp_iot_svg_smart_shortcut_sports;
            case 10:
                return c.C0344c.mp_iot_svg_smart_shortcut_sleep;
            case 11:
                return c.C0344c.mp_iot_svg_smart_shortcut_night;
            case 12:
                return c.C0344c.mp_iot_svg_smart_shortcut_party;
            case 13:
                return c.C0344c.mp_iot_svg_smart_shortcut_turn_on;
            case 14:
                return c.C0344c.mp_iot_svg_smart_shortcut_turn_off;
            case 15:
                return c.C0344c.mp_iot_svg_network_list_light;
            case 16:
                return c.C0344c.mp_iot_svg_network_lock;
            case 17:
            case 18:
                return c.C0344c.mp_iot_svg_network_switch_plug_outlet;
            case 19:
                return c.C0344c.mp_iot_svg_network_smart_switch;
            case 20:
                return c.C0344c.mp_iot_svg_smart_shortcut_thermostat;
            case 21:
                return c.d.mp_iot_svg_smart_shortcut_network_device;
            case 22:
                return c.C0344c.mp_iot_svg_smart_shortcut_cooking;
            case 23:
                return c.C0344c.mp_iot_svg_smart_shortcut_coffee;
            case 24:
                return c.C0344c.mp_iot_svg_smart_shortcut_drink;
            case 25:
                return c.C0344c.mp_iot_svg_smart_shortcut_like;
            case 26:
                return c.C0344c.mp_iot_svg_smart_shortcut_living_room;
            case 27:
                return c.C0344c.mp_iot_svg_smart_shortcut_temperature_high;
            case 28:
                return c.C0344c.mp_iot_svg_smart_shortcut_temperature_low;
            default:
                return i10;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0017, code lost:
        if ((r2.intValue() & 96) == 96) goto L_0x0019;
     */
    @androidx.annotation.DrawableRes
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int f(@org.jetbrains.annotations.Nullable java.lang.Integer r2) {
        /*
            if (r2 != 0) goto L_0x0005
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_common_sensor
            return r2
        L_0x0005:
            int r0 = r2.intValue()
            int r0 = g(r0)
            r1 = 1
            if (r0 <= r1) goto L_0x001f
            int r2 = r2.intValue()
            r0 = 96
            r2 = r2 & r0
            if (r2 != r0) goto L_0x001c
        L_0x0019:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_cosmoke_sensor
            goto L_0x0069
        L_0x001c:
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_common_sensor
            goto L_0x0069
        L_0x001f:
            int r0 = r2.intValue()
            r0 = r0 & 2
            if (r0 <= 0) goto L_0x002a
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_motion_sensor
            goto L_0x0069
        L_0x002a:
            int r0 = r2.intValue()
            r0 = r0 & 4
            if (r0 <= 0) goto L_0x0035
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_contact_sensor
            goto L_0x0069
        L_0x0035:
            int r0 = r2.intValue()
            r0 = r0 & 8
            if (r0 <= 0) goto L_0x0040
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_fire_sensor
            goto L_0x0069
        L_0x0040:
            int r0 = r2.intValue()
            r0 = r0 & 16
            if (r0 <= 0) goto L_0x004b
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_water_sensor
            goto L_0x0069
        L_0x004b:
            int r0 = r2.intValue()
            r0 = r0 & 32
            if (r0 <= 0) goto L_0x0056
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_smoke_sensor
            goto L_0x0069
        L_0x0056:
            int r0 = r2.intValue()
            r0 = r0 & 64
            if (r0 <= 0) goto L_0x005f
            goto L_0x0019
        L_0x005f:
            int r2 = r2.intValue()
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 <= 0) goto L_0x001c
            int r2 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_network_temperature_sensor
        L_0x0069:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.a.f(java.lang.Integer):int");
    }

    private static final int g(int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 9; i12++) {
            i11 += ((1 << i12) & i10) >> i12;
        }
        return i11;
    }

    public static final boolean h(@NotNull List<? extends EnumIoTClientConnectionType> list) {
        f0.p(list, "connectionTypes");
        return list.contains(EnumIoTClientConnectionType.BAND2_4) || list.contains(EnumIoTClientConnectionType.BAND5_1) || list.contains(EnumIoTClientConnectionType.BAND5_2) || list.contains(EnumIoTClientConnectionType.BAND5) || list.contains(EnumIoTClientConnectionType.BAND6) || list.contains(EnumIoTClientConnectionType.BAND2_BAND5) || list.contains(EnumIoTClientConnectionType.BAND2_BAND6) || list.contains(EnumIoTClientConnectionType.BAND5_BAND6) || list.contains(EnumIoTClientConnectionType.BAND2_BAND5_BAND6);
    }

    @NotNull
    public static final PAGFile i(@NotNull Context context, @NotNull String str) {
        String str2;
        PAGFile pAGFile;
        f0.p(context, "context");
        f0.p(str, "fileName");
        AssetManager assets = context.getResources().getAssets();
        int i10 = context.getResources().getConfiguration().uiMode;
        int r32 = StringsKt__StringsKt.r3(str, b.K, 0, false, 6, (Object) null);
        if ((i10 & 48) != 32 || r32 == -1) {
            pAGFile = PAGFile.Load(assets, str);
            str2 = "{\n        PAGFile.Load(a…rtManger, fileName)\n    }";
        } else {
            pAGFile = PAGFile.Load(assets, StringsKt__StringsKt.I4(str, r32, r32 + 1, "-night/").toString());
            if (pAGFile == null) {
                pAGFile = PAGFile.Load(assets, str);
            }
            str2 = "{\n        val nightFileN…rtManger, fileName)\n    }";
        }
        f0.o(pAGFile, str2);
        return pAGFile;
    }

    @NotNull
    public static final String j(@NotNull SimpleLinkedDeviceBean simpleLinkedDeviceBean, @NotNull Context context) {
        String deviceName;
        String str;
        f0.p(simpleLinkedDeviceBean, "<this>");
        f0.p(context, "context");
        if (simpleLinkedDeviceBean.getDeviceNameResId() > 0) {
            deviceName = context.getString(simpleLinkedDeviceBean.getDeviceNameResId());
            str = "{\n        context.getString(deviceNameResId)\n    }";
        } else {
            deviceName = TextUtils.isEmpty(simpleLinkedDeviceBean.getDeviceName()) ? "" : simpleLinkedDeviceBean.getDeviceName();
            str = "{\n        if (TextUtils.… \"\" else deviceName\n    }";
        }
        f0.o(deviceName, str);
        return deviceName;
    }

    @NotNull
    public static final String k(@NotNull i5.a aVar, @NotNull Context context) {
        f0.p(aVar, "<this>");
        f0.p(context, "context");
        if (aVar.d() <= 0) {
            return aVar.c();
        }
        String string = context.getString(aVar.d());
        f0.o(string, "{\n        context.getString(deviceNameResId)\n    }");
        return string;
    }

    public static final void l(@Nullable MenuItem menuItem, boolean z10) {
        if (menuItem != null) {
            if (z10) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            } else {
                menuItem.setActionView((View) null);
            }
        }
    }
}
