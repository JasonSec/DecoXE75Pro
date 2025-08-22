package uj;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.WebsiteOnlineTime;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.WebsiteViewMoment;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f87464a = "^(\\S*\\.)?tplinkcloud.com(/\\S*)?$";

    /* renamed from: b  reason: collision with root package name */
    private static final String f87465b = "^(\\S*\\.)?tp-link.com(/\\S*)?$";

    /* renamed from: c  reason: collision with root package name */
    private static final int f87466c = 4;

    /* renamed from: d  reason: collision with root package name */
    private static final int f87467d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static final int f87468e = (Build.VERSION.SDK_INT >= 26 ? 4 : 1);

    /* renamed from: f  reason: collision with root package name */
    private static final int f87469f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final int f87470g = 7;

    /* renamed from: h  reason: collision with root package name */
    private static final int f87471h = 1;

    public static List<WebsiteViewMoment> a(List<WebsiteViewMoment> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<WebsiteViewMoment> it2 = list.iterator();
            while (it2.hasNext()) {
                if (f(it2.next().getWebsite())) {
                    it2.remove();
                }
            }
        }
        return list;
    }

    public static List<WebsiteOnlineTime> b(List<WebsiteOnlineTime> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<WebsiteOnlineTime> it2 = list.iterator();
            while (it2.hasNext()) {
                if (f(it2.next().getWebsite())) {
                    it2.remove();
                }
            }
        }
        return list;
    }

    public static String c(Context context, int i10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Locale locale = context.getResources().getConfiguration().locale;
        instance.set(7, g(i10));
        String displayName = instance.getDisplayName(7, f87469f, locale);
        return displayName == null ? "" : displayName;
    }

    public static int d(int i10) {
        switch (i10) {
            case 1:
                return R.string.week_abbreviation_sunday;
            case 2:
                return R.string.week_abbreviation_monday;
            case 3:
                return R.string.week_abbreviation_tuesday;
            case 4:
                return R.string.week_abbreviation_wednesday;
            case 5:
                return R.string.week_abbreviation_thursday;
            case 6:
                return R.string.week_abbreviation_friday;
            case 7:
                return R.string.week_abbreviation_saturday;
            default:
                return -1;
        }
    }

    public static String e(Context context, int i10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Locale locale = context.getResources().getConfiguration().locale;
        instance.set(7, g(i10));
        String displayName = instance.getDisplayName(7, f87468e, locale);
        return displayName == null ? "" : displayName;
    }

    public static boolean f(String str) {
        return !TextUtils.isEmpty(str) && (str.matches(f87464a) || str.matches(f87465b));
    }

    public static int g(int i10) {
        int i11 = i10 + 1;
        return i11 > 7 ? i11 - 7 : i11;
    }
}
