package com.tplink.apps.feature.smart.smartaction.utils;

import com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.smartaction.c;

public class c {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42998a;

        /* JADX WARNING: Can't wrap try/catch for region: R(56:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|(3:55|56|58)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|58) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar[] r0 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42998a = r0
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.GAME     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MUSIC     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MOVIE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DINNING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.READING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.ARRIVE_HOME     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LEAVE_HOME     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DAY     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SPORTS     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SLEEP     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NIGHT     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PARTY     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_ON     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_OFF     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIGHT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOCK     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PLUG     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.OUTLET     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SWITCH     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COOKING     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COFFEE     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DRINK     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIKE     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIVING_ROOM     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.HIGH_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f42998a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r1 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOW_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.utils.c.a.<clinit>():void");
        }
    }

    public static int a(EnumSceneAvatar enumSceneAvatar) {
        int i10 = c.C0344c.mp_iot_svg_smart_shortcut_common;
        if (enumSceneAvatar == null) {
            return i10;
        }
        switch (a.f42998a[enumSceneAvatar.ordinal()]) {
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
                return c.b.mp_iot_svg_iot_smart_network_device;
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

    public static int b(EnumSceneAvatar enumSceneAvatar) {
        int i10 = c.f.mp_iot_scene_common;
        if (enumSceneAvatar == null) {
            return i10;
        }
        switch (a.f42998a[enumSceneAvatar.ordinal()]) {
            case 1:
                return c.f.mp_iot_scene_game;
            case 2:
                return c.f.mp_iot_scene_music;
            case 3:
                return c.f.mp_iot_scene_movie;
            case 4:
                return c.f.mp_iot_scene_dining;
            case 5:
                return c.f.mp_iot_scene_reading;
            case 6:
                return c.f.mp_iot_scene_arrive_home;
            case 7:
                return c.f.mp_iot_scene_leave_home;
            case 8:
                return c.f.mp_iot_scene_daylight;
            case 9:
                return c.f.mp_iot_scene_sports;
            case 10:
                return c.f.mp_iot_scene_sleep;
            case 11:
                return c.f.mp_iot_scene_night;
            case 12:
                return c.f.mp_iot_scene_party;
            case 13:
                return c.f.mp_iot_scene_turn_on;
            case 14:
                return c.f.mp_iot_scene_turn_off;
            case 15:
                return c.f.mp_iot_scene_network_list_light;
            case 16:
                return c.f.mp_iot_scene_network_lock;
            case 17:
            case 18:
                return c.f.mp_iot_scene_network_switch_plug_outlet;
            case 19:
                return c.f.mp_iot_scene_network_smart_switch;
            case 20:
                return c.f.mp_iot_scene_thermostat;
            case 21:
                return c.f.mp_iot_scene_network_device;
            case 22:
                return c.f.mp_iot_scene_cooking;
            case 23:
                return c.f.mp_iot_scene_coffee;
            case 24:
                return c.f.mp_iot_scene_drink;
            case 25:
                return c.f.mp_iot_scene_love;
            case 26:
                return c.f.mp_iot_scene_living_room;
            case 27:
                return c.f.mp_iot_scene_temperature_high;
            case 28:
                return c.f.mp_iot_scene_temperature_low;
            default:
                return i10;
        }
    }
}
