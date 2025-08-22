package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

@Deprecated
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f9006a;

    /* renamed from: androidx.core.hardware.fingerprint.a$a  reason: collision with other inner class name */
    class C0066a extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f9007a;

        C0066a(c cVar) {
            this.f9007a = cVar;
        }

        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.f9007a.a(i10, charSequence);
        }

        public void onAuthenticationFailed() {
            this.f9007a.b();
        }

        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.f9007a.c(i10, charSequence);
        }

        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f9007a.d(new d(a.f(b.b(authenticationResult))));
        }
    }

    @RequiresApi(23)
    static class b {
        private b() {
        }

        @RequiresPermission("android.permission.USE_FINGERPRINT")
        @DoNotInline
        static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        @DoNotInline
        static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        @DoNotInline
        public static FingerprintManager c(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        @RequiresPermission("android.permission.USE_FINGERPRINT")
        @DoNotInline
        static boolean d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        @RequiresPermission("android.permission.USE_FINGERPRINT")
        @DoNotInline
        static boolean e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        @DoNotInline
        public static e f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new e(cryptoObject.getMac());
            }
            return null;
        }

        @DoNotInline
        public static FingerprintManager.CryptoObject g(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.a() != null) {
                return new FingerprintManager.CryptoObject(eVar.a());
            }
            if (eVar.c() != null) {
                return new FingerprintManager.CryptoObject(eVar.c());
            }
            if (eVar.b() != null) {
                return new FingerprintManager.CryptoObject(eVar.b());
            }
            return null;
        }
    }

    public static abstract class c {
        public void a(int i10, CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(int i10, CharSequence charSequence) {
        }

        public void d(d dVar) {
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final e f9008a;

        public d(e eVar) {
            this.f9008a = eVar;
        }

        public e a() {
            return this.f9008a;
        }
    }

    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f9009a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f9010b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f9011c;

        public e(@NonNull Signature signature) {
            this.f9009a = signature;
            this.f9010b = null;
            this.f9011c = null;
        }

        public e(@NonNull Cipher cipher) {
            this.f9010b = cipher;
            this.f9009a = null;
            this.f9011c = null;
        }

        public e(@NonNull Mac mac) {
            this.f9011c = mac;
            this.f9010b = null;
            this.f9009a = null;
        }

        @Nullable
        public Cipher a() {
            return this.f9010b;
        }

        @Nullable
        public Mac b() {
            return this.f9011c;
        }

        @Nullable
        public Signature c() {
            return this.f9009a;
        }
    }

    private a(Context context) {
        this.f9006a = context;
    }

    @NonNull
    public static a b(@NonNull Context context) {
        return new a(context);
    }

    @RequiresApi(23)
    @Nullable
    private static FingerprintManager c(@NonNull Context context) {
        return b.c(context);
    }

    @RequiresApi(23)
    static e f(FingerprintManager.CryptoObject cryptoObject) {
        return b.f(cryptoObject);
    }

    @RequiresApi(23)
    private static FingerprintManager.AuthenticationCallback g(c cVar) {
        return new C0066a(cVar);
    }

    @RequiresApi(23)
    private static FingerprintManager.CryptoObject h(e eVar) {
        return b.g(eVar);
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public void a(@Nullable e eVar, int i10, @Nullable androidx.core.os.d dVar, @NonNull c cVar, @Nullable Handler handler) {
        FingerprintManager c10 = c(this.f9006a);
        if (c10 != null) {
            b.a(c10, h(eVar), dVar != null ? (CancellationSignal) dVar.b() : null, i10, g(cVar), handler);
        }
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public boolean d() {
        FingerprintManager c10 = c(this.f9006a);
        return c10 != null && b.d(c10);
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public boolean e() {
        FingerprintManager c10 = c(this.f9006a);
        return c10 != null && b.e(c10);
    }
}
