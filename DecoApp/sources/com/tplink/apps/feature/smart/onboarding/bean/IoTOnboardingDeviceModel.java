package com.tplink.apps.feature.smart.onboarding.bean;

import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotBrandVendor;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.network.kasa.base.common.DeviceRegistry;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import xd.b;

public enum IoTOnboardingDeviceModel {
    L510(IoTBrand.TP_LINK, r4, r5, "light", r7, "L510", (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_introduce_first_content;
        }

        public int getBeginHelpContentViewId() {
            return c.f.mp_iot_layout_iot_install_guide_help_tips_bulb_tapo;
        }

        public int getBeginHelpTitleTextRes() {
            return c.i.mp_iot_common_helpful_tips;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_tapo_guide_bulb;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_introduce_first_title;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_2_button_2;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_bulb_guide_tapo_power_off;
        }

        public int getCheckStatusTapoForegroundImageRes() {
            return c.h.mp_iot_ill_bulb_guide_tapo_power_on;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_introduce_second_content;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_introduce_second_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_bulb;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_l510;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_bulb_off;
        }

        public int getResetTapoForegroundImageRes() {
            return c.h.mp_iot_ill_bulb_guide_tapo_configuration_on;
        }

        public int getResetTipContentViewId() {
            return c.f.mp_iot_layout_iot_onboarding_view_stub_reset_tip_template;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_2_button_2;
        }

        public int getSort() {
            return 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    L520(IoTBrand.TP_LINK, r4, r5, "light", r7, "L520", r9) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_bulb;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_l520;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.L510.getSort() + 1;
        }
    },
    L530(IoTBrand.TP_LINK, r4, r5, "light", r7, "L530", r9) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_bulb;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_l530;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.L520.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    L610(IoTBrand.TP_LINK, r4, r5, "light", r7, "L610", r9) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_tapo_guide_blub_l610;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_bulb_guide_tapo_power_off_l610;
        }

        public int getCheckStatusTapoForegroundImageRes() {
            return c.h.mp_iot_ill_bulb_guide_tapo_power_on_l610;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_l610;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_bulb_off_l610;
        }

        public int getResetTapoForegroundImageRes() {
            return c.h.mp_iot_ill_bulb_guide_tapo_configuration_on_l610;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.L530.getSort() + 1;
        }
    },
    L630(IoTBrand.TP_LINK, r22, r16, "light", r33, "L630", r0) {
        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_l630;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.L610.getSort() + 1;
        }
    },
    KL110(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.KL110, (IotBrandVendor) null) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_bulb_before_start_common;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_1;
        }

        public int getBeginHelpContentViewId() {
            return c.f.mp_iot_layout_iot_install_guide_help_tips_bulb;
        }

        public int getBeginHelpTitleTextRes() {
            return c.i.mp_iot_common_helpful_tips;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_common_helpful_tips;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_title_1;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/bulb/power_up.json";
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_2_button_2;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_2;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_title_2;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kl110;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kl110;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/bulb/start_config_kl100.json";
        }

        public int getResetPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_5_attributed;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_title_3;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL60.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KL120(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.KL120, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kl120;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kl120;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL110.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KL125(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.KL125, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kl125;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kl125;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL120.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KL130(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.KL130, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kl130;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kl130;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL125.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KL135(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.KL135, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kl135;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kl135;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL130.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KL50(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.KL50, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kl50;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kl50;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.L930.getSort() + 1;
        }
    },
    KL60(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.KL60, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kl60;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kl60;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL50.getSort() + 1;
        }
    },
    LB230(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.LB230, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_bulb_before_start_200_series;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/bulb/lb200series/power_up.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_lb230;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_lb230;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/bulb/lb200series/start_config.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.LB200.getSort() + 1;
        }
    },
    LB200(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.LB200, r23) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_lb200;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_lb200;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.LB130.getSort() + 1;
        }
    },
    LB130(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.LB130, r23) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_lb130;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_lb130;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/bulb/start_config_lb100.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_3_attributed;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.LB120.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    LB120(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.LB120, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_lb120;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_lb120;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.LB110.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    LB110(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.LB110, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_lb110;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_lb110;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.LB100.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    LB100(IoTBrand.TP_LINK, r27, r28, "light", r30, DeviceRegistry.Light.LB100, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_lb100;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_lb100;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL135.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    LOCAL_BULB(IoTBrand.TP_LINK, r27, r28, "light", r30, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_connect_to_deco_content_new;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_connect_to_deco_bulb;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_iot_tpra_introduce_connect_title;
        }

        public List<EnumIotModuleType> getTargetModuleList() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(EnumIotModuleType.TPRA);
            arrayList.add(EnumIotModuleType.TAPO);
            return arrayList;
        }
    },
    LOCAL_LIGHT_STRIP(IoTBrand.TP_LINK, r27, r28, IotCategory.LIGHT_STRIP, r30, (String) null, r32) {
        public int getBeginImageRes() {
            return c.C0348c.mp_iot_svg_connect_to_deco_light_strip;
        }
    },
    TP_LINK_SMART_BULB_OLD_FIRMWARE(IoTBrand.TP_LINK, r27, r46, "light", r30, (String) null, r32) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_connect_to_deco_content_new;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_connect_to_deco_bulb;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_iot_tpra_introduce_connect_title;
        }
    },
    MULLERLICHT_BULB("Other", r15, r16, "light", IotBrandVendor.MULLERLICHT, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_1;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_tint_introduce_light;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_install_title;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_light_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_tint_light;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_light_power_up_content;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ffs_device_power_up_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tint_light;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_tint_device_light;
        }

        public int getOtherDeviceResetDescriptionTextRes() {
            return c.i.mp_iot_trouble_shooting_do_the_following;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_first_tip;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_second_tip;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_light_reset_title;
        }

        public int getSort() {
            return 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_tint_device_light;
        }

        public int getSubcategory() {
            return 71;
        }

        public String getTypeName() {
            return "ZBT-ExtendedColor";
        }
    },
    CREELED_BULB("Other", r15, r16, "light", IotBrandVendor.CREE, (String) null, r20) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_cree_introduce_light;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_cree_led_light_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_cree_light;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_cree_led_light_power_up_content;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_cree_light;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_cree_device_led_bulb;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_smart_iot_cree_led_light_reset_second_tip;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_cree_led_light_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.MULLERLICHT_BULB.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_cree_device_led_bulb;
        }

        public String getTypeName() {
            return "Connected A-19 60W Equivalent";
        }
    },
    GE_BULB("Other", r15, r16, "light", r51, (String) null, r20) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_ge_introduce_light;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_led_light_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_ge_light;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_ge_led_light_power_up_content;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_ge_light;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_ge_device_light;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_smart_iot_ge_led_light_reset_first_tip;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_smart_iot_ge_led_light_reset_second_tip;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_led_light_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.CREELED_BULB.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_smart_iot_ge_led_light_title;
        }

        public String getTypeName() {
            return "Daylight";
        }
    },
    GUNILAMP_BULB("Other", r15, r16, "light", IotBrandVendor.GUNITECH, (String) null, r20) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_gunilamp;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_gunilamp_light_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_gunilamp;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_gunilamp_light_power_up_content;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_gunilamp;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_gunilamp_light;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_smart_iot_gunilamp_light_reset_first_tip;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_smart_iot_gunilamp_light_reset_second_tip;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_gunilamp_light_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.GE_BULB.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_gunilamp_light;
        }

        public String getTypeName() {
            return "S004-8801";
        }
    },
    BEON_BULB("Other", r15, r16, "light", IotBrandVendor.BEON, (String) null, r20) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_vendor_beon_introduce_light;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_beon_light_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_vendor_beon_light;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_beon_light_power_up_content;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_vendor_beon_light;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_beon_light;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_smart_iot_beon_light_reset_first_tip;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_smart_iot_beon_light_reset_second_tip;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_beon_light_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.GUNILAMP_BULB.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_beon_light;
        }
    },
    OSRAM_BULB("Other", r15, r16, "light", IotBrandVendor.OSRAM, (String) null, r20) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_osram_introduce_light;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_osram_light_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_osram_light;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_introduce_second_content;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_osram_light;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_osram_device_light;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_smart_iot_osram_light_reset_first_tip;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_smart_iot_osram_light_reset_second_tip;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_osram_light_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.BEON_BULB.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_smart_iot_osram_light_title;
        }

        public String getTypeName() {
            return "LIGHTIFY A19 RGBW";
        }
    },
    SENGLED_BULB("Other", r15, r16, "light", IotBrandVendor.SENGLED, (String) null, r20) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_sengled_introduce_light;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_sengled_light_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_sengled_light;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_sengled_light_power_up_content;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_sengled_light;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_sengled_device_light;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_smart_iot_sengled_light_reset_first_tip;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_smart_iot_sengled_light_reset_second_tip;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_sengled_light_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.OSRAM_BULB.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_smart_iot_sengled_light_title;
        }

        public String getTypeName() {
            return "Z01-CIA19NAE26";
        }
    },
    OTHER_BULB("Other", r57, r28, "light", r58, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_install_guide_desc_1;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_light;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTipsTextRes() {
            return c.i.mp_iot_smart_iot_other_new_device_warning;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_install_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_light;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_iot_other_device_reset_hint;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ffs_device_power_up_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_light;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_other_device_light;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SENGLED_BULB.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_smart_iot_bulb;
        }
    },
    S500(IoTBrand.TP_LINK, r15, AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_WIFI, IotCategory.SWITCH, r18, "S500", (IotBrandVendor) null) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_bitmap_wifi_switch_install_before_start_s500;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_before_we_start_msg;
        }

        public int getBeginLinkTextRes() {
            return c.k.common_yes;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_not_yet;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_before_we_start;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_btn_content;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_switch_led_green_s500;
        }

        public int getCheckStatusTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_switch_led_orange_s500;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_check_led_light_msg;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_smart_iot_check_led_light_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_s500;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_s500;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_switch_bg_reset_s500;
        }

        public int getResetTipContentViewId() {
            return c.f.mp_iot_layout_iot_onboarding_view_stub_reset_tip_template;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getSort() {
            return 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_quicksetup_smart_switch_spannable_device_name;
        }
    },
    S500D(IoTBrand.TP_LINK, r15, AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_WIFI, IotCategory.SWITCH, r18, "S500D", r20) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_bitmap_wifi_switch_install_before_start_s500d;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_switch_led_green_s500d;
        }

        public int getCheckStatusTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_switch_led_orange_s500d;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_s500d;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_s500d;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_switch_bg_reset_s500d;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.S500.getSort() + 1;
        }
    },
    S505(IoTBrand.TP_LINK, r15, r16, IotCategory.SWITCH, r18, "S505", r20, "S505/TS15") {
        public int getResetTitleTextRes() {
            return c.i.mp_iot_tapo_switch_dimmer_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.S500D.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    TS15(IoTBrand.TP_LINK, r15, r16, IotCategory.SWITCH, r18, "TS15", r11, (String) null) {
        public int getSort() {
            return IoTOnboardingDeviceModel.S505.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    S505D(IoTBrand.TP_LINK, r15, r16, IotCategory.SWITCH, r18, "S505D", r11, "S505D/TS25") {
        public int getResetTitleTextRes() {
            return c.i.mp_iot_tapo_switch_dimmer_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.TS15.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    TS25(IoTBrand.TP_LINK, r15, r16, IotCategory.SWITCH, r18, "TS25", r11, (String) null) {
        public int getSort() {
            return IoTOnboardingDeviceModel.S505D.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    HS200(IoTBrand.TP_LINK, r27, r11, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.HS200, (IotBrandVendor) null) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_common;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_qig_before_we_start_msg;
        }

        public int getBeginLinkTextRes() {
            return c.k.common_yes;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_not_yet;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_before_we_start;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/switchs/wifi_led_blinking.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/switchs/wifi_led_blinking.json";
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_button_orange_and_green;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_device_qig_wifi_light_blinking;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_check_wifi_light;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_hs200;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs200;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/switchs/enable_setup_mode.json";
        }

        public int getResetPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_qig_reset_smart_switch_msg;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_qig_reset_smart_switch_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.ES20M.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_quicksetup_smart_switch_spannable_device_name;
        }
    },
    HS210(IoTBrand.TP_LINK, r27, AddDeviceType.ADD_DEVICE_SMART_SWITCH_210_SERIES, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.HS210, r23) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_three_way;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_hs210;
        }

        public String getIotDeviceSSID() {
            return "TP-LINK_HS210_XXXX";
        }

        public String getIotDeviceSSIDPrefix() {
            return "TP-LINK_HS210";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS200.getSort() + 1;
        }
    },
    HS220(IoTBrand.TP_LINK, r27, r12, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.HS220, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_dimmer;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_dimmer_have_you_wired_up_dimmer;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/hs220/wifi_led_blinking.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/hs220/wifi_led_blinking.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_hs220;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs220;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/hs220/reset_device_animation.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_qig_reset_smart_switch_msg;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_hs220_qig_reset_dimmer;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS210.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_quicksetup_smart_dimmer_spannable_device_name;
        }
    },
    KS230_KIT(IoTBrand.TP_LINK, r27, AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS230, IotCategory.SWITCH, r30, "KS230_Kit", r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_dimmer_three_way;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_ks230_qig_before_we_start_msg;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks230/wifi_led_blinking.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks230/wifi_led_blinking.json";
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_ks230_qig_wifi_light_blinking;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_ks230_kit;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ks230_kit;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks230/reset_smart_dimmer.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_ks230_qig_reset_dimmer_detail;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_hs220_qig_reset_dimmer;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KS220M.getSort() + 1;
        }
    },
    KS200(IoTBrand.TP_LINK, r27, AddDeviceType.ADD_DEVICE_SMART_SWITCH_KS200, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.KS200, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_ks200;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/switchs/ks200/install_guide_check_wifi_led_light.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/switchs/ks200/install_guide_wifi_led_blinking.json";
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_check_led_light_msg;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_smart_iot_check_led_light_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ks200;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ks200;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/switchs/ks200/reset_smart_switch.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_qig_reset_smart_switch_msg;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS220.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    KS200M(IoTBrand.TP_LINK, r27, r11, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.KS200M, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_ks200m;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/switchs/ks200m/check_wifi_animation.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/switchs/ks200m/check_wifi_animation.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_ks200m;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ks200m;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/switchs/ks200m/reset_device_animation.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KS200.getSort() + 1;
        }
    },
    KS220(IoTBrand.TP_LINK, r27, AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS220, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.KS220, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_dimmer_ks220;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_dimmer_have_you_wired_up_dimmer_no_wifi;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks220/check_wifi_animation.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks220/check_wifi_animation.json";
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_check_led_light_msg;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_smart_iot_check_led_light_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ks220;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ks220;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks220/reset_device_animation.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_switch_ks220_qig_reset_dimmer_detail;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KS200M.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    KS220M(IoTBrand.TP_LINK, r27, r28, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.KS220M, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_switchs_before_start_dimmer_ks220m;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks220m/check_wifi_animation.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks220m/check_wifi_animation.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_ks220m;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ks220m;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/switchs/dimmer/ks220m/reset_device_animation.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KS220.getSort() + 1;
        }
    },
    ES20M(IoTBrand.TP_LINK, r27, r28, IotCategory.SWITCH, r30, DeviceRegistry.SmartPlug.ES20M, r23) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_es20m;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_es20m;
        }

        public int getSort() {
            return 1;
        }
    },
    LOCAL_SWITCH(IoTBrand.TP_LINK, r27, r43, IotCategory.SWITCH, r30, (String) null, r23) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_connect_to_deco_switch;
        }
    },
    TP_LINK_SMART_SWITCH_OLD_FIRMWARE(IoTBrand.TP_LINK, r27, r46, IotCategory.SWITCH, r30, (String) null, r23),
    GE_IN_WALL_SMART_SWITCH("Other", r27, r28, IotCategory.SWITCH, r30, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_ge_in_wall_switch_install_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_ge_switch_inwall;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_install_title;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_in_wall_switch_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_ge_switch_inwall;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_ge_in_wall_switch_power_up_content;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_ge_switch_inwall;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_ge_device_in_wall_switch;
        }

        public int getOtherDeviceResetDescriptionTextRes() {
            return c.i.mp_iot_trouble_shooting_do_the_following;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_smart_iot_ge_in_wall_switch_reset_first_tip;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_in_wall_switch_reset_title;
        }

        public int getSort() {
            return 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_ge_device_in_wall_switch;
        }

        public String getTypeName() {
            return "45856";
        }
    },
    GE_IN_WALL_SMART_DIMMER_SWITCH("Other", r27, r28, IotCategory.SWITCH, r30, (String) null, r32) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_ge_switch_dimmer;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_ge_switch_dimmer;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_ge_switch_dimmer;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_ge_device_in_wall_dimmer;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_switch_dimmer_ge_reset_hint_one;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_switch_dimmer_ge_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_smart_iot_ge_in_wall_dimmer_switch_reset_third_tip;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.GE_IN_WALL_SMART_SWITCH.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_ge_device_in_wall_dimmer;
        }

        public String getTypeName() {
            return "45857";
        }
    },
    GE_PLUG_IN_WALL_SMART_DIMMER_SWITCH("Other", r27, r28, IotCategory.SWITCH, r30, (String) null, r32) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_install_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_ge_plug_dimmer;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_device_model_ge_plug_dimmer;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_power_up_content;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_ge_plug_dimmer;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_ge_device_plug_in_switch;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_plug_dimmer_ge_reset_hint_one;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_plug_dimmer_ge_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_iot_plug_dimmer_ge_reset_hint_three;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.GE_IN_WALL_SMART_DIMMER_SWITCH.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_ge_device_plug_in_switch;
        }

        public String getTypeName() {
            return "45852";
        }
    },
    OTHER_SWITCH("Other", r15, r16, IotCategory.SWITCH, r18, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_ge_in_wall_switch_install_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_plug;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTipsTextRes() {
            return c.i.mp_iot_smart_iot_other_new_device_warning;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_install_title;
        }

        public int getCheckStatusOtherImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_plug;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_iot_other_device_reset_hint;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ffs_device_power_up_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_plug;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_other_device_switch;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.GE_PLUG_IN_WALL_SMART_DIMMER_SWITCH.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_profile_switch;
        }
    },
    SMARTTHINGS_MULTIPURPOSE_SENSOR("Other", r27, r28, IotCategory.SENSOR, r30, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_smart_thing_multi_sensor_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_multi;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_multi;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_smart_thing_multi_sensor;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_multisensor;
        }

        public int getOtherDeviceResetDescriptionTextRes() {
            return c.i.mp_iot_trouble_shooting_do_the_following;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_multi_sensor_smart_thing_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_iot_smart_thing_multi_sensor_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_multi_sensor_smart_thing_reset_hint_two;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_smart_thing_multi_sensor;
        }

        public String getTypeName() {
            return "multiv4";
        }
    },
    SMARTTHINGS_MMONTION_SENSOR("Other", r27, r28, IotCategory.SENSOR, r30, (String) null, r32) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_smart_thing_montion_sensor_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_motion;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_motion;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_smart_thing_motion_sensor;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_smt_motion;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_smart_thing_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_smart_thing_reset_hint_two;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SMARTTHINGS_MULTIPURPOSE_SENSOR.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_smart_thing_motion_sensor;
        }

        public String getTypeName() {
            return "motionv4";
        }
    },
    SMARTTHINGS_WATER_LEAK_SENSOR("Other", r27, r28, IotCategory.SENSOR, r30, (String) null, r32) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_smartthingswater_leak;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_smartthingswater_leak;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_smart_thing_water_leak_sensor;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_leaksensor;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_leak_sensor_smart_thing_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_leak_sensor_smart_thing_reset_hint_two;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SMARTTHINGS_MMONTION_SENSOR.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_smart_thing_water_leak_sensor;
        }

        public String getTypeName() {
            return "moisturev4";
        }
    },
    SECURIFI_MOTION_SENSOR("Other", r27, r28, IotCategory.SENSOR, r30, (String) null, (IotBrandVendor) null) {
        public int getBeginContentViewId() {
            return c.f.mp_iot_layout_securifi_motion_sensor_reset;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_securifi_sz;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_securifi_sz;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_security_motion_sensor;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_securifi_motion;
        }

        public int getOtherDeviceResetDescriptionTextRes() {
            return c.i.mp_iot_trouble_shooting_do_the_following;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_security_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_security_reset_hint_two;
        }

        public int getResetPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SMARTTHINGS_WATER_LEAK_SENSOR.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_security_motion_sensor;
        }

        public String getTypeName() {
            return "SZ-PIR02_SF";
        }
    },
    SECURIFI_DOOR_WINDOW_SENSOR_SZ_DWS04N_SF("Other", r27, r28, IotCategory.SENSOR, r30, (String) null, r23) {
        public int getBeginContentViewId() {
            return c.f.mp_iot_layout_securifi_dws_sensor_reset;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_securifi_dws;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_securifi_dws;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_security_dorr_sensor;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_securifi_dws;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_dws_sensor_security_reset_hint_one;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_dws_sensor_security_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_iot_dws_sensor_security_reset_hint_three;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SECURIFI_MOTION_SENSOR.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_security_dorr_sensor;
        }

        public String getTypeName() {
            return "SZ-DWS04N_SF";
        }
    },
    SECURIFI_DOOR_WINDOW_SENSOR_SZ_DWS02("Other", r27, r28, IotCategory.SENSOR, r30, (String) null, r23) {
        public int getBeginContentViewId() {
            return c.f.mp_iot_layout_securifi_dw_sensor_reset;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_securifi_dw;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_securifi_dw;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_securifi_dw;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_dw_sensor_security_reset_hint_one;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_dw_sensor_security_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_iot_dw_sensor_security_reset_hint_three;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SECURIFI_DOOR_WINDOW_SENSOR_SZ_DWS04N_SF.getSort() + 1;
        }

        public String getTypeName() {
            return "SZ-DWS02";
        }
    },
    CENTRALITE_MOTION_SENSOR("Other", r27, r28, IotCategory.SENSOR, r86, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_smart_thing_montion_sensor_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_centralite_sensor;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_centralite_sensor;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_centralite_motion_sensor;
        }

        public int getOtherDeviceResetDescriptionTextRes() {
            return c.i.mp_iot_trouble_shooting_do_the_following;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_centralite_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_centralite_reset_hint_two;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SECURIFI_DOOR_WINDOW_SENSOR_SZ_DWS02.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_centralite_motion_sensor;
        }

        public String getTypeName() {
            return "3305-G";
        }
    },
    SMARTENIT_MOTION_SENSOR("Other", r27, r28, IotCategory.SENSOR, r30, (String) null, r32) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_smartenit_montion_sensor_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_smartenit_1019c;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_smartenit_1019c;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_smartenit_motion_sensor;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_smartient_sensor;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_smartenit_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_motion_sensor_smartenit_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_iot_motion_sensor_smartenit_reset_hint_three;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.CENTRALITE_MOTION_SENSOR.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_smartenit_motion_sensor;
        }

        public String getTypeName() {
            return "ZBMS3";
        }
    },
    SMARTTHINGS_ARRIVAL_SENSOR("Other", r27, AddDeviceType.ADD_DEVICE_OTHER_SMART_OCCUPANCY_TAG, IotCategory.SENSOR, r30, (String) null, r32) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_tag;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_tag;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_smart_thing_arrival_sensor;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_occu_tag;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_occu_tag_smart_thing_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_occu_tag_smart_thing_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_iot_occu_tag_smart_thing_reset_hint_three;
        }

        public int getResetPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SMARTENIT_MOTION_SENSOR.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_smart_thing_arrival_sensor;
        }

        public String getTypeName() {
            return "PGC410";
        }
    },
    OTHER_SENSOR("Other", r15, r16, IotCategory.SENSOR, r18, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_other_sensor_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_sensor;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTipsTextRes() {
            return c.i.mp_iot_smart_iot_other_new_device_warning;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_sensor;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_other_device_sensor;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_other_device_reset_hint;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SMARTTHINGS_ARRIVAL_SENSOR.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_profile_sensors;
        }
    },
    P100(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P100", (IotBrandVendor) null) {
        public int getCheckStatusDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_green_us;
        }

        public int getCheckStatusDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_orange_us;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_btn_content;
        }

        public int getCheckStatusSecondTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_keep_phone_close_device;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_us;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_content_new;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_bulb_introduce_second_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_p100_us;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p100;
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_orange_us;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_us;
        }

        public int getResetTipContentViewId() {
            return c.f.mp_iot_layout_iot_onboarding_view_stub_reset_tip_template;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_green_us;
        }

        public int getSort() {
            return 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    P105(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P105", r20) {
        public int getCheckStatusDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_green_p105;
        }

        public int getCheckStatusDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_orange_p105;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_p105_us;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_p105;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p105;
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_orange_p105;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_p105_us;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_green_p105;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.P100.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    P110(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P110", r20) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_p100_us;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p110;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.P105.getSort() + 1;
        }
    },
    P115(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P115", r20) {
        public int getCheckStatusDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_blue_p115;
        }

        public int getCheckStatusDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_pink_p115;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_p115_first_introduce_btn_content;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_p115;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_pxx15_first_introduce_content_new;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tapo_p115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p115;
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_pink_p115;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_p115;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_blue_p115;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.P110.getSort() + 1;
        }
    },
    P125(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P125", r20) {
        public int getCheckStatusDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_blue_p125;
        }

        public int getCheckStatusDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_orange_p125;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_p125_first_introduce_btn_content;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_p125;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_p125_first_introduce_content_new;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p125;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p125;
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_blue_p125;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_orange_p125;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_blue_p125;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.P110.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    P125M(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P125M", r11) {
        public int getSort() {
            return IoTOnboardingDeviceModel.P125.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    P300(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P300", r20) {
        public int getCheckStatusDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_white_p300;
        }

        public int getCheckStatusDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_orange_p300;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_p300_first_introduce_btn_content;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_p300;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_p300_first_introduce_content_new;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p300;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p300;
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_orange_p300;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_white_p300;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_p300;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.P125M.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    P400M(IoTBrand.TP_LINK, r15, r16, IotCategory.PLUG, r18, "P400M", r20) {
        public int getCheckStatusDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_green_p400;
        }

        public int getCheckStatusDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_dot_orange_p400;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_btn_content;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_p400;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_content_new;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p400;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tapo_p400;
        }

        public List<Integer> getGuideImagesResList() {
            return Arrays.asList(new Integer[]{Integer.valueOf(c.C0348c.mp_iot_svg_tapo_p400_placement_guide_1), Integer.valueOf(c.C0348c.mp_iot_svg_tapo_p400_placement_guide_2), Integer.valueOf(c.C0348c.mp_iot_svg_tapo_p400_placement_guide_3), Integer.valueOf(c.C0348c.mp_iot_svg_tapo_p400_placement_guide_4)});
        }

        public List<Integer> getGuideTipsResList() {
            return Arrays.asList(new Integer[]{Integer.valueOf(c.i.mp_iot_smart_iot_placement_guide_p400_tips_1), Integer.valueOf(c.i.mp_iot_smart_iot_placement_guide_p400_tips_2), Integer.valueOf(c.i.mp_iot_smart_iot_placement_guide_p400_tips_3), Integer.valueOf(c.i.mp_iot_smart_iot_placement_guide_p400_tips_4)});
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_orange_p400;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_orange_p400;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_tapo_guide_plug_bg_reset_green_p400;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.P300.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }

        public boolean isPlacementGuideSupport() {
            return true;
        }
    },
    TP15(IoTBrand.TP_LINK, r15, r23, IotCategory.PLUG, r18, "TP15", r11) {
        public int getSort() {
            return IoTOnboardingDeviceModel.P400M.getSort() + 1;
        }

        public boolean isBleSupported() {
            return true;
        }
    },
    EP10(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.EP10, (IotBrandVendor) null) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_ep10;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ffs_device_power_up_description;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ffs_device_power_up_title;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/ep10/wifi_led_light_blinking_ep10.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/ep10/wifi_led_light_blinking_ep10.json";
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_mini_check_wifi_light_msg;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_check_wifi_light;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ep10;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/ep10/enable_setup_mode_ep10.json";
        }

        public int getResetPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_smart_plug_mini_enable_setup_mode_msg;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.P300.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.k.homecare_network_scanner_type_plug;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KP105(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP105, r23) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_eu;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_eu.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_eu.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp105_eu;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp105;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/enable_setup_mode_eu.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP100.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KP125(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP125, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_us;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp115;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/enable_setup_mode_us.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP115.getSort() + 1;
        }
    },
    KP115(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP115, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_us;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp115;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/enable_setup_mode_us.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP105.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    KP100(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP100, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_us;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp100;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/enable_setup_mode_us.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS300.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    HS103(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.HS103, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_us;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/hs105/wifi_led_light_blinking.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/hs105/wifi_led_light_blinking.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs103;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/hs105/enable_setup_mode.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS100.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    HS105(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.HS105, r23) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_us;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/hs105/wifi_led_light_blinking.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/hs105/wifi_led_light_blinking.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs105;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/hs105/enable_setup_mode.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS103.getSort() + 1;
        }

        public boolean isNeedPSECertification() {
            return true;
        }
    },
    HS107(IoTBrand.TP_LINK, r27, AddDeviceType.ADD_DEVICE_SMART_PLUG_TWO_OUTLET, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.HS107, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_before_start_hs107;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs107_power_up_msg;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/twooutlet/check_wifi_led_light.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/twooutlet/wifi_led_light_blinking.json";
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_button_orange_and_green;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs107_check_wifi_light_message;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_hs107;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs107;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/twooutlet/enable_setup_mode.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs107_enable_setup_mode_message;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS105.getSort() + 1;
        }
    },
    HS100(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.HS100, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_hs100_before_start_us;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_mini_power_up_msg;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/hs100/wifi_led_blinking_us.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/hs100/wifi_led_blinking_us.json";
        }

        public int getCheckStatusLinkTextRes() {
            return c.k.common_help;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_wifi_light_blinking_2;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_install_guide_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_hs100;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs100;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/hs100/enable_setup_mode_us.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_reset_msg;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.EP40.getSort() + 1;
        }
    },
    HS110(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.HS110, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_hs110_us;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs110;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS107.getSort() + 1;
        }
    },
    KP200(IoTBrand.TP_LINK, r27, AddDeviceType.ADD_DEVICE_SMART_INDOOR_POWER_OUTLET, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP200, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_outlet_before_start_outlet;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_kp200_qig_have_you_already_wired_up;
        }

        public int getBeginLinkTextRes() {
            return c.k.common_yes;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_not_yet;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_before_we_start;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/indooroutlet/check_wifi_led.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/indooroutlet/wifi_led_light_blinking.json";
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_first_introduce_btn_bottom_content;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_button_orange_and_green;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_device_qig_wifi_light_blinking;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs220_qig_check_wifi_light;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp200;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp200;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/indooroutlet/enable_setup_mode.json";
        }

        public String getResetBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/indooroutlet/enable_setup_mode_wifi_blinking.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs107_enable_setup_mode_message;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP125.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_quicksetup_smart_plug_outlet_spannable_device_name;
        }
    },
    KP303(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP303, r32) {
        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/powerstrip/kp303/wifi_light_blinking.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/powerstrip/kp303/wifi_light_blinking.json";
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs300_not_orange_green;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs300_power_up_message;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs300_power_up_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp303;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp303;
        }

        public String getIotDeviceSSID() {
            return "TP-LINK_Power Strip_XXXX";
        }

        public String getIotDeviceSSIDPrefix() {
            return "TP-LINK_Power Strip";
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/powerstrip/kp303/enable_setup_mode.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs300_enable_setup_mode_message;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP200.getSort() + 1;
        }
    },
    HS300(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.HS300, r23) {
        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/powerstrip/hs300/check_wifi_light.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/powerstrip/hs300/wifi_light_blinking.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_hs300;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_hs300;
        }

        public String getIotDeviceSSID() {
            return "TP-LINK_Power Strip_XXXX";
        }

        public String getIotDeviceSSIDPrefix() {
            return "TP-LINK_Power Strip";
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/powerstrip/hs300/enable_setup_mode.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.HS110.getSort() + 1;
        }
    },
    KP400(IoTBrand.TP_LINK, r27, r12, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP400, r23) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_before_start_kp400;
        }

        public int getBeginContentTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_install_guide_power_up_your_msg;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_button_outdoor_placement;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ffs_device_power_up_title;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/check_wifi_light2a.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/check_wifi_light2b.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp400;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp400;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/enable_setup2a.json";
        }

        public String getResetBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/enable_setup2b.json";
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_hs107_enable_setup_mode_message;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP303.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_quicksetup_smart_plug_two_outlet_spannable_device_name;
        }
    },
    EP25(IoTBrand.TP_LINK, r27, r11, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.EP25, r23) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_mini_before_start_mini_us;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/wifi_led_light_blinking_us.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp115;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/mini/kp105/enable_setup_mode_us.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.EP10.getSort() + 1;
        }
    },
    EP25_BLE(IoTBrand.TP_LINK, r27, AddDeviceType.ADD_DEVICE_SMART_PLUG_MINI_REMODEL_BLE, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.EP25, (IotBrandVendor) null) {
        public int getCheckStatusDotTapoBackgroundImageRes() {
            return c.C0348c.mp_iot_svg_install_guide_plug_dot_orange_ep25_ble;
        }

        public int getCheckStatusDotTapoForegroundImageRes() {
            return c.C0348c.mp_iot_svg_install_guide_plug_dot_blue_ep25_ble;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ep25_ble_not_orange_blue;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_btn_content;
        }

        public int getCheckStatusSecondTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ep25_ble_keep_phone_close_device;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.C0348c.mp_iot_svg_install_guide_plug_bg_ep25_ble;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ep25_ble_first_introduce_content;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_ep25_ble_first_introduce_title;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp115;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ep25_ble;
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.C0348c.mp_iot_svg_install_guide_plug_bg_reset_orange_ep25_ble;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.C0348c.mp_iot_svg_install_guide_plug_bg_reset_ep25_ble;
        }

        public int getResetTipContentViewId() {
            return c.f.mp_iot_layout_iot_onboarding_view_stub_reset_tip_template;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.C0348c.mp_iot_svg_install_guide_plug_bg_reset_blue_ep25_ble;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.EP25.getSort() + 1;
        }

        public List<EnumIotModuleType> getTargetModuleList() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(EnumIotModuleType.TAPO);
            return arrayList;
        }

        public boolean isBleSupported() {
            return true;
        }

        public boolean isKasaDiscoverAndTapoCommunication() {
            return true;
        }
    },
    EP40(IoTBrand.TP_LINK, r27, r12, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.EP40, r32) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_ep40;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_ep40;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.EP25_BLE.getSort() + 1;
        }
    },
    KP401(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP401, r32) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_install_guide_plug_before_start_kp401;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/check_wifi_light1a.json";
        }

        public String getCheckStatusBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/check_wifi_light1b.json";
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp401;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_tplink_kp401;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/enable_setup1a.json";
        }

        public String getResetBlinkingAnimationFilePath() {
            return "lottie/installguide/plug/outdoor/check_wifi_light1b.json";
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP400.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_quicksetup_smart_plug_outlet_plug_spannable_device_name;
        }
    },
    KP405(IoTBrand.TP_LINK, r27, r28, IotCategory.PLUG, r30, DeviceRegistry.SmartPlug.KP405, r23) {
        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_device_model_connect_tplink_kp401;
        }

        public String getIotDeviceSSID() {
            return IoTDeviceType.SMART_DIMMER.getSoftApSSIDPrefix() + "_XXXX";
        }

        public String getIotDeviceSSIDPrefix() {
            return IoTDeviceType.SMART_DIMMER.getSoftApSSIDPrefix();
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_kp405_enable_setup_mode_message;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KP401.getSort() + 1;
        }
    },
    LOCAL_PLUG(IoTBrand.TP_LINK, r27, r43, IotCategory.PLUG, r30, (String) null, r23) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_connect_to_deco_plugs;
        }
    },
    TP_LINK_SMART_PLUG_OLD_FIRMWARE(IoTBrand.TP_LINK, r27, r46, IotCategory.PLUG, r30, (String) null, r23),
    CENTRALITE_PLUG_IN_MODULE("Other", r27, r28, IotCategory.PLUG, r86, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_centralite_plug_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_centralite_outlet;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_centralite_outlet;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_centralite_switch;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_device_model_centralite_outlet;
        }

        public int getOtherDeviceResetDescriptionTextRes() {
            return c.i.mp_iot_trouble_shooting_do_the_following;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_switch_centralite_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_switch_centralite_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_iot_switch_centralite_reset_hint_three;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_centralite_switch;
        }

        public String getTypeName() {
            return "4257050-RZHAC";
        }
    },
    SMARTTHINGS_OUTLET("Other", r27, r28, IotCategory.PLUG, r79, (String) null, r23) {
        public int getBeginImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_outlet;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_outlet;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_smart_thing_switch;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_device_model_smartthings_outlet;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_switch_smart_thing_reset_hint_one;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_switch_smart_thing_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_smart_iot_smart_thing_outlet_plug_reset_third_tip;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.CENTRALITE_PLUG_IN_MODULE.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_smart_thing_switch;
        }

        public String getTypeName() {
            return "4257050-RZHAC";
        }
    },
    OTHER_PLUG("Other", r15, r16, IotCategory.PLUG, r18, (String) null, r23) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_centralite_plug_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_plug;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTipsTextRes() {
            return c.i.mp_iot_smart_iot_other_new_device_warning;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_plug;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_other_device_switch;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_plug;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_other_device_reset_hint;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.SMARTTHINGS_OUTLET.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_sub_page_iot_plug_title;
        }
    },
    KWIKSET_SMART_LOCK_914("Other", r27, r28, IotCategory.LOCK, r30, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_kwikset_lock_power_up_content;
        }

        public int getBeginContentViewId() {
            return c.f.mp_iot_layout_kwikset_lock_914_reset;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_kwikset_lock_914;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_kwikset_lock_914;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_reset_lock;
        }

        public int getOtherDeviceResetDescriptionTextRes() {
            return c.i.mp_iot_trouble_shooting_do_the_following;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_lock_kwikset_reset_hint_one;
        }

        public int getOtherDeviceResetNoteTextRes() {
            return c.i.mp_iot_smart_iot_tint_device_reset_note;
        }

        public int getOtherDeviceResetSecondTipTextRes() {
            return c.i.mp_iot_iot_lock_kwikset_reset_hint_two;
        }

        public int getOtherDeviceResetThirdTextRes() {
            return c.i.mp_iot_iot_lock_kwikset_reset_hint_three;
        }

        public int getResetPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_kwikset_lock_914;
        }

        public String getTypeName() {
            return "Kwikset";
        }
    },
    KWIKSET_SMART_LOCK_916("Other", r27, r28, IotCategory.LOCK, r30, (String) null, r23) {
        public int getBeginContentViewId() {
            return c.f.mp_iot_layout_kwikset_lock_914_reset;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_device_model_kwikset_lock_916;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_kwikset_lock_916;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KWIKSET_SMART_LOCK_914.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_iot_kwikset_lock_916;
        }

        public String getTypeName() {
            return "Kwikset";
        }
    },
    OTHER_LOCK("Other", r15, r16, IotCategory.LOCK, r18, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_iot_other_lock_power_up_content;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_lock;
        }

        public int getBeginLinkTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTipsTextRes() {
            return c.i.mp_iot_smart_iot_other_new_device_warning;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_iot_other_device_power_on_title;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_lock;
        }

        public int getDeviceNameId() {
            return c.i.mp_iot_iot_other_device_lock;
        }

        public int getOtherDeviceResetContentImageRes() {
            return c.h.mp_iot_ill_iotdevice_other_lock;
        }

        public int getOtherDeviceResetFirstTipTextRes() {
            return c.i.mp_iot_iot_other_device_reset_hint;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_smart_iot_ge_plug_in_wall_dimmer_switch_reset_title;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KWIKSET_SMART_LOCK_916.getSort() + 1;
        }

        public int getSpannableDeviceModelName() {
            return c.i.mp_iot_smart_iot_smart_lock;
        }
    },
    PHILIPS_BRIDGE(IoTBrand.PHILIPS, r15, r28, IotCategory.HUEBRIDGE, r18, (String) null, (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_smart_hue_light_add_thruhgh_bridge_tip;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_connect_hue_brigde;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_smart_hue_light_add_with_bridge_title;
        }
    },
    PHILIPS_LIGHT(IoTBrand.PHILIPS, r15, AddDeviceType.ADD_DEVICE_PHILIPS_LIGHT, "light", r18, (String) null, (IotBrandVendor) null) {
        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_found_hue_light;
        }
    },
    MATTER("Other", EnumIotModuleType.MATTER, AddDeviceType.ADD_MATTER_DEVICE, (EnumIotModuleType) null, r58, (String) null, (IotBrandVendor) null) {
        public int getDeviceImageRes() {
            return c.C0348c.mp_iot_svg_matter;
        }
    },
    L900(IoTBrand.TP_LINK, r15, r16, IotCategory.LIGHT_STRIP, r18, "L900", (IotBrandVendor) null) {
        public int getBeginContentTextRes() {
            return c.i.mp_iot_iot_light_strip_connect_part_hint;
        }

        public int getBeginImageRes() {
            return c.h.mp_iot_ill_light_strip_connect_parts;
        }

        public int getBeginPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getBeginTitleTextRes() {
            return c.i.mp_iot_iot_connect_all_the_parts;
        }

        public int getCheckStatusLinkTextRes() {
            return c.i.mp_iot_iot_not_orange_and_green;
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_btn_content;
        }

        public int getCheckStatusSecondTipsTextRes() {
            return c.i.mp_iot_iot_light_strip_obd_keep_phone_close;
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_light_strip_led_orange;
        }

        public int getCheckStatusTapoForegroundImageRes() {
            return c.h.mp_iot_ill_light_strip_led_green;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_iot_light_strip_obd_guide_desc_l900;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_iot_power_up_check_the_lights;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_iot_physical_l900;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_iot_physical_l900;
        }

        public int getResetDotTapoForegroundImageRes() {
            return c.h.mp_iot_ill_reset_light_strip_green;
        }

        public int getResetTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_reset_light_strip_orange;
        }

        public int getResetTipContentViewId() {
            return c.f.mp_iot_layout_iot_onboarding_light_strip_view_stub_reset_tip_template;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_iot_not_orange_and_green;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return c.h.mp_iot_ill_reset_light_strip_orange;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.L630.getSort() + 1;
        }

        public boolean isPlacementGuideSupport() {
            return true;
        }

        public boolean isUserGuideSupport() {
            return true;
        }
    },
    L920(IoTBrand.TP_LINK, r15, r16, IotCategory.LIGHT_STRIP, r18, "L920", r11) {
        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/lightstrip/light_strip_marquee_ap_mode.json";
        }

        public int getCheckStatusTapoBackgroundImageRes() {
            return -1;
        }

        public int getCheckStatusTapoForegroundImageRes() {
            return -1;
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_iot_light_strip_obd_guide_desc_l920;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_iot_physical_l920;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_iot_physical_l920;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/lightstrip/light_strip_marquee_reset.json";
        }

        public int getResetDotTapoForegroundImageRes() {
            return -1;
        }

        public int getResetTapoBackgroundImageRes() {
            return -1;
        }

        public int getRestDotTapoBackgroundImageRes() {
            return -1;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.L900.getSort() + 1;
        }
    },
    L930(IoTBrand.TP_LINK, r15, r16, IotCategory.LIGHT_STRIP, r18, "L930", r11) {
        public int getSort() {
            return IoTOnboardingDeviceModel.L920.getSort() + 1;
        }
    },
    KL400(IoTBrand.TP_LINK, r27, r28, IotCategory.LIGHT_STRIP, r30, "KL400", r11) {
        public int getBeginBackgroundImage() {
            return c.C0348c.mp_iot_svg_connect_all_parts_kl400_kl420;
        }

        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/lightstrip/light_strip_400_check_wifi.json";
        }

        public int getCheckStatusPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getCheckStatusTitleTextRes() {
            return c.i.mp_iot_iot_check_light_strip;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_kasa_smart_bulb_light_strip_kl400;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_kasa_smart_bulb_light_strip_kl400;
        }

        public String getResetAnimationFilePath() {
            return "lottie/installguide/lightstrip/light_strip_reset.json";
        }

        public int getResetPrimaryButtonTextRes() {
            return c.k.common_next;
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_iot_light_strip_obd_reset_hint_l900;
        }

        public int getResetTitleTextRes() {
            return c.i.mp_iot_quicksetup_smart_plug_first_introduce_title_help;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.LB230.getSort() + 1;
        }

        public String[] getSpecialDeviceName() {
            return new String[]{DeviceRegistry.Light.KL400L5, DeviceRegistry.Light.KL400L10, DeviceRegistry.Light.KL400L20};
        }

        public boolean isPlacementGuideSupport() {
            return true;
        }

        public boolean isUserGuideSupport() {
            return false;
        }
    },
    KL420(IoTBrand.TP_LINK, r27, r28, IotCategory.LIGHT_STRIP, r30, "KL420", r23) {
        public String getCheckStatusAnimationFilePath() {
            return "lottie/installguide/lightstrip/light_strip_check_wifi.json";
        }

        public int getCheckStatusTipsTextRes() {
            return c.i.mp_iot_iot_light_strip_obd_reset_hint_kl420;
        }

        public int getDeviceConnectImageRes() {
            return c.h.mp_iot_ill_kasa_smart_bulb_light_strip_kl420;
        }

        public int getDeviceImageRes() {
            return c.h.mp_iot_ill_kasa_smart_bulb_light_strip_kl420;
        }

        public int getResetTipsTextRes() {
            return c.i.mp_iot_iot_light_strip_obd_reset_hint_l920;
        }

        public int getSort() {
            return IoTOnboardingDeviceModel.KL400.getSort() + 1;
        }

        public String[] getSpecialDeviceName() {
            return new String[]{DeviceRegistry.Light.KL420L5, DeviceRegistry.Light.KL420L10};
        }

        public boolean isPlacementGuideSupport() {
            return true;
        }

        public boolean isUserGuideSupport() {
            return false;
        }
    },
    UNSUPPORT_DEVICE_TYPE(IoTBrand.TP_LINK, EnumIotModuleType.UNKNOWN, r43, (EnumIotModuleType) null, r30, (String) null, (IotBrandVendor) null);
    
    private final AddDeviceType addDeviceType;
    private final IotBrandVendor brandVendor;
    private final String categoryType;
    private final String deviceBrand;
    private final String deviceName;
    private String deviceSeriesName;
    private final EnumIotModuleType module;
    private final IoTOnboardingDeviceModel resourceDelegate;

    public @interface IoTBrand {
        public static final String OTHER = "Other";
        public static final String PHILIPS = "Philips";
        public static final String TP_LINK = "TP_Link";
    }

    public @interface IotCategory {
        public static final String HUEBRIDGE = "huebridge";
        public static final String LIGHT = "light";
        public static final String LIGHT_STRIP = "light_strip";
        public static final String LOCK = "lock";
        public static final String PLUG = "plug";
        public static final String SENSOR = "sensor";
        public static final String SWITCH = "switch";
    }

    private IoTOnboardingDeviceModel(String str, EnumIotModuleType enumIotModuleType, AddDeviceType addDeviceType2, String str2, IotBrandVendor iotBrandVendor, String str3, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this(r12, r13, str, enumIotModuleType, addDeviceType2, str2, iotBrandVendor, str3, ioTOnboardingDeviceModel, str3);
    }

    private IoTOnboardingDeviceModel(String str, EnumIotModuleType enumIotModuleType, AddDeviceType addDeviceType2, String str2, IotBrandVendor iotBrandVendor, String str3, IoTOnboardingDeviceModel ioTOnboardingDeviceModel, String str4) {
        this.deviceBrand = str;
        this.module = enumIotModuleType;
        this.addDeviceType = addDeviceType2;
        this.categoryType = str2;
        this.brandVendor = iotBrandVendor;
        this.deviceName = str3;
        this.resourceDelegate = ioTOnboardingDeviceModel;
        this.deviceSeriesName = str4;
    }

    @Nullable
    public static IoTOnboardingDeviceModel fromDeviceModel(String str) {
        if (b.i(str)) {
            return null;
        }
        String trim = str.toLowerCase().replaceFirst("tapo", "").replaceFirst(AppType.KASA, "").trim();
        int indexOf = trim.indexOf(40);
        if (indexOf != -1) {
            trim = trim.substring(0, indexOf);
        }
        int indexOf2 = trim.indexOf(32);
        if (indexOf2 != -1) {
            trim = trim.substring(0, indexOf2);
        }
        for (IoTOnboardingDeviceModel ioTOnboardingDeviceModel : values()) {
            if (!b.i(ioTOnboardingDeviceModel.getDeviceName()) && trim.equals(ioTOnboardingDeviceModel.getDeviceName().toLowerCase())) {
                return ioTOnboardingDeviceModel;
            }
            if (ioTOnboardingDeviceModel.getSpecialDeviceName() != null) {
                for (String equalsIgnoreCase : ioTOnboardingDeviceModel.getSpecialDeviceName()) {
                    if (trim.equalsIgnoreCase(equalsIgnoreCase)) {
                        return ioTOnboardingDeviceModel;
                    }
                }
                continue;
            }
        }
        return null;
    }

    @Nullable
    public static IoTOnboardingDeviceModel fromDeviceType(String str) {
        if (b.i(str)) {
            return null;
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -656700329:
                if (str.equals("SMART.KASAPLUG")) {
                    c10 = 0;
                    break;
                }
                break;
            case 366879677:
                if (str.equals("SMART.KASASWITCH")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1494092459:
                if (str.equals("IOT.SMARTPLUGSWITCH")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1499911365:
                if (str.equals("SMART.TAPOSWITCH")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1937229874:
                if (str.equals("IOT.SMARTBULB")) {
                    c10 = 4;
                    break;
                }
                break;
            case 2070323930:
                if (str.equals("SMART.TAPOBULB")) {
                    c10 = 5;
                    break;
                }
                break;
            case 2070732639:
                if (str.equals("SMART.TAPOPLUG")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 2:
                return EP10;
            case 1:
                return HS200;
            case 3:
                return S500;
            case 4:
                return KL50;
            case 5:
                return L510;
            case 6:
                return P100;
            default:
                return null;
        }
    }

    public AddDeviceType getAddDeviceType() {
        return this.addDeviceType;
    }

    public int getBeginBackgroundImage() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginBackgroundImage();
        }
        return -1;
    }

    public int getBeginBackgroundImageTintRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        return ioTOnboardingDeviceModel != null ? ioTOnboardingDeviceModel.getBeginBackgroundImageTintRes() : c.b.iot_onboarding_bg_image_mask_color;
    }

    public int getBeginContentTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginContentTextRes();
        }
        return -1;
    }

    public int getBeginContentViewId() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginContentViewId();
        }
        return -1;
    }

    public int getBeginHelpContentViewId() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginHelpContentViewId();
        }
        return -1;
    }

    public int getBeginHelpTitleTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginHelpTitleTextRes();
        }
        return -1;
    }

    public int getBeginImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginImageRes();
        }
        return -1;
    }

    public int getBeginLinkTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginLinkTextRes();
        }
        return -1;
    }

    public int getBeginPrimaryButtonTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginPrimaryButtonTextRes();
        }
        return -1;
    }

    public int getBeginTipsTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginTipsTextRes();
        }
        return -1;
    }

    public int getBeginTitleTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getBeginTitleTextRes();
        }
        return -1;
    }

    public IotBrandVendor getBrandVendor() {
        return this.brandVendor;
    }

    public String getCategoryType() {
        return this.categoryType;
    }

    public String getCheckStatusAnimationFilePath() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        return ioTOnboardingDeviceModel != null ? ioTOnboardingDeviceModel.getCheckStatusAnimationFilePath() : "";
    }

    public String getCheckStatusBlinkingAnimationFilePath() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        return ioTOnboardingDeviceModel != null ? ioTOnboardingDeviceModel.getCheckStatusBlinkingAnimationFilePath() : "";
    }

    public int getCheckStatusDotTapoBackgroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusDotTapoBackgroundImageRes();
        }
        return -1;
    }

    public int getCheckStatusDotTapoForegroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusDotTapoForegroundImageRes();
        }
        return -1;
    }

    public int getCheckStatusLinkTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusLinkTextRes();
        }
        return -1;
    }

    public int getCheckStatusOtherImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusOtherImageRes();
        }
        return -1;
    }

    public int getCheckStatusPrimaryButtonTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusPrimaryButtonTextRes();
        }
        return -1;
    }

    public int getCheckStatusSecondTipsTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusSecondTipsTextRes();
        }
        return -1;
    }

    public int getCheckStatusTapoBackgroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusTapoBackgroundImageRes();
        }
        return -1;
    }

    public int getCheckStatusTapoForegroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusTapoForegroundImageRes();
        }
        return -1;
    }

    public int getCheckStatusTipsTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusTipsTextRes();
        }
        return -1;
    }

    public int getCheckStatusTitleTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getCheckStatusTitleTextRes();
        }
        return -1;
    }

    public String getDeviceBrand() {
        return this.deviceBrand;
    }

    public int getDeviceConnectImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        return ioTOnboardingDeviceModel != null ? ioTOnboardingDeviceModel.getDeviceConnectImageRes() : c.h.mp_iot_ill_device_model_connect_tapo_bulb;
    }

    public int getDeviceImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        return ioTOnboardingDeviceModel != null ? ioTOnboardingDeviceModel.getDeviceImageRes() : c.h.mp_iot_ill_iotdevice_other_smart_device;
    }

    public String getDeviceName() {
        String str = this.deviceName;
        return str == null ? "" : str;
    }

    public int getDeviceNameId() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getDeviceNameId();
        }
        return -1;
    }

    public String getDeviceSeriesName() {
        return this.deviceSeriesName;
    }

    public List<Integer> getGuideImagesResList() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getGuideImagesResList();
        }
        return null;
    }

    public List<Integer> getGuideTipsResList() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getGuideTipsResList();
        }
        return null;
    }

    public String getIotDeviceSSID() {
        return this.addDeviceType.getIoTDeviceType().getSoftApSSIDPrefix() + "_XXXX";
    }

    public String getIotDeviceSSIDPrefix() {
        return this.addDeviceType.getIoTDeviceType().getSoftApSSIDPrefix();
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public int getNoFindDeviceTipLayoutRes() {
        AddDeviceType addDeviceType2 = this.addDeviceType;
        if (addDeviceType2 == null || addDeviceType2.getIoTDeviceType() == null) {
            return -1;
        }
        return this.addDeviceType.getIoTDeviceType().getNoFindDeviceTipLayoutRes();
    }

    public int getOtherDeviceResetContentImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getOtherDeviceResetContentImageRes();
        }
        return -1;
    }

    public int getOtherDeviceResetDescriptionTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getOtherDeviceResetDescriptionTextRes();
        }
        return -1;
    }

    public int getOtherDeviceResetFirstTipTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getOtherDeviceResetFirstTipTextRes();
        }
        return -1;
    }

    public int getOtherDeviceResetForthTipTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getOtherDeviceResetForthTipTextRes();
        }
        return -1;
    }

    public int getOtherDeviceResetNoteTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getOtherDeviceResetNoteTextRes();
        }
        return -1;
    }

    public int getOtherDeviceResetSecondTipTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getOtherDeviceResetSecondTipTextRes();
        }
        return -1;
    }

    public int getOtherDeviceResetThirdTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getOtherDeviceResetThirdTextRes();
        }
        return -1;
    }

    public String getResetAnimationFilePath() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        return ioTOnboardingDeviceModel != null ? ioTOnboardingDeviceModel.getResetAnimationFilePath() : "";
    }

    public String getResetBlinkingAnimationFilePath() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        return ioTOnboardingDeviceModel != null ? ioTOnboardingDeviceModel.getResetBlinkingAnimationFilePath() : "";
    }

    public int getResetDotTapoForegroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getResetDotTapoForegroundImageRes();
        }
        return -1;
    }

    public int getResetPrimaryButtonTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getResetPrimaryButtonTextRes();
        }
        return -1;
    }

    public int getResetTapoBackgroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getResetTapoBackgroundImageRes();
        }
        return -1;
    }

    public int getResetTapoForegroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getResetTapoForegroundImageRes();
        }
        return -1;
    }

    public int getResetTipContentViewId() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getResetTipContentViewId();
        }
        return -1;
    }

    public int getResetTipsTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getResetTipsTextRes();
        }
        return -1;
    }

    public int getResetTitleTextRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getResetTitleTextRes();
        }
        return -1;
    }

    public int getRestDotTapoBackgroundImageRes() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getRestDotTapoBackgroundImageRes();
        }
        return -1;
    }

    public int getSoftApSSIDConnectImage() {
        return this.addDeviceType.getIoTDeviceType().getSoftApSSIDConnectImage();
    }

    public int getSort() {
        return -1;
    }

    public int getSpannableDeviceModelName() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getSpannableDeviceModelName();
        }
        return -1;
    }

    public String[] getSpecialDeviceName() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.getSpecialDeviceName();
        }
        return null;
    }

    public int getSubcategory() {
        return 0;
    }

    public List<EnumIotModuleType> getTargetModuleList() {
        return Collections.singletonList(this.module);
    }

    public String getTypeName() {
        return null;
    }

    public boolean isBleSupported() {
        return this.module == EnumIotModuleType.BLE;
    }

    public boolean isKasaDiscoverAndTapoCommunication() {
        return false;
    }

    public boolean isNeedPSECertification() {
        return false;
    }

    public boolean isPlacementGuideSupport() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.isPlacementGuideSupport();
        }
        return false;
    }

    public boolean isTapoDevice() {
        return this.module == EnumIotModuleType.TAPO;
    }

    public boolean isUserGuideSupport() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.resourceDelegate;
        if (ioTOnboardingDeviceModel != null) {
            return ioTOnboardingDeviceModel.isUserGuideSupport();
        }
        return false;
    }
}
