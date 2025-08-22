package com.tplink.tpm5.component.quicksetup.view.common;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.utils.k;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.MeshScanDeviceActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import vd.b;
import xd.a;

public class d {
    private d() {
    }

    public static QsCloudAccountBean a(TCAccountBean tCAccountBean, boolean z10) {
        String str;
        String str2;
        String str3;
        String str4;
        if (tCAccountBean != null) {
            str2 = tCAccountBean.getCloudUserName();
            str = tCAccountBean.getPassword();
        } else {
            str2 = "";
            str = str2;
        }
        if (z10) {
            str3 = e(str2);
            str4 = e(str);
        } else {
            str3 = a.e(str2);
            str4 = a.e(str);
        }
        return new QsCloudAccountBean(str3, str4);
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.length() < 12) {
            return str + "_";
        }
        String replace = str2.replace("-", "").replace(":", "");
        return str + "_" + replace.substring(8);
    }

    public static String c(String str) {
        return b("Deco", str);
    }

    public static String d() {
        return "^(?![A-Za-z0-9]+$)(?![a-z0-9\\W_]+$)(?![A-Za-z\\W_]+$)(?![A-Z0-9\\W_]+$)[a-zA-Z0-9\\W_]{12,63}$";
    }

    static String e(String str) {
        String b10 = k.b(str);
        return TextUtils.isEmpty(b10) ? "" : b10;
    }

    @NonNull
    public static String f() {
        String replace = new SimpleDateFormat("z", Locale.getDefault()).format(new Date()).replace("GMT", "UTC");
        return replace + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + TimeZone.getDefault().getID();
    }

    public static void g(Activity activity, g<Intent> gVar, QsMasterResult qsMasterResult, boolean z10) {
        if (activity != null) {
            MeshOnboardingActivity.H2(activity, gVar, OnboardingDeviceModel.M5, new MeshOnboardingAttachmentBean(z10, qsMasterResult));
        }
    }

    public static void h(Activity activity) {
        if (activity != null) {
            activity.startActivity(new Intent(activity, MeshScanDeviceActivity.class));
        }
    }

    public static boolean i(String str) {
        if (str != null) {
            return str.matches("^(?=.*?[a-z].*?)(?=.*?[A-Z].*?)(?=.*?\\d.*?).*?$");
        }
        return false;
    }

    public static boolean j(String str) {
        return b.j(str) && b.i(str);
    }

    public static boolean k(String str) {
        return b.j(str) && b.i(str);
    }

    public static boolean l(String str) {
        return b.j(str) && b.r(str) && b.s(str);
    }

    public static boolean m(String str) {
        return b.j(str) && b.i(str);
    }

    public static boolean n(String str) {
        return b.n(str);
    }

    public static boolean o(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.matches("^(?![A-Za-z0-9]+$)(?![a-z0-9\\W_]+$)(?![A-Za-z\\W_]+$)(?![A-Z0-9\\W_]+$)[a-zA-Z0-9\\W_]{12,63}$");
        }
        return false;
    }

    public static boolean p(String str) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < str.length()) {
            int i14 = i10 + 1;
            String substring = str.substring(i10, i14);
            if (substring.matches(".*[A-Z].*")) {
                i11++;
            }
            if (substring.matches(".*[a-z].*")) {
                i12++;
            }
            if (substring.matches(".*[0-9].*")) {
                i13++;
            }
            i10 = i14;
        }
        if (i11 == 0 || i12 == 0 || i13 == 0) {
            return true;
        }
        return (i11 + i12) + i13 == str.length();
    }

    public static boolean q(String str) {
        if (str != null) {
            return !Pattern.compile("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ])+$").matcher(str).matches();
        }
        return false;
    }

    public static boolean r(String str, String str2) {
        if (str2 != null) {
            if (str2.equals("\"" + str + "\"")) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(String str) {
        return TextUtils.isEmpty(str) || str.equals("0.0.0.0") || (b.j(str) && b.i(str));
    }
}
