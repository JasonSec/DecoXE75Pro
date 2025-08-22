package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.tplink.apps.data.iot.client.model.EnumIotLightColorMode;
import com.tplink.apps.data.iot.client.model.EnumIotLockStatus;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.base.IotLockBean;
import com.tplink.apps.data.iot.client.model.base.IotOccupancyTagBean;
import com.tplink.apps.data.iot.client.model.base.IotSensorBean;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.apps.data.iot.client.model.base.LightingEffectBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import pb.b;
import v8.m0;
import v8.o0;
import v8.q0;
import v8.s0;
import v8.u0;
import v8.y;

public class x extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40502a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f40503b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f40504c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40505a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f40506b;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|24) */
        /* JADX WARNING: Can't wrap try/catch for region: R(21:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|24) */
        /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus[] r0 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40506b = r0
                r1 = 1
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.OPEN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f40506b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r3 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.CLOSE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f40505a = r2
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r3 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f40505a     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = f40505a     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f40505a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f40505a     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f40505a     // Catch:{ NoSuchFieldError -> 0x0064 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                int[] r0 = f40505a     // Catch:{ NoSuchFieldError -> 0x006f }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x006f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.adapter.x.a.<clinit>():void");
        }
    }

    public static class b extends j.b {

        /* renamed from: a  reason: collision with root package name */
        private final List<IotClientBean> f40507a;

        /* renamed from: b  reason: collision with root package name */
        private final List<IotClientBean> f40508b;

        public b(List<IotClientBean> list, List<IotClientBean> list2) {
            this.f40507a = list;
            this.f40508b = list2;
        }

        private boolean f(IotLightBean iotLightBean, IotLightBean iotLightBean2) {
            if (iotLightBean.is_on() != iotLightBean2.is_on() || iotLightBean.isChangeColorSupport() != iotLightBean2.isChangeColorSupport()) {
                return false;
            }
            if ((iotLightBean.isChangeColorSupport() && iotLightBean.getColor() != iotLightBean2.getColor()) || iotLightBean.isBrightnessControlSupport() != iotLightBean2.isBrightnessControlSupport()) {
                return false;
            }
            if ((!iotLightBean.isBrightnessControlSupport() || iotLightBean.getDiming_degree() == iotLightBean2.getDiming_degree()) && iotLightBean.isColorTemperatureControlSupport() == iotLightBean2.isColorTemperatureControlSupport()) {
                return !iotLightBean.isColorTemperatureControlSupport() || iotLightBean.getColor_temperature() == iotLightBean2.getColor_temperature();
            }
            return false;
        }

        private boolean g(IotLightStripBean iotLightStripBean, IotLightStripBean iotLightStripBean2) {
            if (iotLightStripBean.is_on() != iotLightStripBean2.is_on() || iotLightStripBean.isChangeColorSupport() != iotLightStripBean2.isChangeColorSupport()) {
                return false;
            }
            if ((iotLightStripBean.isChangeColorSupport() && iotLightStripBean.getColor() != iotLightStripBean2.getColor()) || iotLightStripBean.isBrightnessControlSupport() != iotLightStripBean2.isBrightnessControlSupport()) {
                return false;
            }
            if ((iotLightStripBean.isBrightnessControlSupport() && iotLightStripBean.getDiming_degree() != iotLightStripBean2.getDiming_degree()) || iotLightStripBean.isColorTemperatureControlSupport() != iotLightStripBean2.isColorTemperatureControlSupport() || iotLightStripBean.isLightStripLengthSupport() != iotLightStripBean2.isLightStripLengthSupport() || iotLightStripBean.isDegreeLinearChangeSupport() != iotLightStripBean2.isDegreeLinearChangeSupport()) {
                return false;
            }
            LightingEffectBean lightingEffect = iotLightStripBean2.getLightingEffect();
            LightingEffectBean lightingEffect2 = iotLightStripBean.getLightingEffect();
            if ((lightingEffect != null || lightingEffect2 == null) && ((lightingEffect == null || lightingEffect2 != null) && (lightingEffect == null || lightingEffect2 == null || lightingEffect.isSameName(lightingEffect2)))) {
                return !iotLightStripBean.isColorTemperatureControlSupport() || iotLightStripBean.getColor_temperature() == iotLightStripBean2.getColor_temperature();
            }
            return false;
        }

        private boolean h(IotLockBean iotLockBean, IotLockBean iotLockBean2) {
            return iotLockBean.getLock_status() == iotLockBean2.getLock_status();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b2, code lost:
            if (r6.getTemp_f() != r7.getTemp_f()) goto L_0x00b4;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean i(com.tplink.apps.data.iot.client.model.base.IotSensorBean r6, com.tplink.apps.data.iot.client.model.base.IotSensorBean r7) {
            /*
                r5 = this;
                boolean r0 = r6.isMotionSensor()
                boolean r1 = r7.isMotionSensor()
                r2 = 0
                if (r0 == r1) goto L_0x000c
                return r2
            L_0x000c:
                boolean r0 = r6.isMotionSensor()
                if (r0 == 0) goto L_0x0029
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = r6.getPresence()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r7.getPresence()
                if (r0 != r1) goto L_0x0028
                long r0 = r6.getMotion_last_trigger_time()
                long r3 = r7.getMotion_last_trigger_time()
                int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r0 == 0) goto L_0x0029
            L_0x0028:
                return r2
            L_0x0029:
                boolean r0 = r6.isContactSensor()
                boolean r1 = r7.isContactSensor()
                if (r0 == r1) goto L_0x0034
                return r2
            L_0x0034:
                boolean r0 = r6.isContactSensor()
                if (r0 == 0) goto L_0x0045
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = r6.getOpen()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r7.getOpen()
                if (r0 == r1) goto L_0x0045
                return r2
            L_0x0045:
                boolean r0 = r6.isTemperatureSensor()
                boolean r1 = r7.isTemperatureSensor()
                if (r0 == r1) goto L_0x0050
                return r2
            L_0x0050:
                boolean r0 = r6.isTemperatureSensor()
                if (r0 == 0) goto L_0x00b5
                boolean r0 = r6.isTemp_get()
                boolean r1 = r7.isTemp_get()
                if (r0 != r1) goto L_0x00b4
                java.lang.String r0 = r6.getTemp_scale()
                java.lang.String r1 = r7.getTemp_scale()
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 != 0) goto L_0x006f
                goto L_0x00b4
            L_0x006f:
                java.lang.String r0 = r6.getTemp_scale()
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L_0x0092
                java.lang.String r0 = r6.getTemp_scale()
                java.lang.String r1 = "C"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 == 0) goto L_0x0092
                float r0 = r6.getTemp_c()
                float r1 = r7.getTemp_c()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto L_0x0092
                return r2
            L_0x0092:
                java.lang.String r0 = r6.getTemp_scale()
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L_0x00b5
                java.lang.String r0 = r6.getTemp_scale()
                java.lang.String r1 = "F"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 == 0) goto L_0x00b5
                float r0 = r6.getTemp_f()
                float r1 = r7.getTemp_f()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto L_0x00b5
            L_0x00b4:
                return r2
            L_0x00b5:
                boolean r0 = r6.isFireSensor()
                boolean r1 = r7.isFireSensor()
                if (r0 == r1) goto L_0x00c0
                return r2
            L_0x00c0:
                boolean r0 = r6.isFireSensor()
                if (r0 == 0) goto L_0x00d1
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = r6.getFire()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r7.getFire()
                if (r0 == r1) goto L_0x00d1
                return r2
            L_0x00d1:
                boolean r0 = r6.isWaterSensor()
                boolean r1 = r7.isWaterSensor()
                if (r0 == r1) goto L_0x00dc
                return r2
            L_0x00dc:
                boolean r0 = r6.isWaterSensor()
                if (r0 == 0) goto L_0x00ed
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = r6.getWater()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r7.getWater()
                if (r0 == r1) goto L_0x00ed
                return r2
            L_0x00ed:
                boolean r0 = r6.isFireSensor()
                if (r0 == 0) goto L_0x00fe
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = r6.getFire()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r7.getFire()
                if (r0 == r1) goto L_0x00fe
                return r2
            L_0x00fe:
                boolean r0 = r6.isSmokeSensor()
                boolean r1 = r7.isSmokeSensor()
                if (r0 == r1) goto L_0x0109
                return r2
            L_0x0109:
                boolean r0 = r6.isSmokeSensor()
                if (r0 == 0) goto L_0x011a
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = r6.getSmoke()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r7.getSmoke()
                if (r0 == r1) goto L_0x011a
                return r2
            L_0x011a:
                boolean r0 = r6.isCOSensor()
                boolean r1 = r7.isCOSensor()
                if (r0 == r1) goto L_0x0125
                return r2
            L_0x0125:
                boolean r0 = r6.isCOSensor()
                if (r0 == 0) goto L_0x0136
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = r6.getCo()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r7.getCo()
                if (r0 == r1) goto L_0x0136
                return r2
            L_0x0136:
                boolean r0 = r6.isBatteryDetectSupport()
                boolean r1 = r7.isBatteryDetectSupport()
                if (r0 == r1) goto L_0x0141
                return r2
            L_0x0141:
                boolean r0 = r6.isBatteryDetectSupport()
                if (r0 == 0) goto L_0x0151
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r6 = r6.getBattery()
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r7 = r7.getBattery()
                if (r6 != r7) goto L_0x0152
            L_0x0151:
                r2 = 1
            L_0x0152:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.adapter.x.b.i(com.tplink.apps.data.iot.client.model.base.IotSensorBean, com.tplink.apps.data.iot.client.model.base.IotSensorBean):boolean");
        }

        private boolean j(IotSwitchBean iotSwitchBean, IotSwitchBean iotSwitchBean2) {
            if (iotSwitchBean.isLevelControlSupport() != iotSwitchBean2.isLevelControlSupport()) {
                return false;
            }
            if ((!iotSwitchBean.isLevelControlSupport() || iotSwitchBean.getPower_level() == iotSwitchBean2.getPower_level()) && iotSwitchBean.isOnAndOffSupport() == iotSwitchBean2.isOnAndOffSupport()) {
                return !iotSwitchBean.isOnAndOffSupport() || iotSwitchBean.is_on() == iotSwitchBean2.is_on();
            }
            return false;
        }

        public boolean a(int i10, int i11) {
            IotClientBean iotClientBean = this.f40507a.get(i10);
            IotClientBean iotClientBean2 = this.f40508b.get(i11);
            if (((i10 == 0 || i11 == 0 || i10 == this.f40507a.size() - 1 || i11 == this.f40508b.size() - 1) && i10 != i11) || iotClientBean.isOnline() != iotClientBean2.isOnline()) {
                return false;
            }
            if (iotClientBean.getName() != null && !iotClientBean.getName().equals(iotClientBean2.getName())) {
                return false;
            }
            if (iotClientBean.getSpace_id() != null && !iotClientBean.getSpace_id().equals(iotClientBean2.getSpace_id())) {
                return false;
            }
            if ((iotClientBean instanceof IotLightStripBean) && (iotClientBean2 instanceof IotLightStripBean)) {
                return g((IotLightStripBean) iotClientBean, (IotLightStripBean) iotClientBean2);
            }
            if ((iotClientBean instanceof IotLightBean) && (iotClientBean2 instanceof IotLightBean)) {
                return f((IotLightBean) iotClientBean, (IotLightBean) iotClientBean2);
            }
            if ((iotClientBean instanceof IotSwitchBean) && (iotClientBean2 instanceof IotSwitchBean)) {
                return j((IotSwitchBean) iotClientBean, (IotSwitchBean) iotClientBean2);
            }
            if ((iotClientBean instanceof IotLockBean) && (iotClientBean2 instanceof IotLockBean)) {
                return h((IotLockBean) iotClientBean, (IotLockBean) iotClientBean2);
            }
            if (!(iotClientBean instanceof IotSensorBean) || !(iotClientBean2 instanceof IotSensorBean)) {
                return true;
            }
            return i((IotSensorBean) iotClientBean, (IotSensorBean) iotClientBean2);
        }

        public boolean b(int i10, int i11) {
            return Objects.equals(this.f40507a.get(i10).getIot_client_id(), this.f40508b.get(i11).getIot_client_id());
        }

        public int d() {
            return this.f40508b.size();
        }

        public int e() {
            return this.f40507a.size();
        }
    }

    static class c extends RecyclerView.a0 {
        y I;

        public c(@NonNull y yVar) {
            super(yVar.getRoot());
            this.I = yVar;
        }
    }

    public x(Context context, List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f40503b = arrayList;
        this.f40502a = context;
        arrayList.addAll(list);
    }

    private static int e(int i10) {
        int i11 = i10 & 895;
        int i12 = 0;
        for (int i13 = 0; i13 < 9; i13++) {
            i12 += ((1 << i13) & i11) >> i13;
        }
        return i12;
    }

    private int f(IotSensorBean iotSensorBean) {
        if (iotSensorBean == null) {
            return c.d.mp_iot_selector_smart_client_motion_sensor_icon;
        }
        int intValue = iotSensorBean.getSubcategory().intValue();
        return e(intValue) > 1 ? (intValue & 96) == 96 ? c.d.mp_iot_selector_smart_client_smoke_co_sensor_icon : c.d.mp_iot_selector_smart_client_motion_sensor_icon : iotSensorBean.isMotionSensor() ? c.d.mp_iot_selector_smart_client_motion_sensor_icon : iotSensorBean.isContactSensor() ? c.d.mp_iot_selector_smart_client_contact_sensor_icon : iotSensorBean.isFireSensor() ? c.d.mp_iot_selector_smart_client_fire_sensor_icon : iotSensorBean.isWaterSensor() ? c.d.mp_iot_selector_smart_client_water_sensor_icon : iotSensorBean.isSmokeSensor() ? c.d.mp_iot_selector_smart_client_smoke_sensor_icon : iotSensorBean.isCOSensor() ? c.d.mp_iot_selector_smart_client_smoke_co_sensor_icon : iotSensorBean.isTemperatureSensor() ? c.d.mp_iot_selector_smart_client_temperature_sensor_icon : c.d.mp_iot_selector_smart_client_motion_sensor_icon;
    }

    private void i(s0 s0Var) {
        s0Var.f52482g.setVisibility(8);
        s0Var.f52483h.setVisibility(8);
        s0Var.f52484i.setVisibility(8);
        s0Var.f52485j.setVisibility(8);
        s0Var.f52487l.setVisibility(8);
        s0Var.f52486k.setVisibility(8);
        s0Var.f52487l.setVisibility(8);
        s0Var.f52486k.setVisibility(8);
        s0Var.f52478c.setVisibility(8);
        s0Var.f52488m.setVisibility(8);
        s0Var.f52477b.setVisibility(8);
    }

    private void j(y yVar) {
        yVar.f52563b.getRoot().setVisibility(8);
        yVar.f52568g.getRoot().setVisibility(8);
        yVar.f52564c.getRoot().setVisibility(8);
        yVar.f52566e.getRoot().setVisibility(8);
        yVar.f52565d.getRoot().setVisibility(8);
    }

    private void k(m0 m0Var, com.tplink.apps.data.iot.client.model.base.a aVar) {
        boolean z10;
        boolean z11 = true;
        int i10 = 0;
        if (aVar.isChangeColorSupport() || aVar.isColorTemperatureControlSupport() || (aVar instanceof IotLightStripBean)) {
            s(m0Var, aVar);
            z10 = true;
        } else {
            z10 = false;
        }
        if (aVar.isBrightnessControlSupport()) {
            int diming_degree = aVar.getDiming_degree();
            if (diming_degree <= 0) {
                diming_degree = 1;
            } else if (diming_degree > 100) {
                diming_degree = 100;
            }
            m0Var.f52385c.setText(this.f40502a.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(diming_degree)}));
        } else {
            z11 = false;
        }
        m0Var.f52386d.setVisibility((!z10 || !aVar.is_on()) ? 8 : 0);
        TextView textView = m0Var.f52385c;
        if (!z11 || !aVar.is_on()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private void l(s0 s0Var, IotSensorBean iotSensorBean) {
        Context context;
        int i10;
        s0Var.f52478c.setVisibility(0);
        int i11 = a.f40506b[iotSensorBean.getOpen().ordinal()];
        if (i11 == 1) {
            context = this.f40502a;
            i10 = c.h.mp_iot_sub_page_iot_sensor_status_contact_open;
        } else if (i11 != 2) {
            context = this.f40502a;
            i10 = c.h.mp_iot_sub_page_iot_device_status_no_info;
        } else {
            context = this.f40502a;
            i10 = c.h.mp_iot_sub_page_iot_sensor_status_contact_close;
        }
        s0Var.f52478c.setText(context.getString(i10));
    }

    private void n(y yVar, IotClientBean iotClientBean) {
        j(yVar);
        switch (a.f40505a[iotClientBean.getCategory().ordinal()]) {
            case 1:
                t(yVar, iotClientBean);
                return;
            case 2:
                u(yVar, iotClientBean);
                return;
            case 3:
                x(yVar, iotClientBean);
                return;
            case 4:
                v(yVar, iotClientBean);
                return;
            case 5:
            case 6:
                w(yVar, iotClientBean);
                return;
            case 7:
                q(yVar, iotClientBean);
                return;
            default:
                return;
        }
    }

    private void o(u0 u0Var, IotSwitchBean iotSwitchBean) {
        int i10 = 0;
        if (iotSwitchBean.isLevelControlSupport()) {
            int power_level = iotSwitchBean.getPower_level();
            if (power_level <= 0) {
                power_level = 1;
            } else if (power_level > 100) {
                power_level = 100;
            }
            u0Var.f52507c.setText(this.f40502a.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(power_level)}));
        }
        TextView textView = u0Var.f52507c;
        if (!iotSwitchBean.isLevelControlSupport() || !iotSwitchBean.is_on()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private void p(s0 s0Var, IotSensorBean iotSensorBean) {
        if (iotSensorBean.getPresence() == EnumIotSensorStatus.DETECT) {
            s0Var.f52487l.setVisibility(0);
            s0Var.f52486k.setVisibility(0);
            if (iotSensorBean.getMotion_last_trigger_time() > 0) {
                s0Var.f52486k.setText(b7.b.k(this.f40502a, Long.valueOf(iotSensorBean.getMotion_last_trigger_time() * 1000)));
                return;
            }
            return;
        }
        s0Var.f52487l.setVisibility(8);
        s0Var.f52486k.setVisibility(8);
    }

    private void q(y yVar, IotClientBean iotClientBean) {
        Context context;
        TextView textView;
        int i10;
        IotOccupancyTagBean iotOccupancyTagBean = iotClientBean instanceof IotOccupancyTagBean ? (IotOccupancyTagBean) iotClientBean : null;
        yVar.f52565d.getRoot().setVisibility(0);
        q0 q0Var = yVar.f52565d;
        q0Var.f52439c.setText(iotClientBean.getName());
        if (!iotClientBean.isOnline() || iotOccupancyTagBean == null || iotOccupancyTagBean.getDetail() == null) {
            yVar.f52567f.setSelected(false);
            q0Var.f52438b.setSelected(false);
            q0Var.f52440d.setVisibility(0);
            return;
        }
        yVar.f52567f.setSelected(true);
        q0Var.f52440d.setVisibility(8);
        q0Var.f52438b.setSelected(true);
        q0Var.f52439c.setSelected(true);
        if (iotOccupancyTagBean.is_arrival()) {
            textView = q0Var.f52441e;
            context = this.f40502a;
            i10 = c.h.mp_iot_smart_device_occupancy_tag_at_home;
        } else {
            textView = q0Var.f52441e;
            context = this.f40502a;
            i10 = c.h.mp_iot_smart_device_occupancy_tag_leave_home;
        }
        textView.setText(context.getString(i10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:85:0x00fc, code lost:
        if (r3 != false) goto L_0x00f0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void r(v8.s0 r14, com.tplink.apps.data.iot.client.model.base.IotSensorBean r15) {
        /*
            r13 = this;
            boolean r0 = r15.isSmokeSensor()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001f
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r0 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r3 = r15.getSmoke()
            if (r0 != r3) goto L_0x0012
            r0 = r1
            goto L_0x0013
        L_0x0012:
            r0 = r2
        L_0x0013:
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r3 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.WARN
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r15.getSmoke()
            if (r3 != r4) goto L_0x001d
            r3 = r1
            goto L_0x0021
        L_0x001d:
            r3 = r2
            goto L_0x0021
        L_0x001f:
            r0 = r2
            r3 = r0
        L_0x0021:
            boolean r4 = r15.isCOSensor()
            if (r4 == 0) goto L_0x003e
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r5 = r15.getCo()
            if (r4 != r5) goto L_0x0031
            r4 = r1
            goto L_0x0032
        L_0x0031:
            r4 = r2
        L_0x0032:
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r5 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.WARN
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r6 = r15.getCo()
            if (r5 != r6) goto L_0x003c
            r5 = r1
            goto L_0x0040
        L_0x003c:
            r5 = r2
            goto L_0x0040
        L_0x003e:
            r4 = r2
            r5 = r4
        L_0x0040:
            boolean r6 = r15.isFireSensor()
            if (r6 == 0) goto L_0x0050
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r6 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r7 = r15.getFire()
            if (r6 != r7) goto L_0x0050
            r6 = r1
            goto L_0x0051
        L_0x0050:
            r6 = r2
        L_0x0051:
            boolean r7 = r15.isWaterSensor()
            if (r7 == 0) goto L_0x006e
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r7 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.EMERGENCY
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r8 = r15.getWater()
            if (r7 != r8) goto L_0x0061
            r7 = r1
            goto L_0x0062
        L_0x0061:
            r7 = r2
        L_0x0062:
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r8 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.WARN
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r9 = r15.getWater()
            if (r8 != r9) goto L_0x006c
            r8 = r1
            goto L_0x0070
        L_0x006c:
            r8 = r2
            goto L_0x0070
        L_0x006e:
            r7 = r2
            r8 = r7
        L_0x0070:
            boolean r9 = r15.isBatteryDetectSupport()
            if (r9 == 0) goto L_0x0080
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r9 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.LOW
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r15 = r15.getBattery()
            if (r9 != r15) goto L_0x0080
            r15 = r1
            goto L_0x0081
        L_0x0080:
            r15 = r2
        L_0x0081:
            if (r3 != 0) goto L_0x008c
            if (r5 != 0) goto L_0x008c
            if (r15 != 0) goto L_0x008c
            if (r8 == 0) goto L_0x008a
            goto L_0x008c
        L_0x008a:
            r9 = r2
            goto L_0x008d
        L_0x008c:
            r9 = r1
        L_0x008d:
            if (r0 != 0) goto L_0x0097
            if (r4 != 0) goto L_0x0097
            if (r6 != 0) goto L_0x0097
            if (r7 == 0) goto L_0x0096
            goto L_0x0097
        L_0x0096:
            r1 = r2
        L_0x0097:
            android.widget.ImageView r10 = r14.f52484i
            r11 = 8
            if (r9 == 0) goto L_0x009f
            r12 = r2
            goto L_0x00a0
        L_0x009f:
            r12 = r11
        L_0x00a0:
            r10.setVisibility(r12)
            android.widget.TextView r10 = r14.f52485j
            if (r9 == 0) goto L_0x00a9
            r9 = r2
            goto L_0x00aa
        L_0x00a9:
            r9 = r11
        L_0x00aa:
            r10.setVisibility(r9)
            android.widget.ImageView r9 = r14.f52482g
            if (r1 == 0) goto L_0x00b3
            r10 = r2
            goto L_0x00b4
        L_0x00b3:
            r10 = r11
        L_0x00b4:
            r9.setVisibility(r10)
            android.widget.TextView r9 = r14.f52483h
            if (r1 == 0) goto L_0x00bc
            goto L_0x00bd
        L_0x00bc:
            r2 = r11
        L_0x00bd:
            r9.setVisibility(r2)
            android.widget.ImageView r1 = r14.f52484i
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_smart_device_yellow_warning
            r1.setImageResource(r2)
            if (r15 == 0) goto L_0x00de
            android.widget.ImageView r15 = r14.f52484i
            int r0 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_smart_device_low_battery
            r15.setImageResource(r0)
            android.widget.TextView r14 = r14.f52485j
            android.content.Context r15 = r13.f40502a
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_low_battery
        L_0x00d6:
            java.lang.String r15 = r15.getString(r0)
            r14.setText(r15)
            goto L_0x0122
        L_0x00de:
            if (r4 == 0) goto L_0x00f3
            if (r0 != 0) goto L_0x00ec
            if (r3 == 0) goto L_0x00e5
            goto L_0x00ec
        L_0x00e5:
            android.widget.TextView r14 = r14.f52483h
            android.content.Context r15 = r13.f40502a
        L_0x00e9:
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_co_tip
            goto L_0x00d6
        L_0x00ec:
            android.widget.TextView r14 = r14.f52483h
            android.content.Context r15 = r13.f40502a
        L_0x00f0:
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_and_co_tip
            goto L_0x00d6
        L_0x00f3:
            if (r5 == 0) goto L_0x00ff
            if (r0 == 0) goto L_0x00f8
            goto L_0x00ec
        L_0x00f8:
            android.widget.TextView r14 = r14.f52485j
            android.content.Context r15 = r13.f40502a
            if (r3 == 0) goto L_0x00e9
            goto L_0x00f0
        L_0x00ff:
            if (r0 == 0) goto L_0x0108
            android.widget.TextView r14 = r14.f52483h
        L_0x0103:
            android.content.Context r15 = r13.f40502a
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_tip
            goto L_0x00d6
        L_0x0108:
            if (r3 == 0) goto L_0x010d
            android.widget.TextView r14 = r14.f52485j
            goto L_0x0103
        L_0x010d:
            if (r6 == 0) goto L_0x0116
        L_0x010f:
            android.widget.TextView r14 = r14.f52483h
            android.content.Context r15 = r13.f40502a
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_emergency
            goto L_0x00d6
        L_0x0116:
            if (r7 == 0) goto L_0x0119
            goto L_0x010f
        L_0x0119:
            if (r8 == 0) goto L_0x0122
            android.widget.TextView r14 = r14.f52485j
            android.content.Context r15 = r13.f40502a
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_warning
            goto L_0x00d6
        L_0x0122:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.adapter.x.r(v8.s0, com.tplink.apps.data.iot.client.model.base.IotSensorBean):void");
    }

    private void s(m0 m0Var, com.tplink.apps.data.iot.client.model.base.a aVar) {
        int i10 = 0;
        if (!(aVar instanceof IotLightStripBean) || !EnumIotLightColorMode.EFFECT.equals(aVar.getColorMode())) {
            m0Var.f52386d.setBackground((Drawable) null);
            int color = aVar.getColor() > 0 ? aVar.getColor() : 16777215;
            if (!aVar.isColorTemperatureControlSupport() || !aVar.isChangeColorSupport() ? aVar.isColorTemperatureControlSupport() : aVar.getColorMode() == EnumIotLightColorMode.TEMPERATURE) {
                color = 16777215;
            }
            if (color > 16777215) {
                i10 = 16777215;
            } else if (color >= 0) {
                i10 = color;
            }
            float[] fArr = new float[3];
            Color.colorToHSV(-16777216 | i10, fArr);
            fArr[2] = 1.0f;
            m0Var.f52386d.setColor(Color.HSVToColor(fArr));
            return;
        }
        m0Var.f52386d.setColor(0);
        m0Var.f52386d.setBackgroundResource(s8.a.c(((IotLightStripBean) aVar).getLightingEffect()));
    }

    private void t(y yVar, IotClientBean iotClientBean) {
        IotLightStripBean iotLightStripBean = iotClientBean instanceof IotLightStripBean ? (IotLightStripBean) iotClientBean : null;
        yVar.f52563b.getRoot().setVisibility(0);
        m0 m0Var = yVar.f52563b;
        m0Var.f52384b.setImageResource(c.d.mp_iot_selector_smart_client_light_strip_icon);
        m0Var.f52387e.setText(iotClientBean.getName());
        if (!iotClientBean.isOnline() || iotLightStripBean == null) {
            yVar.f52567f.setSelected(false);
            m0Var.f52388f.setVisibility(0);
            m0Var.f52384b.setSelected(false);
            m0Var.f52386d.setVisibility(8);
            m0Var.f52385c.setVisibility(8);
            return;
        }
        k(m0Var, iotLightStripBean);
        yVar.f52567f.setSelected(iotLightStripBean.is_on());
        m0Var.f52387e.setSelected(iotLightStripBean.is_on());
        m0Var.f52388f.setVisibility(8);
        m0Var.f52384b.setSelected(iotLightStripBean.is_on());
    }

    private void u(y yVar, IotClientBean iotClientBean) {
        IotLightBean iotLightBean = iotClientBean instanceof IotLightBean ? (IotLightBean) iotClientBean : null;
        yVar.f52563b.getRoot().setVisibility(0);
        m0 m0Var = yVar.f52563b;
        m0Var.f52384b.setImageResource(c.d.mp_iot_selector_smart_client_light_icon);
        m0Var.f52387e.setText(iotClientBean.getName());
        if (!iotClientBean.isOnline() || iotLightBean == null) {
            yVar.f52567f.setSelected(false);
            m0Var.f52388f.setVisibility(0);
            m0Var.f52384b.setSelected(false);
            m0Var.f52386d.setVisibility(8);
            m0Var.f52385c.setVisibility(8);
            return;
        }
        k(m0Var, iotLightBean);
        yVar.f52567f.setSelected(iotLightBean.is_on());
        m0Var.f52387e.setSelected(iotLightBean.is_on());
        m0Var.f52388f.setVisibility(8);
        m0Var.f52384b.setSelected(iotLightBean.is_on());
    }

    private void v(y yVar, IotClientBean iotClientBean) {
        IotLockBean iotLockBean = iotClientBean instanceof IotLockBean ? (IotLockBean) iotClientBean : null;
        int i10 = 0;
        yVar.f52564c.getRoot().setVisibility(0);
        o0 o0Var = yVar.f52564c;
        o0Var.f52416e.setText(iotClientBean.getName());
        if (!iotClientBean.isOnline() || iotLockBean == null) {
            yVar.f52567f.setSelected(false);
            o0Var.f52415d.setSelected(false);
            o0Var.f52417f.setVisibility(0);
            return;
        }
        yVar.f52567f.setSelected(iotLockBean.getLock_status() != EnumIotLockStatus.LOCKED);
        o0Var.f52417f.setVisibility(8);
        o0Var.f52415d.setSelected(iotLockBean.is_on());
        o0Var.f52416e.setSelected(iotLockBean.is_on());
        o0Var.f52414c.setVisibility(iotLockBean.is_lock_jammed() ? 0 : 8);
        ImageView imageView = o0Var.f52413b;
        if (!iotLockBean.is_lock_jammed()) {
            i10 = 8;
        }
        imageView.setVisibility(i10);
    }

    private void w(y yVar, IotClientBean iotClientBean) {
        IotSensorBean iotSensorBean = iotClientBean instanceof IotSensorBean ? (IotSensorBean) iotClientBean : null;
        yVar.f52566e.getRoot().setVisibility(0);
        s0 s0Var = yVar.f52566e;
        i(s0Var);
        s0Var.f52480e.setText(iotClientBean.getName());
        s0Var.f52479d.setImageResource(f(iotSensorBean));
        if (!iotClientBean.isOnline() || iotSensorBean == null || iotSensorBean.getDetail() == null) {
            yVar.f52567f.setSelected(false);
            s0Var.f52479d.setSelected(false);
            s0Var.f52480e.setSelected(false);
            s0Var.f52481f.setVisibility(0);
            return;
        }
        yVar.f52567f.setSelected(true);
        s0Var.f52481f.setVisibility(8);
        s0Var.f52479d.setSelected(true);
        s0Var.f52480e.setSelected(true);
        if (iotSensorBean.isMotionSensor()) {
            p(s0Var, iotSensorBean);
        }
        if (iotSensorBean.isContactSensor()) {
            l(s0Var, iotSensorBean);
        }
        if (iotSensorBean.isTemperatureSensor()) {
            y(s0Var, iotSensorBean);
        }
        r(s0Var, iotSensorBean);
    }

    private void x(y yVar, IotClientBean iotClientBean) {
        int i10;
        ImageView imageView;
        IotSwitchBean iotSwitchBean = iotClientBean instanceof IotSwitchBean ? (IotSwitchBean) iotClientBean : null;
        yVar.f52568g.getRoot().setVisibility(0);
        u0 u0Var = yVar.f52568g;
        u0Var.f52508d.setText(iotClientBean.getName());
        if (iotSwitchBean == null || !iotSwitchBean.isPlug()) {
            imageView = u0Var.f52506b;
            i10 = c.d.mp_iot_selector_smart_client_switch_icon;
        } else {
            imageView = u0Var.f52506b;
            i10 = c.d.mp_iot_selector_smart_client_plug_icon;
        }
        imageView.setImageResource(i10);
        if (!iotClientBean.isOnline() || iotSwitchBean == null) {
            yVar.f52567f.setSelected(false);
            u0Var.f52506b.setSelected(false);
            u0Var.f52509e.setVisibility(0);
            return;
        }
        if (iotSwitchBean.isLevelControlSupport()) {
            o(u0Var, iotSwitchBean);
        }
        yVar.f52567f.setSelected(iotSwitchBean.is_on());
        u0Var.f52508d.setSelected(iotSwitchBean.is_on());
        u0Var.f52509e.setVisibility(8);
        u0Var.f52506b.setSelected(iotSwitchBean.is_on());
    }

    private void y(s0 s0Var, IotSensorBean iotSensorBean) {
        String str;
        if (iotSensorBean.isTemp_get()) {
            if (!TextUtils.isEmpty(iotSensorBean.getTemp_scale()) && iotSensorBean.getTemp_scale().equalsIgnoreCase("C")) {
                str = String.format(Locale.getDefault(), "%.1f℃", new Object[]{Float.valueOf(iotSensorBean.getTemp_c())});
                s0Var.f52488m.setText(str);
                s0Var.f52488m.setVisibility(0);
            } else if (!TextUtils.isEmpty(iotSensorBean.getTemp_scale()) && iotSensorBean.getTemp_scale().equalsIgnoreCase("F")) {
                str = String.format(Locale.getDefault(), "%.1f℉", new Object[]{Float.valueOf(iotSensorBean.getTemp_f())});
                s0Var.f52488m.setText(str);
                s0Var.f52488m.setVisibility(0);
            }
        }
        str = this.f40502a.getString(c.h.mp_iot_sub_page_iot_device_status_no_info);
        s0Var.f52488m.setText(str);
        s0Var.f52488m.setVisibility(0);
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        IotClientBean iotClientBean = this.f40503b.get(i10);
        n(cVar.I, iotClientBean);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.I.getRoot().getLayoutParams();
        if (i10 == 0) {
            resources = this.f40502a.getResources();
            i11 = b.f.tpds_all_dp_16;
        } else if (i10 == this.f40503b.size() - 1) {
            marginLayoutParams.setMarginStart(this.f40502a.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6));
            resources2 = this.f40502a.getResources();
            i12 = b.f.tpds_all_dp_16;
            marginLayoutParams.setMarginEnd(resources2.getDimensionPixelOffset(i12));
            cVar.I.getRoot().setLayoutParams(marginLayoutParams);
            cVar.f13134a.setTag(iotClientBean);
            cVar.f13134a.setOnClickListener(this.f40504c);
        } else {
            resources = this.f40502a.getResources();
            i11 = b.f.tpds_all_dp_6;
        }
        marginLayoutParams.setMarginStart(resources.getDimensionPixelOffset(i11));
        resources2 = this.f40502a.getResources();
        i12 = b.f.tpds_all_dp_4;
        marginLayoutParams.setMarginEnd(resources2.getDimensionPixelOffset(i12));
        cVar.I.getRoot().setLayoutParams(marginLayoutParams);
        cVar.f13134a.setTag(iotClientBean);
        cVar.f13134a.setOnClickListener(this.f40504c);
    }

    public int getItemCount() {
        return this.f40503b.size();
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new c(y.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void m(View.OnClickListener onClickListener) {
        this.f40504c = onClickListener;
    }

    public void z(List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
        ArrayList arrayList2 = new ArrayList(this.f40503b);
        this.f40503b.clear();
        this.f40503b.addAll(arrayList);
        j.c(new b(arrayList2, arrayList), false).e(this);
        if (getItemCount() > 1) {
            notifyItemChanged(1);
            notifyItemChanged(getItemCount() - 1);
        }
    }
}
