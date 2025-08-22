package com.tplink.apps.feature.smart.management.space.bean;

import android.content.Context;
import android.text.TextUtils;
import com.tplink.apps.data.iot.client.model.space.EnumIotLocation;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.management.c;
import java.util.List;

public class a {

    /* renamed from: com.tplink.apps.feature.smart.management.space.bean.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0347a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40723a;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return;
         */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation[] r0 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40723a = r0
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.home     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.living_room     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.kitchen     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.study     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.bedroom     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.hallway     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.office     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.master_bedroom     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.backyard     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.dining_room     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.downstairs     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.driveway     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.entryway     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.front_yard     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.kids_room     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.upstairs     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f40723a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.apps.data.iot.client.model.space.EnumIotLocation r1 = com.tplink.apps.data.iot.client.model.space.EnumIotLocation.others     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.space.bean.a.C0347a.<clinit>():void");
        }
    }

    private a() {
    }

    private static String a(Context context, EnumIotLocation enumIotLocation) {
        int i10;
        int i11 = c.h.mp_iot_iot_location_home;
        String string = context.getString(i11);
        switch (C0347a.f40723a[enumIotLocation.ordinal()]) {
            case 1:
                return context.getString(i11);
            case 2:
                i10 = c.h.mp_iot_iot_location_living_room;
                break;
            case 3:
                i10 = c.h.mp_iot_iot_location_kitchen;
                break;
            case 4:
                i10 = c.h.mp_iot_iot_location_study;
                break;
            case 5:
                i10 = c.h.mp_iot_iot_location_bedroom;
                break;
            case 6:
                i10 = c.h.mp_iot_iot_location_hallway;
                break;
            case 7:
                i10 = c.h.mp_iot_iot_location_office;
                break;
            case 8:
                i10 = c.h.mp_iot_location_main_bedroom;
                break;
            case 9:
                i10 = c.h.mp_iot_iot_location_backyard;
                break;
            case 10:
                i10 = c.h.mp_iot_iot_location_dining_room;
                break;
            case 11:
                i10 = c.h.mp_iot_iot_location_downstairs;
                break;
            case 12:
                i10 = c.h.mp_iot_iot_location_driveway;
                break;
            case 13:
                i10 = c.h.mp_iot_iot_location_entryway;
                break;
            case 14:
                i10 = c.h.mp_iot_iot_location_front_yard;
                break;
            case 15:
                i10 = c.h.mp_iot_iot_location_kids_room;
                break;
            case 16:
                i10 = c.h.mp_iot_iot_location_upstairs;
                break;
            default:
                return string;
        }
        return context.getString(i10);
    }

    public static String b(Context context, SpaceBean spaceBean) {
        return spaceBean.isDefaultAvatar() ? c(context, spaceBean.getName()) : spaceBean.getName();
    }

    private static String c(Context context, String str) {
        return a(context, EnumIotLocation.fromString(str));
    }

    public static String d(Context context, String str, List<SpaceBean> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            for (SpaceBean next : list) {
                if (str.equals(next.getSpaceId())) {
                    return b(context, next);
                }
            }
        }
        return context.getString(c.h.mp_iot_iot_location_home);
    }

    private static int e(EnumIotLocation enumIotLocation) {
        int i10 = c.C0344c.mp_iot_svg_location_home;
        switch (C0347a.f40723a[enumIotLocation.ordinal()]) {
            case 2:
                return c.C0344c.mp_iot_svg_location_livingroom;
            case 3:
                return c.C0344c.mp_iot_svg_location_kitchen;
            case 4:
                return c.C0344c.mp_iot_svg_location_study;
            case 5:
                return c.C0344c.mp_iot_svg_location_bedroom;
            case 6:
                return c.C0344c.mp_iot_svg_location_hallway;
            case 7:
                return c.C0344c.mp_iot_svg_location_office;
            case 8:
                return c.C0344c.mp_iot_svg_location_masterbedroom;
            case 9:
                return c.C0344c.mp_iot_svg_location_backyard;
            case 10:
                return c.C0344c.mp_iot_svg_location_dinningroom;
            case 11:
                return c.C0344c.mp_iot_svg_location_downstairs;
            case 12:
                return c.C0344c.mp_iot_svg_location_driveway;
            case 13:
                return c.C0344c.mp_iot_svg_location_entryway;
            case 14:
                return c.C0344c.mp_iot_svg_location_frontyard;
            case 15:
                return c.C0344c.mp_iot_svg_location_kidsroom;
            case 16:
                return c.C0344c.mp_iot_svg_location_upstairs;
            default:
                return i10;
        }
    }

    public static int f(SpaceBean spaceBean) {
        return g(spaceBean.isDefaultAvatar() ? spaceBean.getName() : spaceBean.getAvatar());
    }

    public static int g(String str) {
        return e(EnumIotLocation.fromString(str));
    }
}
