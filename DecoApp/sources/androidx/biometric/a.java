package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.core.hardware.fingerprint.a;

class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private BiometricPrompt.AuthenticationCallback f2424a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a.c f2425b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final d f2426c;

    /* renamed from: androidx.biometric.a$a  reason: collision with other inner class name */
    class C0022a extends a.c {
        C0022a() {
        }

        public void a(int i10, CharSequence charSequence) {
            a.this.f2426c.a(i10, charSequence);
        }

        public void b() {
            a.this.f2426c.b();
        }

        public void c(int i10, CharSequence charSequence) {
            a.this.f2426c.c(charSequence);
        }

        public void d(a.d dVar) {
            a.this.f2426c.d(new BiometricPrompt.b(dVar != null ? u.c(dVar.a()) : null, 2));
        }
    }

    @RequiresApi(28)
    private static class b {

        /* renamed from: androidx.biometric.a$b$a  reason: collision with other inner class name */
        class C0023a extends BiometricPrompt.AuthenticationCallback {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f2428a;

            C0023a(d dVar) {
                this.f2428a = dVar;
            }

            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.f2428a.a(i10, charSequence);
            }

            public void onAuthenticationFailed() {
                this.f2428a.b();
            }

            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }

            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.c b10 = authenticationResult != null ? u.b(authenticationResult.getCryptoObject()) : null;
                int i10 = Build.VERSION.SDK_INT;
                int i11 = -1;
                if (i10 >= 30) {
                    if (authenticationResult != null) {
                        i11 = c.a(authenticationResult);
                    }
                } else if (i10 != 29) {
                    i11 = 2;
                }
                this.f2428a.d(new BiometricPrompt.b(b10, i11));
            }
        }

        private b() {
        }

        @NonNull
        static BiometricPrompt.AuthenticationCallback a(@NonNull d dVar) {
            return new C0023a(dVar);
        }
    }

    @RequiresApi(30)
    private static class c {
        private c() {
        }

        static int a(@NonNull BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    static class d {
        d() {
        }

        /* access modifiers changed from: package-private */
        public void a(int i10, @Nullable CharSequence charSequence) {
        }

        /* access modifiers changed from: package-private */
        public void b() {
        }

        /* access modifiers changed from: package-private */
        public void c(@Nullable CharSequence charSequence) {
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull BiometricPrompt.b bVar) {
        }
    }

    a(@NonNull d dVar) {
        this.f2426c = dVar;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(28)
    @NonNull
    public BiometricPrompt.AuthenticationCallback a() {
        if (this.f2424a == null) {
            this.f2424a = b.a(this.f2426c);
        }
        return this.f2424a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a.c b() {
        if (this.f2425b == null) {
            this.f2425b = new C0022a();
        }
        return this.f2425b;
    }
}
