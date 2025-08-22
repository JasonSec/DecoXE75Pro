package androidx.core.content;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;

@Deprecated
public final class o0 {

    @Deprecated
    public static final class a {

        /* renamed from: b  reason: collision with root package name */
        private static a f8697b;

        /* renamed from: a  reason: collision with root package name */
        private final C0061a f8698a = new C0061a();

        /* renamed from: androidx.core.content.o0$a$a  reason: collision with other inner class name */
        private static class C0061a {
            C0061a() {
            }

            public void a(@NonNull SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private a() {
        }

        @Deprecated
        public static a b() {
            if (f8697b == null) {
                f8697b = new a();
            }
            return f8697b;
        }

        @Deprecated
        public void a(@NonNull SharedPreferences.Editor editor) {
            this.f8698a.a(editor);
        }
    }

    private o0() {
    }
}
