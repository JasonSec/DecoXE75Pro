package androidx.browser.trusted;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

class o {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2735a = "PackageIdentity";

    @RequiresApi(28)
    static class a implements c {
        a() {
        }

        @Nullable
        public List<byte[]> a(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            ArrayList arrayList = new ArrayList();
            SigningInfo a10 = packageInfo.signingInfo;
            if (a10.hasMultipleSigners()) {
                for (Signature a11 : a10.getApkContentsSigners()) {
                    arrayList.add(o.a(a11));
                }
            } else {
                arrayList.add(o.a(a10.getSigningCertificateHistory()[0]));
            }
            return arrayList;
        }

        public boolean b(String str, PackageManager packageManager, r rVar) throws PackageManager.NameNotFoundException, IOException {
            List<byte[]> a10;
            if (rVar.h().equals(str) && (a10 = a(str, packageManager)) != null) {
                return a10.size() == 1 ? packageManager.hasSigningCertificate(str, rVar.f(0), 1) : rVar.equals(r.c(str, a10));
            }
            return false;
        }
    }

    static class b implements c {
        b() {
        }

        @SuppressLint({"PackageManagerGetSignatures"})
        @Nullable
        public List<byte[]> a(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            ArrayList arrayList = new ArrayList(packageInfo.signatures.length);
            for (Signature a10 : packageInfo.signatures) {
                byte[] a11 = o.a(a10);
                if (a11 == null) {
                    return null;
                }
                arrayList.add(a11);
            }
            return arrayList;
        }

        public boolean b(String str, PackageManager packageManager, r rVar) throws IOException, PackageManager.NameNotFoundException {
            List<byte[]> a10;
            if (str.equals(rVar.h()) && (a10 = a(str, packageManager)) != null) {
                return rVar.equals(r.c(str, a10));
            }
            return false;
        }
    }

    interface c {
        @Nullable
        List<byte[]> a(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException;

        boolean b(String str, PackageManager packageManager, r rVar) throws IOException, PackageManager.NameNotFoundException;
    }

    private o() {
    }

    @Nullable
    static byte[] a(Signature signature) {
        try {
            return MessageDigest.getInstance("SHA256").digest(signature.toByteArray());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Nullable
    static List<byte[]> b(String str, PackageManager packageManager) {
        try {
            return c().a(str, packageManager);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e(f2735a, "Could not get fingerprint for package.", e10);
            return null;
        }
    }

    private static c c() {
        return Build.VERSION.SDK_INT >= 28 ? new a() : new b();
    }

    static boolean d(String str, PackageManager packageManager, r rVar) {
        try {
            return c().b(str, packageManager, rVar);
        } catch (PackageManager.NameNotFoundException | IOException e10) {
            Log.e(f2735a, "Could not check if package matches token.", e10);
            return false;
        }
    }
}
