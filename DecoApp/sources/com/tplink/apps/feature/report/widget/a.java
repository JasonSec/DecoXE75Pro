package com.tplink.apps.feature.report.widget;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u000e\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0007\u001a\u000e\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0007\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"", "", "b", "a", "d", "(Ljava/lang/Integer;)I", "c", "report_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @DrawableRes
    public static final int a(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1984987966:
                    if (str.equals("Mobile")) {
                        return b7.a.c("phone");
                    }
                    break;
                case -1922936957:
                    boolean equals = str.equals("Others");
                    break;
                case -1821959325:
                    if (str.equals("Server")) {
                        return c.d.svg_server;
                    }
                    break;
                case -920488205:
                    if (str.equals("Engineering")) {
                        return c.d.svg_engineering;
                    }
                    break;
                case -898550409:
                    if (str.equals("Audio & Video")) {
                        return c.d.svg_audio_video;
                    }
                    break;
                case -786828786:
                    if (str.equals("Network")) {
                        return c.d.svg_network;
                    }
                    break;
                case 128111894:
                    if (str.equals("Smart Home")) {
                        return c.d.svg_smart_home;
                    }
                    break;
                case 1318609431:
                    if (str.equals("Home & Office")) {
                        return c.d.svg_home_office;
                    }
                    break;
            }
        }
        return b7.a.c("other");
    }

    @StringRes
    public static final int b(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2026118662:
                    if (str.equals("Laptop")) {
                        return c.k.client_type_laptop;
                    }
                    break;
                case -1984987966:
                    if (str.equals("Mobile")) {
                        return c.k.homecare_network_scanner_type_mobile;
                    }
                    break;
                case -1922936957:
                    if (str.equals("Others")) {
                        return c.k.client_type_other;
                    }
                    break;
                case -1841265815:
                    if (str.equals("Router")) {
                        return c.k.working_mode_router;
                    }
                    break;
                case -1821959325:
                    if (str.equals("Server")) {
                        return c.k.homecare_network_scanner_type_server;
                    }
                    break;
                case -1797510522:
                    if (str.equals("Tablet")) {
                        return c.k.client_type_tablet;
                    }
                    break;
                case -1493126020:
                    if (str.equals("Smart Fridge")) {
                        return c.k.homecare_network_scanner_type_smart_fridge;
                    }
                    break;
                case -1488541911:
                    if (str.equals("Game Console")) {
                        return c.k.homecare_network_scanner_type_game_console;
                    }
                    break;
                case -1365917577:
                    if (str.equals("Thermostat")) {
                        return c.k.iot_all_device_thermostat;
                    }
                    break;
                case -1073207300:
                    if (str.equals("Desktop")) {
                        return c.k.homecare_network_scanner_type_desktop;
                    }
                    break;
                case -920488205:
                    if (str.equals("Engineering")) {
                        return c.k.homecare_network_scanner_type_engineering;
                    }
                    break;
                case -898550409:
                    if (str.equals("Audio & Video")) {
                        return c.k.homecare_network_scanner_type_audio_video;
                    }
                    break;
                case -786828786:
                    if (str.equals("Network")) {
                        return c.k.homecare_network_scanner_type_network;
                    }
                    break;
                case -762854306:
                    if (str.equals("IP Camera")) {
                        return c.k.homecare_network_scanner_type_ip_camera;
                    }
                    break;
                case -719352354:
                    if (str.equals("Scanner")) {
                        return c.k.homecare_network_scanner_type_scanner;
                    }
                    break;
                case -534518981:
                    if (str.equals("Computer")) {
                        return c.k.homecare_network_scanner_type_computer;
                    }
                    break;
                case -310056072:
                    if (str.equals("Smart Watch")) {
                        return c.k.homecare_network_scanner_type_smart_watch;
                    }
                    break;
                case -119588439:
                    if (str.equals("Wi-Fi Extender")) {
                        return c.k.homecare_network_scanner_type_wifi_extender;
                    }
                    break;
                case 73417974:
                    if (str.equals("Light")) {
                        return c.k.common_light;
                    }
                    break;
                case 128111894:
                    if (str.equals("Smart Home")) {
                        return c.k.homecare_network_scanner_type_smart_home;
                    }
                    break;
                case 128347589:
                    if (str.equals("Smart Plug")) {
                        return c.k.homecare_network_scanner_type_plug;
                    }
                    break;
                case 391403567:
                    if (str.equals("Voice Control")) {
                        return c.k.homecare_network_scanner_type_voice_control;
                    }
                    break;
                case 675714098:
                    if (str.equals("Television")) {
                        return c.k.homecare_network_scanner_type_television;
                    }
                    break;
                case 1266816465:
                    if (str.equals("Doorbell")) {
                        return c.k.homecare_network_scanner_type_doorbell;
                    }
                    break;
                case 1318609431:
                    if (str.equals("Home & Office")) {
                        return c.k.homecare_network_scanner_type_home_office;
                    }
                    break;
                case 1349935098:
                    if (str.equals("Printer")) {
                        return c.k.client_type_printer;
                    }
                    break;
                case 1584505271:
                    boolean equals = str.equals("Generic");
                    break;
            }
        }
        return c.k.homecare_network_scanner_name_generic;
    }

    public static final int c(@Nullable Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return c.k.homecare_network_scanner_name_generic;
            }
            if (num.intValue() == 1) {
                return c.k.parent_control_dpi_category_advertisement;
            }
            if (num.intValue() == 2) {
                return c.k.parent_control_dpi_category_app_stores;
            }
            if (num.intValue() == 3) {
                return c.h.mp_report_chat_and_messaging;
            }
            if (num.intValue() == 4) {
                return c.k.parent_control_dpi_category_education;
            }
            if (num.intValue() == 5) {
                return c.k.parent_control_dpi_category_file_sharing;
            }
            if (num.intValue() == 6) {
                return c.k.qos_main_setting_game;
            }
            if (num.intValue() == 7) {
                return c.h.mp_report_health_and_fitness;
            }
            if (num.intValue() == 8) {
                return c.h.mp_report_information_and_reading;
            }
            if (num.intValue() == 9) {
                return c.k.parent_control_dpi_category_online_shopping;
            }
            if (num.intValue() == 11) {
                return c.h.mp_report_productivity_and_finance;
            }
            if (num.intValue() == 12) {
                return c.k.parent_control_dpi_category_social;
            }
            if (num.intValue() == 13) {
                return c.h.mp_report_streaming_and_media;
            }
            if (num.intValue() == 14) {
                return c.k.parent_control_dpi_category_utilities;
            }
        }
        return c.k.smart_trigger_category_other;
    }

    public static final int d(@Nullable Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return c.k.homecare_network_scanner_name_generic;
            }
            if (num.intValue() == 1) {
                return c.k.parent_control_dpi_category_advertisement;
            }
            if (num.intValue() == 2) {
                return c.k.parent_control_dpi_category_app_stores;
            }
            if (num.intValue() == 3) {
                return c.k.parent_control_dpi_category_chat_and_messaging;
            }
            if (num.intValue() == 4) {
                return c.k.parent_control_dpi_category_education;
            }
            if (num.intValue() == 5) {
                return c.k.parent_control_dpi_category_file_sharing;
            }
            if (num.intValue() == 6) {
                return c.k.qos_main_setting_game;
            }
            if (num.intValue() == 7) {
                return c.k.parent_control_dpi_category_health_and_fitness;
            }
            if (num.intValue() == 8) {
                return c.k.parent_control_dpi_category_information_and_reading;
            }
            if (num.intValue() == 9) {
                return c.k.parent_control_dpi_category_online_shopping;
            }
            if (num.intValue() == 11) {
                return c.k.parent_control_dpi_category_productivity_and_finance;
            }
            if (num.intValue() == 12) {
                return c.k.parent_control_dpi_category_social;
            }
            if (num.intValue() == 13) {
                return c.k.parent_control_dpi_category_streaming_and_media;
            }
            if (num.intValue() == 14) {
                return c.k.parent_control_dpi_category_utilities;
            }
        }
        return c.k.smart_trigger_category_other;
    }
}
