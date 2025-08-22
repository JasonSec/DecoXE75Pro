package com.tplink.apps.feature.smart.onboarding.bean;

import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.onboarding.c;

public class LocalDeviceIotTssBean extends DeviceIotTssBean {
    private String displayName = "";
    private int imageRes = -1;
    private IotProfileBean profileBean;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40917a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40917a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40917a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40917a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.bean.LocalDeviceIotTssBean.a.<clinit>():void");
        }
    }

    public LocalDeviceIotTssBean(IotProfileBean iotProfileBean) {
        this.profileBean = iotProfileBean;
        setImageRes();
    }

    private void setImageRes() {
        int i10;
        IotProfileBean iotProfileBean = this.profileBean;
        if (!(iotProfileBean == null || iotProfileBean.getIotDeviceBean() == null || this.profileBean.getIotDeviceBean().getCategory() == null)) {
            int i11 = a.f40917a[this.profileBean.getIotDeviceBean().getCategory().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    i10 = c.C0344c.mp_iot_svg_iot_smart_light_strip;
                } else if (i11 == 3) {
                    i10 = c.C0344c.mp_iot_svg_iot_smart_light;
                }
                this.imageRes = i10;
            }
            this.imageRes = ((this.profileBean.getIotDeviceBean().getSubcategory() == null ? 0 : this.profileBean.getIotDeviceBean().getSubcategory().intValue()) & 4) > 0 ? c.C0344c.mp_iot_svg_iot_smart_plug : c.C0344c.mp_iot_svg_iot_smart_switch;
            return;
        }
        i10 = c.h.mp_iot_ill_iotdevice_smart_device;
        this.imageRes = i10;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getImageRes() {
        return this.imageRes;
    }

    public IotProfileBean getProfileBean() {
        return this.profileBean;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initBean(android.content.Context r6) {
        /*
            r5 = this;
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_local_device_connected_client
            java.lang.String r0 = r6.getString(r0)
            r5.setDeviceMac(r0)
            com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean r0 = r5.profileBean
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r0.getIotDeviceBean()
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r0 = r0.getModule()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean r2 = r5.profileBean
            com.tplink.apps.data.iot.client.model.base.IotClientBean r2 = r2.getIotDeviceBean()
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r3 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x002c
            java.lang.String r0 = "Tapo "
        L_0x0028:
            r1.append(r0)
            goto L_0x0037
        L_0x002c:
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r3 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0037
            java.lang.String r0 = "Kasa "
            goto L_0x0028
        L_0x0037:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r3 = r2.getCategory()
            boolean r0 = r0.equals(r3)
            r3 = 1
            if (r0 == 0) goto L_0x0059
            com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean r0 = r5.profileBean
            int r0 = r0.getBadgeNumber()
            if (r0 <= r3) goto L_0x004f
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_category_name_bulb
            goto L_0x0051
        L_0x004f:
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_quicksetup_smart_bulb
        L_0x0051:
            java.lang.String r6 = r6.getString(r0)
            r1.append(r6)
            goto L_0x00a7
        L_0x0059:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r4 = r2.getCategory()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x0073
            com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean r0 = r5.profileBean
            int r0 = r0.getBadgeNumber()
            if (r0 <= r3) goto L_0x0070
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_category_name_light_strips
            goto L_0x0051
        L_0x0070:
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_category_name_light_strip
            goto L_0x0051
        L_0x0073:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r4 = r2.getCategory()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x00a7
            java.lang.Integer r0 = r2.getSubcategory()
            int r0 = r0.intValue()
            r0 = r0 & 4
            if (r0 <= 0) goto L_0x0099
            com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean r0 = r5.profileBean
            int r0 = r0.getBadgeNumber()
            if (r0 <= r3) goto L_0x0096
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_category_name_plug
            goto L_0x0051
        L_0x0096:
            int r0 = com.tplink.apps.design.c.k.homecare_network_scanner_type_plug
            goto L_0x0051
        L_0x0099:
            com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean r0 = r5.profileBean
            int r0 = r0.getBadgeNumber()
            if (r0 <= r3) goto L_0x00a4
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_category_name_switch
            goto L_0x0051
        L_0x00a4:
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_quicksetup_smart_switch_spannable_device_name
            goto L_0x0051
        L_0x00a7:
            java.lang.String r6 = r1.toString()
            r5.displayName = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.bean.LocalDeviceIotTssBean.initBean(android.content.Context):void");
    }
}
