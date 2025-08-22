package com.tplink.apps.feature.parentalcontrols.athome.utils;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.PrimaryDomainListBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileInsightWebsitesBean;
import com.tplink.design.snackbar.TPSnackBar;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import pb.b;
import rd.b;
import td.a;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f36188a = 32;

    /* renamed from: b  reason: collision with root package name */
    public static final int f36189b = 33;

    /* renamed from: c  reason: collision with root package name */
    public static final int f36190c = 34;

    /* renamed from: d  reason: collision with root package name */
    public static final int f36191d = 35;

    /* renamed from: e  reason: collision with root package name */
    public static final int f36192e = 36;

    /* renamed from: f  reason: collision with root package name */
    public static final int f36193f = 37;

    /* renamed from: g  reason: collision with root package name */
    public static final int f36194g = 38;

    /* renamed from: h  reason: collision with root package name */
    public static final int f36195h = 39;

    /* renamed from: i  reason: collision with root package name */
    public static final int f36196i = 40;

    /* renamed from: j  reason: collision with root package name */
    public static final int f36197j = 41;

    /* renamed from: k  reason: collision with root package name */
    public static final int f36198k = 0;

    /* renamed from: l  reason: collision with root package name */
    public static final int f36199l = 1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f36200m = 2;

    /* renamed from: n  reason: collision with root package name */
    public static final int f36201n = 3;

    /* renamed from: o  reason: collision with root package name */
    public static final int f36202o = 4;

    /* renamed from: p  reason: collision with root package name */
    public static final int f36203p = 5;

    /* renamed from: q  reason: collision with root package name */
    public static final int f36204q = 6;

    /* renamed from: r  reason: collision with root package name */
    private static final List<String> f36205r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private static final List<String> f36206s = new ArrayList();

    private d() {
    }

    private static byte[] c(Bitmap bitmap, int i10) {
        ByteArrayOutputStream byteArrayOutputStream;
        if (bitmap == null) {
            return new byte[0];
        }
        Matrix matrix = new Matrix();
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount > i10) {
            float sqrt = (float) (1.0d / Math.sqrt(((double) allocationByteCount) / (((double) i10) * 0.8d)));
            matrix.postScale(sqrt, sqrt);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        byte[] bArr = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (IOException e10) {
            a.f(e10.toString());
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        return bArr;
        throw th;
    }

    public static List<ProfileInsightWebsite> d(List<ProfileInsightWebsite> list, boolean z10) {
        if (list == null || list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ProfileInsightWebsite profileInsightWebsite = (ProfileInsightWebsite) it2.next();
            if ((profileInsightWebsite.getCount() == 0 && profileInsightWebsite.getSpendTime() == 0) || TextUtils.isEmpty(profileInsightWebsite.getUrl()) || (z10 && b7.a.i(profileInsightWebsite.getUrl()))) {
                it2.remove();
            }
        }
        return arrayList;
    }

    public static List<ProfileInsightWebsitesBean> e(List<ProfileInsightWebsite> list) {
        ArrayList arrayList = new ArrayList();
        List<ProfileInsightWebsite> d10 = d(list, true);
        if (d10 != null) {
            arrayList.addAll(k(d10));
        }
        return arrayList;
    }

    public static byte[] f(File file, Context context, int i10) {
        Bitmap bitmap;
        if (file == null) {
            return new byte[0];
        }
        int g10 = f7.a.g(file.getAbsolutePath());
        Matrix matrix = new Matrix();
        matrix.postRotate((float) g10);
        try {
            bitmap = f7.a.a(context, Uri.fromFile(file), matrix);
        } catch (IOException e10) {
            a.f(e10.toString());
            bitmap = null;
        }
        return c(bitmap, i10);
    }

    public static <T> T g(Context context, String str, Class<T> cls) {
        if (context == null) {
            return null;
        }
        try {
            return b.a().l(new BufferedReader(new InputStreamReader(context.getAssets().open(str))), cls);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static PrimaryDomainListBean h(Context context) {
        return (PrimaryDomainListBean) g(context, "mesh/parentalcontrol/primary_domain_list.json", PrimaryDomainListBean.class);
    }

    private static String i(String str) {
        Matcher matcher = Pattern.compile("([A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+)$").matcher(str);
        while (matcher.find()) {
            str = matcher.group();
        }
        return str;
    }

    private static String j(String str) {
        StringBuilder sb2;
        String str2;
        String str3 = str.split(":")[0];
        if (vd.b.j(str3) || vd.b.l(str3)) {
            return str3;
        }
        String[] split = i(str3).split("\\.");
        if (split.length <= 2) {
            return str;
        }
        split[2] = com.alibaba.android.arouter.utils.b.f17338h + split[2];
        if (!f36205r.contains(split[1]) || !f36206s.contains(split[2])) {
            sb2 = new StringBuilder();
            sb2.append(split[1]);
            str2 = split[2];
        } else {
            sb2 = new StringBuilder();
            sb2.append(split[0]);
            sb2.append(com.alibaba.android.arouter.utils.b.f17338h);
            str2 = split[1];
        }
        sb2.append(str2);
        return sb2.toString();
    }

    public static List<ProfileInsightWebsitesBean> k(List<ProfileInsightWebsite> list) {
        HashMap hashMap = new HashMap();
        for (ProfileInsightWebsite next : list) {
            String j10 = j(next.getUrl());
            ProfileInsightWebsitesBean profileInsightWebsitesBean = (ProfileInsightWebsitesBean) hashMap.get(j10);
            if (profileInsightWebsitesBean != null) {
                profileInsightWebsitesBean.setCount(profileInsightWebsitesBean.getCount() + next.getCount());
                profileInsightWebsitesBean.setSpendTime(profileInsightWebsitesBean.getSpendTime() + next.getSpendTime());
                profileInsightWebsitesBean.setFlow(profileInsightWebsitesBean.getFlow() + next.getFlow());
                profileInsightWebsitesBean.getWebsites().add(next);
            } else {
                ProfileInsightWebsitesBean profileInsightWebsitesBean2 = new ProfileInsightWebsitesBean(j10, next.getCount(), next.getSpendTime(), next.getFlow(), j10, new ArrayList());
                profileInsightWebsitesBean2.getWebsites().add(next);
                hashMap.put(j10, profileInsightWebsitesBean2);
            }
        }
        for (ProfileInsightWebsitesBean websites : hashMap.values()) {
            y(websites.getWebsites());
        }
        ArrayList arrayList = new ArrayList(hashMap.values());
        x(arrayList);
        return arrayList;
    }

    public static String l(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static void m(Context context, IBinder iBinder) {
        InputMethodManager inputMethodManager;
        if (iBinder != null && context != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
        }
    }

    public static void n(Context context) {
        PrimaryDomainListBean h10;
        List<String> list = f36205r;
        if (list.isEmpty()) {
            List<String> list2 = f36206s;
            if (list2.isEmpty() && (h10 = h(context)) != null) {
                List<String> generalDomainList = h10.getGeneralDomainList();
                List<String> countryDomainList = h10.getCountryDomainList();
                if (generalDomainList != null) {
                    list.addAll(generalDomainList);
                }
                if (countryDomainList != null) {
                    list2.addAll(countryDomainList);
                }
            }
        }
    }

    public static <T> boolean o(List<T> list, List<T> list2) {
        if (list == list2 || list == null || list2 == null) {
            return false;
        }
        return !list.equals(list2);
    }

    public static boolean p(List<String> list, List<String> list2) {
        ArrayList arrayList = list == null ? new ArrayList() : new ArrayList(list);
        ArrayList arrayList2 = list2 == null ? new ArrayList() : new ArrayList(list2);
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        return o(arrayList, arrayList2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int q(ProfileInsightWebsitesBean profileInsightWebsitesBean, ProfileInsightWebsitesBean profileInsightWebsitesBean2) {
        int count;
        int count2;
        if (profileInsightWebsitesBean.getCount() != profileInsightWebsitesBean2.getCount()) {
            count = profileInsightWebsitesBean2.getCount();
            count2 = profileInsightWebsitesBean.getCount();
        } else if (profileInsightWebsitesBean.getSpendTime() == profileInsightWebsitesBean2.getSpendTime()) {
            return profileInsightWebsitesBean.getUrl().compareToIgnoreCase(profileInsightWebsitesBean2.getUrl());
        } else {
            count = profileInsightWebsitesBean2.getSpendTime();
            count2 = profileInsightWebsitesBean.getSpendTime();
        }
        return count - count2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int r(ProfileInsightWebsite profileInsightWebsite, ProfileInsightWebsite profileInsightWebsite2) {
        int count;
        int count2;
        if (profileInsightWebsite.getCount() != profileInsightWebsite2.getCount()) {
            count = profileInsightWebsite2.getCount();
            count2 = profileInsightWebsite.getCount();
        } else if (profileInsightWebsite.getSpendTime() == profileInsightWebsite2.getSpendTime()) {
            return profileInsightWebsite.getUrl().compareToIgnoreCase(profileInsightWebsite2.getUrl());
        } else {
            count = profileInsightWebsite2.getSpendTime();
            count2 = profileInsightWebsite.getSpendTime();
        }
        return count - count2;
    }

    public static String s(Context context, long j10) {
        Date date = new Date(j10 * 1000);
        return pd.a.z(date) ? context.getString(c.k.common_today) : pd.a.B(date) ? context.getString(c.k.common_yesterday) : new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "d MMM yyyy"), Locale.getDefault()).format(date);
    }

    public static String t(Context context, long j10) {
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), Settings.System.getString(context.getContentResolver(), "time_12_24").equals("12") ? "hh:mm a" : "HH:mm"), Locale.getDefault()).format(new Date(j10 * 1000));
    }

    public static void u(Context context, ImageView imageView, int i10, String str) {
        ((k) ((k) com.bumptech.glide.c.E(context).r(str).B0(i10)).z(i10)).a(h.Y0(new h0(context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)))).u1(imageView);
    }

    public static void v(Dialog dialog, String str) {
        if (dialog != null) {
            TPSnackBar.a aVar = new TPSnackBar.a(dialog.getWindow().getDecorView(), str);
            aVar.U(true);
            aVar.a().q();
        }
    }

    public static void w(CharSequence charSequence, View view) {
        TPSnackBar.u(charSequence, view);
    }

    public static void x(List<ProfileInsightWebsitesBean> list) {
        Collections.sort(list, new b());
    }

    public static void y(List<ProfileInsightWebsite> list) {
        Collections.sort(list, new c());
    }
}
