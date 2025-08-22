package com.amazon.identity.auth.device.authorization;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.IInterface;
import android.text.TextUtils;
import android.util.Log;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.utils.HashAlgorithm;
import com.amazon.identity.auth.device.utils.MAPConstants;
import com.amazon.identity.auth.device.utils.f;
import com.amazon.identity.auth.map.device.utils.MAPVersion;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@SuppressLint({"PackageManagerGetSignatures"})
public class r {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f17603a = "com.amazon.identity.auth.device.authorization.r";

    /* renamed from: b  reason: collision with root package name */
    static String f17604b = "7cac391937981b6134bdce1fd9834c253181f5abf91ded6078210d0f91ace360";

    /* renamed from: c  reason: collision with root package name */
    private static String f17605c = "2f19adeb284eb36f7f07786152b9a1d14b21653203ad0b04ebbf9c73ab6d7625";

    /* renamed from: d  reason: collision with root package name */
    private static final String f17606d = "Binding to authorization service has timed out!";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17607e = "com.amazon.identity.auth.device.authorization.MapAuthorizationService";

    /* renamed from: f  reason: collision with root package name */
    private static final long f17608f = 10;

    /* renamed from: g  reason: collision with root package name */
    private static Object f17609g = new Object();

    class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f17610a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q f17611b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Intent f17612c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f17613d;

        a(c cVar, q qVar, Intent intent, CountDownLatch countDownLatch) {
            this.f17610a = cVar;
            this.f17611b = qVar;
            this.f17612c = intent;
            this.f17613d = countDownLatch;
        }

        public void a(AuthError authError) {
            this.f17610a.k((IInterface) null);
            this.f17610a.j((q) null);
            this.f17610a.l((Intent) null);
            com.amazon.identity.auth.map.device.utils.a.g(r.f17603a, "Bind - error");
            this.f17613d.countDown();
        }

        public void b(IInterface iInterface) {
            this.f17610a.k(iInterface);
            this.f17610a.j(this.f17611b);
            this.f17610a.l(this.f17612c);
            this.f17613d.countDown();
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        static c f17615a;

        /* renamed from: b  reason: collision with root package name */
        static long f17616b;

        b() {
        }

        public static c a() {
            return f17615a;
        }

        static boolean b() {
            return f17615a == null || new Date().getTime() > f17616b + 86400000;
        }

        static void c(c cVar) {
            f17615a = cVar;
            f17616b = cVar == null ? 0 : new Date().getTime();
        }
    }

    class c {

        /* renamed from: a  reason: collision with root package name */
        private final MAPVersion f17617a;

        /* renamed from: b  reason: collision with root package name */
        private IInterface f17618b;

        /* renamed from: c  reason: collision with root package name */
        private q f17619c;

        /* renamed from: d  reason: collision with root package name */
        private Intent f17620d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f17621e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public final ResolveInfo f17622f;

        public c(MAPVersion mAPVersion, IInterface iInterface, q qVar, boolean z10, ResolveInfo resolveInfo, Intent intent) {
            this.f17617a = mAPVersion;
            this.f17618b = iInterface;
            j(qVar);
            this.f17621e = z10;
            this.f17622f = resolveInfo;
            this.f17620d = intent;
        }

        /* access modifiers changed from: private */
        public ResolveInfo f() {
            return this.f17622f;
        }

        /* access modifiers changed from: private */
        public void j(q qVar) {
            this.f17619c = qVar;
        }

        public q d() {
            return this.f17619c;
        }

        public MAPVersion e() {
            return this.f17617a;
        }

        public IInterface g() {
            return this.f17618b;
        }

        public Intent h() {
            return this.f17620d;
        }

        public boolean i() {
            return this.f17621e;
        }

        public void k(IInterface iInterface) {
            this.f17618b = iInterface;
        }

        public void l(Intent intent) {
            this.f17620d = intent;
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public static final String f17624a = "accessAtzToken";

        /* renamed from: b  reason: collision with root package name */
        public static final String f17625b = "accessAtzToken.expiries_in";

        /* renamed from: c  reason: collision with root package name */
        public static final String f17626c = "refreshAtzToken";
    }

    public static void c(Context context) {
        synchronized (f17609g) {
            com.amazon.identity.auth.map.device.utils.a.g(f17603a, "Clearing Highest Versioned Service");
            c a10 = b.a();
            if (a10 != null) {
                l(context, a10.d(), a10.h());
                b.c((c) null);
            }
        }
    }

