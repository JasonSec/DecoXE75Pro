package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzd;
import com.google.android.gms.internal.play_billing.zzgd;
import pe.h;

final class z implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    private final Object f18363a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private boolean f18364b = false;

    /* renamed from: c  reason: collision with root package name */
    private g f18365c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ f f18366d;

    /* synthetic */ z(f fVar, g gVar, y yVar) {
        this.f18366d = fVar;
        this.f18365c = gVar;
    }

    private final void d(h hVar) {
        synchronized (this.f18363a) {
            g gVar = this.f18365c;
            if (gVar != null) {
                gVar.a(hVar);
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01b0, code lost:
        r3 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x01b2, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01b3, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzk("BillingClient", "Exception while checking if billing is supported; try to reconnect", r0);
        r14.f18366d.f18242a = 0;
        r14.f18366d.f18248g = null;
        r7 = 42;
        r8 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01c7, code lost:
        r0 = r14.f18366d.f18247f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01cd, code lost:
        if (r8 != 0) goto L_0x01dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01cf, code lost:
        r0.c(com.android.billingclient.api.j0.b(6));
        d(com.android.billingclient.api.m0.f18304l);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01dc, code lost:
        r3 = com.android.billingclient.api.m0.f18293a;
        r0.b(com.android.billingclient.api.j0.a(r7, 6, r3));
        d(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x01e8, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
        r0 = new android.os.Bundle();
        r0.putString("accountName", (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        r3 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r5 = r14.f18366d.f18246e.getPackageName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002a, code lost:
        r8 = 3;
        r7 = 20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r7 < 3) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0030, code lost:
        if (r0 != null) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r8 = r14.f18366d.f18248g.zzq(r7, r5, "subs");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003f, code lost:
        r8 = r14.f18366d.f18248g.zzc(r7, r5, "subs", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
        if (r8 != 0) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzi("BillingClient", "highestLevelSupportedForSubs: " + r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0064, code lost:
        r7 = r7 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0067, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0068, code lost:
        r9 = r14.f18366d;
        r11 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x006c, code lost:
        if (r7 < 5) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006e, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0070, code lost:
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0071, code lost:
        r9.f18251j = r10;
        r9 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0076, code lost:
        if (r7 < 3) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0078, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007a, code lost:
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007b, code lost:
        r9.f18250i = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        if (r7 >= 3) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0082, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzi("BillingClient", "In-app billing API does not support subscription on this device.");
        r7 = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008b, code lost:
        r7 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008c, code lost:
        r10 = 20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x008d, code lost:
        if (r10 < 3) goto L_0x00d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x008f, code lost:
        if (r0 != null) goto L_0x009e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0091, code lost:
        r8 = r14.f18366d.f18248g.zzq(r10, r5, "inapp");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009e, code lost:
        r8 = r14.f18366d.f18248g.zzc(r10, r5, "inapp", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00aa, code lost:
        if (r8 != 0) goto L_0x00ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ac, code lost:
        r14.f18366d.f18252k = r10;
        com.google.android.gms.internal.play_billing.zzb.zzi("BillingClient", "mHighestLevelSupportedForInApp: " + r14.f18366d.f18252k);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ce, code lost:
        r10 = r10 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d1, code lost:
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d7, code lost:
        if (r0.f18252k < 20) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d9, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00db, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00dc, code lost:
        r0.f18264w = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00e7, code lost:
        if (r0.f18252k < 19) goto L_0x00eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e9, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00eb, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ec, code lost:
        r0.f18263v = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00f7, code lost:
        if (r0.f18252k < 18) goto L_0x00fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f9, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fb, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00fc, code lost:
        r0.f18262u = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0107, code lost:
        if (r0.f18252k < 17) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0109, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x010b, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x010c, code lost:
        r0.f18261t = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0117, code lost:
        if (r0.f18252k < 16) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0119, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x011b, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x011c, code lost:
        r0.f18260s = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0127, code lost:
        if (r0.f18252k < 15) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0129, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x012b, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x012c, code lost:
        r0.f18259r = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0137, code lost:
        if (r0.f18252k < 14) goto L_0x013b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0139, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x013b, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x013c, code lost:
        r0.f18258q = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0147, code lost:
        if (r0.f18252k < 12) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0149, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x014b, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x014c, code lost:
        r0.f18257p = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0157, code lost:
        if (r0.f18252k < 10) goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0159, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x015b, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x015c, code lost:
        r0.f18256o = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0165, code lost:
        if (r0.f18252k < 9) goto L_0x0169;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0167, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0169, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x016a, code lost:
        r0.f18255n = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0175, code lost:
        if (r0.f18252k < 8) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0177, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0179, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x017a, code lost:
        r0.f18254m = r5;
        r0 = r14.f18366d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0183, code lost:
        if (r0.f18252k < 6) goto L_0x0186;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0186, code lost:
        r11 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0187, code lost:
        r0.f18253l = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0190, code lost:
        if (r14.f18366d.f18252k >= 3) goto L_0x019b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0192, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzj("BillingClient", "In-app billing API version 3 is not supported on this device.");
        r7 = 36;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x019b, code lost:
        if (r8 != 0) goto L_0x01a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x019d, code lost:
        r14.f18366d.f18242a = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01a4, code lost:
        r14.f18366d.f18242a = 0;
        r14.f18366d.f18248g = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01af, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000f, code lost:
        if (android.text.TextUtils.isEmpty((java.lang.CharSequence) null) != false) goto L_0x001c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01dc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ java.lang.Object a() throws java.lang.Exception {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f18363a
            monitor-enter(r0)
            boolean r1 = r14.f18364b     // Catch:{ all -> 0x01e9 }
            r2 = 0
            if (r1 == 0) goto L_0x000a
            monitor-exit(r0)     // Catch:{ all -> 0x01e9 }
            return r2
        L_0x000a:
            monitor-exit(r0)     // Catch:{ all -> 0x01e9 }
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x001c
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "accountName"
            r0.putString(r1, r2)
            goto L_0x001d
        L_0x001c:
            r0 = r2
        L_0x001d:
            r1 = 6
            r3 = 3
            r4 = 0
            com.android.billingclient.api.f r5 = r14.f18366d     // Catch:{ Exception -> 0x01b2 }
            android.content.Context r5 = r5.f18246e     // Catch:{ Exception -> 0x01b2 }
            java.lang.String r5 = r5.getPackageName()     // Catch:{ Exception -> 0x01b2 }
            r6 = 20
            r8 = r3
            r7 = r6
        L_0x002e:
            if (r7 < r3) goto L_0x0067
            if (r0 != 0) goto L_0x003f
            com.android.billingclient.api.f r9 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            com.google.android.gms.internal.play_billing.zze r9 = r9.f18248g     // Catch:{ Exception -> 0x01af }
            java.lang.String r10 = "subs"
            int r8 = r9.zzq(r7, r5, r10)     // Catch:{ Exception -> 0x01af }
            goto L_0x004b
        L_0x003f:
            com.android.billingclient.api.f r9 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            com.google.android.gms.internal.play_billing.zze r9 = r9.f18248g     // Catch:{ Exception -> 0x01af }
            java.lang.String r10 = "subs"
            int r8 = r9.zzc(r7, r5, r10, r0)     // Catch:{ Exception -> 0x01af }
        L_0x004b:
            if (r8 != 0) goto L_0x0064
            java.lang.String r9 = "BillingClient"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01af }
            r10.<init>()     // Catch:{ Exception -> 0x01af }
            java.lang.String r11 = "highestLevelSupportedForSubs: "
            r10.append(r11)     // Catch:{ Exception -> 0x01af }
            r10.append(r7)     // Catch:{ Exception -> 0x01af }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x01af }
            com.google.android.gms.internal.play_billing.zzb.zzi(r9, r10)     // Catch:{ Exception -> 0x01af }
            goto L_0x0068
        L_0x0064:
            int r7 = r7 + -1
            goto L_0x002e
        L_0x0067:
            r7 = r4
        L_0x0068:
            com.android.billingclient.api.f r9 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            r10 = 5
            r11 = 1
            if (r7 < r10) goto L_0x0070
            r10 = r11
            goto L_0x0071
        L_0x0070:
            r10 = r4
        L_0x0071:
            r9.f18251j = r10     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r9 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            if (r7 < r3) goto L_0x007a
            r10 = r11
            goto L_0x007b
        L_0x007a:
            r10 = r4
        L_0x007b:
            r9.f18250i = r10     // Catch:{ Exception -> 0x01af }
            r9 = 9
            if (r7 >= r3) goto L_0x008b
            java.lang.String r7 = "BillingClient"
            java.lang.String r10 = "In-app billing API does not support subscription on this device."
            com.google.android.gms.internal.play_billing.zzb.zzi(r7, r10)     // Catch:{ Exception -> 0x01af }
            r7 = r9
            goto L_0x008c
        L_0x008b:
            r7 = r11
        L_0x008c:
            r10 = r6
        L_0x008d:
            if (r10 < r3) goto L_0x00d1
            if (r0 != 0) goto L_0x009e
            com.android.billingclient.api.f r12 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            com.google.android.gms.internal.play_billing.zze r12 = r12.f18248g     // Catch:{ Exception -> 0x01af }
            java.lang.String r13 = "inapp"
            int r8 = r12.zzq(r10, r5, r13)     // Catch:{ Exception -> 0x01af }
            goto L_0x00aa
        L_0x009e:
            com.android.billingclient.api.f r12 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            com.google.android.gms.internal.play_billing.zze r12 = r12.f18248g     // Catch:{ Exception -> 0x01af }
            java.lang.String r13 = "inapp"
            int r8 = r12.zzc(r10, r5, r13, r0)     // Catch:{ Exception -> 0x01af }
        L_0x00aa:
            if (r8 != 0) goto L_0x00ce
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            r0.f18252k = r10     // Catch:{ Exception -> 0x01af }
            java.lang.String r0 = "BillingClient"
            com.android.billingclient.api.f r5 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r5.f18252k     // Catch:{ Exception -> 0x01af }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01af }
            r10.<init>()     // Catch:{ Exception -> 0x01af }
            java.lang.String r12 = "mHighestLevelSupportedForInApp: "
            r10.append(r12)     // Catch:{ Exception -> 0x01af }
            r10.append(r5)     // Catch:{ Exception -> 0x01af }
            java.lang.String r5 = r10.toString()     // Catch:{ Exception -> 0x01af }
            com.google.android.gms.internal.play_billing.zzb.zzi(r0, r5)     // Catch:{ Exception -> 0x01af }
            goto L_0x00d1
        L_0x00ce:
            int r10 = r10 + -1
            goto L_0x008d
        L_0x00d1:
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            if (r5 < r6) goto L_0x00db
            r5 = r11
            goto L_0x00dc
        L_0x00db:
            r5 = r4
        L_0x00dc:
            r0.f18264w = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 19
            if (r5 < r6) goto L_0x00eb
            r5 = r11
            goto L_0x00ec
        L_0x00eb:
            r5 = r4
        L_0x00ec:
            r0.f18263v = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 18
            if (r5 < r6) goto L_0x00fb
            r5 = r11
            goto L_0x00fc
        L_0x00fb:
            r5 = r4
        L_0x00fc:
            r0.f18262u = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 17
            if (r5 < r6) goto L_0x010b
            r5 = r11
            goto L_0x010c
        L_0x010b:
            r5 = r4
        L_0x010c:
            r0.f18261t = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 16
            if (r5 < r6) goto L_0x011b
            r5 = r11
            goto L_0x011c
        L_0x011b:
            r5 = r4
        L_0x011c:
            r0.f18260s = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 15
            if (r5 < r6) goto L_0x012b
            r5 = r11
            goto L_0x012c
        L_0x012b:
            r5 = r4
        L_0x012c:
            r0.f18259r = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 14
            if (r5 < r6) goto L_0x013b
            r5 = r11
            goto L_0x013c
        L_0x013b:
            r5 = r4
        L_0x013c:
            r0.f18258q = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 12
            if (r5 < r6) goto L_0x014b
            r5 = r11
            goto L_0x014c
        L_0x014b:
            r5 = r4
        L_0x014c:
            r0.f18257p = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 10
            if (r5 < r6) goto L_0x015b
            r5 = r11
            goto L_0x015c
        L_0x015b:
            r5 = r4
        L_0x015c:
            r0.f18256o = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            if (r5 < r9) goto L_0x0169
            r5 = r11
            goto L_0x016a
        L_0x0169:
            r5 = r4
        L_0x016a:
            r0.f18255n = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            r6 = 8
            if (r5 < r6) goto L_0x0179
            r5 = r11
            goto L_0x017a
        L_0x0179:
            r5 = r4
        L_0x017a:
            r0.f18254m = r5     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r5 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            if (r5 < r1) goto L_0x0186
            goto L_0x0187
        L_0x0186:
            r11 = r4
        L_0x0187:
            r0.f18253l = r11     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            int r0 = r0.f18252k     // Catch:{ Exception -> 0x01af }
            if (r0 >= r3) goto L_0x019b
            java.lang.String r0 = "BillingClient"
            java.lang.String r3 = "In-app billing API version 3 is not supported on this device."
            com.google.android.gms.internal.play_billing.zzb.zzj(r0, r3)     // Catch:{ Exception -> 0x01af }
            r7 = 36
        L_0x019b:
            if (r8 != 0) goto L_0x01a4
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            r3 = 2
            r0.f18242a = r3     // Catch:{ Exception -> 0x01af }
            goto L_0x01c7
        L_0x01a4:
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            r0.f18242a = r4     // Catch:{ Exception -> 0x01af }
            com.android.billingclient.api.f r0 = r14.f18366d     // Catch:{ Exception -> 0x01af }
            r0.f18248g = r2     // Catch:{ Exception -> 0x01af }
            goto L_0x01c7
        L_0x01af:
            r0 = move-exception
            r3 = r8
            goto L_0x01b3
        L_0x01b2:
            r0 = move-exception
        L_0x01b3:
            java.lang.String r5 = "BillingClient"
            java.lang.String r6 = "Exception while checking if billing is supported; try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzk(r5, r6, r0)
            com.android.billingclient.api.f r0 = r14.f18366d
            r0.f18242a = r4
            com.android.billingclient.api.f r0 = r14.f18366d
            r0.f18248g = r2
            r7 = 42
            r8 = r3
        L_0x01c7:
            com.android.billingclient.api.f r0 = r14.f18366d
            com.android.billingclient.api.k0 r0 = r0.f18247f
            if (r8 != 0) goto L_0x01dc
            com.google.android.gms.internal.play_billing.zzff r1 = com.android.billingclient.api.j0.b(r1)
            r0.c(r1)
            com.android.billingclient.api.h r0 = com.android.billingclient.api.m0.f18304l
            r14.d(r0)
            goto L_0x01e8
        L_0x01dc:
            com.android.billingclient.api.h r3 = com.android.billingclient.api.m0.f18293a
            com.google.android.gms.internal.play_billing.zzfb r1 = com.android.billingclient.api.j0.a(r7, r1, r3)
            r0.b(r1)
            r14.d(r3)
        L_0x01e8:
            return r2
        L_0x01e9:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x01e9 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.z.a():java.lang.Object");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        this.f18366d.f18242a = 0;
        this.f18366d.f18248g = null;
        k0 V = this.f18366d.f18247f;
        h hVar = m0.f18306n;
        V.b(j0.a(24, 6, hVar));
        d(hVar);
    }

    /* access modifiers changed from: package-private */
    public final void c() {
        synchronized (this.f18363a) {
            this.f18365c = null;
            this.f18364b = true;
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzb.zzi("BillingClient", "Billing service connected.");
        this.f18366d.f18248g = zzd.zzn(iBinder);
        f fVar = this.f18366d;
        if (fVar.L(new w(this), h.V, new x(this), fVar.H()) == null) {
            h W = this.f18366d.J();
            this.f18366d.f18247f.b(j0.a(25, 6, W));
            d(W);
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        zzb.zzj("BillingClient", "Billing service disconnected.");
        this.f18366d.f18247f.a(zzgd.zzw());
        this.f18366d.f18248g = null;
        this.f18366d.f18242a = 0;
        synchronized (this.f18363a) {
            g gVar = this.f18365c;
            if (gVar != null) {
                gVar.c();
            }
        }
    }
}
