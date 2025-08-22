package z8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u0000\u001a\f\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0000\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0000\u001a\u001a\u0010\u000f\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f\u001a\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\u0005\u001a\f\u0010\u0014\u001a\u00020\u0005*\u0004\u0018\u00010\u0013\u001a\u0015\u0010\u0015\u001a\u00020\u0005*\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/DeviceIotTssBean;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingDeviceModel;", "c", "Lcom/tplink/apps/data/iot/client/model/EnumIotModuleType;", "e", "", "b", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "a", "Landroid/content/Context;", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "filter", "Lkotlin/d1;", "i", "resId", "Landroid/graphics/Bitmap;", "h", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "d", "f", "(Ljava/lang/Integer;)I", "subCategory", "g", "onboarding_release"}, k = 2, mv = {1, 7, 1})
public final class a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: z8.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0428a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53369a;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f53369a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: z8.a.C0428a.<clinit>():void");
        }
    }

    @NotNull
    public static final TssResourceBean a(@NotNull DeviceIotTssBean deviceIotTssBean) {
        f0.p(deviceIotTssBean, "<this>");
        String deviceType = deviceIotTssBean.getDeviceType();
        f0.o(deviceType, "deviceType");
        String deviceModel = deviceIotTssBean.getDeviceModel();
        f0.o(deviceModel, "deviceModel");
        String deviceHwVer = deviceIotTssBean.getDeviceHwVer();
        f0.o(deviceHwVer, "deviceHwVer");
        String countryCode = deviceIotTssBean.getCountryCode();
        f0.o(countryCode, "countryCode");
        return new TssResourceBean("Tapo", deviceType, deviceModel, deviceHwVer, countryCode, (String) null, 0, 96, (u) null);
    }

    public static final int b(@Nullable DeviceIotTssBean deviceIotTssBean) {
        IoTOnboardingDeviceModel c10 = c(deviceIotTssBean);
        return c10 == IoTOnboardingDeviceModel.UNSUPPORT_DEVICE_TYPE ? c.h.mp_iot_ill_tss_default_device_icon : c10.getDeviceImageRes();
    }

    @NotNull
    public static final IoTOnboardingDeviceModel c(@Nullable DeviceIotTssBean deviceIotTssBean) {
        String str = null;
        IoTOnboardingDeviceModel fromDeviceModel = IoTOnboardingDeviceModel.fromDeviceModel(deviceIotTssBean != null ? deviceIotTssBean.getOriginalDeviceModel() : null);
        if (fromDeviceModel == null) {
            if (deviceIotTssBean != null) {
                str = deviceIotTssBean.getOriginalDeviceType();
            }
            fromDeviceModel = IoTOnboardingDeviceModel.fromDeviceType(str);
        }
        return fromDeviceModel == null ? IoTOnboardingDeviceModel.UNSUPPORT_DEVICE_TYPE : fromDeviceModel;
    }

    public static final int d(@Nullable IotClientBean iotClientBean) {
        if (iotClientBean == null) {
            return c.C0344c.mp_iot_svg_network_list_light;
        }
        EnumIotCategoryType category = iotClientBean.getCategory();
        if (category == null) {
            return c.C0344c.mp_iot_svg_network_list_light;
        }
        switch (C0428a.f53369a[category.ordinal()]) {
            case 1:
                return f(iotClientBean.getSubcategory());
            case 2:
                return c.C0344c.mp_iot_svg_network_lock;
            case 3:
                return c.C0344c.mp_iot_svg_network_occupancy_tag;
            case 4:
                return (iotClientBean.getSubcategory().intValue() & 4) > 0 ? c.C0344c.mp_iot_svg_network_switch_plug_outlet : c.C0344c.mp_iot_svg_network_smart_switch;
            case 5:
                return c.C0344c.mp_iot_svg_network_thermostat;
            case 6:
                return c.C0344c.mp_iot_svg_network_list_light_strip;
            default:
                return c.C0344c.mp_iot_svg_network_list_light;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        r1 = r1.getModule();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.data.iot.client.model.EnumIotModuleType e(@org.jetbrains.annotations.Nullable com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean r1) {
        /*
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r1 = c(r1)
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r0 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.UNSUPPORT_DEVICE_TYPE
            if (r1 != r0) goto L_0x000b
        L_0x0008:
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO
            goto L_0x0012
        L_0x000b:
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = r1.getModule()
            if (r1 != 0) goto L_0x0012
            goto L_0x0008
        L_0x0012:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z8.a.e(com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean):com.tplink.apps.data.iot.client.model.EnumIotModuleType");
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
        throw new UnsupportedOperationException("Method not decompiled: z8.a.f(java.lang.Integer):int");
    }

    private static final int g(int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 9; i12++) {
            i11 += ((1 << i12) & i10) >> i12;
        }
        return i11;
    }

    @Nullable
    public static final Bitmap h(@NotNull Context context, @DrawableRes int i10) {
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

    public static final void i(@NotNull Context context, @NotNull BroadcastReceiver broadcastReceiver, @NotNull IntentFilter intentFilter) {
        f0.p(context, "<this>");
        f0.p(broadcastReceiver, "receiver");
        f0.p(intentFilter, "filter");
        if (Build.VERSION.SDK_INT >= 33) {
            Intent unused = context.registerReceiver(broadcastReceiver, intentFilter, 2);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter);
        }
    }
}