    private boolean h(PackageInfo packageInfo) {
        boolean equals = TextUtils.equals(packageInfo.packageName, "com.amazon.identity.auth.device.authorization");
        com.amazon.identity.auth.map.device.utils.a.l(f17603a, "Is current package CredentialManager:", String.valueOf(equals));
        return equals;
    }

    private static boolean i(Context context, Signature[] signatureArr) {
        String str;
        Signature signature;
        if (!com.amazon.identity.auth.device.env.b.b()) {
            com.amazon.identity.auth.map.device.utils.a.g(f17603a, "Attempting to check fingerprint in development environment");
            str = f17604b;
            signature = signatureArr[0];
        } else {
            com.amazon.identity.auth.map.device.utils.a.g(f17603a, "Attempting to check fingerprint in production environment");
            str = f17605c;
            signature = signatureArr[0];
        }
        return k(str, signature);
    }

    private boolean j(Context context) {
        boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("com.amazon.software.fireos");
        com.amazon.identity.auth.map.device.utils.a.l(f17603a, "Is current platform FireOS:", String.valueOf(hasSystemFeature));
        return hasSystemFeature;
    }

    static boolean k(String str, Signature signature) {
        String str2;
        String str3;
        try {
            String d10 = f.d(signature, HashAlgorithm.SHA_256);
            String str4 = f17603a;
            com.amazon.identity.auth.map.device.utils.a.l(str4, "Expected fingerprint", "Fingerprint=" + str);
            com.amazon.identity.auth.map.device.utils.a.l(str4, "Extracted fingerprint", "Fingerprint=" + d10);
            return str.equals(d10);
        } catch (CertificateException e10) {
            e = e10;
            str2 = f17603a;
            str3 = "CertificateException getting Fingerprint. ";
            com.amazon.identity.auth.map.device.utils.a.l(str2, str3, e.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
            str2 = f17603a;
            str3 = "NoSuchAlgorithmException getting Fingerprint. ";
            com.amazon.identity.auth.map.device.utils.a.l(str2, str3, e.getMessage());
            return false;
        } catch (IOException e12) {
            e = e12;
            str2 = f17603a;
            str3 = "IOException getting Fingerprint. ";
            com.amazon.identity.auth.map.device.utils.a.l(str2, str3, e.getMessage());
            return false;
        }
    }

    public static void l(Context context, ServiceConnection serviceConnection, Intent intent) {
        String packageName = intent != null ? intent.getComponent().getPackageName() : null;
        String str = f17603a;
        com.amazon.identity.auth.map.device.utils.a.a(str, "Unbinding pkg=" + packageName);
        if (serviceConnection != null) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException unused) {
                Log.w(f17603a, String.format("IllegalArgumentException is received during unbinding from %s. Ignored.", new Object[]{packageName}));
            }
        }
    }

