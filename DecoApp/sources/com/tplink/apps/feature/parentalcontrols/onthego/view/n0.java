package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting.AdvancedSetupActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileOfflineFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileRemoveGuideActivity;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitRule;
import com.tplink.nbu.bean.kidshield.ProfileAppMetaData;
import com.tplink.nbu.bean.kidshield.TimeRestriction;
import e7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.n;
import pb.b;

public class n0 {
    private n0() {
    }

    public static int a(long j10, long j11) {
        return ((int) (j11 - j10)) / 60000;
    }

    public static Bitmap b(Activity activity, View view) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        view.measure(displayMetrics.widthPixels, displayMetrics.heightPixels);
        view.layout(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        view.buildDrawingCache();
        Bitmap createBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b1 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(android.content.Context r4, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r5, java.util.List<com.tplink.nbu.bean.kidshield.ProfileAppMetaData> r6) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.List r1 = r5.getCategoryList()
            r2 = 0
            if (r1 == 0) goto L_0x003f
            java.util.List r1 = r5.getCategoryList()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x003f
            java.util.ArrayList r6 = new java.util.ArrayList
            java.util.List r1 = r5.getCategoryList()
            r6.<init>(r1)
            com.tplink.apps.feature.parentalcontrols.onthego.view.m0 r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.m0
            r1.<init>()
            java.util.Collections.sort(r6, r1)
            java.lang.String r1 = "others"
            boolean r3 = r6.contains(r1)
            if (r3 == 0) goto L_0x0035
            r6.remove(r1)
            r6.add(r1)
        L_0x0035:
            java.lang.Object r6 = r6.get(r2)
            java.lang.String r6 = (java.lang.String) r6
        L_0x003b:
            r0.append(r6)
            goto L_0x006c
        L_0x003f:
            java.util.List r1 = r5.getAppList()
            if (r1 == 0) goto L_0x006c
            java.util.List r1 = r5.getAppList()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x006c
            java.util.List r1 = r5.getAppList()
            com.tplink.apps.feature.parentalcontrols.onthego.view.m0 r3 = new com.tplink.apps.feature.parentalcontrols.onthego.view.m0
            r3.<init>()
            java.util.Collections.sort(r1, r3)
            if (r6 == 0) goto L_0x006c
            java.util.List r1 = r5.getAppList()
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r6 = d(r1, r6)
            goto L_0x003b
        L_0x006c:
            java.util.List r6 = r5.getCategoryList()
            if (r6 == 0) goto L_0x007c
            java.util.List r6 = r5.getCategoryList()
            int r6 = r6.size()
            int r6 = r6 + r2
            goto L_0x007d
        L_0x007c:
            r6 = r2
        L_0x007d:
            java.util.List r1 = r5.getAppList()
            if (r1 == 0) goto L_0x008c
            java.util.List r5 = r5.getAppList()
            int r5 = r5.size()
            int r6 = r6 + r5
        L_0x008c:
            int r6 = r6 + -1
            if (r6 <= 0) goto L_0x00a7
            java.lang.String r5 = ", & "
            r0.append(r5)
            int r5 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_dpi_app_limit_item_title
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r1[r2] = r6
            java.lang.String r4 = r4.getString(r5, r1)
            r0.append(r4)
        L_0x00a7:
            java.lang.String r4 = r0.toString()
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x00b4
            java.lang.String r4 = "--"
            return r4
        L_0x00b4:
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.view.n0.c(android.content.Context, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule, java.util.List):java.lang.String");
    }

