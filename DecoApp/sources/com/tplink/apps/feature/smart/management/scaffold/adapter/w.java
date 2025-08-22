package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.tplink.apps.architecture.lifecycle.a;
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
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.d1;
import v8.l0;
import v8.n0;
import v8.p0;
import v8.r0;
import v8.t0;
import v8.x;

public class w extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40489a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f40490b;

    /* renamed from: c  reason: collision with root package name */
    private final List<SpaceBean> f40491c;

    /* renamed from: d  reason: collision with root package name */
    private final List<AutomationTaskBean> f40492d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f40493e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private c f40494f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f40495g;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40496a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f40497b;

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
                f40497b = r0
                r1 = 1
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.OPEN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f40497b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r3 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.CLOSE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f40496a = r2
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r3 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f40496a     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r2 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = f40496a     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f40496a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f40496a     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f40496a     // Catch:{ NoSuchFieldError -> 0x0064 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                int[] r0 = f40496a     // Catch:{ NoSuchFieldError -> 0x006f }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x006f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.adapter.w.a.<clinit>():void");
        }
    }

    public static class b extends j.b {

        /* renamed from: a  reason: collision with root package name */
        private final List<IotClientBean> f40498a;

        /* renamed from: b  reason: collision with root package name */
        private final List<IotClientBean> f40499b;

        /* renamed from: c  reason: collision with root package name */
        private final List<AutomationTaskBean> f40500c;

        /* renamed from: d  reason: collision with root package name */
        private final List<AutomationTaskBean> f40501d;

        public b(List<IotClientBean> list, List<IotClientBean> list2, List<AutomationTaskBean> list3, List<AutomationTaskBean> list4) {
            this.f40498a = list;
            this.f40499b = list2;
            this.f40500c = list3;
            this.f40501d = list4;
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
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.adapter.w.b.i(com.tplink.apps.data.iot.client.model.base.IotSensorBean, com.tplink.apps.data.iot.client.model.base.IotSensorBean):boolean");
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
            IotClientBean iotClientBean = this.f40498a.get(i10);
            IotClientBean iotClientBean2 = this.f40499b.get(i11);
            if (iotClientBean.isOnline() != iotClientBean2.isOnline()) {
                return false;
            }
            if (iotClientBean.getName() != null && !iotClientBean.getName().equals(iotClientBean2.getName())) {
                return false;
            }
            if ((iotClientBean.getSpace_id() != null && !iotClientBean.getSpace_id().equals(iotClientBean2.getSpace_id())) || w.y(iotClientBean.getIot_client_id(), this.f40500c) != w.y(iotClientBean2.getIot_client_id(), this.f40501d)) {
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
            return Objects.equals(this.f40498a.get(i10).getIot_client_id(), this.f40499b.get(i11).getIot_client_id());
        }

        public int d() {
            return this.f40499b.size();
        }

        public int e() {
            return this.f40498a.size();
        }
    }

    public interface c {
        void a(IotClientBean iotClientBean, boolean z10);

        void b(IotClientBean iotClientBean);
    }

    static class d extends RecyclerView.a0 {
        x I;

        public d(@NonNull x xVar) {
            super(xVar.getRoot());
            this.I = xVar;
        }
    }

    public w(List<IotClientBean> list, List<SpaceBean> list2, List<AutomationTaskBean> list3, Context context) {
        ArrayList arrayList = new ArrayList();
        this.f40490b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f40491c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f40492d = arrayList3;
        this.f40489a = context;
        arrayList.addAll(list);
        arrayList2.addAll(list2);
        arrayList3.addAll(list3);
    }

    private String A(IotClientBean iotClientBean) {
        String mac = iotClientBean.getMac();
        return mac != null ? mac : "";
    }

    private int B(IotSensorBean iotSensorBean) {
        if (iotSensorBean == null) {
            return c.d.mp_iot_selector_smart_client_common_sensor_icon;
        }
        int intValue = iotSensorBean.getSubcategory().intValue();
        return z(intValue) > 1 ? (intValue & 96) == 96 ? c.d.mp_iot_selector_smart_client_smoke_co_sensor_icon : c.d.mp_iot_selector_smart_client_common_sensor_icon : iotSensorBean.isMotionSensor() ? c.d.mp_iot_selector_smart_client_motion_sensor_icon : iotSensorBean.isContactSensor() ? c.d.mp_iot_selector_smart_client_contact_sensor_icon : iotSensorBean.isFireSensor() ? c.d.mp_iot_selector_smart_client_fire_sensor_icon : iotSensorBean.isWaterSensor() ? c.d.mp_iot_selector_smart_client_water_sensor_icon : iotSensorBean.isSmokeSensor() ? c.d.mp_iot_selector_smart_client_smoke_sensor_icon : iotSensorBean.isCOSensor() ? c.d.mp_iot_selector_smart_client_smoke_co_sensor_icon : iotSensorBean.isTemperatureSensor() ? c.d.mp_iot_selector_smart_client_temperature_sensor_icon : c.d.mp_iot_selector_smart_client_common_sensor_icon;
    }

    private void C(l0 l0Var, boolean z10, com.tplink.apps.data.iot.client.model.base.a aVar) {
        com.tplink.design.util.accessibility.d r10 = g.g(l0Var.getRoot()).g().r(new k(this, l0Var, z10));
        if (l0Var.f52378j.getVisibility() == 0 && aVar != null && aVar.isOnAndOffSupport()) {
            int i10 = c.h.mp_iot_smart_device_on_off_switch_action;
            r10.q(i10, this.f40489a.getString(i10), new l(l0Var));
        }
        if (aVar != null) {
            int i11 = c.h.mp_iot_smart_device_detail_action;
            r10.q(i11, this.f40489a.getString(i11), new m(this, aVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D(l0 l0Var, boolean z10) {
        Context context;
        int i10;
        String str;
        String charSequence = l0Var.f52376h.getText().toString();
        if (l0Var.f52375g.getVisibility() == 0) {
            charSequence = charSequence + ", " + l0Var.f52375g.getText();
        }
        if (z10) {
            context = this.f40489a;
            i10 = c.k.common_on;
        } else {
            context = this.f40489a;
            i10 = c.k.common_off;
        }
        String string = context.getString(i10);
        if (l0Var.f52370b.getVisibility() == 0) {
            string = l0Var.f52370b.getText().toString();
        }
        String str2 = "";
        if (l0Var.f52373e.getVisibility() == 0) {
            str = ", " + Integer.toHexString(l0Var.f52373e.getColor());
        } else {
            str = str2;
        }
        if (l0Var.f52372d.getVisibility() == 0) {
            str2 = ", " + this.f40489a.getString(c.h.mp_iot_m6_automation_add_new_task_action_complete_light_brightness) + kl.a.f87086c + l0Var.f52372d.getText();
        }
        return charSequence + ", " + string + str + str2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 F(com.tplink.apps.data.iot.client.model.base.a aVar) {
        c cVar = this.f40494f;
        if (cVar == null) {
            return null;
        }
        IotClientBean iotClientBean = (IotClientBean) aVar;
        cVar.a(iotClientBean, this.f40493e.contains(A(iotClientBean)));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(IotClientBean iotClientBean, View view) {
        c cVar;
        if (this.f40495g == null) {
            this.f40495g = new sb.c();
        }
        if (!this.f40495g.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/adapter/SmartClientAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (cVar = this.f40494f) != null) {
            cVar.a(iotClientBean, this.f40493e.contains(A(iotClientBean)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H(p0 p0Var, boolean z10) {
        Context context;
        int i10;
        String charSequence = p0Var.f52427f.getText().toString();
        if (p0Var.f52426e.getVisibility() == 0) {
            charSequence = charSequence + ", " + p0Var.f52426e.getText();
        }
        if (z10) {
            context = this.f40489a;
            i10 = c.k.common_on;
        } else {
            context = this.f40489a;
            i10 = c.k.common_off;
        }
        String string = context.getString(i10);
        if (p0Var.f52423b.getVisibility() == 0) {
            string = p0Var.f52423b.getText().toString();
        }
        return charSequence + ", " + string + (", " + p0Var.f52430i.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(l0 l0Var, IotClientBean iotClientBean, View view) {
        if (this.f40495g == null) {
            this.f40495g = new sb.c();
        }
        if (!this.f40495g.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/adapter/SmartClientAdapter", "lambda$setSmartLightStripUI$1", new Object[]{view}))) {
            v(l0Var, iotClientBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(l0 l0Var, IotClientBean iotClientBean, View view) {
        if (this.f40495g == null) {
            this.f40495g = new sb.c();
        }
        if (!this.f40495g.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/adapter/SmartClientAdapter", "lambda$setSmartLightUI$2", new Object[]{view}))) {
            v(l0Var, iotClientBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(n0 n0Var, IotLockBean iotLockBean, View view) {
        if (this.f40495g == null) {
            this.f40495g = new sb.c();
        }
        if (!this.f40495g.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/adapter/SmartClientAdapter", "lambda$setSmartLockUI$10", new Object[]{view}))) {
            w(n0Var, iotLockBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L(n0 n0Var, boolean z10) {
        Context context;
        int i10;
        String str;
        String charSequence = n0Var.f52405h.getText().toString();
        if (n0Var.f52404g.getVisibility() == 0) {
            charSequence = charSequence + ", " + n0Var.f52404g.getText();
        }
        if (z10) {
            context = this.f40489a;
            i10 = c.k.common_on;
        } else {
            context = this.f40489a;
            i10 = c.k.common_off;
        }
        String string = context.getString(i10);
        if (n0Var.f52399b.getVisibility() == 0) {
            string = n0Var.f52399b.getText().toString();
        }
        if (n0Var.f52401d.getVisibility() == 0) {
            str = ", " + n0Var.f52401d.getText();
        } else {
            str = "";
        }
        return charSequence + ", " + string + str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 N(IotClientBean iotClientBean) {
        c cVar = this.f40494f;
        if (cVar == null) {
            return null;
        }
        cVar.a(iotClientBean, this.f40493e.contains(A(iotClientBean)));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O(r0 r0Var, boolean z10) {
        Context context;
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String charSequence = r0Var.f52460h.getText().toString();
        if (r0Var.f52459g.getVisibility() == 0) {
            charSequence = charSequence + ", " + r0Var.f52459g.getText();
        }
        if (z10) {
            context = this.f40489a;
            i10 = c.k.common_on;
        } else {
            context = this.f40489a;
            i10 = c.k.common_off;
        }
        String string = context.getString(i10);
        if (r0Var.f52454b.getVisibility() == 0) {
            string = ", " + r0Var.f52454b.getText().toString();
        }
        String str5 = "";
        if (r0Var.f52468p.getVisibility() == 0) {
            str = ", " + r0Var.f52468p.getText() + kl.a.f87086c + r0Var.f52467o.getText();
        } else {
            str = str5;
        }
        if (r0Var.f52456d.getVisibility() == 0) {
            str2 = ", " + r0Var.f52456d.getText();
        } else {
            str2 = str5;
        }
        if (r0Var.f52469q.getVisibility() == 0) {
            str3 = ", " + r0Var.f52469q.getText();
        } else {
            str3 = str5;
        }
        if (r0Var.f52466n.getVisibility() == 0) {
            str4 = ", " + r0Var.f52466n.getText();
        } else {
            str4 = str5;
        }
        if (r0Var.f52464l.getVisibility() == 0) {
            str5 = ", " + r0Var.f52464l.getText();
        }
        return charSequence + string + str + str2 + str3 + str4 + str5;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(t0 t0Var, IotSwitchBean iotSwitchBean, View view) {
        if (this.f40495g == null) {
            this.f40495g = new sb.c();
        }
        if (!this.f40495g.b(sb.d.b("com/tplink/apps/feature/smart/management/scaffold/adapter/SmartClientAdapter", "lambda$setSmartSwitchUI$6", new Object[]{view}))) {
            x(t0Var, iotSwitchBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q(t0 t0Var, boolean z10) {
        Context context;
        int i10;
        String str;
        String charSequence = t0Var.f52497f.getText().toString();
        if (t0Var.f52496e.getVisibility() == 0) {
            charSequence = charSequence + ", " + t0Var.f52496e.getText();
        }
        if (z10) {
            context = this.f40489a;
            i10 = c.k.common_on;
        } else {
            context = this.f40489a;
            i10 = c.k.common_off;
        }
        String string = context.getString(i10);
        if (t0Var.f52493b.getVisibility() == 0) {
            string = t0Var.f52493b.getText().toString();
        }
        if (t0Var.f52500i.getVisibility() == 0) {
            str = ", " + this.f40489a.getString(c.h.mp_iot_smart_device_power_level) + kl.a.f87086c + t0Var.f52500i.getText();
        } else {
            str = "";
        }
        return charSequence + ", " + string + str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 S(IotClientBean iotClientBean) {
        c cVar = this.f40494f;
        if (cVar == null) {
            return null;
        }
        cVar.a(iotClientBean, this.f40493e.contains(A(iotClientBean)));
        return null;
    }

    private void V(x xVar) {
        xVar.f52546b.getRoot().setVisibility(8);
        xVar.f52551g.getRoot().setVisibility(8);
        xVar.f52547c.getRoot().setVisibility(8);
        xVar.f52549e.getRoot().setVisibility(8);
        xVar.f52548d.getRoot().setVisibility(8);
    }

    private void W(l0 l0Var, com.tplink.apps.data.iot.client.model.base.a aVar) {
        boolean z10;
        boolean z11 = true;
        int i10 = 0;
        if (aVar.isChangeColorSupport() || aVar.isColorTemperatureControlSupport() || (aVar instanceof IotLightStripBean)) {
            e0(l0Var, aVar);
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
            l0Var.f52372d.setText(this.f40489a.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(diming_degree)}));
        } else {
            z11 = false;
        }
        l0Var.f52373e.setVisibility((!z10 || !aVar.is_on()) ? 8 : 0);
        TextView textView = l0Var.f52372d;
        if (!z11 || !aVar.is_on()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private void X(r0 r0Var, IotSensorBean iotSensorBean) {
        Context context;
        int i10;
        r0Var.f52456d.setVisibility(0);
        int i11 = a.f40497b[iotSensorBean.getOpen().ordinal()];
        if (i11 == 1) {
            context = this.f40489a;
            i10 = c.h.mp_iot_sub_page_iot_sensor_status_contact_open;
        } else if (i11 != 2) {
            context = this.f40489a;
            i10 = c.h.mp_iot_sub_page_iot_device_status_no_info;
        } else {
            context = this.f40489a;
            i10 = c.h.mp_iot_sub_page_iot_sensor_status_contact_close;
        }
        r0Var.f52456d.setText(context.getString(i10));
    }

    private void Z(x xVar, IotClientBean iotClientBean) {
        V(xVar);
        switch (a.f40496a[iotClientBean.getCategory().ordinal()]) {
            case 1:
                f0(xVar, iotClientBean);
                return;
            case 2:
                g0(xVar, iotClientBean);
                return;
            case 3:
                j0(xVar, iotClientBean);
                return;
            case 4:
                h0(xVar, iotClientBean);
                return;
            case 5:
            case 6:
                i0(xVar, iotClientBean);
                return;
            case 7:
                c0(xVar, iotClientBean);
                return;
            default:
                return;
        }
    }

    private void a0(t0 t0Var, IotSwitchBean iotSwitchBean) {
        int i10 = 0;
        if (iotSwitchBean.isLevelControlSupport()) {
            int power_level = iotSwitchBean.getPower_level();
            if (power_level <= 0) {
                power_level = 1;
            } else if (power_level > 100) {
                power_level = 100;
            }
            t0Var.f52500i.setText(this.f40489a.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(power_level)}));
        }
        TextView textView = t0Var.f52500i;
        if (!iotSwitchBean.isLevelControlSupport() || !iotSwitchBean.is_on()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private void b0(r0 r0Var, IotSensorBean iotSensorBean) {
        if (iotSensorBean.getPresence() == EnumIotSensorStatus.DETECT) {
            r0Var.f52468p.setVisibility(0);
            r0Var.f52467o.setVisibility(0);
            if (iotSensorBean.getMotion_last_trigger_time() > 0) {
                r0Var.f52467o.setText(b7.b.k(this.f40489a, Long.valueOf(iotSensorBean.getMotion_last_trigger_time() * 1000)));
                return;
            }
            return;
        }
        r0Var.f52468p.setVisibility(8);
        r0Var.f52467o.setVisibility(8);
    }

    private void c0(x xVar, IotClientBean iotClientBean) {
        TextView textView;
        int i10;
        Context context;
        IotOccupancyTagBean iotOccupancyTagBean = iotClientBean instanceof IotOccupancyTagBean ? (IotOccupancyTagBean) iotClientBean : null;
        boolean z10 = false;
        xVar.f52548d.getRoot().setVisibility(0);
        p0 p0Var = xVar.f52548d;
        p0Var.f52427f.setText(iotClientBean.getName());
        p0Var.f52426e.setText(com.tplink.apps.feature.smart.management.space.bean.a.d(this.f40489a, iotClientBean.getSpace_id(), this.f40491c));
        if (!y(iotClientBean.getIot_client_id(), this.f40492d) || !iotClientBean.isOnline()) {
            p0Var.f52427f.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            p0Var.f52427f.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.d.mp_iot_selector_smart_client_schedule, 0);
        }
        if (!iotClientBean.isOnline() || iotOccupancyTagBean == null || iotOccupancyTagBean.getDetail() == null) {
            xVar.f52550f.setCheckable(false);
            p0Var.f52424c.setSelected(false);
            p0Var.f52429h.setVisibility(0);
        } else {
            xVar.f52550f.setCheckable(true);
            xVar.f52550f.setSelected(true);
            int i11 = 8;
            p0Var.f52429h.setVisibility(8);
            p0Var.f52424c.setSelected(true);
            p0Var.f52427f.setSelected(true);
            TextView textView2 = p0Var.f52423b;
            Context context2 = this.f40489a;
            a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
            Boolean bool = Boolean.FALSE;
            textView2.setCompoundDrawables(context2.getDrawable(h10.e(bool, Boolean.TRUE, bool, bool).intValue()), (Drawable) null, (Drawable) null, (Drawable) null);
            p0Var.f52423b.setVisibility(this.f40493e.contains(A(iotClientBean)) ? 0 : 8);
            ImageView imageView = p0Var.f52425d;
            if (!this.f40493e.contains(A(iotClientBean))) {
                i11 = 0;
            }
            imageView.setVisibility(i11);
            if (iotOccupancyTagBean.is_arrival()) {
                textView = p0Var.f52430i;
                context = this.f40489a;
                i10 = c.h.mp_iot_smart_device_occupancy_tag_at_home;
            } else {
                textView = p0Var.f52430i;
                context = this.f40489a;
                i10 = c.h.mp_iot_smart_device_occupancy_tag_leave_home;
            }
            textView.setText(context.getString(i10));
        }
        if (!(!iotClientBean.isOnline() || iotOccupancyTagBean == null || iotOccupancyTagBean.getDetail() == null)) {
            z10 = true;
        }
        g.g(p0Var.getRoot()).g().r(new g(this, p0Var, z10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:85:0x00fc, code lost:
        if (r3 != false) goto L_0x00f0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d0(v8.r0 r14, com.tplink.apps.data.iot.client.model.base.IotSensorBean r15) {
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
            android.widget.ImageView r10 = r14.f52465m
            r11 = 8
            if (r9 == 0) goto L_0x009f
            r12 = r2
            goto L_0x00a0
        L_0x009f:
            r12 = r11
        L_0x00a0:
            r10.setVisibility(r12)
            android.widget.TextView r10 = r14.f52466n
            if (r9 == 0) goto L_0x00a9
            r9 = r2
            goto L_0x00aa
        L_0x00a9:
            r9 = r11
        L_0x00aa:
            r10.setVisibility(r9)
            android.widget.ImageView r9 = r14.f52463k
            if (r1 == 0) goto L_0x00b3
            r10 = r2
            goto L_0x00b4
        L_0x00b3:
            r10 = r11
        L_0x00b4:
            r9.setVisibility(r10)
            android.widget.TextView r9 = r14.f52464l
            if (r1 == 0) goto L_0x00bc
            goto L_0x00bd
        L_0x00bc:
            r2 = r11
        L_0x00bd:
            r9.setVisibility(r2)
            android.widget.ImageView r1 = r14.f52465m
            int r2 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_smart_device_yellow_warning
            r1.setImageResource(r2)
            if (r15 == 0) goto L_0x00de
            android.widget.ImageView r15 = r14.f52465m
            int r0 = com.tplink.apps.feature.smart.management.c.d.mp_iot_svg_smart_device_low_battery
            r15.setImageResource(r0)
            android.widget.TextView r14 = r14.f52466n
            android.content.Context r15 = r13.f40489a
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
            android.widget.TextView r14 = r14.f52464l
            android.content.Context r15 = r13.f40489a
        L_0x00e9:
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_co_tip
            goto L_0x00d6
        L_0x00ec:
            android.widget.TextView r14 = r14.f52464l
            android.content.Context r15 = r13.f40489a
        L_0x00f0:
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_and_co_tip
            goto L_0x00d6
        L_0x00f3:
            if (r5 == 0) goto L_0x00ff
            if (r0 == 0) goto L_0x00f8
            goto L_0x00ec
        L_0x00f8:
            android.widget.TextView r14 = r14.f52466n
            android.content.Context r15 = r13.f40489a
            if (r3 == 0) goto L_0x00e9
            goto L_0x00f0
        L_0x00ff:
            if (r0 == 0) goto L_0x0108
            android.widget.TextView r14 = r14.f52464l
        L_0x0103:
            android.content.Context r15 = r13.f40489a
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_smoke_tip
            goto L_0x00d6
        L_0x0108:
            if (r3 == 0) goto L_0x010d
            android.widget.TextView r14 = r14.f52466n
            goto L_0x0103
        L_0x010d:
            if (r6 == 0) goto L_0x0116
        L_0x010f:
            android.widget.TextView r14 = r14.f52464l
            android.content.Context r15 = r13.f40489a
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_emergency
            goto L_0x00d6
        L_0x0116:
            if (r7 == 0) goto L_0x0119
            goto L_0x010f
        L_0x0119:
            if (r8 == 0) goto L_0x0122
            android.widget.TextView r14 = r14.f52466n
            android.content.Context r15 = r13.f40489a
            int r0 = com.tplink.apps.feature.smart.management.c.h.mp_iot_smart_sensor_warning
            goto L_0x00d6
        L_0x0122:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.scaffold.adapter.w.d0(v8.r0, com.tplink.apps.data.iot.client.model.base.IotSensorBean):void");
    }

    private void e0(l0 l0Var, com.tplink.apps.data.iot.client.model.base.a aVar) {
        int i10 = 0;
        if (!(aVar instanceof IotLightStripBean) || !EnumIotLightColorMode.EFFECT.equals(aVar.getColorMode())) {
            l0Var.f52373e.setBackground((Drawable) null);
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
            l0Var.f52373e.setColor(Color.HSVToColor(fArr));
            return;
        }
        l0Var.f52373e.setColor(0);
        l0Var.f52373e.setBackgroundResource(s8.a.c(((IotLightStripBean) aVar).getLightingEffect()));
    }

    private void f0(x xVar, IotClientBean iotClientBean) {
        com.tplink.apps.data.iot.client.model.base.a aVar = iotClientBean instanceof com.tplink.apps.data.iot.client.model.base.a ? (com.tplink.apps.data.iot.client.model.base.a) iotClientBean : null;
        boolean z10 = false;
        xVar.f52546b.getRoot().setVisibility(0);
        l0 l0Var = xVar.f52546b;
        l0Var.f52371c.setImageResource(c.d.mp_iot_selector_smart_client_light_strip_icon);
        l0Var.f52376h.setText(iotClientBean.getName());
        l0Var.f52375g.setText(com.tplink.apps.feature.smart.management.space.bean.a.d(this.f40489a, iotClientBean.getSpace_id(), this.f40491c));
        if (!y(iotClientBean.getIot_client_id(), this.f40492d) || !iotClientBean.isOnline()) {
            l0Var.f52376h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            l0Var.f52376h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.d.mp_iot_selector_smart_client_schedule, 0);
        }
        int i10 = 8;
        l0Var.f52374f.setVisibility(8);
        l0Var.f52374f.clearAnimation();
        l0Var.f52378j.setEnabled(true);
        if (!iotClientBean.isOnline() || aVar == null) {
            xVar.f52550f.setCheckable(false);
            l0Var.f52377i.setVisibility(0);
            l0Var.f52378j.setVisibility(8);
            l0Var.f52371c.setSelected(false);
            l0Var.f52373e.setVisibility(8);
            l0Var.f52372d.setVisibility(8);
        } else {
            W(l0Var, aVar);
            xVar.f52550f.setCheckable(true);
            xVar.f52550f.setSelected(aVar.is_on());
            l0Var.f52376h.setSelected(aVar.is_on());
            l0Var.f52377i.setVisibility(8);
            l0Var.f52378j.setSelected(aVar.is_on());
            l0Var.f52371c.setSelected(aVar.is_on());
            l0Var.f52378j.setVisibility(aVar.isOnAndOffSupport() ? 0 : 8);
            TextView textView = l0Var.f52370b;
            Context context = this.f40489a;
            a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
            Boolean bool = Boolean.FALSE;
            textView.setCompoundDrawables(context.getDrawable(h10.e(bool, Boolean.TRUE, bool, bool).intValue()), (Drawable) null, (Drawable) null, (Drawable) null);
            l0Var.f52370b.setVisibility(this.f40493e.contains(A(iotClientBean)) ? 0 : 8);
            TextView textView2 = l0Var.f52375g;
            if (!this.f40493e.contains(A(iotClientBean))) {
                i10 = 0;
            }
            textView2.setVisibility(i10);
            l0Var.f52378j.setOnClickListener(new r(this, l0Var, iotClientBean.clone()));
        }
        if (iotClientBean.isOnline() && aVar != null && aVar.is_on()) {
            z10 = true;
        }
        C(l0Var, z10, aVar);
    }

    private void g0(x xVar, IotClientBean iotClientBean) {
        com.tplink.apps.data.iot.client.model.base.a aVar = iotClientBean instanceof com.tplink.apps.data.iot.client.model.base.a ? (com.tplink.apps.data.iot.client.model.base.a) iotClientBean : null;
        boolean z10 = false;
        xVar.f52546b.getRoot().setVisibility(0);
        l0 l0Var = xVar.f52546b;
        l0Var.f52371c.setImageResource(c.d.mp_iot_selector_smart_client_light_icon);
        l0Var.f52376h.setText(iotClientBean.getName());
        l0Var.f52375g.setText(com.tplink.apps.feature.smart.management.space.bean.a.d(this.f40489a, iotClientBean.getSpace_id(), this.f40491c));
        if (!y(iotClientBean.getIot_client_id(), this.f40492d) || !iotClientBean.isOnline()) {
            l0Var.f52376h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            l0Var.f52376h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.d.mp_iot_selector_smart_client_schedule, 0);
        }
        int i10 = 8;
        l0Var.f52374f.setVisibility(8);
        l0Var.f52374f.clearAnimation();
        l0Var.f52378j.setEnabled(true);
        if (!iotClientBean.isOnline() || aVar == null) {
            xVar.f52550f.setCheckable(false);
            l0Var.f52377i.setVisibility(0);
            l0Var.f52378j.setVisibility(8);
            l0Var.f52371c.setSelected(false);
            l0Var.f52373e.setVisibility(8);
            l0Var.f52372d.setVisibility(8);
        } else {
            W(l0Var, aVar);
            xVar.f52550f.setCheckable(true);
            xVar.f52550f.setSelected(aVar.is_on());
            l0Var.f52376h.setSelected(aVar.is_on());
            l0Var.f52377i.setVisibility(8);
            l0Var.f52378j.setSelected(aVar.is_on());
            l0Var.f52371c.setSelected(aVar.is_on());
            l0Var.f52378j.setVisibility(aVar.isOnAndOffSupport() ? 0 : 8);
            TextView textView = l0Var.f52370b;
            Context context = this.f40489a;
            a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
            Boolean bool = Boolean.FALSE;
            textView.setCompoundDrawables(context.getDrawable(h10.e(bool, Boolean.TRUE, bool, bool).intValue()), (Drawable) null, (Drawable) null, (Drawable) null);
            l0Var.f52370b.setVisibility(this.f40493e.contains(A(iotClientBean)) ? 0 : 8);
            TextView textView2 = l0Var.f52375g;
            if (!this.f40493e.contains(A(iotClientBean))) {
                i10 = 0;
            }
            textView2.setVisibility(i10);
            l0Var.f52378j.setOnClickListener(new t(this, l0Var, iotClientBean.clone()));
        }
        if (iotClientBean.isOnline() && aVar != null && aVar.is_on()) {
            z10 = true;
        }
        C(l0Var, z10, aVar);
    }

    private void h0(x xVar, IotClientBean iotClientBean) {
        IotLockBean iotLockBean = iotClientBean instanceof IotLockBean ? (IotLockBean) iotClientBean : null;
        boolean z10 = false;
        xVar.f52547c.getRoot().setVisibility(0);
        n0 n0Var = xVar.f52547c;
        n0Var.f52405h.setText(iotClientBean.getName());
        n0Var.f52404g.setText(com.tplink.apps.feature.smart.management.space.bean.a.d(this.f40489a, iotClientBean.getSpace_id(), this.f40491c));
        if (!y(iotClientBean.getIot_client_id(), this.f40492d) || !iotClientBean.isOnline()) {
            n0Var.f52405h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            n0Var.f52405h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.d.mp_iot_selector_smart_client_schedule, 0);
        }
        int i10 = 8;
        n0Var.f52403f.setVisibility(8);
        n0Var.f52403f.clearAnimation();
        n0Var.f52407j.setEnabled(true);
        if (!iotClientBean.isOnline() || iotLockBean == null) {
            xVar.f52550f.setCheckable(false);
            n0Var.f52402e.setSelected(false);
            n0Var.f52406i.setVisibility(0);
            n0Var.f52407j.setVisibility(8);
        } else {
            xVar.f52550f.setCheckable(true);
            xVar.f52550f.setSelected(iotLockBean.getLock_status() != EnumIotLockStatus.LOCKED);
            n0Var.f52406i.setVisibility(8);
            n0Var.f52407j.setVisibility(0);
            n0Var.f52402e.setSelected(iotLockBean.is_on());
            n0Var.f52405h.setSelected(iotLockBean.is_on());
            n0Var.f52407j.setVisibility(iotLockBean.is_lock_jammed() ? 8 : 0);
            n0Var.f52401d.setVisibility(iotLockBean.is_lock_jammed() ? 0 : 8);
            n0Var.f52400c.setVisibility(iotLockBean.is_lock_jammed() ? 0 : 8);
            TextView textView = n0Var.f52399b;
            Context context = this.f40489a;
            a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
            Boolean bool = Boolean.FALSE;
            textView.setCompoundDrawables(context.getDrawable(h10.e(bool, Boolean.TRUE, bool, bool).intValue()), (Drawable) null, (Drawable) null, (Drawable) null);
            n0Var.f52399b.setVisibility(this.f40493e.contains(A(iotClientBean)) ? 0 : 8);
            TextView textView2 = n0Var.f52404g;
            if (!this.f40493e.contains(A(iotClientBean))) {
                i10 = 0;
            }
            textView2.setVisibility(i10);
            n0Var.f52407j.setOnClickListener(new u(this, n0Var, iotLockBean.clone()));
        }
        if (iotClientBean.isOnline() && iotLockBean != null && iotLockBean.is_on()) {
            z10 = true;
        }
        com.tplink.design.util.accessibility.d r10 = g.g(n0Var.getRoot()).g().r(new v(this, n0Var, z10));
        if (n0Var.f52407j.getVisibility() == 0 && iotLockBean != null && !iotLockBean.is_lock_jammed()) {
            int i11 = c.h.mp_iot_smart_device_on_off_switch_action;
            r10.q(i11, this.f40489a.getString(i11), new h(n0Var));
        }
        int i12 = c.h.mp_iot_smart_device_detail_action;
        r10.q(i12, this.f40489a.getString(i12), new i(this, iotClientBean));
    }

    private void i0(x xVar, IotClientBean iotClientBean) {
        IotSensorBean iotSensorBean = iotClientBean instanceof IotSensorBean ? (IotSensorBean) iotClientBean : null;
        boolean z10 = false;
        xVar.f52549e.getRoot().setVisibility(0);
        r0 r0Var = xVar.f52549e;
        r0Var.f52460h.setText(iotClientBean.getName());
        r0Var.f52459g.setText(com.tplink.apps.feature.smart.management.space.bean.a.d(this.f40489a, iotClientBean.getSpace_id(), this.f40491c));
        if (!y(iotClientBean.getIot_client_id(), this.f40492d) || !iotClientBean.isOnline()) {
            r0Var.f52460h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            r0Var.f52460h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.d.mp_iot_selector_smart_client_schedule, 0);
        }
        r0Var.f52457e.setImageResource(B(iotSensorBean));
        if (!iotClientBean.isOnline() || iotSensorBean == null || iotSensorBean.getDetail() == null) {
            xVar.f52550f.setCheckable(false);
            r0Var.f52457e.setSelected(false);
            r0Var.f52460h.setSelected(false);
            r0Var.f52462j.setVisibility(0);
        } else {
            xVar.f52550f.setCheckable(true);
            xVar.f52550f.setSelected(true);
            int i10 = 8;
            r0Var.f52462j.setVisibility(8);
            r0Var.f52457e.setSelected(true);
            r0Var.f52460h.setSelected(true);
            TextView textView = r0Var.f52454b;
            Context context = this.f40489a;
            a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
            Boolean bool = Boolean.FALSE;
            textView.setCompoundDrawables(context.getDrawable(h10.e(bool, Boolean.TRUE, bool, bool).intValue()), (Drawable) null, (Drawable) null, (Drawable) null);
            r0Var.f52454b.setVisibility(this.f40493e.contains(A(iotClientBean)) ? 0 : 8);
            TextView textView2 = r0Var.f52459g;
            if (!this.f40493e.contains(A(iotClientBean))) {
                i10 = 0;
            }
            textView2.setVisibility(i10);
            if (iotSensorBean.isMotionSensor()) {
                b0(r0Var, iotSensorBean);
            }
            if (iotSensorBean.isContactSensor()) {
                X(r0Var, iotSensorBean);
            }
            if (iotSensorBean.isTemperatureSensor()) {
                k0(r0Var, iotSensorBean);
            }
            d0(r0Var, iotSensorBean);
        }
        if (!(!iotClientBean.isOnline() || iotSensorBean == null || iotSensorBean.getDetail() == null)) {
            z10 = true;
        }
        g.g(r0Var.getRoot()).g().r(new j(this, r0Var, z10));
    }

    private void j0(x xVar, IotClientBean iotClientBean) {
        int i10;
        ImageView imageView;
        IotSwitchBean iotSwitchBean = iotClientBean instanceof IotSwitchBean ? (IotSwitchBean) iotClientBean : null;
        boolean z10 = false;
        xVar.f52551g.getRoot().setVisibility(0);
        t0 t0Var = xVar.f52551g;
        t0Var.f52497f.setText(iotClientBean.getName());
        t0Var.f52496e.setText(com.tplink.apps.feature.smart.management.space.bean.a.d(this.f40489a, iotClientBean.getSpace_id(), this.f40491c));
        if (!y(iotClientBean.getIot_client_id(), this.f40492d) || !iotClientBean.isOnline()) {
            t0Var.f52497f.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            t0Var.f52497f.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.d.mp_iot_selector_smart_client_schedule, 0);
        }
        if (iotSwitchBean == null || !iotSwitchBean.isPlug()) {
            imageView = t0Var.f52494c;
            i10 = c.d.mp_iot_selector_smart_client_switch_icon;
        } else {
            imageView = t0Var.f52494c;
            i10 = c.d.mp_iot_selector_smart_client_plug_icon;
        }
        imageView.setImageResource(i10);
        int i11 = 8;
        t0Var.f52495d.setVisibility(8);
        t0Var.f52495d.clearAnimation();
        t0Var.f52501j.setEnabled(true);
        if (!iotClientBean.isOnline() || iotSwitchBean == null) {
            xVar.f52550f.setCheckable(false);
            t0Var.f52494c.setSelected(false);
            t0Var.f52499h.setVisibility(0);
            t0Var.f52501j.setVisibility(8);
        } else {
            xVar.f52550f.setCheckable(true);
            xVar.f52550f.setSelected(iotSwitchBean.is_on());
            t0Var.f52497f.setSelected(iotSwitchBean.is_on());
            t0Var.f52499h.setVisibility(8);
            t0Var.f52494c.setSelected(iotSwitchBean.is_on());
            t0Var.f52501j.setSelected(iotSwitchBean.is_on());
            t0Var.f52501j.setVisibility(iotSwitchBean.isOnAndOffSupport() ? 0 : 8);
            TextView textView = t0Var.f52493b;
            Context context = this.f40489a;
            a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
            Boolean bool = Boolean.FALSE;
            textView.setCompoundDrawables(context.getDrawable(h10.e(bool, Boolean.TRUE, bool, bool).intValue()), (Drawable) null, (Drawable) null, (Drawable) null);
            t0Var.f52493b.setVisibility(this.f40493e.contains(A(iotClientBean)) ? 0 : 8);
            TextView textView2 = t0Var.f52496e;
            if (!this.f40493e.contains(A(iotClientBean))) {
                i11 = 0;
            }
            textView2.setVisibility(i11);
            a0(t0Var, iotSwitchBean);
            t0Var.f52501j.setOnClickListener(new n(this, t0Var, iotSwitchBean.clone()));
        }
        if (iotClientBean.isOnline() && iotSwitchBean != null && iotSwitchBean.is_on()) {
            z10 = true;
        }
        com.tplink.design.util.accessibility.d r10 = g.g(t0Var.getRoot()).g().r(new o(this, t0Var, z10));
        if (t0Var.f52501j.getVisibility() == 0 && iotSwitchBean != null && iotSwitchBean.isOnAndOffSupport()) {
            int i12 = c.h.mp_iot_smart_device_on_off_switch_action;
            r10.q(i12, this.f40489a.getString(i12), new p(t0Var));
        }
        int i13 = c.h.mp_iot_smart_device_detail_action;
        r10.q(i13, this.f40489a.getString(i13), new q(this, iotClientBean));
    }

    private void k0(r0 r0Var, IotSensorBean iotSensorBean) {
        String str;
        if (iotSensorBean.isTemp_get()) {
            if (!TextUtils.isEmpty(iotSensorBean.getTemp_scale()) && iotSensorBean.getTemp_scale().equalsIgnoreCase("C")) {
                str = String.format(Locale.getDefault(), "%.1f℃", new Object[]{Float.valueOf(iotSensorBean.getTemp_c())});
                r0Var.f52469q.setText(str);
                r0Var.f52469q.setVisibility(0);
            } else if (!TextUtils.isEmpty(iotSensorBean.getTemp_scale()) && iotSensorBean.getTemp_scale().equalsIgnoreCase("F")) {
                str = String.format(Locale.getDefault(), "%.1f℉", new Object[]{Float.valueOf(iotSensorBean.getTemp_f())});
                r0Var.f52469q.setText(str);
                r0Var.f52469q.setVisibility(0);
            }
        }
        str = this.f40489a.getString(c.h.mp_iot_sub_page_iot_device_status_no_info);
        r0Var.f52469q.setText(str);
        r0Var.f52469q.setVisibility(0);
    }

    private void v(l0 l0Var, IotClientBean iotClientBean) {
        if (this.f40494f != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(this.f40489a, c.a.mp_anim_rotate_loading);
            l0Var.f52374f.setVisibility(0);
            l0Var.f52378j.setVisibility(8);
            if (l0Var.f52374f.getAnimation() == null) {
                l0Var.f52374f.startAnimation(loadAnimation);
            }
            l0Var.f52378j.setEnabled(false);
            if (iotClientBean instanceof com.tplink.apps.data.iot.client.model.base.a) {
                ((com.tplink.apps.data.iot.client.model.base.a) iotClientBean).setIs_on(!l0Var.f52378j.isSelected());
            }
            this.f40494f.b(iotClientBean);
        }
    }

    private void w(n0 n0Var, IotLockBean iotLockBean) {
        if (this.f40494f != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(this.f40489a, c.a.mp_anim_rotate_loading);
            n0Var.f52403f.setVisibility(0);
            n0Var.f52407j.setVisibility(8);
            if (n0Var.f52403f.getAnimation() == null) {
                n0Var.f52403f.startAnimation(loadAnimation);
            }
            n0Var.f52407j.setEnabled(false);
            iotLockBean.setIs_on(!n0Var.f52407j.isSelected());
            this.f40494f.b(iotLockBean);
        }
    }

    private void x(t0 t0Var, IotSwitchBean iotSwitchBean) {
        if (this.f40494f != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(this.f40489a, c.a.mp_anim_rotate_loading);
            t0Var.f52495d.setVisibility(0);
            t0Var.f52501j.setVisibility(8);
            if (t0Var.f52495d.getAnimation() == null) {
                t0Var.f52495d.startAnimation(loadAnimation);
            }
            t0Var.f52501j.setEnabled(false);
            iotSwitchBean.setIs_on(!t0Var.f52501j.isSelected());
            this.f40494f.b(iotSwitchBean);
        }
    }

    /* access modifiers changed from: private */
    public static boolean y(String str, List<AutomationTaskBean> list) {
        for (AutomationTaskBean next : list) {
            if (Objects.equals(next.getAction_list().get(0).getIot_client_list().get(0).getIot_client_id(), str) && next.is_enable()) {
                return true;
            }
        }
        return false;
    }

    private static int z(int i10) {
        int i11 = i10 & 895;
        int i12 = 0;
        for (int i13 = 0; i13 < 9; i13++) {
            i12 += ((1 << i13) & i11) >> i13;
        }
        return i12;
    }

    /* renamed from: T */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        IotClientBean iotClientBean = this.f40490b.get(i10);
        Z(dVar.I, iotClientBean);
        dVar.f13134a.setOnClickListener(new s(this, iotClientBean));
    }

    @NonNull
    /* renamed from: U */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new d(x.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void Y(c cVar) {
        this.f40494f = cVar;
    }

    public int getItemCount() {
        return this.f40490b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void l0(List<String> list) {
        this.f40493e.clear();
        this.f40493e.addAll(list);
        notifyDataSetChanged();
    }

    public void m0(List<IotClientBean> list, List<SpaceBean> list2, List<AutomationTaskBean> list3, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
        if (!list3.isEmpty()) {
            arrayList2.addAll(list3);
        }
        ArrayList arrayList3 = new ArrayList(this.f40490b);
        ArrayList arrayList4 = new ArrayList(this.f40492d);
        if (!list2.isEmpty()) {
            this.f40491c.clear();
            this.f40491c.addAll(list2);
        }
        this.f40492d.clear();
        this.f40492d.addAll(arrayList2);
        this.f40490b.clear();
        this.f40490b.addAll(arrayList);
        if (z10) {
            notifyDataSetChanged();
        } else {
            j.c(new b(arrayList3, arrayList, arrayList4, arrayList2), false).e(this);
        }
    }
}