    public static void m(Context context) {
        synchronized (f17609g) {
            com.amazon.identity.auth.map.device.utils.a.g(f17603a, "Unbinding Highest Versioned Service");
            c a10 = b.a();
            if (!(a10 == null || a10.d() == null)) {
                l(context, a10.d(), a10.h());
                a10.k((IInterface) null);
                a10.j((q) null);
                a10.l((Intent) null);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean b(Context context) throws AuthError {
        if (b.b()) {
            return false;
        }
        c a10 = b.a();
        ServiceInfo serviceInfo = a10.f().serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name);
        Intent intent = new Intent();
        intent.setComponent(componentName);
        q qVar = new q();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        qVar.d(new a(a10, qVar, intent, countDownLatch));
        if (context.bindService(intent, qVar, 5)) {
            try {
                String str = f17603a;
                com.amazon.identity.auth.map.device.utils.a.g(str, "Awaiting latch");
                if (!countDownLatch.await(f17608f, TimeUnit.SECONDS)) {
                    com.amazon.identity.auth.map.device.utils.a.q(str, "Unable to establish bind within timelimit = 10");
                    b.c((c) null);
                    throw new AuthError(f17606d, AuthError.ERROR_TYPE.ERROR_THREAD);
                }
            } catch (InterruptedException e10) {
                String str2 = f17603a;
                com.amazon.identity.auth.map.device.utils.a.l(str2, "InterruptedException", "msg+=" + e10.getMessage());
                b.c((c) null);
                throw new AuthError(f17606d, e10, AuthError.ERROR_TYPE.ERROR_THREAD);
            }
        } else {
            b.c((c) null);
            String str3 = f17603a;
            com.amazon.identity.auth.map.device.utils.a.q(str3, "Bind Service " + intent.getComponent().flattenToString() + "unsuccessful");
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public c d(List<c> list) {
        String str = f17603a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "Number of MAP services to compare = " + list.size());
        c cVar = null;
        for (c next : list) {
            if (cVar == null || next.e().b(cVar.e()) > 0) {
                cVar = next;
            }
        }
        return cVar;
    }

    /* access modifiers changed from: package-private */
    @SuppressLint({"PackageManagerGetSignatures"})
    public List<c> e(Context context, List<ResolveInfo> list, c cVar) throws AuthError {
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo next : list) {
            if (cVar == null || !next.serviceInfo.applicationInfo.packageName.equals(cVar.f17622f.serviceInfo.applicationInfo.packageName)) {
                try {
                    String str = f17603a;
                    com.amazon.identity.auth.map.device.utils.a.l(str, "Verifying signature for pkg=", next.serviceInfo.applicationInfo.packageName);
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(next.serviceInfo.applicationInfo.packageName, 64);
                    if (!j(context) || !h(packageInfo)) {
                        Signature[] signatureArr = packageInfo.signatures;
                        if (signatureArr.length != 1) {
                            com.amazon.identity.auth.map.device.utils.a.l(str, "Security count failure", "Signature count (" + signatureArr.length + ") is incorrect.");
                        } else if (!i(context, signatureArr)) {
                            com.amazon.identity.auth.map.device.utils.a.l(str, "Security check failure", "Signature is incorrect.");
                        }
                    } else {
                        com.amazon.identity.auth.map.device.utils.a.l(str, "Current platform=", "FireOS with CredentialManager");
                    }
                    ServiceInfo serviceInfo = next.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name);
                    Bundle bundle = context.getPackageManager().getServiceInfo(componentName, 128).metaData;
                    if (bundle != null) {
                        boolean z10 = bundle.getBoolean(MAPConstants.f17946b);
                        String string = bundle.getString(MAPConstants.f17945a);
                        if (!TextUtils.isEmpty(string) || z10) {
                            arrayList.add(new c(z10 ? MAPVersion.f18098d : new MAPVersion(string), (IInterface) null, new q(), z10, next, new Intent().setComponent(componentName)));
                        }
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    String str2 = f17603a;
                    com.amazon.identity.auth.map.device.utils.a.l(str2, "NameNotFoundException.", "msg=" + e10.getMessage());
                }
            } else {
                String str3 = f17603a;
                com.amazon.identity.auth.map.device.utils.a.g(str3, "Ignoring previous service =" + next.serviceInfo.name);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
        r1 = r6.getPackageManager();
        r3 = new android.content.Intent();
        r3.setAction(f17607e);
        r1 = r1.queryIntentServices(r3, 0);
        com.amazon.identity.auth.map.device.utils.a.g(r0, "Number of services found : " + r1.size());
        r7 = e(r6, r1, r7);
        r3 = f17609g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007b, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        com.amazon.identity.auth.device.authorization.r.b.c(d(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        if (com.amazon.identity.auth.device.authorization.r.b.a() != null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0089, code lost:
        com.amazon.identity.auth.map.device.utils.a.g(r0, "Returning no service to use");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008e, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008f, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0090, code lost:
        b(r6);
        com.amazon.identity.auth.map.device.utils.a.g(r0, "Returning service to use");
        r6 = com.amazon.identity.auth.device.authorization.r.b.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009c, code lost:
        if (r6 == null) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009e, code lost:
        r2 = r6.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a2, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00a3, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.IInterface f(android.content.Context r6, boolean r7) throws com.amazon.identity.auth.device.AuthError {
        /*
            r5 = this;
            boolean r0 = com.amazon.identity.auth.device.thread.d.b()
            if (r0 != 0) goto L_0x00aa
            java.lang.String r0 = f17603a
            java.lang.String r1 = "getAuthorizationServiceInstance"
            com.amazon.identity.auth.map.device.utils.a.a(r0, r1)
            java.lang.Object r1 = f17609g
            monitor-enter(r1)
            r2 = 0
            if (r7 == 0) goto L_0x0028
            com.amazon.identity.auth.device.authorization.r$c r7 = com.amazon.identity.auth.device.authorization.r.b.a()     // Catch:{ all -> 0x00a7 }
            if (r7 == 0) goto L_0x0049
            com.amazon.identity.auth.device.authorization.q r3 = r7.d()     // Catch:{ all -> 0x00a7 }
            android.content.Intent r4 = r7.h()     // Catch:{ all -> 0x00a7 }
            l(r6, r3, r4)     // Catch:{ all -> 0x00a7 }
            com.amazon.identity.auth.device.authorization.r.b.c(r2)     // Catch:{ all -> 0x00a7 }
            goto L_0x0049
        L_0x0028:
            com.amazon.identity.auth.device.authorization.r$c r7 = com.amazon.identity.auth.device.authorization.r.b.a()     // Catch:{ all -> 0x00a7 }
            if (r7 == 0) goto L_0x0048
            com.amazon.identity.auth.device.authorization.q r3 = r7.d()     // Catch:{ all -> 0x00a7 }
            android.content.Intent r4 = r7.h()     // Catch:{ all -> 0x00a7 }
            l(r6, r3, r4)     // Catch:{ all -> 0x00a7 }
            boolean r3 = r5.b(r6)     // Catch:{ all -> 0x00a7 }
            if (r3 == 0) goto L_0x0045
            android.os.IInterface r6 = r7.g()     // Catch:{ all -> 0x00a7 }
            monitor-exit(r1)     // Catch:{ all -> 0x00a7 }
            return r6
        L_0x0045:
            com.amazon.identity.auth.device.authorization.r.b.c(r2)     // Catch:{ all -> 0x00a7 }
        L_0x0048:
            r7 = r2
        L_0x0049:
            monitor-exit(r1)     // Catch:{ all -> 0x00a7 }
            android.content.pm.PackageManager r1 = r6.getPackageManager()
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            java.lang.String r4 = "com.amazon.identity.auth.device.authorization.MapAuthorizationService"
            r3.setAction(r4)
            r4 = 0
            java.util.List r1 = r1.queryIntentServices(r3, r4)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number of services found : "
            r3.append(r4)
            int r4 = r1.size()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.amazon.identity.auth.map.device.utils.a.g(r0, r3)
            java.util.List r7 = r5.e(r6, r1, r7)
            java.lang.Object r3 = f17609g
            monitor-enter(r3)
            com.amazon.identity.auth.device.authorization.r$c r7 = r5.d(r7)     // Catch:{ all -> 0x00a4 }
            com.amazon.identity.auth.device.authorization.r.b.c(r7)     // Catch:{ all -> 0x00a4 }
            com.amazon.identity.auth.device.authorization.r$c r7 = com.amazon.identity.auth.device.authorization.r.b.a()     // Catch:{ all -> 0x00a4 }
            if (r7 != 0) goto L_0x0090
            java.lang.String r6 = "Returning no service to use"
            com.amazon.identity.auth.map.device.utils.a.g(r0, r6)     // Catch:{ all -> 0x00a4 }
            monitor-exit(r3)     // Catch:{ all -> 0x00a4 }
            return r2
        L_0x0090:
            r5.b(r6)     // Catch:{ all -> 0x00a4 }
            java.lang.String r6 = "Returning service to use"
            com.amazon.identity.auth.map.device.utils.a.g(r0, r6)     // Catch:{ all -> 0x00a4 }
            com.amazon.identity.auth.device.authorization.r$c r6 = com.amazon.identity.auth.device.authorization.r.b.a()     // Catch:{ all -> 0x00a4 }
            if (r6 == 0) goto L_0x00a2
            android.os.IInterface r2 = r6.g()     // Catch:{ all -> 0x00a4 }
        L_0x00a2:
            monitor-exit(r3)     // Catch:{ all -> 0x00a4 }
            return r2
        L_0x00a4:
            r6 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00a4 }
            throw r6
        L_0x00a7:
            r6 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00a7 }
            throw r6
        L_0x00aa:
            java.lang.String r6 = f17603a
            java.lang.String r7 = "getAuthorizationServiceInstance started on main thread"
            com.amazon.identity.auth.map.device.utils.a.c(r6, r7)
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "getAuthorizationServiceInstance started on main thread"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.authorization.r.f(android.content.Context, boolean):android.os.IInterface");
    }

    public a g(Context context, boolean z10) throws AuthError {
        String str = f17603a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "Attempting to retrieve remote Android service. Ignore cached service=" + z10);
        return (a) f(context, z10);
    }
}
