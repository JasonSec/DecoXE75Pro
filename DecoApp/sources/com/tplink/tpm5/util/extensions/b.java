package com.tplink.tpm5.util.extensions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssDeviceType;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.feature.smart.management.client.view.SmartLightActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLightStripActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartLockActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartOccupancyTagActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSensorActivity;
import com.tplink.apps.feature.smart.management.client.view.SmartSwitchActivity;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.view.ClientDetailActivity;
import com.tplink.tpm5.component.network.client.view.ClientListActivity;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\u0012\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u0014\u0010\n\u001a\u00020\u0003*\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b\u001a\f\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\u000b\u001a\n\u0010\r\u001a\u00020\u0005*\u00020\u000b\u001a\f\u0010\u000e\u001a\u00020\u000b*\u0004\u0018\u00010\u000b\u001a\f\u0010\u000f\u001a\u00020\u000b*\u0004\u0018\u00010\u0001\u001a\f\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000b\u001a\u000e\u0010\u0012\u001a\u00020\u0010*\u0004\u0018\u00010\u000bH\u0007\u001a\u000e\u0010\u0013\u001a\u00020\u0010*\u0004\u0018\u00010\u000bH\u0007\u001a\u000e\u0010\u0014\u001a\u00020\u0010*\u0004\u0018\u00010\u000bH\u0007\u001a\f\u0010\u0015\u001a\u00020\u0010*\u0004\u0018\u00010\u000b\u001a\f\u0010\u0016\u001a\u00020\u0010*\u0004\u0018\u00010\u000b\u001a\u0012\u0010\u0019\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017\u001a\f\u0010\u001a\u001a\u00020\u0010*\u0004\u0018\u00010\u000b\u001a\u0012\u0010\u001b\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017\u001a\f\u0010\u001c\u001a\u00020\u0010*\u0004\u0018\u00010\b\u001a\u000e\u0010\u001d\u001a\u00020\u0010*\u0004\u0018\u00010\bH\u0007\u001a\f\u0010\u001e\u001a\u00020\u0010*\u0004\u0018\u00010\b\u001a\f\u0010 \u001a\u00020\u0010*\u0004\u0018\u00010\u001f\u001a\u000e\u0010!\u001a\u00020\u0010*\u0004\u0018\u00010\u001fH\u0007\u001a\u0015\u0010\"\u001a\u00020\u0010*\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u000e\u0010$\u001a\u00020\u0010*\u0004\u0018\u00010\u000bH\u0007\u001a\u000e\u0010%\u001a\u00020\u0010*\u0004\u0018\u00010\u000bH\u0007\u001a\n\u0010&\u001a\u00020\u0010*\u00020\u0010\u001a\n\u0010'\u001a\u00020\u0010*\u00020\u0010\u001a\u0014\u0010+\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(\u001a\u0014\u0010,\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(\u001a\u0016\u0010/\u001a\u0004\u0018\u00010\u000b*\u00020\u00172\b\u0010.\u001a\u0004\u0018\u00010-\u001a\u0013\u00100\u001a\u00020\u0010*\u0004\u0018\u00010\u0010¢\u0006\u0004\b0\u0010#\u001a\u0013\u00101\u001a\u00020\u0010*\u0004\u0018\u00010\u0010¢\u0006\u0004\b1\u0010#\u001a\u0013\u00102\u001a\u00020\u0010*\u0004\u0018\u00010\u0010¢\u0006\u0004\b2\u0010#\u001a\u0010\u00104\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u0010H\u0002\u001a\u0016\u00107\u001a\u0004\u0018\u000106*\u00020\u00172\b\b\u0001\u00105\u001a\u00020\u0010\u001a7\u0010<\u001a\u0004\u0018\u00010\u00102\b\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u00052\b\u0010;\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b<\u0010=\u001a\u001a\u0010?\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100>*\u00020-\u001a\n\u0010B\u001a\u00020A*\u00020@\u001a\n\u0010D\u001a\u00020A*\u00020C\u001a\n\u0010F\u001a\u00020A*\u00020E\u001a\n\u0010H\u001a\u00020A*\u00020G\u001a\n\u0010J\u001a\u00020A*\u00020I\u001a\n\u0010L\u001a\u00020A*\u00020K\u001a,\u0010P\u001a\u00020\u00102\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000bH\u0002\u001a\f\u0010Q\u001a\u00020\u000b*\u00020\u000bH\u0002\"\u0014\u0010S\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bJ\u0010R\"\u0014\u0010T\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bB\u0010R\"\u0014\u0010U\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bD\u0010R\"\u0014\u0010V\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bF\u0010R\"\u0014\u0010W\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bH\u0010R\"\u0014\u0010X\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bL\u0010R\"\u0014\u0010Y\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b%\u0010R\"\u0014\u0010Z\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b$\u0010R\"\u0014\u0010[\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b/\u0010R¨\u0006\\"}, d2 = {"Landroid/app/Activity;", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "clientBean", "Lkotlin/d1;", "J", "", "isOffline", "I", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "iotDeviceBean", "K", "", "S", "O", "R", "Q", "", "p", "s", "q", "r", "k", "j", "Landroid/content/Context;", "context", "n", "m", "M", "y", "B", "z", "Lcom/tplink/tpm5/component/smart/client/repository/bo/EnumIotCategoryType;", "A", "C", "F", "(Ljava/lang/Integer;)I", "h", "g", "E", "D", "", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumConnectionType;", "connectionTypes", "N", "L", "Lcom/tplink/tpm5/component/network/client/repository/bo/LinkedDeviceBean;", "linkedDeviceBean", "i", "x", "w", "v", "subCategory", "G", "resId", "Landroid/graphics/Bitmap;", "P", "block", "cameraBlock", "priority", "speedLimit", "o", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Integer;", "Landroid/util/Pair;", "l", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "b", "Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "c", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "d", "Lcom/tplink/tpm5/component/network/device/bean/DeviceInfoItem;", "e", "Lcom/tplink/apps/data/iot/onboarding/model/DeviceIotTssBean;", "a", "Lcom/tplink/tpm5/component/quicksetup/bean/DiscoveredDeviceAliasBean;", "f", "brand", "type", "model", "t", "H", "Ljava/lang/String;", "INTENT_CLIENT", "INTENT_CLIENT_MAC", "INTENT_IOT_DEVICE", "INTENT_DEVICE_TYPE", "INTENT_CLIENT_OWNER_ID", "INTENT_SPACE_ID", "INTENT_DEVICE_NAME", "INTENT_IOT_DEVICE_ENABLE", "INTENT_CLIENT_LIST_OFFLINE", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f79474a = "client";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f79475b = "client_mac";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f79476c = "iot_device";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f79477d = "device_type";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final String f79478e = "client_owner_id";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f79479f = "device_space_id";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f79480g = "device_device_name";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f79481h = "device_isolation_enable";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f79482i = "isOfflineMode";

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f79483a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f79484b;

        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45) */
        /* JADX WARNING: Can't wrap try/catch for region: R(35:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45) */
        /* JADX WARNING: Can't wrap try/catch for region: R(37:0|1|2|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0057 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x005f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0067 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x006f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x0077 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x007f */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r3 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r4 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r5 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r6 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                r6 = 6
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r7 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x003d }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                r7 = 7
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r8 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f79483a = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r8 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0057 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0057 }
                r0[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0057 }
            L_0x0057:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x005f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005f }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005f }
            L_0x005f:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0067 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0067 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0067 }
            L_0x0067:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x006f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x007f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x007f }
            L_0x007f:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                f79484b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.a.<clinit>():void");
        }
    }

    public static final int A(@Nullable EnumIotCategoryType enumIotCategoryType) {
        if (enumIotCategoryType == null) {
            return R.drawable.svg_network_list_light;
        }
        switch (a.f79484b[enumIotCategoryType.ordinal()]) {
            case 1:
                return R.drawable.svg_network_common_sensor;
            case 2:
                return R.drawable.svg_network_lock;
            case 3:
                return R.drawable.svg_network_occupancy_tag;
            case 4:
                return R.drawable.svg_network_switch_plug_outlet;
            case 5:
                return R.drawable.svg_network_thermostat;
            case 6:
                return R.drawable.svg_network_list_light_strip;
            default:
                return R.drawable.svg_network_list_light;
        }
    }

    @DrawableRes
    public static final int B(@Nullable IotClientBean iotClientBean) {
        com.tplink.apps.data.iot.client.model.EnumIotCategoryType category;
        if (iotClientBean == null || (category = iotClientBean.getCategory()) == null) {
            return R.drawable.svg_network_list_light_offline;
        }
        switch (a.f79483a[category.ordinal()]) {
            case 1:
                return R.drawable.svg_network_list_light_strip_offline;
            case 3:
                return R.drawable.svg_network_list_lock_offline;
            case 4:
                return R.drawable.svg_network_list_common_sensor_offline;
            case 5:
                return R.drawable.svg_network_list_occupancy_tag_offline;
            case 6:
                return (iotClientBean.getSubcategory().intValue() & 4) > 0 ? R.drawable.svg_network_list_smart_plug_offline : R.drawable.svg_network_list_smart_switch_offline;
            default:
                return R.drawable.svg_network_list_light_offline;
        }
    }

    @DrawableRes
    public static final int C(@Nullable EnumIotCategoryType enumIotCategoryType) {
        if (enumIotCategoryType == null) {
            return R.drawable.svg_network_list_light_offline;
        }
        switch (a.f79484b[enumIotCategoryType.ordinal()]) {
            case 1:
                return R.drawable.svg_network_list_common_sensor_offline;
            case 2:
                return R.drawable.svg_network_list_lock_offline;
            case 3:
                return R.drawable.svg_network_list_occupancy_tag_offline;
            case 4:
                return R.drawable.svg_network_list_smart_switch_offline;
            case 5:
                return R.drawable.svg_network_thermostat_offline;
            case 6:
                return R.drawable.svg_network_list_light_strip_offline;
            default:
                return R.drawable.svg_network_list_light_offline;
        }
    }

    public static final int D(int i10) {
        return i10 >= 3 ? R.drawable.svg_connection_plc_wifi_strong : i10 == 2 ? R.drawable.svg_connection_plc_wifi_medium : R.drawable.svg_connection_plc_wifi_weak;
    }

    public static final int E(int i10) {
        return i10 >= 3 ? R.drawable.svg_network_wifi_strong : i10 == 2 ? R.drawable.svg_network_wifi_medium : R.drawable.svg_network_wifi_weak;
    }

    @DrawableRes
    public static final int F(@Nullable Integer num) {
        if (num == null) {
            return R.drawable.svg_network_common_sensor;
        }
        if (G(num.intValue()) > 1) {
            if ((num.intValue() & 96) != 96) {
                return R.drawable.svg_network_common_sensor;
            }
        } else if ((num.intValue() & 2) > 0) {
            return R.drawable.svg_network_motion_sensor;
        } else {
            if ((num.intValue() & 4) > 0) {
                return R.drawable.svg_network_contact_sensor;
            }
            if ((num.intValue() & 8) > 0) {
                return R.drawable.svg_network_fire_sensor;
            }
            if ((num.intValue() & 16) > 0) {
                return R.drawable.svg_network_water_sensor;
            }
            if ((num.intValue() & 32) > 0) {
                return R.drawable.svg_network_smoke_sensor;
            }
            if ((num.intValue() & 64) <= 0) {
                return (num.intValue() & 256) > 0 ? R.drawable.svg_network_temperature_sensor : R.drawable.svg_network_common_sensor;
            }
        }
        return R.drawable.svg_network_cosmoke_sensor;
    }

    private static final int G(int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 9; i12++) {
            i11 += ((1 << i12) & i10) >> i12;
        }
        return i11;
    }

    private static final String H(String str) {
        if (str.length() == 0) {
            return "";
        }
        String obj = StringsKt__StringsKt.E5(u.i2(u.i2(u.i2(u.i2(u.i2(str, "Tapo", "", true), "Deco", "", true), "Archer", "", true), "Aginet", "", true), "TP-Link", "", true)).toString();
        int q32 = StringsKt__StringsKt.q3(obj, '(', 0, false, 6, (Object) null);
        if (q32 != -1) {
            obj = obj.substring(0, q32);
            f0.o(obj, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        int E3 = StringsKt__StringsKt.E3(obj, ' ', 0, false, 6, (Object) null);
        if (E3 == -1) {
            return obj;
        }
        String substring = obj.substring(0, E3);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final void I(@NotNull Activity activity, boolean z10) {
        f0.p(activity, "<this>");
        Intent intent = new Intent();
        intent.putExtra(f79482i, z10);
        intent.setClass(activity, ClientListActivity.class);
        activity.startActivity(intent);
    }

    public static final void J(@NotNull Activity activity, @Nullable ClientBean clientBean) {
        f0.p(activity, "<this>");
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        if (clientBean != null) {
            bundle.putSerializable("client", clientBean);
            bundle.putSerializable(f79475b, clientBean.getMac());
            intent.setClass(activity, ClientDetailActivity.class);
        }
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static final void K(@NotNull Activity activity, @Nullable IotClientBean iotClientBean) {
        Class cls;
        f0.p(activity, "<this>");
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        if (iotClientBean != null) {
            bundle.putSerializable("iot_device", iotClientBean);
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType category = iotClientBean.getCategory();
            if (category != null) {
                switch (a.f79483a[category.ordinal()]) {
                    case 1:
                        cls = SmartLightStripActivity.class;
                        break;
                    case 2:
                        cls = SmartLightActivity.class;
                        break;
                    case 3:
                        cls = SmartLockActivity.class;
                        break;
                    case 4:
                        cls = SmartSensorActivity.class;
                        break;
                    case 5:
                        cls = SmartOccupancyTagActivity.class;
                        break;
                    case 6:
                        cls = SmartSwitchActivity.class;
                        break;
                }
                intent.setClass(activity, cls);
            }
        }
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static final boolean L(@NotNull List<? extends EnumConnectionType> list) {
        f0.p(list, "connectionTypes");
        return list.contains(EnumConnectionType.BAND2_4) || list.contains(EnumConnectionType.BAND5_1) || list.contains(EnumConnectionType.BAND5_2) || list.contains(EnumConnectionType.BAND5) || list.contains(EnumConnectionType.BAND6) || list.contains(EnumConnectionType.BAND6_2) || list.contains(EnumConnectionType.BAND2_BAND5) || list.contains(EnumConnectionType.BAND2_BAND6) || list.contains(EnumConnectionType.BAND5_BAND6) || list.contains(EnumConnectionType.BAND2_BAND5_BAND6);
    }

    public static final boolean M(@NotNull ClientBean clientBean, @NotNull Context context) {
        f0.p(clientBean, "<this>");
        f0.p(context, "context");
        return clientBean.isUnknownClient(context.getString(R.string.unknown_client_name));
    }

    public static final boolean N(@NotNull List<? extends EnumConnectionType> list) {
        f0.p(list, "connectionTypes");
        return list.contains(EnumConnectionType.BAND2_4) || list.contains(EnumConnectionType.BAND5) || list.contains(EnumConnectionType.BAND5_1) || list.contains(EnumConnectionType.BAND5_2) || list.contains(EnumConnectionType.BAND6) || list.contains(EnumConnectionType.BAND6_2) || list.contains(EnumConnectionType.BAND2_BAND5) || list.contains(EnumConnectionType.BAND2_BAND6) || list.contains(EnumConnectionType.BAND5_BAND6) || list.contains(EnumConnectionType.BAND2_BAND5_BAND6);
    }

    public static final boolean O(@NotNull String str) {
        f0.p(str, "<this>");
        return f0.g("other", str) || !f0.g("Other", S(str));
    }

    @Nullable
    public static final Bitmap P(@NotNull Context context, @DrawableRes int i10) {
        Drawable drawable;
        f0.p(context, "<this>");
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), i10);
        if (!(decodeResource != null || (drawable = ContextCompat.getDrawable(context, i10)) == null || (decodeResource = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888)) == null)) {
            Canvas canvas = new Canvas(decodeResource);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
        }
        return decodeResource;
    }

    @NotNull
    public static final String Q(@Nullable ClientBean clientBean) {
        if (clientBean == null) {
            return "Other";
        }
        boolean z10 = false;
        if (clientBean.getCustomClientType() != null) {
            String customClientType = clientBean.getCustomClientType();
            f0.o(customClientType, "customClientType");
            if (customClientType.length() > 0) {
                String customClientType2 = clientBean.getCustomClientType();
                f0.o(customClientType2, "customClientType");
                return customClientType2;
            }
        }
        String clientType = clientBean.getClientType();
        if (clientType == null || clientType.length() == 0) {
            z10 = true;
        }
        if (z10) {
            return "Other";
        }
        String clientType2 = clientBean.getClientType();
        if (clientType2 != null) {
            switch (clientType2.hashCode()) {
                case -1109985830:
                    if (clientType2.equals("laptop")) {
                        return "Laptop";
                    }
                    break;
                case -881377690:
                    if (clientType2.equals("tablet")) {
                        return "Tablet";
                    }
                    break;
                case -542181465:
                    if (clientType2.equals("iot_device")) {
                        return "IoT Device";
                    }
                    break;
                case -314718182:
                    if (clientType2.equals("printer")) {
                        return "Printer";
                    }
                    break;
                case 3571:
                    if (clientType2.equals("pc")) {
                        return "Computer";
                    }
                    break;
                case 106069776:
                    if (clientType2.equals("other")) {
                        return "Other";
                    }
                    break;
                case 106642798:
                    if (clientType2.equals("phone")) {
                        return "Mobile";
                    }
                    break;
                case 500006792:
                    if (clientType2.equals("entertainment")) {
                        return "Audio & Video";
                    }
                    break;
            }
        }
        String clientType3 = clientBean.getClientType();
        f0.o(clientType3, "clientType");
        return clientType3;
    }

    @NotNull
    public static final String R(@Nullable String str) {
        if (str == null) {
            return "Other";
        }
        switch (str.hashCode()) {
            case -2026118662:
                return !str.equals("Laptop") ? "other" : "laptop";
            case -1984987966:
                return !str.equals("Mobile") ? "other" : "phone";
            case -1797510522:
                return !str.equals("Tablet") ? "other" : "tablet";
            case -898550409:
                return !str.equals("Audio & Video") ? "other" : "entertainment";
            case -534518981:
                return !str.equals("Computer") ? "other" : "pc";
            case 76517104:
                boolean equals = str.equals("Other");
                return "other";
            case 521637640:
                return !str.equals("IoT Device") ? "other" : "iot_device";
            case 1349935098:
                return !str.equals("Printer") ? "other" : "printer";
            default:
                return "other";
        }
    }

    @NotNull
    public static final String S(@Nullable String str) {
        if (str == null) {
            return "Other";
        }
        switch (str.hashCode()) {
            case -1109985830:
                return !str.equals("laptop") ? "Other" : "Laptop";
            case -881377690:
                return !str.equals("tablet") ? "Other" : "Tablet";
            case -542181465:
                return !str.equals("iot_device") ? "Other" : "IoT Device";
            case -314718182:
                return !str.equals("printer") ? "Other" : "Printer";
            case 3571:
                return !str.equals("pc") ? "Other" : "Computer";
            case 106069776:
                boolean equals = str.equals("other");
                return "Other";
            case 106642798:
                return !str.equals("phone") ? "Other" : "Mobile";
            case 500006792:
                return !str.equals("entertainment") ? "Other" : "Audio & Video";
            default:
                return "Other";
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r0 = H(r0);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.data.tss.model.TssResourceBean a(@org.jetbrains.annotations.NotNull com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = r10.getDeviceModel()
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0016
            java.lang.String r0 = H(r0)
            if (r0 != 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r5 = r0
            goto L_0x0017
        L_0x0016:
            r5 = r1
        L_0x0017:
            com.tplink.apps.data.tss.model.TssResourceBean r0 = new com.tplink.apps.data.tss.model.TssResourceBean
            java.lang.String r3 = "Tapo"
            java.lang.String r2 = r10.getDeviceType()
            if (r2 != 0) goto L_0x0023
            r4 = r1
            goto L_0x0024
        L_0x0023:
            r4 = r2
        L_0x0024:
            java.lang.String r2 = r10.getDeviceHwVer()
            if (r2 != 0) goto L_0x002c
            r6 = r1
            goto L_0x002d
        L_0x002c:
            r6 = r2
        L_0x002d:
            java.lang.String r2 = r10.getCountryCode()
            if (r2 != 0) goto L_0x0035
            r7 = r1
            goto L_0x0036
        L_0x0035:
            r7 = r2
        L_0x0036:
            java.lang.String r8 = ""
            java.lang.String r1 = "Tapo"
            java.lang.String r10 = r10.getDeviceType()
            int r9 = t(r1, r10, r5)
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.a(com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean):com.tplink.apps.data.tss.model.TssResourceBean");
    }

    @NotNull
    public static final TssResourceBean b(@NotNull TssDeviceBean tssDeviceBean) {
        f0.p(tssDeviceBean, "<this>");
        return new TssResourceBean(tssDeviceBean.getBrandType(), tssDeviceBean.getDeviceType(), tssDeviceBean.getDeviceModel(), tssDeviceBean.getDeviceHwVer(), tssDeviceBean.getCountryCode(), tssDeviceBean.getShellColor(), u(tssDeviceBean.getBrandType(), tssDeviceBean.getDeviceType(), (String) null, 4, (Object) null));
    }

    @NotNull
    public static final TssResourceBean c(@NotNull TssNetworkBean tssNetworkBean) {
        f0.p(tssNetworkBean, "<this>");
        return new TssResourceBean(tssNetworkBean.getBrandType(), tssNetworkBean.getDeviceType(), tssNetworkBean.getDeviceModel(), tssNetworkBean.getDeviceHwVer(), tssNetworkBean.getCountryCode(), (String) null, u(tssNetworkBean.getBrandType(), tssNetworkBean.getDeviceType(), (String) null, 4, (Object) null), 32, (u) null);
    }

    @NotNull
    public static final TssResourceBean d(@NotNull GenericDevice genericDevice) {
        f0.p(genericDevice, "<this>");
        String deviceType = genericDevice.getDeviceType();
        String str = deviceType == null ? "" : deviceType;
        String brandType = TssDeviceType.Companion.a(str).getBrandType();
        String H = H(genericDevice.getDeviceModel());
        String hardwareVersion = genericDevice.getHardwareVersion();
        String str2 = hardwareVersion == null ? "" : hardwareVersion;
        String d10 = ld.b.d(genericDevice);
        return new TssResourceBean(brandType, str, H, str2, "", d10 == null ? "" : d10, t(brandType, str, H));
    }

    @NotNull
    public static final TssResourceBean e(@NotNull DeviceInfoItem deviceInfoItem) {
        f0.p(deviceInfoItem, "<this>");
        if (deviceInfoItem.getDevice() == null) {
            return new TssResourceBean("", "", "", (String) null, (String) null, (String) null, R.mipmap.ic_device_router, 56, (u) null);
        }
        GenericDevice device = deviceInfoItem.getDevice();
        f0.o(device, "this.device");
        return d(device);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r0 = H(r0);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.data.tss.model.TssResourceBean f(@org.jetbrains.annotations.NotNull com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = r10.getDeviceModel()
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0016
            java.lang.String r0 = H(r0)
            if (r0 != 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r5 = r0
            goto L_0x0017
        L_0x0016:
            r5 = r1
        L_0x0017:
            com.tplink.apps.data.tss.model.TssResourceBean r0 = new com.tplink.apps.data.tss.model.TssResourceBean
            java.lang.String r2 = r10.getBrandType()
            if (r2 != 0) goto L_0x0021
            r3 = r1
            goto L_0x0022
        L_0x0021:
            r3 = r2
        L_0x0022:
            java.lang.String r4 = ""
            java.lang.String r6 = ""
            java.lang.String r2 = r10.getCountryCode()
            if (r2 != 0) goto L_0x002e
            r7 = r1
            goto L_0x002f
        L_0x002e:
            r7 = r2
        L_0x002f:
            java.lang.String r2 = r10.getDeviceColor()
            if (r2 != 0) goto L_0x0037
            r8 = r1
            goto L_0x0038
        L_0x0037:
            r8 = r2
        L_0x0038:
            java.lang.String r10 = r10.getBrandType()
            int r9 = t(r10, r1, r5)
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.f(com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean):com.tplink.apps.data.tss.model.TssResourceBean");
    }

    @DrawableRes
    public static final int g(@Nullable String str) {
        if (str == null) {
            return R.drawable.svg_fing_client_other;
        }
        switch (str.hashCode()) {
            case -1984987966:
                return !str.equals("Mobile") ? R.drawable.svg_fing_client_other : R.drawable.svg_fing_client_mobile;
            case -1922936957:
                boolean equals = str.equals("Others");
                return R.drawable.svg_fing_client_other;
            case -1821959325:
                return !str.equals("Server") ? R.drawable.svg_fing_client_other : R.drawable.svg_server;
            case -920488205:
                return !str.equals("Engineering") ? R.drawable.svg_fing_client_other : R.drawable.svg_engineering;
            case -898550409:
                return !str.equals("Audio & Video") ? R.drawable.svg_fing_client_other : R.drawable.svg_audio_video;
            case -786828786:
                return !str.equals("Network") ? R.drawable.svg_fing_client_other : R.drawable.svg_network;
            case 128111894:
                return !str.equals("Smart Home") ? R.drawable.svg_fing_client_other : R.drawable.svg_smart_home;
            case 1318609431:
                return !str.equals("Home & Office") ? R.drawable.svg_fing_client_other : R.drawable.svg_home_office;
            default:
                return R.drawable.svg_fing_client_other;
        }
    }

    @ColorRes
    public static final int h(@Nullable String str) {
        if (str == null) {
            return R.color.report_device_orange;
        }
        switch (str.hashCode()) {
            case -1984987966:
                return !str.equals("Mobile") ? R.color.report_device_orange : R.color.report_device_teal_4ed4ec;
            case -1922936957:
                boolean equals = str.equals("Others");
                return R.color.report_device_orange;
            case -1821959325:
                return !str.equals("Server") ? R.color.report_device_orange : R.color.report_device_olivine;
            case -920488205:
                return !str.equals("Engineering") ? R.color.report_device_orange : R.color.report_device_purple_5a74ed;
            case -898550409:
                return !str.equals("Audio & Video") ? R.color.report_device_orange : R.color.report_device_purple;
            case -786828786:
                return !str.equals("Network") ? R.color.report_device_orange : R.color.report_device_teal_4dcbb3;
            case 128111894:
                return !str.equals("Smart Home") ? R.color.report_device_orange : R.color.report_device_yellow;
            case 1318609431:
                return !str.equals("Home & Office") ? R.color.report_device_orange : R.color.report_device_blue;
            default:
                return R.color.report_device_orange;
        }
    }

    @Nullable
    public static final String i(@NotNull Context context, @Nullable LinkedDeviceBean linkedDeviceBean) {
        List<EnumConnectionType> connectionType;
        int i10;
        f0.p(context, "<this>");
        if (!(linkedDeviceBean == null || (connectionType = linkedDeviceBean.getConnectionType()) == null)) {
            if (L(connectionType)) {
                StringBuilder sb2 = new StringBuilder();
                if (connectionType.contains(EnumConnectionType.BAND2_4)) {
                    sb2.append(context.getString(R.string.wireless_band_2_4));
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                }
                if (connectionType.contains(EnumConnectionType.BAND5) || connectionType.contains(EnumConnectionType.BAND5_1) || connectionType.contains(EnumConnectionType.BAND5_2)) {
                    sb2.append(context.getString(R.string.wireless_band_5));
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                }
                if (connectionType.contains(EnumConnectionType.BAND6) || connectionType.contains(EnumConnectionType.BAND6_2)) {
                    sb2.append(context.getString(R.string.wireless_band_6));
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                }
                if (connectionType.contains(EnumConnectionType.BAND2_BAND5)) {
                    sb2.append(context.getString(R.string.wireless_band_2_5));
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                }
                if (connectionType.contains(EnumConnectionType.BAND2_BAND6)) {
                    sb2.append(context.getString(R.string.wireless_band_2_6));
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                }
                if (connectionType.contains(EnumConnectionType.BAND5_BAND6)) {
                    sb2.append(context.getString(R.string.wireless_band_5_6));
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                }
                if (connectionType.contains(EnumConnectionType.BAND2_BAND5_BAND6)) {
                    sb2.append(context.getString(R.string.wireless_band_2_5_6));
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                }
                sb2.deleteCharAt(sb2.lastIndexOf(com.tplink.tpm5.component.more.wan.b.K));
                return sb2.toString();
            }
            if (connectionType.contains(EnumConnectionType.WIRED)) {
                i10 = R.string.sub_page_iot_detail_connect_type_wired;
            } else if (connectionType.contains(EnumConnectionType.ZIGBEE)) {
                i10 = R.string.sub_page_iot_detail_connect_type_zigbee;
            } else if (connectionType.contains(EnumConnectionType.BLUETOOTH)) {
                i10 = R.string.sub_page_iot_detail_connect_type_bluetooth;
            }
            return context.getString(i10);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0074, code lost:
        r10 = r10.equals(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_other_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_printer_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_smart_light_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_computer_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_iot_device_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_audio_video_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_tablet_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_mobile_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_laptop_offline;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int j(@org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            r0 = 2131233439(0x7f080a9f, float:1.8083016E38)
            if (r10 != 0) goto L_0x0006
            return r0
        L_0x0006:
            int r1 = r10.hashCode()
            r2 = 2131233451(0x7f080aab, float:1.808304E38)
            r3 = 2131233477(0x7f080ac5, float:1.8083093E38)
            r4 = 2131233383(0x7f080a67, float:1.8082902E38)
            r5 = 2131233371(0x7f080a5b, float:1.8082878E38)
            r6 = 2131233499(0x7f080adb, float:1.8083137E38)
            r7 = 2131233427(0x7f080a93, float:1.8082991E38)
            r8 = 2131233421(0x7f080a8d, float:1.808298E38)
            r9 = 2131233415(0x7f080a87, float:1.8082967E38)
            switch(r1) {
                case -2097110800: goto L_0x04ff;
                case -2043901033: goto L_0x04f2;
                case -2026118662: goto L_0x04e7;
                case -1984987966: goto L_0x04dc;
                case -1922936957: goto L_0x04d8;
                case -1880328929: goto L_0x04cb;
                case -1841265815: goto L_0x04be;
                case -1822081062: goto L_0x04b1;
                case -1821959325: goto L_0x04a2;
                case -1805606060: goto L_0x0493;
                case -1797510522: goto L_0x0486;
                case -1664073796: goto L_0x0477;
                case -1575154245: goto L_0x0468;
                case -1493126020: goto L_0x0459;
                case -1488541911: goto L_0x044a;
                case -1476848624: goto L_0x043b;
                case -1430216925: goto L_0x042c;
                case -1396664783: goto L_0x041d;
                case -1365917577: goto L_0x040e;
                case -1323563060: goto L_0x03ff;
                case -1109985830: goto L_0x03f5;
                case -1073207300: goto L_0x03e6;
                case -1065174247: goto L_0x03d7;
                case -1021828605: goto L_0x03c8;
                case -920488205: goto L_0x03b9;
                case -898550409: goto L_0x03ac;
                case -881377690: goto L_0x03a2;
                case -861455800: goto L_0x0393;
                case -786828786: goto L_0x0384;
                case -762854306: goto L_0x0375;
                case -752358691: goto L_0x0366;
                case -719352354: goto L_0x0357;
                case -665468551: goto L_0x0348;
                case -637967541: goto L_0x0339;
                case -542181465: goto L_0x032c;
                case -534518981: goto L_0x031f;
                case -498081504: goto L_0x0310;
                case -454728027: goto L_0x0301;
                case -319988801: goto L_0x02f4;
                case -319172046: goto L_0x02e5;
                case -314718182: goto L_0x02d8;
                case -310056072: goto L_0x02c9;
                case -251616362: goto L_0x02ba;
                case -163747692: goto L_0x02ab;
                case -119588439: goto L_0x029c;
                case 3571: goto L_0x0292;
                case 67508: goto L_0x0283;
                case 70397: goto L_0x0274;
                case 77056: goto L_0x0265;
                case 77351: goto L_0x0256;
                case 79412: goto L_0x0247;
                case 84286: goto L_0x0238;
                case 84324: goto L_0x0229;
                case 85204: goto L_0x021a;
                case 63343153: goto L_0x020b;
                case 65203182: goto L_0x01fc;
                case 73417974: goto L_0x01f2;
                case 74517258: goto L_0x01e3;
                case 76517104: goto L_0x01df;
                case 78717915: goto L_0x01d0;
                case 79133258: goto L_0x01c1;
                case 79698218: goto L_0x01b2;
                case 106069776: goto L_0x01ae;
                case 106642798: goto L_0x01a4;
                case 128111894: goto L_0x019a;
                case 128230754: goto L_0x018b;
                case 128347589: goto L_0x017c;
                case 191800830: goto L_0x016d;
                case 283490179: goto L_0x015e;
                case 391403567: goto L_0x014f;
                case 424864027: goto L_0x0140;
                case 500006792: goto L_0x0136;
                case 512700691: goto L_0x0127;
                case 521637640: goto L_0x011d;
                case 675714098: goto L_0x010e;
                case 675804968: goto L_0x00ff;
                case 817315272: goto L_0x00f0;
                case 1002785310: goto L_0x00e1;
                case 1109137052: goto L_0x00d2;
                case 1266816465: goto L_0x00c3;
                case 1286046962: goto L_0x00b4;
                case 1318609431: goto L_0x00a5;
                case 1349935098: goto L_0x009b;
                case 1379812394: goto L_0x0098;
                case 1423700168: goto L_0x0089;
                case 1475534372: goto L_0x007a;
                case 1584505271: goto L_0x0072;
                case 1650176277: goto L_0x0063;
                case 1861618083: goto L_0x0054;
                case 1936706219: goto L_0x0045;
                case 2002735594: goto L_0x0036;
                case 2125743943: goto L_0x0027;
                default: goto L_0x0025;
            }
        L_0x0025:
            goto L_0x050b
        L_0x0027:
            java.lang.String r1 = "Garage"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0031
            goto L_0x050b
        L_0x0031:
            r0 = 2131233405(0x7f080a7d, float:1.8082947E38)
            goto L_0x050b
        L_0x0036:
            java.lang.String r1 = "Power System"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0040
            goto L_0x050b
        L_0x0040:
            r0 = 2131233449(0x7f080aa9, float:1.8083036E38)
            goto L_0x050b
        L_0x0045:
            java.lang.String r1 = "Audio Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x004f
            goto L_0x050b
        L_0x004f:
            r0 = 2131233369(0x7f080a59, float:1.8082874E38)
            goto L_0x050b
        L_0x0054:
            java.lang.String r1 = "Touch Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x005e
            goto L_0x050b
        L_0x005e:
            r0 = 2131233505(0x7f080ae1, float:1.808315E38)
            goto L_0x050b
        L_0x0063:
            java.lang.String r1 = "IP Phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x006d
            goto L_0x050b
        L_0x006d:
            r0 = 2131233419(0x7f080a8b, float:1.8082975E38)
            goto L_0x050b
        L_0x0072:
            java.lang.String r1 = "Generic"
        L_0x0074:
            boolean r10 = r10.equals(r1)
            goto L_0x050b
        L_0x007a:
            java.lang.String r1 = "Gateway"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0084
            goto L_0x050b
        L_0x0084:
            r0 = 2131233407(0x7f080a7f, float:1.808295E38)
            goto L_0x050b
        L_0x0089:
            java.lang.String r1 = "Weather Station"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0093
            goto L_0x050b
        L_0x0093:
            r0 = 2131233519(0x7f080aef, float:1.8083178E38)
            goto L_0x050b
        L_0x0098:
            java.lang.String r1 = "Unknown"
            goto L_0x0074
        L_0x009b:
            java.lang.String r1 = "Printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x00a5:
            java.lang.String r1 = "Home & Office"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00af
            goto L_0x050b
        L_0x00af:
            r0 = 2131233411(0x7f080a83, float:1.8082959E38)
            goto L_0x050b
        L_0x00b4:
            java.lang.String r1 = "Air Conditioner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00be
            goto L_0x050b
        L_0x00be:
            r0 = 2131233365(0x7f080a55, float:1.8082865E38)
            goto L_0x050b
        L_0x00c3:
            java.lang.String r1 = "Doorbell"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00cd
            goto L_0x050b
        L_0x00cd:
            r0 = 2131233391(0x7f080a6f, float:1.8082918E38)
            goto L_0x050b
        L_0x00d2:
            java.lang.String r1 = "Projector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00dc
            goto L_0x050b
        L_0x00dc:
            r0 = 2131233453(0x7f080aad, float:1.8083044E38)
            goto L_0x050b
        L_0x00e1:
            java.lang.String r1 = "Barcode Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00eb
            goto L_0x050b
        L_0x00eb:
            r0 = 2131233375(0x7f080a5f, float:1.8082886E38)
            goto L_0x050b
        L_0x00f0:
            java.lang.String r1 = "Fitness"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00fa
            goto L_0x050b
        L_0x00fa:
            r0 = 2131233401(0x7f080a79, float:1.8082938E38)
            goto L_0x050b
        L_0x00ff:
            java.lang.String r1 = "Cable Box"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0109
            goto L_0x050b
        L_0x0109:
            r0 = 2131233377(0x7f080a61, float:1.808289E38)
            goto L_0x050b
        L_0x010e:
            java.lang.String r1 = "Television"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0118
            goto L_0x050b
        L_0x0118:
            r0 = 2131233501(0x7f080add, float:1.8083141E38)
            goto L_0x050b
        L_0x011d:
            java.lang.String r1 = "IoT Device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0127:
            java.lang.String r1 = "Photo Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0131
            goto L_0x050b
        L_0x0131:
            r0 = 2131233443(0x7f080aa3, float:1.8083024E38)
            goto L_0x050b
        L_0x0136:
            java.lang.String r1 = "entertainment"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x0140:
            java.lang.String r1 = "Satellite"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x014a
            goto L_0x050b
        L_0x014a:
            r0 = 2131233463(0x7f080ab7, float:1.8083064E38)
            goto L_0x050b
        L_0x014f:
            java.lang.String r1 = "Voice Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0159
            goto L_0x050b
        L_0x0159:
            r0 = 2131233511(0x7f080ae7, float:1.8083162E38)
            goto L_0x050b
        L_0x015e:
            java.lang.String r1 = "Remote Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0168
            goto L_0x050b
        L_0x0168:
            r0 = 2131233457(0x7f080ab1, float:1.8083052E38)
            goto L_0x050b
        L_0x016d:
            java.lang.String r1 = "Industry"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0177
            goto L_0x050b
        L_0x0177:
            r0 = 2131233413(0x7f080a85, float:1.8082963E38)
            goto L_0x050b
        L_0x017c:
            java.lang.String r1 = "Smart Plug"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0186
            goto L_0x050b
        L_0x0186:
            r0 = 2131233483(0x7f080acb, float:1.8083105E38)
            goto L_0x050b
        L_0x018b:
            java.lang.String r1 = "Smart Lock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0195
            goto L_0x050b
        L_0x0195:
            r0 = 2131233479(0x7f080ac7, float:1.8083097E38)
            goto L_0x050b
        L_0x019a:
            java.lang.String r1 = "Smart Home"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x01a4:
            java.lang.String r1 = "phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x01ae:
            java.lang.String r1 = "other"
            goto L_0x0074
        L_0x01b2:
            java.lang.String r1 = "Scale"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01bc
            goto L_0x050b
        L_0x01bc:
            r0 = 2131233465(0x7f080ab9, float:1.8083068E38)
            goto L_0x050b
        L_0x01c1:
            java.lang.String r1 = "Robot"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01cb
            goto L_0x050b
        L_0x01cb:
            r0 = 2131233459(0x7f080ab3, float:1.8083056E38)
            goto L_0x050b
        L_0x01d0:
            java.lang.String r1 = "Radio"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01da
            goto L_0x050b
        L_0x01da:
            r0 = 2131233455(0x7f080aaf, float:1.8083048E38)
            goto L_0x050b
        L_0x01df:
            java.lang.String r1 = "Other"
            goto L_0x0074
        L_0x01e3:
            java.lang.String r1 = "Modem"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01ed
            goto L_0x050b
        L_0x01ed:
            r0 = 2131233429(0x7f080a95, float:1.8082995E38)
            goto L_0x050b
        L_0x01f2:
            java.lang.String r1 = "Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x01fc:
            java.lang.String r1 = "Clock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0206
            goto L_0x050b
        L_0x0206:
            r0 = 2131233381(0x7f080a65, float:1.8082898E38)
            goto L_0x050b
        L_0x020b:
            java.lang.String r1 = "Alarm"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0215
            goto L_0x050b
        L_0x0215:
            r0 = 2131233367(0x7f080a57, float:1.808287E38)
            goto L_0x050b
        L_0x021a:
            java.lang.String r1 = "VPN"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0224
            goto L_0x050b
        L_0x0224:
            r0 = 2131233513(0x7f080ae9, float:1.8083166E38)
            goto L_0x050b
        L_0x0229:
            java.lang.String r1 = "USB"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0233
            goto L_0x050b
        L_0x0233:
            r0 = 2131233509(0x7f080ae5, float:1.8083158E38)
            goto L_0x050b
        L_0x0238:
            java.lang.String r1 = "Toy"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0242
            goto L_0x050b
        L_0x0242:
            r0 = 2131233507(0x7f080ae3, float:1.8083153E38)
            goto L_0x050b
        L_0x0247:
            java.lang.String r1 = "POS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0251
            goto L_0x050b
        L_0x0251:
            r0 = 2131233447(0x7f080aa7, float:1.8083032E38)
            goto L_0x050b
        L_0x0256:
            java.lang.String r1 = "Mic"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0260
            goto L_0x050b
        L_0x0260:
            r0 = 2131233425(0x7f080a91, float:1.8082987E38)
            goto L_0x050b
        L_0x0265:
            java.lang.String r1 = "NAS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x026f
            goto L_0x050b
        L_0x026f:
            r0 = 2131233435(0x7f080a9b, float:1.8083007E38)
            goto L_0x050b
        L_0x0274:
            java.lang.String r1 = "Fax"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x027e
            goto L_0x050b
        L_0x027e:
            r0 = 2131233397(0x7f080a75, float:1.808293E38)
            goto L_0x050b
        L_0x0283:
            java.lang.String r1 = "Car"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x028d
            goto L_0x050b
        L_0x028d:
            r0 = 2131233379(0x7f080a63, float:1.8082894E38)
            goto L_0x050b
        L_0x0292:
            java.lang.String r1 = "pc"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x029c:
            java.lang.String r1 = "Wi-Fi Extender"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02a6
            goto L_0x050b
        L_0x02a6:
            r0 = 2131233521(0x7f080af1, float:1.8083182E38)
            goto L_0x050b
        L_0x02ab:
            java.lang.String r1 = "Photo Display"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02b5
            goto L_0x050b
        L_0x02b5:
            r0 = 2131233445(0x7f080aa5, float:1.8083028E38)
            goto L_0x050b
        L_0x02ba:
            java.lang.String r1 = "Health Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02c4
            goto L_0x050b
        L_0x02c4:
            r0 = 2131233409(0x7f080a81, float:1.8082955E38)
            goto L_0x050b
        L_0x02c9:
            java.lang.String r1 = "Smart Watch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02d3
            goto L_0x050b
        L_0x02d3:
            r0 = 2131233487(0x7f080acf, float:1.8083113E38)
            goto L_0x050b
        L_0x02d8:
            java.lang.String r1 = "printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x02e2:
            r0 = r2
            goto L_0x050b
        L_0x02e5:
            java.lang.String r1 = "Smart Meter"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02ef
            goto L_0x050b
        L_0x02ef:
            r0 = 2131233481(0x7f080ac9, float:1.80831E38)
            goto L_0x050b
        L_0x02f4:
            java.lang.String r1 = "Smart Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x02fe:
            r0 = r3
            goto L_0x050b
        L_0x0301:
            java.lang.String r1 = "Solar Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x030b
            goto L_0x050b
        L_0x030b:
            r0 = 2131233491(0x7f080ad3, float:1.808312E38)
            goto L_0x050b
        L_0x0310:
            java.lang.String r1 = "Firewall"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x031a
            goto L_0x050b
        L_0x031a:
            r0 = 2131233399(0x7f080a77, float:1.8082934E38)
            goto L_0x050b
        L_0x031f:
            java.lang.String r1 = "Computer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x0329:
            r0 = r4
            goto L_0x050b
        L_0x032c:
            java.lang.String r1 = "iot_device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0336:
            r0 = r9
            goto L_0x050b
        L_0x0339:
            java.lang.String r1 = "e-Reader"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0343
            goto L_0x050b
        L_0x0343:
            r0 = 2131233393(0x7f080a71, float:1.8082922E38)
            goto L_0x050b
        L_0x0348:
            java.lang.String r1 = "Wearable"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0352
            goto L_0x050b
        L_0x0352:
            r0 = 2131233517(0x7f080aed, float:1.8083174E38)
            goto L_0x050b
        L_0x0357:
            java.lang.String r1 = "Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0361
            goto L_0x050b
        L_0x0361:
            r0 = 2131233467(0x7f080abb, float:1.8083072E38)
            goto L_0x050b
        L_0x0366:
            java.lang.String r1 = "Media Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0370
            goto L_0x050b
        L_0x0370:
            r0 = 2131233423(0x7f080a8f, float:1.8082983E38)
            goto L_0x050b
        L_0x0375:
            java.lang.String r1 = "IP Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x037f
            goto L_0x050b
        L_0x037f:
            r0 = 2131233417(0x7f080a89, float:1.808297E38)
            goto L_0x050b
        L_0x0384:
            java.lang.String r1 = "Network"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x038e
            goto L_0x050b
        L_0x038e:
            r0 = 2131233437(0x7f080a9d, float:1.8083011E38)
            goto L_0x050b
        L_0x0393:
            java.lang.String r1 = "Sprinkler"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x039d
            goto L_0x050b
        L_0x039d:
            r0 = 2131233493(0x7f080ad5, float:1.8083125E38)
            goto L_0x050b
        L_0x03a2:
            java.lang.String r1 = "tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x03ac:
            java.lang.String r1 = "Audio & Video"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x03b6:
            r0 = r5
            goto L_0x050b
        L_0x03b9:
            java.lang.String r1 = "Engineering"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03c3
            goto L_0x050b
        L_0x03c3:
            r0 = 2131233395(0x7f080a73, float:1.8082926E38)
            goto L_0x050b
        L_0x03c8:
            java.lang.String r1 = "Smart Washer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03d2
            goto L_0x050b
        L_0x03d2:
            r0 = 2131233485(0x7f080acd, float:1.8083109E38)
            goto L_0x050b
        L_0x03d7:
            java.lang.String r1 = "Pet Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03e1
            goto L_0x050b
        L_0x03e1:
            r0 = 2131233441(0x7f080aa1, float:1.808302E38)
            goto L_0x050b
        L_0x03e6:
            java.lang.String r1 = "Desktop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03f0
            goto L_0x050b
        L_0x03f0:
            r0 = 2131233387(0x7f080a6b, float:1.808291E38)
            goto L_0x050b
        L_0x03f5:
            java.lang.String r1 = "laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x03ff:
            java.lang.String r1 = "Disc Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0409
            goto L_0x050b
        L_0x0409:
            r0 = 2131233389(0x7f080a6d, float:1.8082914E38)
            goto L_0x050b
        L_0x040e:
            java.lang.String r1 = "Thermostat"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0418
            goto L_0x050b
        L_0x0418:
            r0 = 2131233503(0x7f080adf, float:1.8083145E38)
            goto L_0x050b
        L_0x041d:
            java.lang.String r1 = "MP3 Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0427
            goto L_0x050b
        L_0x0427:
            r0 = 2131233433(0x7f080a99, float:1.8083003E38)
            goto L_0x050b
        L_0x042c:
            java.lang.String r1 = "Water Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0436
            goto L_0x050b
        L_0x0436:
            r0 = 2131233515(0x7f080aeb, float:1.808317E38)
            goto L_0x050b
        L_0x043b:
            java.lang.String r1 = "Baby Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0445
            goto L_0x050b
        L_0x0445:
            r0 = 2131233373(0x7f080a5d, float:1.8082882E38)
            goto L_0x050b
        L_0x044a:
            java.lang.String r1 = "Game Console"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0454
            goto L_0x050b
        L_0x0454:
            r0 = 2131233403(0x7f080a7b, float:1.8082943E38)
            goto L_0x050b
        L_0x0459:
            java.lang.String r1 = "Smart Fridge"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0463
            goto L_0x050b
        L_0x0463:
            r0 = 2131233475(0x7f080ac3, float:1.8083089E38)
            goto L_0x050b
        L_0x0468:
            java.lang.String r1 = "Streaming Dongle"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0472
            goto L_0x050b
        L_0x0472:
            r0 = 2131233495(0x7f080ad7, float:1.808313E38)
            goto L_0x050b
        L_0x0477:
            java.lang.String r1 = "Controller"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0481
            goto L_0x050b
        L_0x0481:
            r0 = 2131233385(0x7f080a69, float:1.8082906E38)
            goto L_0x050b
        L_0x0486:
            java.lang.String r1 = "Tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x0490:
            r0 = r6
            goto L_0x050b
        L_0x0493:
            java.lang.String r1 = "Switch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x049d
            goto L_0x050b
        L_0x049d:
            r0 = 2131233497(0x7f080ad9, float:1.8083133E38)
            goto L_0x050b
        L_0x04a2:
            java.lang.String r1 = "Server"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ac
            goto L_0x050b
        L_0x04ac:
            r0 = 2131233471(0x7f080abf, float:1.808308E38)
            goto L_0x050b
        L_0x04b1:
            java.lang.String r1 = "Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ba
            goto L_0x050b
        L_0x04ba:
            r0 = 2131233469(0x7f080abd, float:1.8083076E38)
            goto L_0x050b
        L_0x04be:
            java.lang.String r1 = "Router"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04c7
            goto L_0x050b
        L_0x04c7:
            r0 = 2131233461(0x7f080ab5, float:1.808306E38)
            goto L_0x050b
        L_0x04cb:
            java.lang.String r1 = "Smart Cleaner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04d4
            goto L_0x050b
        L_0x04d4:
            r0 = 2131233473(0x7f080ac1, float:1.8083084E38)
            goto L_0x050b
        L_0x04d8:
            java.lang.String r1 = "Others"
            goto L_0x0074
        L_0x04dc:
            java.lang.String r1 = "Mobile"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x04e5:
            r0 = r7
            goto L_0x050b
        L_0x04e7:
            java.lang.String r1 = "Laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x04f0:
            r0 = r8
            goto L_0x050b
        L_0x04f2:
            java.lang.String r1 = "Smoke Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04fb
            goto L_0x050b
        L_0x04fb:
            r0 = 2131233489(0x7f080ad1, float:1.8083117E38)
            goto L_0x050b
        L_0x04ff:
            java.lang.String r1 = "Motion Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0508
            goto L_0x050b
        L_0x0508:
            r0 = 2131233431(0x7f080a97, float:1.8083E38)
        L_0x050b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.j(java.lang.String):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0074, code lost:
        r10 = r10.equals(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_other;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_printer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_smart_light;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_computer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_iot_device;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_audio_video;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_tablet;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_mobile;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_detail_laptop;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int k(@org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            r0 = 2131233438(0x7f080a9e, float:1.8083014E38)
            if (r10 != 0) goto L_0x0006
            return r0
        L_0x0006:
            int r1 = r10.hashCode()
            r2 = 2131233450(0x7f080aaa, float:1.8083038E38)
            r3 = 2131233476(0x7f080ac4, float:1.808309E38)
            r4 = 2131233382(0x7f080a66, float:1.80829E38)
            r5 = 2131233370(0x7f080a5a, float:1.8082876E38)
            r6 = 2131233498(0x7f080ada, float:1.8083135E38)
            r7 = 2131233426(0x7f080a92, float:1.808299E38)
            r8 = 2131233420(0x7f080a8c, float:1.8082977E38)
            r9 = 2131233414(0x7f080a86, float:1.8082965E38)
            switch(r1) {
                case -2097110800: goto L_0x04ff;
                case -2043901033: goto L_0x04f2;
                case -2026118662: goto L_0x04e7;
                case -1984987966: goto L_0x04dc;
                case -1922936957: goto L_0x04d8;
                case -1880328929: goto L_0x04cb;
                case -1841265815: goto L_0x04be;
                case -1822081062: goto L_0x04b1;
                case -1821959325: goto L_0x04a2;
                case -1805606060: goto L_0x0493;
                case -1797510522: goto L_0x0486;
                case -1664073796: goto L_0x0477;
                case -1575154245: goto L_0x0468;
                case -1493126020: goto L_0x0459;
                case -1488541911: goto L_0x044a;
                case -1476848624: goto L_0x043b;
                case -1430216925: goto L_0x042c;
                case -1396664783: goto L_0x041d;
                case -1365917577: goto L_0x040e;
                case -1323563060: goto L_0x03ff;
                case -1109985830: goto L_0x03f5;
                case -1073207300: goto L_0x03e6;
                case -1065174247: goto L_0x03d7;
                case -1021828605: goto L_0x03c8;
                case -920488205: goto L_0x03b9;
                case -898550409: goto L_0x03ac;
                case -881377690: goto L_0x03a2;
                case -861455800: goto L_0x0393;
                case -786828786: goto L_0x0384;
                case -762854306: goto L_0x0375;
                case -752358691: goto L_0x0366;
                case -719352354: goto L_0x0357;
                case -665468551: goto L_0x0348;
                case -637967541: goto L_0x0339;
                case -542181465: goto L_0x032c;
                case -534518981: goto L_0x031f;
                case -498081504: goto L_0x0310;
                case -454728027: goto L_0x0301;
                case -319988801: goto L_0x02f4;
                case -319172046: goto L_0x02e5;
                case -314718182: goto L_0x02d8;
                case -310056072: goto L_0x02c9;
                case -251616362: goto L_0x02ba;
                case -163747692: goto L_0x02ab;
                case -119588439: goto L_0x029c;
                case 3571: goto L_0x0292;
                case 67508: goto L_0x0283;
                case 70397: goto L_0x0274;
                case 77056: goto L_0x0265;
                case 77351: goto L_0x0256;
                case 79412: goto L_0x0247;
                case 84286: goto L_0x0238;
                case 84324: goto L_0x0229;
                case 85204: goto L_0x021a;
                case 63343153: goto L_0x020b;
                case 65203182: goto L_0x01fc;
                case 73417974: goto L_0x01f2;
                case 74517258: goto L_0x01e3;
                case 76517104: goto L_0x01df;
                case 78717915: goto L_0x01d0;
                case 79133258: goto L_0x01c1;
                case 79698218: goto L_0x01b2;
                case 106069776: goto L_0x01ae;
                case 106642798: goto L_0x01a4;
                case 128111894: goto L_0x019a;
                case 128230754: goto L_0x018b;
                case 128347589: goto L_0x017c;
                case 191800830: goto L_0x016d;
                case 283490179: goto L_0x015e;
                case 391403567: goto L_0x014f;
                case 424864027: goto L_0x0140;
                case 500006792: goto L_0x0136;
                case 512700691: goto L_0x0127;
                case 521637640: goto L_0x011d;
                case 675714098: goto L_0x010e;
                case 675804968: goto L_0x00ff;
                case 817315272: goto L_0x00f0;
                case 1002785310: goto L_0x00e1;
                case 1109137052: goto L_0x00d2;
                case 1266816465: goto L_0x00c3;
                case 1286046962: goto L_0x00b4;
                case 1318609431: goto L_0x00a5;
                case 1349935098: goto L_0x009b;
                case 1379812394: goto L_0x0098;
                case 1423700168: goto L_0x0089;
                case 1475534372: goto L_0x007a;
                case 1584505271: goto L_0x0072;
                case 1650176277: goto L_0x0063;
                case 1861618083: goto L_0x0054;
                case 1936706219: goto L_0x0045;
                case 2002735594: goto L_0x0036;
                case 2125743943: goto L_0x0027;
                default: goto L_0x0025;
            }
        L_0x0025:
            goto L_0x050b
        L_0x0027:
            java.lang.String r1 = "Garage"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0031
            goto L_0x050b
        L_0x0031:
            r0 = 2131233404(0x7f080a7c, float:1.8082945E38)
            goto L_0x050b
        L_0x0036:
            java.lang.String r1 = "Power System"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0040
            goto L_0x050b
        L_0x0040:
            r0 = 2131233448(0x7f080aa8, float:1.8083034E38)
            goto L_0x050b
        L_0x0045:
            java.lang.String r1 = "Audio Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x004f
            goto L_0x050b
        L_0x004f:
            r0 = 2131233368(0x7f080a58, float:1.8082872E38)
            goto L_0x050b
        L_0x0054:
            java.lang.String r1 = "Touch Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x005e
            goto L_0x050b
        L_0x005e:
            r0 = 2131233504(0x7f080ae0, float:1.8083147E38)
            goto L_0x050b
        L_0x0063:
            java.lang.String r1 = "IP Phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x006d
            goto L_0x050b
        L_0x006d:
            r0 = 2131233418(0x7f080a8a, float:1.8082973E38)
            goto L_0x050b
        L_0x0072:
            java.lang.String r1 = "Generic"
        L_0x0074:
            boolean r10 = r10.equals(r1)
            goto L_0x050b
        L_0x007a:
            java.lang.String r1 = "Gateway"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0084
            goto L_0x050b
        L_0x0084:
            r0 = 2131233406(0x7f080a7e, float:1.8082949E38)
            goto L_0x050b
        L_0x0089:
            java.lang.String r1 = "Weather Station"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0093
            goto L_0x050b
        L_0x0093:
            r0 = 2131233518(0x7f080aee, float:1.8083176E38)
            goto L_0x050b
        L_0x0098:
            java.lang.String r1 = "Unknown"
            goto L_0x0074
        L_0x009b:
            java.lang.String r1 = "Printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x00a5:
            java.lang.String r1 = "Home & Office"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00af
            goto L_0x050b
        L_0x00af:
            r0 = 2131233410(0x7f080a82, float:1.8082957E38)
            goto L_0x050b
        L_0x00b4:
            java.lang.String r1 = "Air Conditioner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00be
            goto L_0x050b
        L_0x00be:
            r0 = 2131233364(0x7f080a54, float:1.8082863E38)
            goto L_0x050b
        L_0x00c3:
            java.lang.String r1 = "Doorbell"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00cd
            goto L_0x050b
        L_0x00cd:
            r0 = 2131233390(0x7f080a6e, float:1.8082916E38)
            goto L_0x050b
        L_0x00d2:
            java.lang.String r1 = "Projector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00dc
            goto L_0x050b
        L_0x00dc:
            r0 = 2131233452(0x7f080aac, float:1.8083042E38)
            goto L_0x050b
        L_0x00e1:
            java.lang.String r1 = "Barcode Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00eb
            goto L_0x050b
        L_0x00eb:
            r0 = 2131233374(0x7f080a5e, float:1.8082884E38)
            goto L_0x050b
        L_0x00f0:
            java.lang.String r1 = "Fitness"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00fa
            goto L_0x050b
        L_0x00fa:
            r0 = 2131233400(0x7f080a78, float:1.8082936E38)
            goto L_0x050b
        L_0x00ff:
            java.lang.String r1 = "Cable Box"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0109
            goto L_0x050b
        L_0x0109:
            r0 = 2131233376(0x7f080a60, float:1.8082888E38)
            goto L_0x050b
        L_0x010e:
            java.lang.String r1 = "Television"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0118
            goto L_0x050b
        L_0x0118:
            r0 = 2131233500(0x7f080adc, float:1.808314E38)
            goto L_0x050b
        L_0x011d:
            java.lang.String r1 = "IoT Device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0127:
            java.lang.String r1 = "Photo Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0131
            goto L_0x050b
        L_0x0131:
            r0 = 2131233442(0x7f080aa2, float:1.8083022E38)
            goto L_0x050b
        L_0x0136:
            java.lang.String r1 = "entertainment"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x0140:
            java.lang.String r1 = "Satellite"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x014a
            goto L_0x050b
        L_0x014a:
            r0 = 2131233462(0x7f080ab6, float:1.8083062E38)
            goto L_0x050b
        L_0x014f:
            java.lang.String r1 = "Voice Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0159
            goto L_0x050b
        L_0x0159:
            r0 = 2131233510(0x7f080ae6, float:1.808316E38)
            goto L_0x050b
        L_0x015e:
            java.lang.String r1 = "Remote Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0168
            goto L_0x050b
        L_0x0168:
            r0 = 2131233456(0x7f080ab0, float:1.808305E38)
            goto L_0x050b
        L_0x016d:
            java.lang.String r1 = "Industry"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0177
            goto L_0x050b
        L_0x0177:
            r0 = 2131233412(0x7f080a84, float:1.808296E38)
            goto L_0x050b
        L_0x017c:
            java.lang.String r1 = "Smart Plug"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0186
            goto L_0x050b
        L_0x0186:
            r0 = 2131233482(0x7f080aca, float:1.8083103E38)
            goto L_0x050b
        L_0x018b:
            java.lang.String r1 = "Smart Lock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0195
            goto L_0x050b
        L_0x0195:
            r0 = 2131233478(0x7f080ac6, float:1.8083095E38)
            goto L_0x050b
        L_0x019a:
            java.lang.String r1 = "Smart Home"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x01a4:
            java.lang.String r1 = "phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x01ae:
            java.lang.String r1 = "other"
            goto L_0x0074
        L_0x01b2:
            java.lang.String r1 = "Scale"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01bc
            goto L_0x050b
        L_0x01bc:
            r0 = 2131233464(0x7f080ab8, float:1.8083066E38)
            goto L_0x050b
        L_0x01c1:
            java.lang.String r1 = "Robot"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01cb
            goto L_0x050b
        L_0x01cb:
            r0 = 2131233458(0x7f080ab2, float:1.8083054E38)
            goto L_0x050b
        L_0x01d0:
            java.lang.String r1 = "Radio"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01da
            goto L_0x050b
        L_0x01da:
            r0 = 2131233454(0x7f080aae, float:1.8083046E38)
            goto L_0x050b
        L_0x01df:
            java.lang.String r1 = "Other"
            goto L_0x0074
        L_0x01e3:
            java.lang.String r1 = "Modem"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01ed
            goto L_0x050b
        L_0x01ed:
            r0 = 2131233428(0x7f080a94, float:1.8082993E38)
            goto L_0x050b
        L_0x01f2:
            java.lang.String r1 = "Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x01fc:
            java.lang.String r1 = "Clock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0206
            goto L_0x050b
        L_0x0206:
            r0 = 2131233380(0x7f080a64, float:1.8082896E38)
            goto L_0x050b
        L_0x020b:
            java.lang.String r1 = "Alarm"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0215
            goto L_0x050b
        L_0x0215:
            r0 = 2131233366(0x7f080a56, float:1.8082867E38)
            goto L_0x050b
        L_0x021a:
            java.lang.String r1 = "VPN"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0224
            goto L_0x050b
        L_0x0224:
            r0 = 2131233512(0x7f080ae8, float:1.8083164E38)
            goto L_0x050b
        L_0x0229:
            java.lang.String r1 = "USB"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0233
            goto L_0x050b
        L_0x0233:
            r0 = 2131233508(0x7f080ae4, float:1.8083155E38)
            goto L_0x050b
        L_0x0238:
            java.lang.String r1 = "Toy"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0242
            goto L_0x050b
        L_0x0242:
            r0 = 2131233506(0x7f080ae2, float:1.8083151E38)
            goto L_0x050b
        L_0x0247:
            java.lang.String r1 = "POS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0251
            goto L_0x050b
        L_0x0251:
            r0 = 2131233446(0x7f080aa6, float:1.808303E38)
            goto L_0x050b
        L_0x0256:
            java.lang.String r1 = "Mic"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0260
            goto L_0x050b
        L_0x0260:
            r0 = 2131233424(0x7f080a90, float:1.8082985E38)
            goto L_0x050b
        L_0x0265:
            java.lang.String r1 = "NAS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x026f
            goto L_0x050b
        L_0x026f:
            r0 = 2131233434(0x7f080a9a, float:1.8083005E38)
            goto L_0x050b
        L_0x0274:
            java.lang.String r1 = "Fax"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x027e
            goto L_0x050b
        L_0x027e:
            r0 = 2131233396(0x7f080a74, float:1.8082928E38)
            goto L_0x050b
        L_0x0283:
            java.lang.String r1 = "Car"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x028d
            goto L_0x050b
        L_0x028d:
            r0 = 2131233378(0x7f080a62, float:1.8082892E38)
            goto L_0x050b
        L_0x0292:
            java.lang.String r1 = "pc"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x029c:
            java.lang.String r1 = "Wi-Fi Extender"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02a6
            goto L_0x050b
        L_0x02a6:
            r0 = 2131233520(0x7f080af0, float:1.808318E38)
            goto L_0x050b
        L_0x02ab:
            java.lang.String r1 = "Photo Display"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02b5
            goto L_0x050b
        L_0x02b5:
            r0 = 2131233444(0x7f080aa4, float:1.8083026E38)
            goto L_0x050b
        L_0x02ba:
            java.lang.String r1 = "Health Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02c4
            goto L_0x050b
        L_0x02c4:
            r0 = 2131233408(0x7f080a80, float:1.8082953E38)
            goto L_0x050b
        L_0x02c9:
            java.lang.String r1 = "Smart Watch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02d3
            goto L_0x050b
        L_0x02d3:
            r0 = 2131233486(0x7f080ace, float:1.808311E38)
            goto L_0x050b
        L_0x02d8:
            java.lang.String r1 = "printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x02e2:
            r0 = r2
            goto L_0x050b
        L_0x02e5:
            java.lang.String r1 = "Smart Meter"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02ef
            goto L_0x050b
        L_0x02ef:
            r0 = 2131233480(0x7f080ac8, float:1.8083099E38)
            goto L_0x050b
        L_0x02f4:
            java.lang.String r1 = "Smart Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x02fe:
            r0 = r3
            goto L_0x050b
        L_0x0301:
            java.lang.String r1 = "Solar Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x030b
            goto L_0x050b
        L_0x030b:
            r0 = 2131233490(0x7f080ad2, float:1.8083119E38)
            goto L_0x050b
        L_0x0310:
            java.lang.String r1 = "Firewall"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x031a
            goto L_0x050b
        L_0x031a:
            r0 = 2131233398(0x7f080a76, float:1.8082932E38)
            goto L_0x050b
        L_0x031f:
            java.lang.String r1 = "Computer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x0329:
            r0 = r4
            goto L_0x050b
        L_0x032c:
            java.lang.String r1 = "iot_device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0336:
            r0 = r9
            goto L_0x050b
        L_0x0339:
            java.lang.String r1 = "e-Reader"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0343
            goto L_0x050b
        L_0x0343:
            r0 = 2131233392(0x7f080a70, float:1.808292E38)
            goto L_0x050b
        L_0x0348:
            java.lang.String r1 = "Wearable"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0352
            goto L_0x050b
        L_0x0352:
            r0 = 2131233516(0x7f080aec, float:1.8083172E38)
            goto L_0x050b
        L_0x0357:
            java.lang.String r1 = "Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0361
            goto L_0x050b
        L_0x0361:
            r0 = 2131233466(0x7f080aba, float:1.808307E38)
            goto L_0x050b
        L_0x0366:
            java.lang.String r1 = "Media Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0370
            goto L_0x050b
        L_0x0370:
            r0 = 2131233422(0x7f080a8e, float:1.8082981E38)
            goto L_0x050b
        L_0x0375:
            java.lang.String r1 = "IP Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x037f
            goto L_0x050b
        L_0x037f:
            r0 = 2131233416(0x7f080a88, float:1.8082969E38)
            goto L_0x050b
        L_0x0384:
            java.lang.String r1 = "Network"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x038e
            goto L_0x050b
        L_0x038e:
            r0 = 2131233436(0x7f080a9c, float:1.808301E38)
            goto L_0x050b
        L_0x0393:
            java.lang.String r1 = "Sprinkler"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x039d
            goto L_0x050b
        L_0x039d:
            r0 = 2131233492(0x7f080ad4, float:1.8083123E38)
            goto L_0x050b
        L_0x03a2:
            java.lang.String r1 = "tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x03ac:
            java.lang.String r1 = "Audio & Video"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x03b6:
            r0 = r5
            goto L_0x050b
        L_0x03b9:
            java.lang.String r1 = "Engineering"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03c3
            goto L_0x050b
        L_0x03c3:
            r0 = 2131233394(0x7f080a72, float:1.8082924E38)
            goto L_0x050b
        L_0x03c8:
            java.lang.String r1 = "Smart Washer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03d2
            goto L_0x050b
        L_0x03d2:
            r0 = 2131233484(0x7f080acc, float:1.8083107E38)
            goto L_0x050b
        L_0x03d7:
            java.lang.String r1 = "Pet Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03e1
            goto L_0x050b
        L_0x03e1:
            r0 = 2131233440(0x7f080aa0, float:1.8083018E38)
            goto L_0x050b
        L_0x03e6:
            java.lang.String r1 = "Desktop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03f0
            goto L_0x050b
        L_0x03f0:
            r0 = 2131233386(0x7f080a6a, float:1.8082908E38)
            goto L_0x050b
        L_0x03f5:
            java.lang.String r1 = "laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x03ff:
            java.lang.String r1 = "Disc Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0409
            goto L_0x050b
        L_0x0409:
            r0 = 2131233388(0x7f080a6c, float:1.8082912E38)
            goto L_0x050b
        L_0x040e:
            java.lang.String r1 = "Thermostat"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0418
            goto L_0x050b
        L_0x0418:
            r0 = 2131233502(0x7f080ade, float:1.8083143E38)
            goto L_0x050b
        L_0x041d:
            java.lang.String r1 = "MP3 Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0427
            goto L_0x050b
        L_0x0427:
            r0 = 2131233432(0x7f080a98, float:1.8083001E38)
            goto L_0x050b
        L_0x042c:
            java.lang.String r1 = "Water Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0436
            goto L_0x050b
        L_0x0436:
            r0 = 2131233514(0x7f080aea, float:1.8083168E38)
            goto L_0x050b
        L_0x043b:
            java.lang.String r1 = "Baby Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0445
            goto L_0x050b
        L_0x0445:
            r0 = 2131233372(0x7f080a5c, float:1.808288E38)
            goto L_0x050b
        L_0x044a:
            java.lang.String r1 = "Game Console"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0454
            goto L_0x050b
        L_0x0454:
            r0 = 2131233402(0x7f080a7a, float:1.808294E38)
            goto L_0x050b
        L_0x0459:
            java.lang.String r1 = "Smart Fridge"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0463
            goto L_0x050b
        L_0x0463:
            r0 = 2131233474(0x7f080ac2, float:1.8083087E38)
            goto L_0x050b
        L_0x0468:
            java.lang.String r1 = "Streaming Dongle"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0472
            goto L_0x050b
        L_0x0472:
            r0 = 2131233494(0x7f080ad6, float:1.8083127E38)
            goto L_0x050b
        L_0x0477:
            java.lang.String r1 = "Controller"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0481
            goto L_0x050b
        L_0x0481:
            r0 = 2131233384(0x7f080a68, float:1.8082904E38)
            goto L_0x050b
        L_0x0486:
            java.lang.String r1 = "Tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x0490:
            r0 = r6
            goto L_0x050b
        L_0x0493:
            java.lang.String r1 = "Switch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x049d
            goto L_0x050b
        L_0x049d:
            r0 = 2131233496(0x7f080ad8, float:1.8083131E38)
            goto L_0x050b
        L_0x04a2:
            java.lang.String r1 = "Server"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ac
            goto L_0x050b
        L_0x04ac:
            r0 = 2131233470(0x7f080abe, float:1.8083078E38)
            goto L_0x050b
        L_0x04b1:
            java.lang.String r1 = "Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ba
            goto L_0x050b
        L_0x04ba:
            r0 = 2131233468(0x7f080abc, float:1.8083074E38)
            goto L_0x050b
        L_0x04be:
            java.lang.String r1 = "Router"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04c7
            goto L_0x050b
        L_0x04c7:
            r0 = 2131233460(0x7f080ab4, float:1.8083058E38)
            goto L_0x050b
        L_0x04cb:
            java.lang.String r1 = "Smart Cleaner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04d4
            goto L_0x050b
        L_0x04d4:
            r0 = 2131233472(0x7f080ac0, float:1.8083082E38)
            goto L_0x050b
        L_0x04d8:
            java.lang.String r1 = "Others"
            goto L_0x0074
        L_0x04dc:
            java.lang.String r1 = "Mobile"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x04e5:
            r0 = r7
            goto L_0x050b
        L_0x04e7:
            java.lang.String r1 = "Laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x04f0:
            r0 = r8
            goto L_0x050b
        L_0x04f2:
            java.lang.String r1 = "Smoke Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04fb
            goto L_0x050b
        L_0x04fb:
            r0 = 2131233488(0x7f080ad0, float:1.8083115E38)
            goto L_0x050b
        L_0x04ff:
            java.lang.String r1 = "Motion Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0508
            goto L_0x050b
        L_0x0508:
            r0 = 2131233430(0x7f080a96, float:1.8082997E38)
        L_0x050b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.k(java.lang.String):int");
    }

    @NotNull
    public static final Pair<Integer, Integer> l(@NotNull LinkedDeviceBean linkedDeviceBean) {
        Integer num;
        int i10;
        f0.p(linkedDeviceBean, "<this>");
        List<EnumConnectionType> connectionType = linkedDeviceBean.getConnectionType();
        if (connectionType != null) {
            if (connectionType.contains(EnumConnectionType.PLC)) {
                i10 = R.drawable.svg_connection_plc;
            } else if (connectionType.contains(EnumConnectionType.WIRED)) {
                i10 = R.drawable.svg_cable;
            } else if (L(connectionType)) {
                int prioritySignal = linkedDeviceBean.getPrioritySignal();
                if (prioritySignal > 0) {
                    i10 = E(prioritySignal);
                }
            } else if (connectionType.contains(EnumConnectionType.ZIGBEE)) {
                i10 = R.drawable.svg_zigbee;
            }
            num = Integer.valueOf(i10);
            return new Pair<>(num, (Object) null);
        }
        num = null;
        return new Pair<>(num, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:270:?, code lost:
        return com.tplink.tpm5.R.string.unknown_client_name;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_printer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_smart_light;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_computer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_iot_device;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_audio_video;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_tablet;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_mobile;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_laptop;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0082, code lost:
        r10 = r10.equals(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int m(@org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            if (r10 == 0) goto L_0x000b
            int r0 = r10.length()
            if (r0 != 0) goto L_0x0009
            goto L_0x000b
        L_0x0009:
            r0 = 0
            goto L_0x000c
        L_0x000b:
            r0 = 1
        L_0x000c:
            r1 = 2131960551(0x7f1322e7, float:1.9557774E38)
            if (r0 == 0) goto L_0x0012
            return r1
        L_0x0012:
            if (r10 == 0) goto L_0x0519
            int r0 = r10.hashCode()
            r2 = 2131954025(0x7f130969, float:1.9544538E38)
            r3 = 2131954038(0x7f130976, float:1.9544564E38)
            r4 = 2131953991(0x7f130947, float:1.9544469E38)
            r5 = 2131953985(0x7f130941, float:1.9544456E38)
            r6 = 2131954049(0x7f130981, float:1.9544586E38)
            r7 = 2131954013(0x7f13095d, float:1.9544513E38)
            r8 = 2131954010(0x7f13095a, float:1.9544507E38)
            r9 = 2131954007(0x7f130957, float:1.9544501E38)
            switch(r0) {
                case -2097110800: goto L_0x050d;
                case -2043901033: goto L_0x0500;
                case -2026118662: goto L_0x04f5;
                case -1984987966: goto L_0x04ea;
                case -1922936957: goto L_0x04e6;
                case -1880328929: goto L_0x04d9;
                case -1841265815: goto L_0x04cc;
                case -1822081062: goto L_0x04bf;
                case -1821959325: goto L_0x04b0;
                case -1805606060: goto L_0x04a1;
                case -1797510522: goto L_0x0494;
                case -1664073796: goto L_0x0485;
                case -1575154245: goto L_0x0476;
                case -1493126020: goto L_0x0467;
                case -1488541911: goto L_0x0458;
                case -1476848624: goto L_0x0449;
                case -1430216925: goto L_0x043a;
                case -1396664783: goto L_0x042b;
                case -1365917577: goto L_0x041c;
                case -1323563060: goto L_0x040d;
                case -1109985830: goto L_0x0403;
                case -1073207300: goto L_0x03f4;
                case -1065174247: goto L_0x03e5;
                case -1021828605: goto L_0x03d6;
                case -920488205: goto L_0x03c7;
                case -898550409: goto L_0x03ba;
                case -881377690: goto L_0x03b0;
                case -861455800: goto L_0x03a1;
                case -786828786: goto L_0x0392;
                case -762854306: goto L_0x0383;
                case -752358691: goto L_0x0374;
                case -719352354: goto L_0x0365;
                case -665468551: goto L_0x0356;
                case -637967541: goto L_0x0347;
                case -542181465: goto L_0x033a;
                case -534518981: goto L_0x032d;
                case -498081504: goto L_0x031e;
                case -454728027: goto L_0x030f;
                case -319988801: goto L_0x0302;
                case -319172046: goto L_0x02f3;
                case -314718182: goto L_0x02e6;
                case -310056072: goto L_0x02d7;
                case -251616362: goto L_0x02c8;
                case -163747692: goto L_0x02b9;
                case -119588439: goto L_0x02aa;
                case 3571: goto L_0x02a0;
                case 67508: goto L_0x0291;
                case 70397: goto L_0x0282;
                case 77056: goto L_0x0273;
                case 77351: goto L_0x0264;
                case 79412: goto L_0x0255;
                case 84286: goto L_0x0246;
                case 84324: goto L_0x0237;
                case 85204: goto L_0x0228;
                case 63343153: goto L_0x0219;
                case 65203182: goto L_0x020a;
                case 73417974: goto L_0x0200;
                case 74517258: goto L_0x01f1;
                case 76517104: goto L_0x01ed;
                case 78717915: goto L_0x01de;
                case 79133258: goto L_0x01cf;
                case 79698218: goto L_0x01c0;
                case 106069776: goto L_0x01bc;
                case 106642798: goto L_0x01b2;
                case 128111894: goto L_0x01a8;
                case 128230754: goto L_0x0199;
                case 128347589: goto L_0x018a;
                case 191800830: goto L_0x017b;
                case 283490179: goto L_0x016c;
                case 391403567: goto L_0x015d;
                case 424864027: goto L_0x014e;
                case 500006792: goto L_0x0144;
                case 512700691: goto L_0x0135;
                case 521637640: goto L_0x012b;
                case 675714098: goto L_0x011c;
                case 675804968: goto L_0x010d;
                case 817315272: goto L_0x00fe;
                case 1002785310: goto L_0x00ef;
                case 1109137052: goto L_0x00e0;
                case 1266816465: goto L_0x00d1;
                case 1286046962: goto L_0x00c2;
                case 1318609431: goto L_0x00b3;
                case 1349935098: goto L_0x00a9;
                case 1379812394: goto L_0x00a6;
                case 1423700168: goto L_0x0097;
                case 1475534372: goto L_0x0088;
                case 1584505271: goto L_0x0080;
                case 1650176277: goto L_0x0071;
                case 1861618083: goto L_0x0062;
                case 1936706219: goto L_0x0053;
                case 2002735594: goto L_0x0044;
                case 2125743943: goto L_0x0035;
                default: goto L_0x0033;
            }
        L_0x0033:
            goto L_0x0519
        L_0x0035:
            java.lang.String r0 = "Garage"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x003f
            goto L_0x0519
        L_0x003f:
            r1 = 2131954002(0x7f130952, float:1.954449E38)
            goto L_0x0519
        L_0x0044:
            java.lang.String r0 = "Power System"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x004e
            goto L_0x0519
        L_0x004e:
            r1 = 2131954024(0x7f130968, float:1.9544536E38)
            goto L_0x0519
        L_0x0053:
            java.lang.String r0 = "Audio Player"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x005d
            goto L_0x0519
        L_0x005d:
            r1 = 2131953984(0x7f130940, float:1.9544454E38)
            goto L_0x0519
        L_0x0062:
            java.lang.String r0 = "Touch Panel"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x006c
            goto L_0x0519
        L_0x006c:
            r1 = 2131954052(0x7f130984, float:1.9544592E38)
            goto L_0x0519
        L_0x0071:
            java.lang.String r0 = "IP Phone"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x007b
            goto L_0x0519
        L_0x007b:
            r1 = 2131954009(0x7f130959, float:1.9544505E38)
            goto L_0x0519
        L_0x0080:
            java.lang.String r0 = "Generic"
        L_0x0082:
            boolean r10 = r10.equals(r0)
            goto L_0x0519
        L_0x0088:
            java.lang.String r0 = "Gateway"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0092
            goto L_0x0519
        L_0x0092:
            r1 = 2131954003(0x7f130953, float:1.9544493E38)
            goto L_0x0519
        L_0x0097:
            java.lang.String r0 = "Weather Station"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x00a1
            goto L_0x0519
        L_0x00a1:
            r1 = 2131954059(0x7f13098b, float:1.9544607E38)
            goto L_0x0519
        L_0x00a6:
            java.lang.String r0 = "Unknown"
            goto L_0x0082
        L_0x00a9:
            java.lang.String r0 = "Printer"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x02f0
            goto L_0x0519
        L_0x00b3:
            java.lang.String r0 = "Home & Office"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x00bd
            goto L_0x0519
        L_0x00bd:
            r1 = 2131954005(0x7f130955, float:1.9544497E38)
            goto L_0x0519
        L_0x00c2:
            java.lang.String r0 = "Air Conditioner"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x00cc
            goto L_0x0519
        L_0x00cc:
            r1 = 2131953982(0x7f13093e, float:1.954445E38)
            goto L_0x0519
        L_0x00d1:
            java.lang.String r0 = "Doorbell"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x00db
            goto L_0x0519
        L_0x00db:
            r1 = 2131953995(0x7f13094b, float:1.9544477E38)
            goto L_0x0519
        L_0x00e0:
            java.lang.String r0 = "Projector"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x00ea
            goto L_0x0519
        L_0x00ea:
            r1 = 2131954026(0x7f13096a, float:1.954454E38)
            goto L_0x0519
        L_0x00ef:
            java.lang.String r0 = "Barcode Scanner"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x00f9
            goto L_0x0519
        L_0x00f9:
            r1 = 2131953987(0x7f130943, float:1.954446E38)
            goto L_0x0519
        L_0x00fe:
            java.lang.String r0 = "Fitness"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0108
            goto L_0x0519
        L_0x0108:
            r1 = 2131954000(0x7f130950, float:1.9544487E38)
            goto L_0x0519
        L_0x010d:
            java.lang.String r0 = "Cable Box"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0117
            goto L_0x0519
        L_0x0117:
            r1 = 2131953988(0x7f130944, float:1.9544463E38)
            goto L_0x0519
        L_0x011c:
            java.lang.String r0 = "Television"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0126
            goto L_0x0519
        L_0x0126:
            r1 = 2131954050(0x7f130982, float:1.9544588E38)
            goto L_0x0519
        L_0x012b:
            java.lang.String r0 = "IoT Device"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0344
            goto L_0x0519
        L_0x0135:
            java.lang.String r0 = "Photo Camera"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x013f
            goto L_0x0519
        L_0x013f:
            r1 = 2131954021(0x7f130965, float:1.954453E38)
            goto L_0x0519
        L_0x0144:
            java.lang.String r0 = "entertainment"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x03c4
            goto L_0x0519
        L_0x014e:
            java.lang.String r0 = "Satellite"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0158
            goto L_0x0519
        L_0x0158:
            r1 = 2131954031(0x7f13096f, float:1.954455E38)
            goto L_0x0519
        L_0x015d:
            java.lang.String r0 = "Voice Control"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0167
            goto L_0x0519
        L_0x0167:
            r1 = 2131954055(0x7f130987, float:1.9544598E38)
            goto L_0x0519
        L_0x016c:
            java.lang.String r0 = "Remote Control"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0176
            goto L_0x0519
        L_0x0176:
            r1 = 2131954028(0x7f13096c, float:1.9544544E38)
            goto L_0x0519
        L_0x017b:
            java.lang.String r0 = "Industry"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0185
            goto L_0x0519
        L_0x0185:
            r1 = 2131954006(0x7f130956, float:1.95445E38)
            goto L_0x0519
        L_0x018a:
            java.lang.String r0 = "Smart Plug"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0194
            goto L_0x0519
        L_0x0194:
            r1 = 2131954041(0x7f130979, float:1.954457E38)
            goto L_0x0519
        L_0x0199:
            java.lang.String r0 = "Smart Lock"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x01a3
            goto L_0x0519
        L_0x01a3:
            r1 = 2131954039(0x7f130977, float:1.9544566E38)
            goto L_0x0519
        L_0x01a8:
            java.lang.String r0 = "Smart Home"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0344
            goto L_0x0519
        L_0x01b2:
            java.lang.String r0 = "phone"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04f3
            goto L_0x0519
        L_0x01bc:
            java.lang.String r0 = "other"
            goto L_0x0082
        L_0x01c0:
            java.lang.String r0 = "Scale"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x01ca
            goto L_0x0519
        L_0x01ca:
            r1 = 2131954032(0x7f130970, float:1.9544552E38)
            goto L_0x0519
        L_0x01cf:
            java.lang.String r0 = "Robot"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x01d9
            goto L_0x0519
        L_0x01d9:
            r1 = 2131954029(0x7f13096d, float:1.9544546E38)
            goto L_0x0519
        L_0x01de:
            java.lang.String r0 = "Radio"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x01e8
            goto L_0x0519
        L_0x01e8:
            r1 = 2131954027(0x7f13096b, float:1.9544542E38)
            goto L_0x0519
        L_0x01ed:
            java.lang.String r0 = "Other"
            goto L_0x0082
        L_0x01f1:
            java.lang.String r0 = "Modem"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x01fb
            goto L_0x0519
        L_0x01fb:
            r1 = 2131954014(0x7f13095e, float:1.9544515E38)
            goto L_0x0519
        L_0x0200:
            java.lang.String r0 = "Light"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x030c
            goto L_0x0519
        L_0x020a:
            java.lang.String r0 = "Clock"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0214
            goto L_0x0519
        L_0x0214:
            r1 = 2131953990(0x7f130946, float:1.9544467E38)
            goto L_0x0519
        L_0x0219:
            java.lang.String r0 = "Alarm"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0223
            goto L_0x0519
        L_0x0223:
            r1 = 2131953983(0x7f13093f, float:1.9544452E38)
            goto L_0x0519
        L_0x0228:
            java.lang.String r0 = "VPN"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0232
            goto L_0x0519
        L_0x0232:
            r1 = 2131954056(0x7f130988, float:1.95446E38)
            goto L_0x0519
        L_0x0237:
            java.lang.String r0 = "USB"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0241
            goto L_0x0519
        L_0x0241:
            r1 = 2131954054(0x7f130986, float:1.9544596E38)
            goto L_0x0519
        L_0x0246:
            java.lang.String r0 = "Toy"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0250
            goto L_0x0519
        L_0x0250:
            r1 = 2131954053(0x7f130985, float:1.9544594E38)
            goto L_0x0519
        L_0x0255:
            java.lang.String r0 = "POS"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x025f
            goto L_0x0519
        L_0x025f:
            r1 = 2131954023(0x7f130967, float:1.9544534E38)
            goto L_0x0519
        L_0x0264:
            java.lang.String r0 = "Mic"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x026e
            goto L_0x0519
        L_0x026e:
            r1 = 2131954012(0x7f13095c, float:1.9544511E38)
            goto L_0x0519
        L_0x0273:
            java.lang.String r0 = "NAS"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x027d
            goto L_0x0519
        L_0x027d:
            r1 = 2131954017(0x7f130961, float:1.9544521E38)
            goto L_0x0519
        L_0x0282:
            java.lang.String r0 = "Fax"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x028c
            goto L_0x0519
        L_0x028c:
            r1 = 2131953998(0x7f13094e, float:1.9544483E38)
            goto L_0x0519
        L_0x0291:
            java.lang.String r0 = "Car"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x029b
            goto L_0x0519
        L_0x029b:
            r1 = 2131953989(0x7f130945, float:1.9544465E38)
            goto L_0x0519
        L_0x02a0:
            java.lang.String r0 = "pc"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0337
            goto L_0x0519
        L_0x02aa:
            java.lang.String r0 = "Wi-Fi Extender"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x02b4
            goto L_0x0519
        L_0x02b4:
            r1 = 2131954060(0x7f13098c, float:1.9544609E38)
            goto L_0x0519
        L_0x02b9:
            java.lang.String r0 = "Photo Display"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x02c3
            goto L_0x0519
        L_0x02c3:
            r1 = 2131954022(0x7f130966, float:1.9544531E38)
            goto L_0x0519
        L_0x02c8:
            java.lang.String r0 = "Health Monitor"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x02d2
            goto L_0x0519
        L_0x02d2:
            r1 = 2131954004(0x7f130954, float:1.9544495E38)
            goto L_0x0519
        L_0x02d7:
            java.lang.String r0 = "Smart Watch"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x02e1
            goto L_0x0519
        L_0x02e1:
            r1 = 2131954043(0x7f13097b, float:1.9544574E38)
            goto L_0x0519
        L_0x02e6:
            java.lang.String r0 = "printer"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x02f0
            goto L_0x0519
        L_0x02f0:
            r1 = r2
            goto L_0x0519
        L_0x02f3:
            java.lang.String r0 = "Smart Meter"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x02fd
            goto L_0x0519
        L_0x02fd:
            r1 = 2131954040(0x7f130978, float:1.9544568E38)
            goto L_0x0519
        L_0x0302:
            java.lang.String r0 = "Smart Light"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x030c
            goto L_0x0519
        L_0x030c:
            r1 = r3
            goto L_0x0519
        L_0x030f:
            java.lang.String r0 = "Solar Panel"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0319
            goto L_0x0519
        L_0x0319:
            r1 = 2131954045(0x7f13097d, float:1.9544578E38)
            goto L_0x0519
        L_0x031e:
            java.lang.String r0 = "Firewall"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0328
            goto L_0x0519
        L_0x0328:
            r1 = 2131953999(0x7f13094f, float:1.9544485E38)
            goto L_0x0519
        L_0x032d:
            java.lang.String r0 = "Computer"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0337
            goto L_0x0519
        L_0x0337:
            r1 = r4
            goto L_0x0519
        L_0x033a:
            java.lang.String r0 = "iot_device"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0344
            goto L_0x0519
        L_0x0344:
            r1 = r9
            goto L_0x0519
        L_0x0347:
            java.lang.String r0 = "e-Reader"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0351
            goto L_0x0519
        L_0x0351:
            r1 = 2131953996(0x7f13094c, float:1.9544479E38)
            goto L_0x0519
        L_0x0356:
            java.lang.String r0 = "Wearable"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0360
            goto L_0x0519
        L_0x0360:
            r1 = 2131954058(0x7f13098a, float:1.9544605E38)
            goto L_0x0519
        L_0x0365:
            java.lang.String r0 = "Scanner"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x036f
            goto L_0x0519
        L_0x036f:
            r1 = 2131954033(0x7f130971, float:1.9544554E38)
            goto L_0x0519
        L_0x0374:
            java.lang.String r0 = "Media Player"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x037e
            goto L_0x0519
        L_0x037e:
            r1 = 2131954011(0x7f13095b, float:1.954451E38)
            goto L_0x0519
        L_0x0383:
            java.lang.String r0 = "IP Camera"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x038d
            goto L_0x0519
        L_0x038d:
            r1 = 2131954008(0x7f130958, float:1.9544503E38)
            goto L_0x0519
        L_0x0392:
            java.lang.String r0 = "Network"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x039c
            goto L_0x0519
        L_0x039c:
            r1 = 2131954018(0x7f130962, float:1.9544523E38)
            goto L_0x0519
        L_0x03a1:
            java.lang.String r0 = "Sprinkler"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x03ab
            goto L_0x0519
        L_0x03ab:
            r1 = 2131954046(0x7f13097e, float:1.954458E38)
            goto L_0x0519
        L_0x03b0:
            java.lang.String r0 = "tablet"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x049e
            goto L_0x0519
        L_0x03ba:
            java.lang.String r0 = "Audio & Video"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x03c4
            goto L_0x0519
        L_0x03c4:
            r1 = r5
            goto L_0x0519
        L_0x03c7:
            java.lang.String r0 = "Engineering"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x03d1
            goto L_0x0519
        L_0x03d1:
            r1 = 2131953997(0x7f13094d, float:1.954448E38)
            goto L_0x0519
        L_0x03d6:
            java.lang.String r0 = "Smart Washer"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x03e0
            goto L_0x0519
        L_0x03e0:
            r1 = 2131954042(0x7f13097a, float:1.9544572E38)
            goto L_0x0519
        L_0x03e5:
            java.lang.String r0 = "Pet Monitor"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x03ef
            goto L_0x0519
        L_0x03ef:
            r1 = 2131954020(0x7f130964, float:1.9544527E38)
            goto L_0x0519
        L_0x03f4:
            java.lang.String r0 = "Desktop"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x03fe
            goto L_0x0519
        L_0x03fe:
            r1 = 2131953993(0x7f130949, float:1.9544473E38)
            goto L_0x0519
        L_0x0403:
            java.lang.String r0 = "laptop"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04fe
            goto L_0x0519
        L_0x040d:
            java.lang.String r0 = "Disc Player"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0417
            goto L_0x0519
        L_0x0417:
            r1 = 2131953994(0x7f13094a, float:1.9544475E38)
            goto L_0x0519
        L_0x041c:
            java.lang.String r0 = "Thermostat"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0426
            goto L_0x0519
        L_0x0426:
            r1 = 2131954051(0x7f130983, float:1.954459E38)
            goto L_0x0519
        L_0x042b:
            java.lang.String r0 = "MP3 Player"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0435
            goto L_0x0519
        L_0x0435:
            r1 = 2131954016(0x7f130960, float:1.954452E38)
            goto L_0x0519
        L_0x043a:
            java.lang.String r0 = "Water Sensor"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0444
            goto L_0x0519
        L_0x0444:
            r1 = 2131954057(0x7f130989, float:1.9544602E38)
            goto L_0x0519
        L_0x0449:
            java.lang.String r0 = "Baby Monitor"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0453
            goto L_0x0519
        L_0x0453:
            r1 = 2131953986(0x7f130942, float:1.9544458E38)
            goto L_0x0519
        L_0x0458:
            java.lang.String r0 = "Game Console"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0462
            goto L_0x0519
        L_0x0462:
            r1 = 2131954001(0x7f130951, float:1.9544489E38)
            goto L_0x0519
        L_0x0467:
            java.lang.String r0 = "Smart Fridge"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0471
            goto L_0x0519
        L_0x0471:
            r1 = 2131954037(0x7f130975, float:1.9544562E38)
            goto L_0x0519
        L_0x0476:
            java.lang.String r0 = "Streaming Dongle"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0480
            goto L_0x0519
        L_0x0480:
            r1 = 2131954047(0x7f13097f, float:1.9544582E38)
            goto L_0x0519
        L_0x0485:
            java.lang.String r0 = "Controller"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x048f
            goto L_0x0519
        L_0x048f:
            r1 = 2131953992(0x7f130948, float:1.954447E38)
            goto L_0x0519
        L_0x0494:
            java.lang.String r0 = "Tablet"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x049e
            goto L_0x0519
        L_0x049e:
            r1 = r6
            goto L_0x0519
        L_0x04a1:
            java.lang.String r0 = "Switch"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04ab
            goto L_0x0519
        L_0x04ab:
            r1 = 2131954048(0x7f130980, float:1.9544584E38)
            goto L_0x0519
        L_0x04b0:
            java.lang.String r0 = "Server"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04ba
            goto L_0x0519
        L_0x04ba:
            r1 = 2131954035(0x7f130973, float:1.9544558E38)
            goto L_0x0519
        L_0x04bf:
            java.lang.String r0 = "Sensor"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04c8
            goto L_0x0519
        L_0x04c8:
            r1 = 2131954034(0x7f130972, float:1.9544556E38)
            goto L_0x0519
        L_0x04cc:
            java.lang.String r0 = "Router"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04d5
            goto L_0x0519
        L_0x04d5:
            r1 = 2131954030(0x7f13096e, float:1.9544548E38)
            goto L_0x0519
        L_0x04d9:
            java.lang.String r0 = "Smart Cleaner"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04e2
            goto L_0x0519
        L_0x04e2:
            r1 = 2131954036(0x7f130974, float:1.954456E38)
            goto L_0x0519
        L_0x04e6:
            java.lang.String r0 = "Others"
            goto L_0x0082
        L_0x04ea:
            java.lang.String r0 = "Mobile"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04f3
            goto L_0x0519
        L_0x04f3:
            r1 = r7
            goto L_0x0519
        L_0x04f5:
            java.lang.String r0 = "Laptop"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x04fe
            goto L_0x0519
        L_0x04fe:
            r1 = r8
            goto L_0x0519
        L_0x0500:
            java.lang.String r0 = "Smoke Detector"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0509
            goto L_0x0519
        L_0x0509:
            r1 = 2131954044(0x7f13097c, float:1.9544576E38)
            goto L_0x0519
        L_0x050d:
            java.lang.String r0 = "Motion Detector"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0516
            goto L_0x0519
        L_0x0516:
            r1 = 2131954015(0x7f13095f, float:1.9544517E38)
        L_0x0519:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.m(java.lang.String):int");
    }

    @NotNull
    public static final String n(@NotNull ClientBean clientBean, @NotNull Context context) {
        String str;
        String str2;
        f0.p(clientBean, "<this>");
        f0.p(context, "context");
        if (clientBean.getName() != null) {
            String name = clientBean.getName();
            f0.o(name, "name");
            if (!(name.length() == 0)) {
                str2 = clientBean.getName();
                str = "{\n        name\n    }";
                f0.o(str2, str);
                return str2;
            }
        }
        str2 = context.getString(m(clientBean.getClientType()));
        str = "{\n        context.getStr…tClientNameMixed())\n    }";
        f0.o(str2, str);
        return str2;
    }

    @Nullable
    public static final Integer o(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        int i10;
        Boolean bool5 = Boolean.TRUE;
        if (f0.g(bool, bool5)) {
            i10 = R.drawable.svg_client_block;
        } else if (f0.g(bool2, bool5)) {
            i10 = R.drawable.svg_forbidden;
        } else if (f0.g(bool3, bool5)) {
            i10 = R.drawable.svg_star;
        } else if (!f0.g(bool4, bool5)) {
            return null;
        } else {
            i10 = R.drawable.svg_speed_limit;
        }
        return Integer.valueOf(i10);
    }

    public static final int p(@Nullable String str) {
        if (str == null) {
            return R.string.client_type_other;
        }
        switch (str.hashCode()) {
            case -1109985830:
                return !str.equals("laptop") ? R.string.client_type_other : R.string.client_type_laptop;
            case -881377690:
                return !str.equals("tablet") ? R.string.client_type_other : R.string.client_type_tablet;
            case -542181465:
                return !str.equals("iot_device") ? R.string.client_type_other : R.string.client_type_iot_device;
            case -314718182:
                return !str.equals("printer") ? R.string.client_type_other : R.string.client_type_printer;
            case 3571:
                return !str.equals("pc") ? R.string.client_type_other : R.string.client_type_pc;
            case 106069776:
                boolean equals = str.equals("other");
                return R.string.client_type_other;
            case 106642798:
                return !str.equals("phone") ? R.string.client_type_other : R.string.client_type_phone;
            case 500006792:
                return !str.equals("entertainment") ? R.string.client_type_other : R.string.client_type_entertainment;
            default:
                return R.string.client_type_other;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0074, code lost:
        r10 = r10.equals(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_other;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_printer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_smart_light;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_computer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_iot_device;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_audio_video;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_tablet;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_mobile;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_laptop;
     */
    @androidx.annotation.DrawableRes
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int q(@org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            r0 = 2131233572(0x7f080b24, float:1.8083285E38)
            if (r10 != 0) goto L_0x0006
            return r0
        L_0x0006:
            int r1 = r10.hashCode()
            r2 = 2131233584(0x7f080b30, float:1.808331E38)
            r3 = 2131233610(0x7f080b4a, float:1.8083362E38)
            r4 = 2131233358(0x7f080a4e, float:1.8082851E38)
            r5 = 2131233346(0x7f080a42, float:1.8082827E38)
            r6 = 2131233632(0x7f080b60, float:1.8083407E38)
            r7 = 2131233560(0x7f080b18, float:1.808326E38)
            r8 = 2131233554(0x7f080b12, float:1.8083249E38)
            r9 = 2131233548(0x7f080b0c, float:1.8083237E38)
            switch(r1) {
                case -2097110800: goto L_0x04ff;
                case -2043901033: goto L_0x04f2;
                case -2026118662: goto L_0x04e7;
                case -1984987966: goto L_0x04dc;
                case -1922936957: goto L_0x04d8;
                case -1880328929: goto L_0x04cb;
                case -1841265815: goto L_0x04be;
                case -1822081062: goto L_0x04b1;
                case -1821959325: goto L_0x04a2;
                case -1805606060: goto L_0x0493;
                case -1797510522: goto L_0x0486;
                case -1664073796: goto L_0x0477;
                case -1575154245: goto L_0x0468;
                case -1493126020: goto L_0x0459;
                case -1488541911: goto L_0x044a;
                case -1476848624: goto L_0x043b;
                case -1430216925: goto L_0x042c;
                case -1396664783: goto L_0x041d;
                case -1365917577: goto L_0x040e;
                case -1323563060: goto L_0x03ff;
                case -1109985830: goto L_0x03f5;
                case -1073207300: goto L_0x03e6;
                case -1065174247: goto L_0x03d7;
                case -1021828605: goto L_0x03c8;
                case -920488205: goto L_0x03b9;
                case -898550409: goto L_0x03ac;
                case -881377690: goto L_0x03a2;
                case -861455800: goto L_0x0393;
                case -786828786: goto L_0x0384;
                case -762854306: goto L_0x0375;
                case -752358691: goto L_0x0366;
                case -719352354: goto L_0x0357;
                case -665468551: goto L_0x0348;
                case -637967541: goto L_0x0339;
                case -542181465: goto L_0x032c;
                case -534518981: goto L_0x031f;
                case -498081504: goto L_0x0310;
                case -454728027: goto L_0x0301;
                case -319988801: goto L_0x02f4;
                case -319172046: goto L_0x02e5;
                case -314718182: goto L_0x02d8;
                case -310056072: goto L_0x02c9;
                case -251616362: goto L_0x02ba;
                case -163747692: goto L_0x02ab;
                case -119588439: goto L_0x029c;
                case 3571: goto L_0x0292;
                case 67508: goto L_0x0283;
                case 70397: goto L_0x0274;
                case 77056: goto L_0x0265;
                case 77351: goto L_0x0256;
                case 79412: goto L_0x0247;
                case 84286: goto L_0x0238;
                case 84324: goto L_0x0229;
                case 85204: goto L_0x021a;
                case 63343153: goto L_0x020b;
                case 65203182: goto L_0x01fc;
                case 73417974: goto L_0x01f2;
                case 74517258: goto L_0x01e3;
                case 76517104: goto L_0x01df;
                case 78717915: goto L_0x01d0;
                case 79133258: goto L_0x01c1;
                case 79698218: goto L_0x01b2;
                case 106069776: goto L_0x01ae;
                case 106642798: goto L_0x01a4;
                case 128111894: goto L_0x019a;
                case 128230754: goto L_0x018b;
                case 128347589: goto L_0x017c;
                case 191800830: goto L_0x016d;
                case 283490179: goto L_0x015e;
                case 391403567: goto L_0x014f;
                case 424864027: goto L_0x0140;
                case 500006792: goto L_0x0136;
                case 512700691: goto L_0x0127;
                case 521637640: goto L_0x011d;
                case 675714098: goto L_0x010e;
                case 675804968: goto L_0x00ff;
                case 817315272: goto L_0x00f0;
                case 1002785310: goto L_0x00e1;
                case 1109137052: goto L_0x00d2;
                case 1266816465: goto L_0x00c3;
                case 1286046962: goto L_0x00b4;
                case 1318609431: goto L_0x00a5;
                case 1349935098: goto L_0x009b;
                case 1379812394: goto L_0x0098;
                case 1423700168: goto L_0x0089;
                case 1475534372: goto L_0x007a;
                case 1584505271: goto L_0x0072;
                case 1650176277: goto L_0x0063;
                case 1861618083: goto L_0x0054;
                case 1936706219: goto L_0x0045;
                case 2002735594: goto L_0x0036;
                case 2125743943: goto L_0x0027;
                default: goto L_0x0025;
            }
        L_0x0025:
            goto L_0x050b
        L_0x0027:
            java.lang.String r1 = "Garage"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0031
            goto L_0x050b
        L_0x0031:
            r0 = 2131233538(0x7f080b02, float:1.8083216E38)
            goto L_0x050b
        L_0x0036:
            java.lang.String r1 = "Power System"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0040
            goto L_0x050b
        L_0x0040:
            r0 = 2131233582(0x7f080b2e, float:1.8083306E38)
            goto L_0x050b
        L_0x0045:
            java.lang.String r1 = "Audio Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x004f
            goto L_0x050b
        L_0x004f:
            r0 = 2131233344(0x7f080a40, float:1.8082823E38)
            goto L_0x050b
        L_0x0054:
            java.lang.String r1 = "Touch Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x005e
            goto L_0x050b
        L_0x005e:
            r0 = 2131233638(0x7f080b66, float:1.808342E38)
            goto L_0x050b
        L_0x0063:
            java.lang.String r1 = "IP Phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x006d
            goto L_0x050b
        L_0x006d:
            r0 = 2131233552(0x7f080b10, float:1.8083245E38)
            goto L_0x050b
        L_0x0072:
            java.lang.String r1 = "Generic"
        L_0x0074:
            boolean r10 = r10.equals(r1)
            goto L_0x050b
        L_0x007a:
            java.lang.String r1 = "Gateway"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0084
            goto L_0x050b
        L_0x0084:
            r0 = 2131233540(0x7f080b04, float:1.808322E38)
            goto L_0x050b
        L_0x0089:
            java.lang.String r1 = "Weather Station"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0093
            goto L_0x050b
        L_0x0093:
            r0 = 2131233652(0x7f080b74, float:1.8083448E38)
            goto L_0x050b
        L_0x0098:
            java.lang.String r1 = "Unknown"
            goto L_0x0074
        L_0x009b:
            java.lang.String r1 = "Printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x00a5:
            java.lang.String r1 = "Home & Office"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00af
            goto L_0x050b
        L_0x00af:
            r0 = 2131233544(0x7f080b08, float:1.8083228E38)
            goto L_0x050b
        L_0x00b4:
            java.lang.String r1 = "Air Conditioner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00be
            goto L_0x050b
        L_0x00be:
            r0 = 2131233340(0x7f080a3c, float:1.8082815E38)
            goto L_0x050b
        L_0x00c3:
            java.lang.String r1 = "Doorbell"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00cd
            goto L_0x050b
        L_0x00cd:
            r0 = 2131233524(0x7f080af4, float:1.8083188E38)
            goto L_0x050b
        L_0x00d2:
            java.lang.String r1 = "Projector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00dc
            goto L_0x050b
        L_0x00dc:
            r0 = 2131233586(0x7f080b32, float:1.8083314E38)
            goto L_0x050b
        L_0x00e1:
            java.lang.String r1 = "Barcode Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00eb
            goto L_0x050b
        L_0x00eb:
            r0 = 2131233350(0x7f080a46, float:1.8082835E38)
            goto L_0x050b
        L_0x00f0:
            java.lang.String r1 = "Fitness"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00fa
            goto L_0x050b
        L_0x00fa:
            r0 = 2131233534(0x7f080afe, float:1.8083208E38)
            goto L_0x050b
        L_0x00ff:
            java.lang.String r1 = "Cable Box"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0109
            goto L_0x050b
        L_0x0109:
            r0 = 2131233352(0x7f080a48, float:1.808284E38)
            goto L_0x050b
        L_0x010e:
            java.lang.String r1 = "Television"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0118
            goto L_0x050b
        L_0x0118:
            r0 = 2131233634(0x7f080b62, float:1.8083411E38)
            goto L_0x050b
        L_0x011d:
            java.lang.String r1 = "IoT Device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0127:
            java.lang.String r1 = "Photo Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0131
            goto L_0x050b
        L_0x0131:
            r0 = 2131233576(0x7f080b28, float:1.8083293E38)
            goto L_0x050b
        L_0x0136:
            java.lang.String r1 = "entertainment"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x0140:
            java.lang.String r1 = "Satellite"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x014a
            goto L_0x050b
        L_0x014a:
            r0 = 2131233596(0x7f080b3c, float:1.8083334E38)
            goto L_0x050b
        L_0x014f:
            java.lang.String r1 = "Voice Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0159
            goto L_0x050b
        L_0x0159:
            r0 = 2131233644(0x7f080b6c, float:1.8083431E38)
            goto L_0x050b
        L_0x015e:
            java.lang.String r1 = "Remote Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0168
            goto L_0x050b
        L_0x0168:
            r0 = 2131233590(0x7f080b36, float:1.8083322E38)
            goto L_0x050b
        L_0x016d:
            java.lang.String r1 = "Industry"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0177
            goto L_0x050b
        L_0x0177:
            r0 = 2131233546(0x7f080b0a, float:1.8083233E38)
            goto L_0x050b
        L_0x017c:
            java.lang.String r1 = "Smart Plug"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0186
            goto L_0x050b
        L_0x0186:
            r0 = 2131233616(0x7f080b50, float:1.8083375E38)
            goto L_0x050b
        L_0x018b:
            java.lang.String r1 = "Smart Lock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0195
            goto L_0x050b
        L_0x0195:
            r0 = 2131233612(0x7f080b4c, float:1.8083366E38)
            goto L_0x050b
        L_0x019a:
            java.lang.String r1 = "Smart Home"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x01a4:
            java.lang.String r1 = "phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x01ae:
            java.lang.String r1 = "other"
            goto L_0x0074
        L_0x01b2:
            java.lang.String r1 = "Scale"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01bc
            goto L_0x050b
        L_0x01bc:
            r0 = 2131233598(0x7f080b3e, float:1.8083338E38)
            goto L_0x050b
        L_0x01c1:
            java.lang.String r1 = "Robot"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01cb
            goto L_0x050b
        L_0x01cb:
            r0 = 2131233592(0x7f080b38, float:1.8083326E38)
            goto L_0x050b
        L_0x01d0:
            java.lang.String r1 = "Radio"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01da
            goto L_0x050b
        L_0x01da:
            r0 = 2131233588(0x7f080b34, float:1.8083318E38)
            goto L_0x050b
        L_0x01df:
            java.lang.String r1 = "Other"
            goto L_0x0074
        L_0x01e3:
            java.lang.String r1 = "Modem"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01ed
            goto L_0x050b
        L_0x01ed:
            r0 = 2131233562(0x7f080b1a, float:1.8083265E38)
            goto L_0x050b
        L_0x01f2:
            java.lang.String r1 = "Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x01fc:
            java.lang.String r1 = "Clock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0206
            goto L_0x050b
        L_0x0206:
            r0 = 2131233356(0x7f080a4c, float:1.8082847E38)
            goto L_0x050b
        L_0x020b:
            java.lang.String r1 = "Alarm"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0215
            goto L_0x050b
        L_0x0215:
            r0 = 2131233342(0x7f080a3e, float:1.8082819E38)
            goto L_0x050b
        L_0x021a:
            java.lang.String r1 = "VPN"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0224
            goto L_0x050b
        L_0x0224:
            r0 = 2131233646(0x7f080b6e, float:1.8083435E38)
            goto L_0x050b
        L_0x0229:
            java.lang.String r1 = "USB"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0233
            goto L_0x050b
        L_0x0233:
            r0 = 2131233642(0x7f080b6a, float:1.8083427E38)
            goto L_0x050b
        L_0x0238:
            java.lang.String r1 = "Toy"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0242
            goto L_0x050b
        L_0x0242:
            r0 = 2131233640(0x7f080b68, float:1.8083423E38)
            goto L_0x050b
        L_0x0247:
            java.lang.String r1 = "POS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0251
            goto L_0x050b
        L_0x0251:
            r0 = 2131233580(0x7f080b2c, float:1.8083302E38)
            goto L_0x050b
        L_0x0256:
            java.lang.String r1 = "Mic"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0260
            goto L_0x050b
        L_0x0260:
            r0 = 2131233558(0x7f080b16, float:1.8083257E38)
            goto L_0x050b
        L_0x0265:
            java.lang.String r1 = "NAS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x026f
            goto L_0x050b
        L_0x026f:
            r0 = 2131233568(0x7f080b20, float:1.8083277E38)
            goto L_0x050b
        L_0x0274:
            java.lang.String r1 = "Fax"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x027e
            goto L_0x050b
        L_0x027e:
            r0 = 2131233530(0x7f080afa, float:1.80832E38)
            goto L_0x050b
        L_0x0283:
            java.lang.String r1 = "Car"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x028d
            goto L_0x050b
        L_0x028d:
            r0 = 2131233354(0x7f080a4a, float:1.8082843E38)
            goto L_0x050b
        L_0x0292:
            java.lang.String r1 = "pc"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x029c:
            java.lang.String r1 = "Wi-Fi Extender"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02a6
            goto L_0x050b
        L_0x02a6:
            r0 = 2131233654(0x7f080b76, float:1.8083452E38)
            goto L_0x050b
        L_0x02ab:
            java.lang.String r1 = "Photo Display"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02b5
            goto L_0x050b
        L_0x02b5:
            r0 = 2131233578(0x7f080b2a, float:1.8083297E38)
            goto L_0x050b
        L_0x02ba:
            java.lang.String r1 = "Health Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02c4
            goto L_0x050b
        L_0x02c4:
            r0 = 2131233542(0x7f080b06, float:1.8083224E38)
            goto L_0x050b
        L_0x02c9:
            java.lang.String r1 = "Smart Watch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02d3
            goto L_0x050b
        L_0x02d3:
            r0 = 2131233620(0x7f080b54, float:1.8083383E38)
            goto L_0x050b
        L_0x02d8:
            java.lang.String r1 = "printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x02e2:
            r0 = r2
            goto L_0x050b
        L_0x02e5:
            java.lang.String r1 = "Smart Meter"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02ef
            goto L_0x050b
        L_0x02ef:
            r0 = 2131233614(0x7f080b4e, float:1.808337E38)
            goto L_0x050b
        L_0x02f4:
            java.lang.String r1 = "Smart Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x02fe:
            r0 = r3
            goto L_0x050b
        L_0x0301:
            java.lang.String r1 = "Solar Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x030b
            goto L_0x050b
        L_0x030b:
            r0 = 2131233624(0x7f080b58, float:1.808339E38)
            goto L_0x050b
        L_0x0310:
            java.lang.String r1 = "Firewall"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x031a
            goto L_0x050b
        L_0x031a:
            r0 = 2131233532(0x7f080afc, float:1.8083204E38)
            goto L_0x050b
        L_0x031f:
            java.lang.String r1 = "Computer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x0329:
            r0 = r4
            goto L_0x050b
        L_0x032c:
            java.lang.String r1 = "iot_device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0336:
            r0 = r9
            goto L_0x050b
        L_0x0339:
            java.lang.String r1 = "e-Reader"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0343
            goto L_0x050b
        L_0x0343:
            r0 = 2131233526(0x7f080af6, float:1.8083192E38)
            goto L_0x050b
        L_0x0348:
            java.lang.String r1 = "Wearable"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0352
            goto L_0x050b
        L_0x0352:
            r0 = 2131233650(0x7f080b72, float:1.8083443E38)
            goto L_0x050b
        L_0x0357:
            java.lang.String r1 = "Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0361
            goto L_0x050b
        L_0x0361:
            r0 = 2131233600(0x7f080b40, float:1.8083342E38)
            goto L_0x050b
        L_0x0366:
            java.lang.String r1 = "Media Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0370
            goto L_0x050b
        L_0x0370:
            r0 = 2131233556(0x7f080b14, float:1.8083253E38)
            goto L_0x050b
        L_0x0375:
            java.lang.String r1 = "IP Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x037f
            goto L_0x050b
        L_0x037f:
            r0 = 2131233550(0x7f080b0e, float:1.808324E38)
            goto L_0x050b
        L_0x0384:
            java.lang.String r1 = "Network"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x038e
            goto L_0x050b
        L_0x038e:
            r0 = 2131233570(0x7f080b22, float:1.8083281E38)
            goto L_0x050b
        L_0x0393:
            java.lang.String r1 = "Sprinkler"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x039d
            goto L_0x050b
        L_0x039d:
            r0 = 2131233626(0x7f080b5a, float:1.8083395E38)
            goto L_0x050b
        L_0x03a2:
            java.lang.String r1 = "tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x03ac:
            java.lang.String r1 = "Audio & Video"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x03b6:
            r0 = r5
            goto L_0x050b
        L_0x03b9:
            java.lang.String r1 = "Engineering"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03c3
            goto L_0x050b
        L_0x03c3:
            r0 = 2131233528(0x7f080af8, float:1.8083196E38)
            goto L_0x050b
        L_0x03c8:
            java.lang.String r1 = "Smart Washer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03d2
            goto L_0x050b
        L_0x03d2:
            r0 = 2131233618(0x7f080b52, float:1.8083379E38)
            goto L_0x050b
        L_0x03d7:
            java.lang.String r1 = "Pet Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03e1
            goto L_0x050b
        L_0x03e1:
            r0 = 2131233574(0x7f080b26, float:1.808329E38)
            goto L_0x050b
        L_0x03e6:
            java.lang.String r1 = "Desktop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03f0
            goto L_0x050b
        L_0x03f0:
            r0 = 2131233362(0x7f080a52, float:1.808286E38)
            goto L_0x050b
        L_0x03f5:
            java.lang.String r1 = "laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x03ff:
            java.lang.String r1 = "Disc Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0409
            goto L_0x050b
        L_0x0409:
            r0 = 2131233522(0x7f080af2, float:1.8083184E38)
            goto L_0x050b
        L_0x040e:
            java.lang.String r1 = "Thermostat"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0418
            goto L_0x050b
        L_0x0418:
            r0 = 2131233636(0x7f080b64, float:1.8083415E38)
            goto L_0x050b
        L_0x041d:
            java.lang.String r1 = "MP3 Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0427
            goto L_0x050b
        L_0x0427:
            r0 = 2131233566(0x7f080b1e, float:1.8083273E38)
            goto L_0x050b
        L_0x042c:
            java.lang.String r1 = "Water Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0436
            goto L_0x050b
        L_0x0436:
            r0 = 2131233648(0x7f080b70, float:1.808344E38)
            goto L_0x050b
        L_0x043b:
            java.lang.String r1 = "Baby Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0445
            goto L_0x050b
        L_0x0445:
            r0 = 2131233348(0x7f080a44, float:1.808283E38)
            goto L_0x050b
        L_0x044a:
            java.lang.String r1 = "Game Console"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0454
            goto L_0x050b
        L_0x0454:
            r0 = 2131233536(0x7f080b00, float:1.8083212E38)
            goto L_0x050b
        L_0x0459:
            java.lang.String r1 = "Smart Fridge"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0463
            goto L_0x050b
        L_0x0463:
            r0 = 2131233608(0x7f080b48, float:1.8083358E38)
            goto L_0x050b
        L_0x0468:
            java.lang.String r1 = "Streaming Dongle"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0472
            goto L_0x050b
        L_0x0472:
            r0 = 2131233628(0x7f080b5c, float:1.8083399E38)
            goto L_0x050b
        L_0x0477:
            java.lang.String r1 = "Controller"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0481
            goto L_0x050b
        L_0x0481:
            r0 = 2131233360(0x7f080a50, float:1.8082855E38)
            goto L_0x050b
        L_0x0486:
            java.lang.String r1 = "Tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x0490:
            r0 = r6
            goto L_0x050b
        L_0x0493:
            java.lang.String r1 = "Switch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x049d
            goto L_0x050b
        L_0x049d:
            r0 = 2131233630(0x7f080b5e, float:1.8083403E38)
            goto L_0x050b
        L_0x04a2:
            java.lang.String r1 = "Server"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ac
            goto L_0x050b
        L_0x04ac:
            r0 = 2131233604(0x7f080b44, float:1.808335E38)
            goto L_0x050b
        L_0x04b1:
            java.lang.String r1 = "Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ba
            goto L_0x050b
        L_0x04ba:
            r0 = 2131233602(0x7f080b42, float:1.8083346E38)
            goto L_0x050b
        L_0x04be:
            java.lang.String r1 = "Router"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04c7
            goto L_0x050b
        L_0x04c7:
            r0 = 2131233594(0x7f080b3a, float:1.808333E38)
            goto L_0x050b
        L_0x04cb:
            java.lang.String r1 = "Smart Cleaner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04d4
            goto L_0x050b
        L_0x04d4:
            r0 = 2131233606(0x7f080b46, float:1.8083354E38)
            goto L_0x050b
        L_0x04d8:
            java.lang.String r1 = "Others"
            goto L_0x0074
        L_0x04dc:
            java.lang.String r1 = "Mobile"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x04e5:
            r0 = r7
            goto L_0x050b
        L_0x04e7:
            java.lang.String r1 = "Laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x04f0:
            r0 = r8
            goto L_0x050b
        L_0x04f2:
            java.lang.String r1 = "Smoke Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04fb
            goto L_0x050b
        L_0x04fb:
            r0 = 2131233622(0x7f080b56, float:1.8083387E38)
            goto L_0x050b
        L_0x04ff:
            java.lang.String r1 = "Motion Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0508
            goto L_0x050b
        L_0x0508:
            r0 = 2131233564(0x7f080b1c, float:1.808327E38)
        L_0x050b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.q(java.lang.String):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0074, code lost:
        r10 = r10.equals(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_other_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_printer_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_smart_light_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_computer_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_iot_device_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_audio_video_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_tablet_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_mobile_offline;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        return com.tplink.tpm5.R.drawable.svg_fing_client_laptop_offline;
     */
    @androidx.annotation.DrawableRes
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int r(@org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            r0 = 2131233573(0x7f080b25, float:1.8083287E38)
            if (r10 != 0) goto L_0x0006
            return r0
        L_0x0006:
            int r1 = r10.hashCode()
            r2 = 2131233585(0x7f080b31, float:1.8083312E38)
            r3 = 2131233611(0x7f080b4b, float:1.8083364E38)
            r4 = 2131233359(0x7f080a4f, float:1.8082853E38)
            r5 = 2131233347(0x7f080a43, float:1.8082829E38)
            r6 = 2131233633(0x7f080b61, float:1.808341E38)
            r7 = 2131233561(0x7f080b19, float:1.8083263E38)
            r8 = 2131233555(0x7f080b13, float:1.808325E38)
            r9 = 2131233549(0x7f080b0d, float:1.8083239E38)
            switch(r1) {
                case -2097110800: goto L_0x04ff;
                case -2043901033: goto L_0x04f2;
                case -2026118662: goto L_0x04e7;
                case -1984987966: goto L_0x04dc;
                case -1922936957: goto L_0x04d8;
                case -1880328929: goto L_0x04cb;
                case -1841265815: goto L_0x04be;
                case -1822081062: goto L_0x04b1;
                case -1821959325: goto L_0x04a2;
                case -1805606060: goto L_0x0493;
                case -1797510522: goto L_0x0486;
                case -1664073796: goto L_0x0477;
                case -1575154245: goto L_0x0468;
                case -1493126020: goto L_0x0459;
                case -1488541911: goto L_0x044a;
                case -1476848624: goto L_0x043b;
                case -1430216925: goto L_0x042c;
                case -1396664783: goto L_0x041d;
                case -1365917577: goto L_0x040e;
                case -1323563060: goto L_0x03ff;
                case -1109985830: goto L_0x03f5;
                case -1073207300: goto L_0x03e6;
                case -1065174247: goto L_0x03d7;
                case -1021828605: goto L_0x03c8;
                case -920488205: goto L_0x03b9;
                case -898550409: goto L_0x03ac;
                case -881377690: goto L_0x03a2;
                case -861455800: goto L_0x0393;
                case -786828786: goto L_0x0384;
                case -762854306: goto L_0x0375;
                case -752358691: goto L_0x0366;
                case -719352354: goto L_0x0357;
                case -665468551: goto L_0x0348;
                case -637967541: goto L_0x0339;
                case -542181465: goto L_0x032c;
                case -534518981: goto L_0x031f;
                case -498081504: goto L_0x0310;
                case -454728027: goto L_0x0301;
                case -319988801: goto L_0x02f4;
                case -319172046: goto L_0x02e5;
                case -314718182: goto L_0x02d8;
                case -310056072: goto L_0x02c9;
                case -251616362: goto L_0x02ba;
                case -163747692: goto L_0x02ab;
                case -119588439: goto L_0x029c;
                case 3571: goto L_0x0292;
                case 67508: goto L_0x0283;
                case 70397: goto L_0x0274;
                case 77056: goto L_0x0265;
                case 77351: goto L_0x0256;
                case 79412: goto L_0x0247;
                case 84286: goto L_0x0238;
                case 84324: goto L_0x0229;
                case 85204: goto L_0x021a;
                case 63343153: goto L_0x020b;
                case 65203182: goto L_0x01fc;
                case 73417974: goto L_0x01f2;
                case 74517258: goto L_0x01e3;
                case 76517104: goto L_0x01df;
                case 78717915: goto L_0x01d0;
                case 79133258: goto L_0x01c1;
                case 79698218: goto L_0x01b2;
                case 106069776: goto L_0x01ae;
                case 106642798: goto L_0x01a4;
                case 128111894: goto L_0x019a;
                case 128230754: goto L_0x018b;
                case 128347589: goto L_0x017c;
                case 191800830: goto L_0x016d;
                case 283490179: goto L_0x015e;
                case 391403567: goto L_0x014f;
                case 424864027: goto L_0x0140;
                case 500006792: goto L_0x0136;
                case 512700691: goto L_0x0127;
                case 521637640: goto L_0x011d;
                case 675714098: goto L_0x010e;
                case 675804968: goto L_0x00ff;
                case 817315272: goto L_0x00f0;
                case 1002785310: goto L_0x00e1;
                case 1109137052: goto L_0x00d2;
                case 1266816465: goto L_0x00c3;
                case 1286046962: goto L_0x00b4;
                case 1318609431: goto L_0x00a5;
                case 1349935098: goto L_0x009b;
                case 1379812394: goto L_0x0098;
                case 1423700168: goto L_0x0089;
                case 1475534372: goto L_0x007a;
                case 1584505271: goto L_0x0072;
                case 1650176277: goto L_0x0063;
                case 1861618083: goto L_0x0054;
                case 1936706219: goto L_0x0045;
                case 2002735594: goto L_0x0036;
                case 2125743943: goto L_0x0027;
                default: goto L_0x0025;
            }
        L_0x0025:
            goto L_0x050b
        L_0x0027:
            java.lang.String r1 = "Garage"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0031
            goto L_0x050b
        L_0x0031:
            r0 = 2131233539(0x7f080b03, float:1.8083218E38)
            goto L_0x050b
        L_0x0036:
            java.lang.String r1 = "Power System"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0040
            goto L_0x050b
        L_0x0040:
            r0 = 2131233583(0x7f080b2f, float:1.8083308E38)
            goto L_0x050b
        L_0x0045:
            java.lang.String r1 = "Audio Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x004f
            goto L_0x050b
        L_0x004f:
            r0 = 2131233345(0x7f080a41, float:1.8082825E38)
            goto L_0x050b
        L_0x0054:
            java.lang.String r1 = "Touch Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x005e
            goto L_0x050b
        L_0x005e:
            r0 = 2131233639(0x7f080b67, float:1.8083421E38)
            goto L_0x050b
        L_0x0063:
            java.lang.String r1 = "IP Phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x006d
            goto L_0x050b
        L_0x006d:
            r0 = 2131233553(0x7f080b11, float:1.8083247E38)
            goto L_0x050b
        L_0x0072:
            java.lang.String r1 = "Generic"
        L_0x0074:
            boolean r10 = r10.equals(r1)
            goto L_0x050b
        L_0x007a:
            java.lang.String r1 = "Gateway"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0084
            goto L_0x050b
        L_0x0084:
            r0 = 2131233541(0x7f080b05, float:1.8083222E38)
            goto L_0x050b
        L_0x0089:
            java.lang.String r1 = "Weather Station"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0093
            goto L_0x050b
        L_0x0093:
            r0 = 2131233653(0x7f080b75, float:1.808345E38)
            goto L_0x050b
        L_0x0098:
            java.lang.String r1 = "Unknown"
            goto L_0x0074
        L_0x009b:
            java.lang.String r1 = "Printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x00a5:
            java.lang.String r1 = "Home & Office"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00af
            goto L_0x050b
        L_0x00af:
            r0 = 2131233545(0x7f080b09, float:1.808323E38)
            goto L_0x050b
        L_0x00b4:
            java.lang.String r1 = "Air Conditioner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00be
            goto L_0x050b
        L_0x00be:
            r0 = 2131233341(0x7f080a3d, float:1.8082817E38)
            goto L_0x050b
        L_0x00c3:
            java.lang.String r1 = "Doorbell"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00cd
            goto L_0x050b
        L_0x00cd:
            r0 = 2131233525(0x7f080af5, float:1.808319E38)
            goto L_0x050b
        L_0x00d2:
            java.lang.String r1 = "Projector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00dc
            goto L_0x050b
        L_0x00dc:
            r0 = 2131233587(0x7f080b33, float:1.8083316E38)
            goto L_0x050b
        L_0x00e1:
            java.lang.String r1 = "Barcode Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00eb
            goto L_0x050b
        L_0x00eb:
            r0 = 2131233351(0x7f080a47, float:1.8082837E38)
            goto L_0x050b
        L_0x00f0:
            java.lang.String r1 = "Fitness"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00fa
            goto L_0x050b
        L_0x00fa:
            r0 = 2131233535(0x7f080aff, float:1.808321E38)
            goto L_0x050b
        L_0x00ff:
            java.lang.String r1 = "Cable Box"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0109
            goto L_0x050b
        L_0x0109:
            r0 = 2131233353(0x7f080a49, float:1.8082841E38)
            goto L_0x050b
        L_0x010e:
            java.lang.String r1 = "Television"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0118
            goto L_0x050b
        L_0x0118:
            r0 = 2131233635(0x7f080b63, float:1.8083413E38)
            goto L_0x050b
        L_0x011d:
            java.lang.String r1 = "IoT Device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0127:
            java.lang.String r1 = "Photo Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0131
            goto L_0x050b
        L_0x0131:
            r0 = 2131233577(0x7f080b29, float:1.8083295E38)
            goto L_0x050b
        L_0x0136:
            java.lang.String r1 = "entertainment"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x0140:
            java.lang.String r1 = "Satellite"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x014a
            goto L_0x050b
        L_0x014a:
            r0 = 2131233597(0x7f080b3d, float:1.8083336E38)
            goto L_0x050b
        L_0x014f:
            java.lang.String r1 = "Voice Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0159
            goto L_0x050b
        L_0x0159:
            r0 = 2131233645(0x7f080b6d, float:1.8083433E38)
            goto L_0x050b
        L_0x015e:
            java.lang.String r1 = "Remote Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0168
            goto L_0x050b
        L_0x0168:
            r0 = 2131233591(0x7f080b37, float:1.8083324E38)
            goto L_0x050b
        L_0x016d:
            java.lang.String r1 = "Industry"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0177
            goto L_0x050b
        L_0x0177:
            r0 = 2131233547(0x7f080b0b, float:1.8083235E38)
            goto L_0x050b
        L_0x017c:
            java.lang.String r1 = "Smart Plug"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0186
            goto L_0x050b
        L_0x0186:
            r0 = 2131233617(0x7f080b51, float:1.8083377E38)
            goto L_0x050b
        L_0x018b:
            java.lang.String r1 = "Smart Lock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0195
            goto L_0x050b
        L_0x0195:
            r0 = 2131233613(0x7f080b4d, float:1.8083368E38)
            goto L_0x050b
        L_0x019a:
            java.lang.String r1 = "Smart Home"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x01a4:
            java.lang.String r1 = "phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x01ae:
            java.lang.String r1 = "other"
            goto L_0x0074
        L_0x01b2:
            java.lang.String r1 = "Scale"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01bc
            goto L_0x050b
        L_0x01bc:
            r0 = 2131233599(0x7f080b3f, float:1.808334E38)
            goto L_0x050b
        L_0x01c1:
            java.lang.String r1 = "Robot"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01cb
            goto L_0x050b
        L_0x01cb:
            r0 = 2131233593(0x7f080b39, float:1.8083328E38)
            goto L_0x050b
        L_0x01d0:
            java.lang.String r1 = "Radio"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01da
            goto L_0x050b
        L_0x01da:
            r0 = 2131233589(0x7f080b35, float:1.808332E38)
            goto L_0x050b
        L_0x01df:
            java.lang.String r1 = "Other"
            goto L_0x0074
        L_0x01e3:
            java.lang.String r1 = "Modem"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01ed
            goto L_0x050b
        L_0x01ed:
            r0 = 2131233563(0x7f080b1b, float:1.8083267E38)
            goto L_0x050b
        L_0x01f2:
            java.lang.String r1 = "Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x01fc:
            java.lang.String r1 = "Clock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0206
            goto L_0x050b
        L_0x0206:
            r0 = 2131233357(0x7f080a4d, float:1.808285E38)
            goto L_0x050b
        L_0x020b:
            java.lang.String r1 = "Alarm"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0215
            goto L_0x050b
        L_0x0215:
            r0 = 2131233343(0x7f080a3f, float:1.808282E38)
            goto L_0x050b
        L_0x021a:
            java.lang.String r1 = "VPN"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0224
            goto L_0x050b
        L_0x0224:
            r0 = 2131233647(0x7f080b6f, float:1.8083437E38)
            goto L_0x050b
        L_0x0229:
            java.lang.String r1 = "USB"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0233
            goto L_0x050b
        L_0x0233:
            r0 = 2131233643(0x7f080b6b, float:1.808343E38)
            goto L_0x050b
        L_0x0238:
            java.lang.String r1 = "Toy"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0242
            goto L_0x050b
        L_0x0242:
            r0 = 2131233641(0x7f080b69, float:1.8083425E38)
            goto L_0x050b
        L_0x0247:
            java.lang.String r1 = "POS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0251
            goto L_0x050b
        L_0x0251:
            r0 = 2131233581(0x7f080b2d, float:1.8083304E38)
            goto L_0x050b
        L_0x0256:
            java.lang.String r1 = "Mic"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0260
            goto L_0x050b
        L_0x0260:
            r0 = 2131233559(0x7f080b17, float:1.8083259E38)
            goto L_0x050b
        L_0x0265:
            java.lang.String r1 = "NAS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x026f
            goto L_0x050b
        L_0x026f:
            r0 = 2131233569(0x7f080b21, float:1.808328E38)
            goto L_0x050b
        L_0x0274:
            java.lang.String r1 = "Fax"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x027e
            goto L_0x050b
        L_0x027e:
            r0 = 2131233531(0x7f080afb, float:1.8083202E38)
            goto L_0x050b
        L_0x0283:
            java.lang.String r1 = "Car"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x028d
            goto L_0x050b
        L_0x028d:
            r0 = 2131233355(0x7f080a4b, float:1.8082845E38)
            goto L_0x050b
        L_0x0292:
            java.lang.String r1 = "pc"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x029c:
            java.lang.String r1 = "Wi-Fi Extender"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02a6
            goto L_0x050b
        L_0x02a6:
            r0 = 2131233655(0x7f080b77, float:1.8083454E38)
            goto L_0x050b
        L_0x02ab:
            java.lang.String r1 = "Photo Display"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02b5
            goto L_0x050b
        L_0x02b5:
            r0 = 2131233579(0x7f080b2b, float:1.80833E38)
            goto L_0x050b
        L_0x02ba:
            java.lang.String r1 = "Health Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02c4
            goto L_0x050b
        L_0x02c4:
            r0 = 2131233543(0x7f080b07, float:1.8083226E38)
            goto L_0x050b
        L_0x02c9:
            java.lang.String r1 = "Smart Watch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02d3
            goto L_0x050b
        L_0x02d3:
            r0 = 2131233621(0x7f080b55, float:1.8083385E38)
            goto L_0x050b
        L_0x02d8:
            java.lang.String r1 = "printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x02e2:
            r0 = r2
            goto L_0x050b
        L_0x02e5:
            java.lang.String r1 = "Smart Meter"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02ef
            goto L_0x050b
        L_0x02ef:
            r0 = 2131233615(0x7f080b4f, float:1.8083373E38)
            goto L_0x050b
        L_0x02f4:
            java.lang.String r1 = "Smart Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x02fe:
            r0 = r3
            goto L_0x050b
        L_0x0301:
            java.lang.String r1 = "Solar Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x030b
            goto L_0x050b
        L_0x030b:
            r0 = 2131233625(0x7f080b59, float:1.8083393E38)
            goto L_0x050b
        L_0x0310:
            java.lang.String r1 = "Firewall"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x031a
            goto L_0x050b
        L_0x031a:
            r0 = 2131233533(0x7f080afd, float:1.8083206E38)
            goto L_0x050b
        L_0x031f:
            java.lang.String r1 = "Computer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x0329:
            r0 = r4
            goto L_0x050b
        L_0x032c:
            java.lang.String r1 = "iot_device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0336:
            r0 = r9
            goto L_0x050b
        L_0x0339:
            java.lang.String r1 = "e-Reader"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0343
            goto L_0x050b
        L_0x0343:
            r0 = 2131233527(0x7f080af7, float:1.8083194E38)
            goto L_0x050b
        L_0x0348:
            java.lang.String r1 = "Wearable"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0352
            goto L_0x050b
        L_0x0352:
            r0 = 2131233651(0x7f080b73, float:1.8083446E38)
            goto L_0x050b
        L_0x0357:
            java.lang.String r1 = "Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0361
            goto L_0x050b
        L_0x0361:
            r0 = 2131233601(0x7f080b41, float:1.8083344E38)
            goto L_0x050b
        L_0x0366:
            java.lang.String r1 = "Media Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0370
            goto L_0x050b
        L_0x0370:
            r0 = 2131233557(0x7f080b15, float:1.8083255E38)
            goto L_0x050b
        L_0x0375:
            java.lang.String r1 = "IP Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x037f
            goto L_0x050b
        L_0x037f:
            r0 = 2131233551(0x7f080b0f, float:1.8083243E38)
            goto L_0x050b
        L_0x0384:
            java.lang.String r1 = "Network"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x038e
            goto L_0x050b
        L_0x038e:
            r0 = 2131233571(0x7f080b23, float:1.8083283E38)
            goto L_0x050b
        L_0x0393:
            java.lang.String r1 = "Sprinkler"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x039d
            goto L_0x050b
        L_0x039d:
            r0 = 2131233627(0x7f080b5b, float:1.8083397E38)
            goto L_0x050b
        L_0x03a2:
            java.lang.String r1 = "tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x03ac:
            java.lang.String r1 = "Audio & Video"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x03b6:
            r0 = r5
            goto L_0x050b
        L_0x03b9:
            java.lang.String r1 = "Engineering"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03c3
            goto L_0x050b
        L_0x03c3:
            r0 = 2131233529(0x7f080af9, float:1.8083198E38)
            goto L_0x050b
        L_0x03c8:
            java.lang.String r1 = "Smart Washer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03d2
            goto L_0x050b
        L_0x03d2:
            r0 = 2131233619(0x7f080b53, float:1.808338E38)
            goto L_0x050b
        L_0x03d7:
            java.lang.String r1 = "Pet Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03e1
            goto L_0x050b
        L_0x03e1:
            r0 = 2131233575(0x7f080b27, float:1.8083291E38)
            goto L_0x050b
        L_0x03e6:
            java.lang.String r1 = "Desktop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03f0
            goto L_0x050b
        L_0x03f0:
            r0 = 2131233363(0x7f080a53, float:1.8082861E38)
            goto L_0x050b
        L_0x03f5:
            java.lang.String r1 = "laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x03ff:
            java.lang.String r1 = "Disc Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0409
            goto L_0x050b
        L_0x0409:
            r0 = 2131233523(0x7f080af3, float:1.8083186E38)
            goto L_0x050b
        L_0x040e:
            java.lang.String r1 = "Thermostat"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0418
            goto L_0x050b
        L_0x0418:
            r0 = 2131233637(0x7f080b65, float:1.8083417E38)
            goto L_0x050b
        L_0x041d:
            java.lang.String r1 = "MP3 Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0427
            goto L_0x050b
        L_0x0427:
            r0 = 2131233567(0x7f080b1f, float:1.8083275E38)
            goto L_0x050b
        L_0x042c:
            java.lang.String r1 = "Water Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0436
            goto L_0x050b
        L_0x0436:
            r0 = 2131233649(0x7f080b71, float:1.8083441E38)
            goto L_0x050b
        L_0x043b:
            java.lang.String r1 = "Baby Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0445
            goto L_0x050b
        L_0x0445:
            r0 = 2131233349(0x7f080a45, float:1.8082833E38)
            goto L_0x050b
        L_0x044a:
            java.lang.String r1 = "Game Console"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0454
            goto L_0x050b
        L_0x0454:
            r0 = 2131233537(0x7f080b01, float:1.8083214E38)
            goto L_0x050b
        L_0x0459:
            java.lang.String r1 = "Smart Fridge"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0463
            goto L_0x050b
        L_0x0463:
            r0 = 2131233609(0x7f080b49, float:1.808336E38)
            goto L_0x050b
        L_0x0468:
            java.lang.String r1 = "Streaming Dongle"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0472
            goto L_0x050b
        L_0x0472:
            r0 = 2131233629(0x7f080b5d, float:1.80834E38)
            goto L_0x050b
        L_0x0477:
            java.lang.String r1 = "Controller"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0481
            goto L_0x050b
        L_0x0481:
            r0 = 2131233361(0x7f080a51, float:1.8082857E38)
            goto L_0x050b
        L_0x0486:
            java.lang.String r1 = "Tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x0490:
            r0 = r6
            goto L_0x050b
        L_0x0493:
            java.lang.String r1 = "Switch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x049d
            goto L_0x050b
        L_0x049d:
            r0 = 2131233631(0x7f080b5f, float:1.8083405E38)
            goto L_0x050b
        L_0x04a2:
            java.lang.String r1 = "Server"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ac
            goto L_0x050b
        L_0x04ac:
            r0 = 2131233605(0x7f080b45, float:1.8083352E38)
            goto L_0x050b
        L_0x04b1:
            java.lang.String r1 = "Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ba
            goto L_0x050b
        L_0x04ba:
            r0 = 2131233603(0x7f080b43, float:1.8083348E38)
            goto L_0x050b
        L_0x04be:
            java.lang.String r1 = "Router"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04c7
            goto L_0x050b
        L_0x04c7:
            r0 = 2131233595(0x7f080b3b, float:1.8083332E38)
            goto L_0x050b
        L_0x04cb:
            java.lang.String r1 = "Smart Cleaner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04d4
            goto L_0x050b
        L_0x04d4:
            r0 = 2131233607(0x7f080b47, float:1.8083356E38)
            goto L_0x050b
        L_0x04d8:
            java.lang.String r1 = "Others"
            goto L_0x0074
        L_0x04dc:
            java.lang.String r1 = "Mobile"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x04e5:
            r0 = r7
            goto L_0x050b
        L_0x04e7:
            java.lang.String r1 = "Laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x04f0:
            r0 = r8
            goto L_0x050b
        L_0x04f2:
            java.lang.String r1 = "Smoke Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04fb
            goto L_0x050b
        L_0x04fb:
            r0 = 2131233623(0x7f080b57, float:1.8083389E38)
            goto L_0x050b
        L_0x04ff:
            java.lang.String r1 = "Motion Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0508
            goto L_0x050b
        L_0x0508:
            r0 = 2131233565(0x7f080b1d, float:1.8083271E38)
        L_0x050b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.r(java.lang.String):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0074, code lost:
        r10 = r10.equals(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_other;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_printer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_smart_light;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_computer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_iot_device;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_audio_video;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_tablet;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_mobile;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        return com.tplink.tpm5.R.string.fing_client_type_laptop;
     */
    @androidx.annotation.StringRes
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int s(@org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            r0 = 2131954019(0x7f130963, float:1.9544525E38)
            if (r10 != 0) goto L_0x0006
            return r0
        L_0x0006:
            int r1 = r10.hashCode()
            r2 = 2131954025(0x7f130969, float:1.9544538E38)
            r3 = 2131954038(0x7f130976, float:1.9544564E38)
            r4 = 2131953991(0x7f130947, float:1.9544469E38)
            r5 = 2131953985(0x7f130941, float:1.9544456E38)
            r6 = 2131954049(0x7f130981, float:1.9544586E38)
            r7 = 2131954013(0x7f13095d, float:1.9544513E38)
            r8 = 2131954010(0x7f13095a, float:1.9544507E38)
            r9 = 2131954007(0x7f130957, float:1.9544501E38)
            switch(r1) {
                case -2097110800: goto L_0x04ff;
                case -2043901033: goto L_0x04f2;
                case -2026118662: goto L_0x04e7;
                case -1984987966: goto L_0x04dc;
                case -1922936957: goto L_0x04d8;
                case -1880328929: goto L_0x04cb;
                case -1841265815: goto L_0x04be;
                case -1822081062: goto L_0x04b1;
                case -1821959325: goto L_0x04a2;
                case -1805606060: goto L_0x0493;
                case -1797510522: goto L_0x0486;
                case -1664073796: goto L_0x0477;
                case -1575154245: goto L_0x0468;
                case -1493126020: goto L_0x0459;
                case -1488541911: goto L_0x044a;
                case -1476848624: goto L_0x043b;
                case -1430216925: goto L_0x042c;
                case -1396664783: goto L_0x041d;
                case -1365917577: goto L_0x040e;
                case -1323563060: goto L_0x03ff;
                case -1109985830: goto L_0x03f5;
                case -1073207300: goto L_0x03e6;
                case -1065174247: goto L_0x03d7;
                case -1021828605: goto L_0x03c8;
                case -920488205: goto L_0x03b9;
                case -898550409: goto L_0x03ac;
                case -881377690: goto L_0x03a2;
                case -861455800: goto L_0x0393;
                case -786828786: goto L_0x0384;
                case -762854306: goto L_0x0375;
                case -752358691: goto L_0x0366;
                case -719352354: goto L_0x0357;
                case -665468551: goto L_0x0348;
                case -637967541: goto L_0x0339;
                case -542181465: goto L_0x032c;
                case -534518981: goto L_0x031f;
                case -498081504: goto L_0x0310;
                case -454728027: goto L_0x0301;
                case -319988801: goto L_0x02f4;
                case -319172046: goto L_0x02e5;
                case -314718182: goto L_0x02d8;
                case -310056072: goto L_0x02c9;
                case -251616362: goto L_0x02ba;
                case -163747692: goto L_0x02ab;
                case -119588439: goto L_0x029c;
                case 3571: goto L_0x0292;
                case 67508: goto L_0x0283;
                case 70397: goto L_0x0274;
                case 77056: goto L_0x0265;
                case 77351: goto L_0x0256;
                case 79412: goto L_0x0247;
                case 84286: goto L_0x0238;
                case 84324: goto L_0x0229;
                case 85204: goto L_0x021a;
                case 63343153: goto L_0x020b;
                case 65203182: goto L_0x01fc;
                case 73417974: goto L_0x01f2;
                case 74517258: goto L_0x01e3;
                case 76517104: goto L_0x01df;
                case 78717915: goto L_0x01d0;
                case 79133258: goto L_0x01c1;
                case 79698218: goto L_0x01b2;
                case 106069776: goto L_0x01ae;
                case 106642798: goto L_0x01a4;
                case 128111894: goto L_0x019a;
                case 128230754: goto L_0x018b;
                case 128347589: goto L_0x017c;
                case 191800830: goto L_0x016d;
                case 283490179: goto L_0x015e;
                case 391403567: goto L_0x014f;
                case 424864027: goto L_0x0140;
                case 500006792: goto L_0x0136;
                case 512700691: goto L_0x0127;
                case 521637640: goto L_0x011d;
                case 675714098: goto L_0x010e;
                case 675804968: goto L_0x00ff;
                case 817315272: goto L_0x00f0;
                case 1002785310: goto L_0x00e1;
                case 1109137052: goto L_0x00d2;
                case 1266816465: goto L_0x00c3;
                case 1286046962: goto L_0x00b4;
                case 1318609431: goto L_0x00a5;
                case 1349935098: goto L_0x009b;
                case 1379812394: goto L_0x0098;
                case 1423700168: goto L_0x0089;
                case 1475534372: goto L_0x007a;
                case 1584505271: goto L_0x0072;
                case 1650176277: goto L_0x0063;
                case 1861618083: goto L_0x0054;
                case 1936706219: goto L_0x0045;
                case 2002735594: goto L_0x0036;
                case 2125743943: goto L_0x0027;
                default: goto L_0x0025;
            }
        L_0x0025:
            goto L_0x050b
        L_0x0027:
            java.lang.String r1 = "Garage"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0031
            goto L_0x050b
        L_0x0031:
            r0 = 2131954002(0x7f130952, float:1.954449E38)
            goto L_0x050b
        L_0x0036:
            java.lang.String r1 = "Power System"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0040
            goto L_0x050b
        L_0x0040:
            r0 = 2131954024(0x7f130968, float:1.9544536E38)
            goto L_0x050b
        L_0x0045:
            java.lang.String r1 = "Audio Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x004f
            goto L_0x050b
        L_0x004f:
            r0 = 2131953984(0x7f130940, float:1.9544454E38)
            goto L_0x050b
        L_0x0054:
            java.lang.String r1 = "Touch Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x005e
            goto L_0x050b
        L_0x005e:
            r0 = 2131954052(0x7f130984, float:1.9544592E38)
            goto L_0x050b
        L_0x0063:
            java.lang.String r1 = "IP Phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x006d
            goto L_0x050b
        L_0x006d:
            r0 = 2131954009(0x7f130959, float:1.9544505E38)
            goto L_0x050b
        L_0x0072:
            java.lang.String r1 = "Generic"
        L_0x0074:
            boolean r10 = r10.equals(r1)
            goto L_0x050b
        L_0x007a:
            java.lang.String r1 = "Gateway"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0084
            goto L_0x050b
        L_0x0084:
            r0 = 2131954003(0x7f130953, float:1.9544493E38)
            goto L_0x050b
        L_0x0089:
            java.lang.String r1 = "Weather Station"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0093
            goto L_0x050b
        L_0x0093:
            r0 = 2131954059(0x7f13098b, float:1.9544607E38)
            goto L_0x050b
        L_0x0098:
            java.lang.String r1 = "Unknown"
            goto L_0x0074
        L_0x009b:
            java.lang.String r1 = "Printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x00a5:
            java.lang.String r1 = "Home & Office"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00af
            goto L_0x050b
        L_0x00af:
            r0 = 2131954005(0x7f130955, float:1.9544497E38)
            goto L_0x050b
        L_0x00b4:
            java.lang.String r1 = "Air Conditioner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00be
            goto L_0x050b
        L_0x00be:
            r0 = 2131953982(0x7f13093e, float:1.954445E38)
            goto L_0x050b
        L_0x00c3:
            java.lang.String r1 = "Doorbell"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00cd
            goto L_0x050b
        L_0x00cd:
            r0 = 2131953995(0x7f13094b, float:1.9544477E38)
            goto L_0x050b
        L_0x00d2:
            java.lang.String r1 = "Projector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00dc
            goto L_0x050b
        L_0x00dc:
            r0 = 2131954026(0x7f13096a, float:1.954454E38)
            goto L_0x050b
        L_0x00e1:
            java.lang.String r1 = "Barcode Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00eb
            goto L_0x050b
        L_0x00eb:
            r0 = 2131953987(0x7f130943, float:1.954446E38)
            goto L_0x050b
        L_0x00f0:
            java.lang.String r1 = "Fitness"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x00fa
            goto L_0x050b
        L_0x00fa:
            r0 = 2131954000(0x7f130950, float:1.9544487E38)
            goto L_0x050b
        L_0x00ff:
            java.lang.String r1 = "Cable Box"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0109
            goto L_0x050b
        L_0x0109:
            r0 = 2131953988(0x7f130944, float:1.9544463E38)
            goto L_0x050b
        L_0x010e:
            java.lang.String r1 = "Television"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0118
            goto L_0x050b
        L_0x0118:
            r0 = 2131954050(0x7f130982, float:1.9544588E38)
            goto L_0x050b
        L_0x011d:
            java.lang.String r1 = "IoT Device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0127:
            java.lang.String r1 = "Photo Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0131
            goto L_0x050b
        L_0x0131:
            r0 = 2131954021(0x7f130965, float:1.954453E38)
            goto L_0x050b
        L_0x0136:
            java.lang.String r1 = "entertainment"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x0140:
            java.lang.String r1 = "Satellite"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x014a
            goto L_0x050b
        L_0x014a:
            r0 = 2131954031(0x7f13096f, float:1.954455E38)
            goto L_0x050b
        L_0x014f:
            java.lang.String r1 = "Voice Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0159
            goto L_0x050b
        L_0x0159:
            r0 = 2131954055(0x7f130987, float:1.9544598E38)
            goto L_0x050b
        L_0x015e:
            java.lang.String r1 = "Remote Control"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0168
            goto L_0x050b
        L_0x0168:
            r0 = 2131954028(0x7f13096c, float:1.9544544E38)
            goto L_0x050b
        L_0x016d:
            java.lang.String r1 = "Industry"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0177
            goto L_0x050b
        L_0x0177:
            r0 = 2131954006(0x7f130956, float:1.95445E38)
            goto L_0x050b
        L_0x017c:
            java.lang.String r1 = "Smart Plug"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0186
            goto L_0x050b
        L_0x0186:
            r0 = 2131954041(0x7f130979, float:1.954457E38)
            goto L_0x050b
        L_0x018b:
            java.lang.String r1 = "Smart Lock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0195
            goto L_0x050b
        L_0x0195:
            r0 = 2131954039(0x7f130977, float:1.9544566E38)
            goto L_0x050b
        L_0x019a:
            java.lang.String r1 = "Smart Home"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x01a4:
            java.lang.String r1 = "phone"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x01ae:
            java.lang.String r1 = "other"
            goto L_0x0074
        L_0x01b2:
            java.lang.String r1 = "Scale"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01bc
            goto L_0x050b
        L_0x01bc:
            r0 = 2131954032(0x7f130970, float:1.9544552E38)
            goto L_0x050b
        L_0x01c1:
            java.lang.String r1 = "Robot"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01cb
            goto L_0x050b
        L_0x01cb:
            r0 = 2131954029(0x7f13096d, float:1.9544546E38)
            goto L_0x050b
        L_0x01d0:
            java.lang.String r1 = "Radio"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01da
            goto L_0x050b
        L_0x01da:
            r0 = 2131954027(0x7f13096b, float:1.9544542E38)
            goto L_0x050b
        L_0x01df:
            java.lang.String r1 = "Other"
            goto L_0x0074
        L_0x01e3:
            java.lang.String r1 = "Modem"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x01ed
            goto L_0x050b
        L_0x01ed:
            r0 = 2131954014(0x7f13095e, float:1.9544515E38)
            goto L_0x050b
        L_0x01f2:
            java.lang.String r1 = "Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x01fc:
            java.lang.String r1 = "Clock"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0206
            goto L_0x050b
        L_0x0206:
            r0 = 2131953990(0x7f130946, float:1.9544467E38)
            goto L_0x050b
        L_0x020b:
            java.lang.String r1 = "Alarm"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0215
            goto L_0x050b
        L_0x0215:
            r0 = 2131953983(0x7f13093f, float:1.9544452E38)
            goto L_0x050b
        L_0x021a:
            java.lang.String r1 = "VPN"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0224
            goto L_0x050b
        L_0x0224:
            r0 = 2131954056(0x7f130988, float:1.95446E38)
            goto L_0x050b
        L_0x0229:
            java.lang.String r1 = "USB"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0233
            goto L_0x050b
        L_0x0233:
            r0 = 2131954054(0x7f130986, float:1.9544596E38)
            goto L_0x050b
        L_0x0238:
            java.lang.String r1 = "Toy"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0242
            goto L_0x050b
        L_0x0242:
            r0 = 2131954053(0x7f130985, float:1.9544594E38)
            goto L_0x050b
        L_0x0247:
            java.lang.String r1 = "POS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0251
            goto L_0x050b
        L_0x0251:
            r0 = 2131954023(0x7f130967, float:1.9544534E38)
            goto L_0x050b
        L_0x0256:
            java.lang.String r1 = "Mic"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0260
            goto L_0x050b
        L_0x0260:
            r0 = 2131954012(0x7f13095c, float:1.9544511E38)
            goto L_0x050b
        L_0x0265:
            java.lang.String r1 = "NAS"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x026f
            goto L_0x050b
        L_0x026f:
            r0 = 2131954017(0x7f130961, float:1.9544521E38)
            goto L_0x050b
        L_0x0274:
            java.lang.String r1 = "Fax"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x027e
            goto L_0x050b
        L_0x027e:
            r0 = 2131953998(0x7f13094e, float:1.9544483E38)
            goto L_0x050b
        L_0x0283:
            java.lang.String r1 = "Car"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x028d
            goto L_0x050b
        L_0x028d:
            r0 = 2131953989(0x7f130945, float:1.9544465E38)
            goto L_0x050b
        L_0x0292:
            java.lang.String r1 = "pc"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x029c:
            java.lang.String r1 = "Wi-Fi Extender"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02a6
            goto L_0x050b
        L_0x02a6:
            r0 = 2131954060(0x7f13098c, float:1.9544609E38)
            goto L_0x050b
        L_0x02ab:
            java.lang.String r1 = "Photo Display"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02b5
            goto L_0x050b
        L_0x02b5:
            r0 = 2131954022(0x7f130966, float:1.9544531E38)
            goto L_0x050b
        L_0x02ba:
            java.lang.String r1 = "Health Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02c4
            goto L_0x050b
        L_0x02c4:
            r0 = 2131954004(0x7f130954, float:1.9544495E38)
            goto L_0x050b
        L_0x02c9:
            java.lang.String r1 = "Smart Watch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02d3
            goto L_0x050b
        L_0x02d3:
            r0 = 2131954043(0x7f13097b, float:1.9544574E38)
            goto L_0x050b
        L_0x02d8:
            java.lang.String r1 = "printer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02e2
            goto L_0x050b
        L_0x02e2:
            r0 = r2
            goto L_0x050b
        L_0x02e5:
            java.lang.String r1 = "Smart Meter"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02ef
            goto L_0x050b
        L_0x02ef:
            r0 = 2131954040(0x7f130978, float:1.9544568E38)
            goto L_0x050b
        L_0x02f4:
            java.lang.String r1 = "Smart Light"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x02fe
            goto L_0x050b
        L_0x02fe:
            r0 = r3
            goto L_0x050b
        L_0x0301:
            java.lang.String r1 = "Solar Panel"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x030b
            goto L_0x050b
        L_0x030b:
            r0 = 2131954045(0x7f13097d, float:1.9544578E38)
            goto L_0x050b
        L_0x0310:
            java.lang.String r1 = "Firewall"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x031a
            goto L_0x050b
        L_0x031a:
            r0 = 2131953999(0x7f13094f, float:1.9544485E38)
            goto L_0x050b
        L_0x031f:
            java.lang.String r1 = "Computer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0329
            goto L_0x050b
        L_0x0329:
            r0 = r4
            goto L_0x050b
        L_0x032c:
            java.lang.String r1 = "iot_device"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0336
            goto L_0x050b
        L_0x0336:
            r0 = r9
            goto L_0x050b
        L_0x0339:
            java.lang.String r1 = "e-Reader"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0343
            goto L_0x050b
        L_0x0343:
            r0 = 2131953996(0x7f13094c, float:1.9544479E38)
            goto L_0x050b
        L_0x0348:
            java.lang.String r1 = "Wearable"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0352
            goto L_0x050b
        L_0x0352:
            r0 = 2131954058(0x7f13098a, float:1.9544605E38)
            goto L_0x050b
        L_0x0357:
            java.lang.String r1 = "Scanner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0361
            goto L_0x050b
        L_0x0361:
            r0 = 2131954033(0x7f130971, float:1.9544554E38)
            goto L_0x050b
        L_0x0366:
            java.lang.String r1 = "Media Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0370
            goto L_0x050b
        L_0x0370:
            r0 = 2131954011(0x7f13095b, float:1.954451E38)
            goto L_0x050b
        L_0x0375:
            java.lang.String r1 = "IP Camera"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x037f
            goto L_0x050b
        L_0x037f:
            r0 = 2131954008(0x7f130958, float:1.9544503E38)
            goto L_0x050b
        L_0x0384:
            java.lang.String r1 = "Network"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x038e
            goto L_0x050b
        L_0x038e:
            r0 = 2131954018(0x7f130962, float:1.9544523E38)
            goto L_0x050b
        L_0x0393:
            java.lang.String r1 = "Sprinkler"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x039d
            goto L_0x050b
        L_0x039d:
            r0 = 2131954046(0x7f13097e, float:1.954458E38)
            goto L_0x050b
        L_0x03a2:
            java.lang.String r1 = "tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x03ac:
            java.lang.String r1 = "Audio & Video"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03b6
            goto L_0x050b
        L_0x03b6:
            r0 = r5
            goto L_0x050b
        L_0x03b9:
            java.lang.String r1 = "Engineering"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03c3
            goto L_0x050b
        L_0x03c3:
            r0 = 2131953997(0x7f13094d, float:1.954448E38)
            goto L_0x050b
        L_0x03c8:
            java.lang.String r1 = "Smart Washer"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03d2
            goto L_0x050b
        L_0x03d2:
            r0 = 2131954042(0x7f13097a, float:1.9544572E38)
            goto L_0x050b
        L_0x03d7:
            java.lang.String r1 = "Pet Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03e1
            goto L_0x050b
        L_0x03e1:
            r0 = 2131954020(0x7f130964, float:1.9544527E38)
            goto L_0x050b
        L_0x03e6:
            java.lang.String r1 = "Desktop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x03f0
            goto L_0x050b
        L_0x03f0:
            r0 = 2131953993(0x7f130949, float:1.9544473E38)
            goto L_0x050b
        L_0x03f5:
            java.lang.String r1 = "laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x03ff:
            java.lang.String r1 = "Disc Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0409
            goto L_0x050b
        L_0x0409:
            r0 = 2131953994(0x7f13094a, float:1.9544475E38)
            goto L_0x050b
        L_0x040e:
            java.lang.String r1 = "Thermostat"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0418
            goto L_0x050b
        L_0x0418:
            r0 = 2131954051(0x7f130983, float:1.954459E38)
            goto L_0x050b
        L_0x041d:
            java.lang.String r1 = "MP3 Player"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0427
            goto L_0x050b
        L_0x0427:
            r0 = 2131954016(0x7f130960, float:1.954452E38)
            goto L_0x050b
        L_0x042c:
            java.lang.String r1 = "Water Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0436
            goto L_0x050b
        L_0x0436:
            r0 = 2131954057(0x7f130989, float:1.9544602E38)
            goto L_0x050b
        L_0x043b:
            java.lang.String r1 = "Baby Monitor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0445
            goto L_0x050b
        L_0x0445:
            r0 = 2131953986(0x7f130942, float:1.9544458E38)
            goto L_0x050b
        L_0x044a:
            java.lang.String r1 = "Game Console"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0454
            goto L_0x050b
        L_0x0454:
            r0 = 2131954001(0x7f130951, float:1.9544489E38)
            goto L_0x050b
        L_0x0459:
            java.lang.String r1 = "Smart Fridge"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0463
            goto L_0x050b
        L_0x0463:
            r0 = 2131954037(0x7f130975, float:1.9544562E38)
            goto L_0x050b
        L_0x0468:
            java.lang.String r1 = "Streaming Dongle"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0472
            goto L_0x050b
        L_0x0472:
            r0 = 2131954047(0x7f13097f, float:1.9544582E38)
            goto L_0x050b
        L_0x0477:
            java.lang.String r1 = "Controller"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0481
            goto L_0x050b
        L_0x0481:
            r0 = 2131953992(0x7f130948, float:1.954447E38)
            goto L_0x050b
        L_0x0486:
            java.lang.String r1 = "Tablet"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0490
            goto L_0x050b
        L_0x0490:
            r0 = r6
            goto L_0x050b
        L_0x0493:
            java.lang.String r1 = "Switch"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x049d
            goto L_0x050b
        L_0x049d:
            r0 = 2131954048(0x7f130980, float:1.9544584E38)
            goto L_0x050b
        L_0x04a2:
            java.lang.String r1 = "Server"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ac
            goto L_0x050b
        L_0x04ac:
            r0 = 2131954035(0x7f130973, float:1.9544558E38)
            goto L_0x050b
        L_0x04b1:
            java.lang.String r1 = "Sensor"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04ba
            goto L_0x050b
        L_0x04ba:
            r0 = 2131954034(0x7f130972, float:1.9544556E38)
            goto L_0x050b
        L_0x04be:
            java.lang.String r1 = "Router"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04c7
            goto L_0x050b
        L_0x04c7:
            r0 = 2131954030(0x7f13096e, float:1.9544548E38)
            goto L_0x050b
        L_0x04cb:
            java.lang.String r1 = "Smart Cleaner"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04d4
            goto L_0x050b
        L_0x04d4:
            r0 = 2131954036(0x7f130974, float:1.954456E38)
            goto L_0x050b
        L_0x04d8:
            java.lang.String r1 = "Others"
            goto L_0x0074
        L_0x04dc:
            java.lang.String r1 = "Mobile"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04e5
            goto L_0x050b
        L_0x04e5:
            r0 = r7
            goto L_0x050b
        L_0x04e7:
            java.lang.String r1 = "Laptop"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04f0
            goto L_0x050b
        L_0x04f0:
            r0 = r8
            goto L_0x050b
        L_0x04f2:
            java.lang.String r1 = "Smoke Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x04fb
            goto L_0x050b
        L_0x04fb:
            r0 = 2131954044(0x7f13097c, float:1.9544576E38)
            goto L_0x050b
        L_0x04ff:
            java.lang.String r1 = "Motion Detector"
            boolean r10 = r10.equals(r1)
            if (r10 != 0) goto L_0x0508
            goto L_0x050b
        L_0x0508:
            r0 = 2131954015(0x7f13095f, float:1.9544517E38)
        L_0x050b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.s(java.lang.String):int");
    }

    private static final int t(String str, String str2, String str3) {
        return f0.g(str, "Deco") ? OnboardingDeviceModel.fromModelOrDefault(str3).getCategoryImageResource() : y9.a.f53346a.a(str, str2);
    }

    static /* synthetic */ int u(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        return t(str, str2, str3);
    }

    public static final int v(@Nullable Integer num) {
        return num == null ? R.drawable.svg_category_other : num.intValue() == 6 ? R.drawable.svg_category_gaming : num.intValue() == 13 ? R.drawable.svg_category_streaming_media : num.intValue() == 3 ? R.drawable.svg_category_chat_messaging : num.intValue() == 12 ? R.drawable.svg_category_social : num.intValue() == 9 ? R.drawable.svg_category_online_shopping : num.intValue() == 5 ? R.drawable.svg_category_file_sharing : num.intValue() == 2 ? R.drawable.svg_category_app_store : num.intValue() == 8 ? R.drawable.svg_category_information_reading : num.intValue() == 11 ? R.drawable.svg_category_productivity_finance : num.intValue() == 4 ? R.drawable.svg_category_education : num.intValue() == 14 ? R.drawable.svg_category_utilities : num.intValue() == 7 ? R.drawable.svg_category_health_fitness : num.intValue() == 0 ? R.drawable.svg_category_generic : R.drawable.svg_category_other;
    }

    public static final int w(@Nullable Integer num) {
        if (num == null) {
            return 13;
        }
        int i10 = 6;
        if (num.intValue() == 6) {
            return 1;
        }
        int i11 = 2;
        if (num.intValue() != 13) {
            int i12 = 3;
            if (num.intValue() != 3) {
                i12 = 4;
                if (num.intValue() != 12) {
                    if (num.intValue() == 9) {
                        return 5;
                    }
                    if (num.intValue() != 5) {
                        i10 = 7;
                        if (num.intValue() != 2) {
                            i11 = 8;
                            if (num.intValue() != 8) {
                                i11 = 11;
                                if (num.intValue() == 11) {
                                    return 9;
                                }
                                if (num.intValue() == 4) {
                                    return 10;
                                }
                                if (num.intValue() != 14) {
                                    return num.intValue() == 7 ? 12 : 13;
                                }
                            }
                        }
                    }
                    return i10;
                }
            }
            return i12;
        }
        return i11;
    }

    public static final int x(@Nullable Integer num) {
        return num == null ? R.string.smart_trigger_category_other : num.intValue() == 0 ? R.string.homecare_network_scanner_name_generic : num.intValue() == 1 ? R.string.parent_control_dpi_category_advertisement : num.intValue() == 2 ? R.string.parent_control_dpi_category_app_stores : num.intValue() == 3 ? R.string.parent_control_dpi_category_chat_and_messaging : num.intValue() == 4 ? R.string.parent_control_dpi_category_education : num.intValue() == 5 ? R.string.parent_control_dpi_category_file_sharing : num.intValue() == 6 ? R.string.qos_main_setting_game : num.intValue() == 7 ? R.string.parent_control_dpi_category_health_and_fitness : num.intValue() == 8 ? R.string.parent_control_dpi_category_information_and_reading : num.intValue() == 9 ? R.string.parent_control_dpi_category_online_shopping : num.intValue() == 11 ? R.string.parent_control_dpi_category_productivity_and_finance : num.intValue() == 12 ? R.string.parent_control_dpi_category_social : num.intValue() == 13 ? R.string.parent_control_dpi_category_streaming_and_media : num.intValue() == 14 ? R.string.parent_control_dpi_category_utilities : R.string.smart_trigger_category_other;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0058, code lost:
        if ((r4 & 96) == 96) goto L_0x005a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int y(@org.jetbrains.annotations.Nullable com.tplink.apps.data.iot.client.model.base.IotClientBean r4) {
        /*
            r0 = 2131232600(0x7f080758, float:1.8081314E38)
            if (r4 != 0) goto L_0x0006
            return r0
        L_0x0006:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = r4.getCategory()
            if (r1 != 0) goto L_0x000d
            return r0
        L_0x000d:
            int[] r2 = com.tplink.tpm5.util.extensions.b.a.f79483a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L_0x0097
            r3 = 3
            if (r1 == r3) goto L_0x0093
            r3 = 4
            if (r1 == r3) goto L_0x003e
            r2 = 5
            if (r1 == r2) goto L_0x003a
            r2 = 6
            if (r1 == r2) goto L_0x0025
            return r0
        L_0x0025:
            java.lang.Integer r4 = r4.getSubcategory()
            int r4 = r4.intValue()
            r4 = r4 & r3
            if (r4 <= 0) goto L_0x0035
            r4 = 2131232612(0x7f080764, float:1.8081338E38)
            goto L_0x0096
        L_0x0035:
            r4 = 2131232617(0x7f080769, float:1.8081348E38)
            goto L_0x0096
        L_0x003a:
            r4 = 2131232610(0x7f080762, float:1.8081334E38)
            goto L_0x0096
        L_0x003e:
            java.lang.Integer r4 = r4.getSubcategory()
            r0 = 2131232590(0x7f08074e, float:1.8081294E38)
            if (r4 != 0) goto L_0x0048
            return r0
        L_0x0048:
            int r4 = r4.intValue()
            int r1 = G(r4)
            r3 = 2131232594(0x7f080752, float:1.8081302E38)
            if (r1 <= r2) goto L_0x005e
            r1 = 96
            r4 = r4 & r1
            if (r4 != r1) goto L_0x005c
        L_0x005a:
            r4 = r3
            goto L_0x0096
        L_0x005c:
            r4 = r0
            goto L_0x0096
        L_0x005e:
            r1 = r4 & 2
            if (r1 <= 0) goto L_0x0066
            r4 = 2131232606(0x7f08075e, float:1.8081326E38)
            goto L_0x0096
        L_0x0066:
            r1 = r4 & 4
            if (r1 <= 0) goto L_0x006e
            r4 = 2131232592(0x7f080750, float:1.8081298E38)
            goto L_0x0096
        L_0x006e:
            r1 = r4 & 8
            if (r1 <= 0) goto L_0x0076
            r4 = 2131232598(0x7f080756, float:1.808131E38)
            goto L_0x0096
        L_0x0076:
            r1 = r4 & 16
            if (r1 <= 0) goto L_0x007e
            r4 = 2131232622(0x7f08076e, float:1.8081358E38)
            goto L_0x0096
        L_0x007e:
            r1 = r4 & 32
            if (r1 <= 0) goto L_0x0086
            r4 = 2131232615(0x7f080767, float:1.8081344E38)
            goto L_0x0096
        L_0x0086:
            r1 = r4 & 64
            if (r1 <= 0) goto L_0x008b
            goto L_0x005a
        L_0x008b:
            r4 = r4 & 256(0x100, float:3.59E-43)
            if (r4 <= 0) goto L_0x005c
            r4 = 2131232619(0x7f08076b, float:1.8081352E38)
            goto L_0x0096
        L_0x0093:
            r4 = 2131232604(0x7f08075c, float:1.8081322E38)
        L_0x0096:
            return r4
        L_0x0097:
            r4 = 2131232602(0x7f08075a, float:1.8081318E38)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.b.y(com.tplink.apps.data.iot.client.model.base.IotClientBean):int");
    }

    public static final int z(@Nullable IotClientBean iotClientBean) {
        com.tplink.apps.data.iot.client.model.EnumIotCategoryType category;
        if (iotClientBean == null || (category = iotClientBean.getCategory()) == null) {
            return R.drawable.svg_network_list_light;
        }
        switch (a.f79483a[category.ordinal()]) {
            case 1:
                return R.drawable.svg_network_list_light_strip;
            case 3:
                return R.drawable.svg_network_lock;
            case 4:
                return F(iotClientBean.getSubcategory());
            case 5:
                return R.drawable.svg_network_occupancy_tag;
            case 6:
                return (iotClientBean.getSubcategory().intValue() & 4) > 0 ? R.drawable.svg_network_switch_plug_outlet : R.drawable.svg_network_smart_switch;
            case 7:
                return R.drawable.svg_network_thermostat;
            default:
                return R.drawable.svg_network_list_light;
        }
    }
}
