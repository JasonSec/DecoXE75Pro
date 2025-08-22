package com.tplink.libtpinappmessaging.utils;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.tplink.libtpinappmessaging.model.web.ShareLinkInfo;
import xd.b;

public class n {
    private static void a(Context context, String str) {
        if (context != null && !b.i(str)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
            intent.setPackage("com.android.vending");
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    private static boolean b(String str, WebView webView, String str2) {
        if ("tether".equals(str2)) {
            if (!str.contains("tplinkTetherInfo")) {
                return false;
            }
        } else if (!str.contains("tplinkDecoDisocverInfo")) {
            return false;
        }
        try {
            g(webView.getContext(), str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:20|21|22) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        g(r8.getContext(), r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004e, code lost:
        return false;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0046 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(java.lang.String r7, android.webkit.WebView r8) {
        /*
            java.lang.String r0 = "https://play.google.com/store/apps/"
            boolean r0 = r7.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            java.lang.String r0 = "\\?|&|#"
            java.lang.String[] r0 = r7.split(r0)
            int r2 = r0.length
            java.lang.String r3 = ""
            r4 = r1
        L_0x0014:
            if (r4 >= r2) goto L_0x0028
            r5 = r0[r4]
            java.lang.String r6 = "id="
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L_0x0025
            r3 = 3
            java.lang.String r3 = r5.substring(r3)
        L_0x0025:
            int r4 = r4 + 1
            goto L_0x0014
        L_0x0028:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L_0x002f
            return r1
        L_0x002f:
            r0 = 1
            android.content.Context r2 = r8.getContext()     // Catch:{ Exception -> 0x0046 }
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r4 = "com.android.vending"
            r2.getPackageInfo(r4, r1)     // Catch:{ Exception -> 0x0046 }
            android.content.Context r7 = r8.getContext()     // Catch:{ Exception -> 0x0045 }
            a(r7, r3)     // Catch:{ Exception -> 0x0045 }
            return r0
        L_0x0045:
            return r1
        L_0x0046:
            android.content.Context r8 = r8.getContext()     // Catch:{ Exception -> 0x004e }
            g(r8, r7)     // Catch:{ Exception -> 0x004e }
            return r0
        L_0x004e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.utils.n.c(java.lang.String, android.webkit.WebView):boolean");
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean d(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static void e(@Nullable String str, @Nullable WebView webView, String str2) {
        if (webView != null && str != null && !c(str, webView) && !b(str, webView, str2)) {
            webView.loadUrl(str);
        }
    }

    public static void f(@Nullable String str, @Nullable WebView webView, String str2) {
        if (webView != null && str != null) {
            c(str, webView);
            b(str, webView, str2);
            webView.loadUrl(str);
        }
    }

    public static void g(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        context.startActivity(intent);
    }

    public static void h(Context context, ShareLinkInfo shareLinkInfo) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", shareLinkInfo.getTitle());
        intent.putExtra("android.intent.extra.TEXT", shareLinkInfo.getWebPageUrl());
        intent.setFlags(268435456);
        Intent createChooser = Intent.createChooser(intent, "");
        createChooser.setFlags(268435456);
        context.startActivity(createChooser);
    }
}