    private static String d(String str, List<ProfileAppMetaData> list) {
        for (ProfileAppMetaData next : list) {
            if (next != null && str.equals(next.getAppId())) {
                return next.getName() == null ? "" : next.getName();
            }
        }
        return "";
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @androidx.annotation.DrawableRes
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int e(java.lang.String r2) {
        /*
            java.lang.String r0 = "deer"
            if (r2 != 0) goto L_0x0005
            r2 = r0
        L_0x0005:
            int r1 = r2.hashCode()
            switch(r1) {
                case -682486996: goto L_0x0051;
                case 99644: goto L_0x0047;
                case 3019700: goto L_0x003d;
                case 3079406: goto L_0x0035;
                case 3151780: goto L_0x002b;
                case 96267780: goto L_0x0021;
                case 109400037: goto L_0x0017;
                case 109403483: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x005b
        L_0x000d:
            java.lang.String r0 = "sheep"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 4
            goto L_0x005c
        L_0x0017:
            java.lang.String r0 = "shark"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 2
            goto L_0x005c
        L_0x0021:
            java.lang.String r0 = "eagle"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 1
            goto L_0x005c
        L_0x002b:
            java.lang.String r0 = "frog"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 5
            goto L_0x005c
        L_0x0035:
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 7
            goto L_0x005c
        L_0x003d:
            java.lang.String r0 = "bear"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 6
            goto L_0x005c
        L_0x0047:
            java.lang.String r0 = "dog"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 0
            goto L_0x005c
        L_0x0051:
            java.lang.String r0 = "penguin"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x005b
            r2 = 3
            goto L_0x005c
        L_0x005b:
            r2 = -1
        L_0x005c:
            switch(r2) {
                case 0: goto L_0x0074;
                case 1: goto L_0x0071;
                case 2: goto L_0x006e;
                case 3: goto L_0x006b;
                case 4: goto L_0x0068;
                case 5: goto L_0x0065;
                case 6: goto L_0x0062;
                default: goto L_0x005f;
            }
        L_0x005f:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_deer
            return r2
        L_0x0062:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_bear
            return r2
        L_0x0065:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_frog
            return r2
        L_0x0068:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_sheep
            return r2
        L_0x006b:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_penguin
            return r2
        L_0x006e:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_shark
            return r2
        L_0x0071:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_eagle
            return r2
        L_0x0074:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_avatar_dog
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.view.n0.e(java.lang.String):int");
    }

    public static SpannableString f(Context context, String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            str = "--";
        }
        return a.H().u(str + " %s", "(" + i10 + ")", "sans-serif-body", c.d(context, 16), ContextCompat.getColor(context, b.e.tpds_color_text_color_secondary));
    }

    public static void g(Activity activity) {
        activity.startActivity(new Intent(activity, AdvancedSetupActivity.class));
    }

    public static void h(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, OnTheGoProfileRemoveGuideActivity.class);
        intent.putExtra(OnTheGoProfileRemoveGuideActivity.W, str);
        intent.putExtra(OnTheGoProfileRemoveGuideActivity.X, str2);
        activity.startActivity(intent);
    }

    public static boolean i(List<Short> list, List<Short> list2) {
        if (list == list2 || list == null || list2 == null) {
            return false;
        }
        if (list.size() != list2.size()) {
            return true;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).byteValue() != list2.get(i10).byteValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(List<List<Short>> list, List<List<Short>> list2) {
        if (!(list == list2 || list == null || list2 == null)) {
            if (list.size() != list2.size()) {
                return true;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (i(list.get(i10), list2.get(i10))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void k(Context context, TextView textView, ProfileSummaryBean profileSummaryBean) {
        int i10;
        if (profileSummaryBean.getBlockDuration() == -1440) {
            i10 = c.f.kid_profile_lock_until_manually_allowed;
        } else if (profileSummaryBean.getBlockDuration() == 1440) {
            i10 = c.f.kid_profile_lock_for_today;
        } else if (profileSummaryBean.getBlockDuration() <= 0 || profileSummaryBean.getBlockDuration() >= 1440) {
            i10 = TimeRestriction.TIME_LIMIT.equals(profileSummaryBean.getBlockReason()) ? c.f.kid_profile_lock_ran_out_of_limit_time : TimeRestriction.BED_TIME.equals(profileSummaryBean.getBlockReason()) ? c.f.kid_profile_locked_for_bedtime : TimeRestriction.OFF_TIME.equals(profileSummaryBean.getBlockReason()) ? c.f.kid_profile_locked_for_offtime : c.k.m6_automation_add_new_task_trigger_complete_lock_locked;
        } else {
            long blockTime = profileSummaryBean.getBlockTime();
            Calendar instance = Calendar.getInstance(TimeZone.getTimeZone(profileSummaryBean.getTerminalTimeZone()));
            instance.setTime(new Date(blockTime));
            Calendar instance2 = Calendar.getInstance(TimeZone.getTimeZone(profileSummaryBean.getTerminalTimeZone()));
            instance2.setTime(new Date((((long) profileSummaryBean.getBlockDuration()) * 1000 * 60) + blockTime));
            boolean z10 = instance.get(5) == instance2.get(5);
            boolean h10 = PlatformUtils.h(context);
            int i11 = instance2.get(12) + (instance2.get(11) * 60);
            String y10 = b7.b.y(i11);
            if (h10) {
                y10 = b7.b.u(i11);
            }
            StringBuilder sb2 = new StringBuilder(y10);
            if (!z10) {
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(context.getString(c.f.kid_profile_lock_until_next_day));
            }
            textView.setText(context.getString(c.f.kid_profile_lock_until_unlock_time, new Object[]{sb2.toString()}));
            return;
        }
        textView.setText(i10);
    }

    public static void l(FragmentManager fragmentManager) {
        OnTheGoProfileOfflineFragment.G3(false).show(fragmentManager, "");
    }

    private static String m(String str) {
        if (str == null) {
            return null;
        }
        String str2 = "daily";
        if (!str.equals(str2)) {
            str2 = "workday";
            if (!str.equals(str2)) {
                return "custom";
            }
        }
        return str2;
    }

    private static byte n(List<ProfileAppLimitRule.AppLimitTimeBean> list) {
        byte b10 = Byte.MAX_VALUE;
        for (int i10 = 0; i10 < list.size(); i10++) {
            b10 = (byte) (Boolean.TRUE.equals(list.get(i10).getEnable()) ? b10 | (1 << (6 - i10)) : b10 & (127 - (1 << (6 - i10))));
        }
        return b10;
    }

    private static List<ProfileAppLimitRule.AppLimitTimeBean> o(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        List<Integer> customTime = profileDpiAppLimitRule.getCustomTime();
        if (customTime == null) {
            customTime = Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0});
        }
        byte byteValue = profileDpiAppLimitRule.getEnableCustomDay() == null ? 0 : profileDpiAppLimitRule.getEnableCustomDay().byteValue();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 7; i10++) {
            ProfileAppLimitRule.AppLimitTimeBean appLimitTimeBean = new ProfileAppLimitRule.AppLimitTimeBean();
            appLimitTimeBean.setEnable(Boolean.valueOf(((byteValue >> (6 - i10)) & 1) == 1));
            appLimitTimeBean.setLimitTime(customTime.get(i10).intValue());
            arrayList.add(appLimitTimeBean);
        }
        return arrayList;
    }

    public static ProfileDpiAppLimitRule p(ProfileAppLimitRule profileAppLimitRule) {
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule();
        if (profileAppLimitRule.getLimitRuleId() != null) {
            profileDpiAppLimitRule.setId(profileAppLimitRule.getLimitRuleId());
        }
        profileDpiAppLimitRule.setAppList(profileAppLimitRule.getAppList() == null ? new ArrayList() : profileAppLimitRule.getAppList());
        profileDpiAppLimitRule.setCategoryList(profileAppLimitRule.getCategoryList() == null ? new ArrayList() : profileAppLimitRule.getCategoryList());
        profileDpiAppLimitRule.setEnable(Boolean.valueOf(profileAppLimitRule.getEnable() != null && profileAppLimitRule.getEnable().booleanValue()));
        profileDpiAppLimitRule.setMode(profileAppLimitRule.getMode() == null ? "daily" : profileAppLimitRule.getMode());
        profileDpiAppLimitRule.setDailyTime(Integer.valueOf(profileAppLimitRule.getDailyLimit() == null ? 0 : profileAppLimitRule.getDailyLimit().getLimitTime()));
        profileDpiAppLimitRule.setWorkdayTimeLimit(Boolean.valueOf(profileAppLimitRule.getWorkdayLimit() != null && profileAppLimitRule.getWorkdayLimit().getEnable().booleanValue()));
        profileDpiAppLimitRule.setWorkdayTime(Integer.valueOf(profileAppLimitRule.getWorkdayLimit() == null ? 0 : profileAppLimitRule.getWorkdayLimit().getLimitTime()));
        profileDpiAppLimitRule.setWeekendTimeLimit(Boolean.valueOf(profileAppLimitRule.getWeekendLimit() != null && profileAppLimitRule.getWeekendLimit().getEnable().booleanValue()));
        profileDpiAppLimitRule.setWeekendTime(Integer.valueOf(profileAppLimitRule.getWeekendLimit() == null ? 0 : profileAppLimitRule.getWeekendLimit().getLimitTime()));
        if (profileAppLimitRule.getCustomLimit() == null) {
            profileDpiAppLimitRule.setEnableCustomDay(Byte.valueOf(n.f92537c));
            profileDpiAppLimitRule.setCustomTime(new ArrayList(Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0})));
        } else {
            profileDpiAppLimitRule.setEnableCustomDay(Byte.valueOf(n(profileAppLimitRule.getCustomLimit())));
            ArrayList arrayList = new ArrayList();
            for (ProfileAppLimitRule.AppLimitTimeBean limitTime : profileAppLimitRule.getCustomLimit()) {
                arrayList.add(Integer.valueOf(limitTime.getLimitTime()));
            }
            profileDpiAppLimitRule.setCustomTime(arrayList);
        }
        return profileDpiAppLimitRule;
    }

    public static ProfileAppLimitRule q(Context context, ProfileDpiAppLimitRule profileDpiAppLimitRule, List<ProfileAppMetaData> list) {
        ProfileAppLimitRule profileAppLimitRule = new ProfileAppLimitRule();
        profileAppLimitRule.setLimitRuleId(TextUtils.isEmpty(profileDpiAppLimitRule.getId()) ? "" : profileDpiAppLimitRule.getId());
        boolean z10 = true;
        int i10 = 0;
        profileAppLimitRule.setEnable(Boolean.valueOf(profileDpiAppLimitRule.getEnable() != null && profileDpiAppLimitRule.getEnable().booleanValue()));
        profileAppLimitRule.setMode(profileDpiAppLimitRule.getMode() == null ? "daily" : m(profileDpiAppLimitRule.getMode()));
        profileAppLimitRule.setDailyLimit(new ProfileAppLimitRule.AppLimitTimeBean(profileDpiAppLimitRule.getDailyTime() == null ? 0 : profileDpiAppLimitRule.getDailyTime().intValue()));
        profileAppLimitRule.setWorkdayLimit(new ProfileAppLimitRule.AppLimitTimeBean(Boolean.valueOf(profileDpiAppLimitRule.getWorkdayTimeLimit() != null && profileDpiAppLimitRule.getWorkdayTimeLimit().booleanValue()), profileDpiAppLimitRule.getWorkdayTime() == null ? 0 : profileDpiAppLimitRule.getWorkdayTime().intValue()));
        if (profileDpiAppLimitRule.getWeekendTimeLimit() == null || !profileDpiAppLimitRule.getWeekendTimeLimit().booleanValue()) {
            z10 = false;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        if (profileDpiAppLimitRule.getWeekendTime() != null) {
            i10 = profileDpiAppLimitRule.getWeekendTime().intValue();
        }
        profileAppLimitRule.setWeekendLimit(new ProfileAppLimitRule.AppLimitTimeBean(valueOf, i10));
        profileAppLimitRule.setCustomLimit(o(profileDpiAppLimitRule));
        profileAppLimitRule.setCategoryList(profileDpiAppLimitRule.getCategoryList() == null ? new ArrayList() : profileDpiAppLimitRule.getCategoryList());
        profileAppLimitRule.setAppList(profileDpiAppLimitRule.getAppList() == null ? new ArrayList() : profileDpiAppLimitRule.getAppList());
        profileAppLimitRule.setName(c(context, profileDpiAppLimitRule, list));
        return profileAppLimitRule;
    }
}
