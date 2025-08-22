package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Message;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f9189a = true;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f9190b = true;

    @RequiresApi(22)
    static class a {
        private a() {
        }

        @DoNotInline
        static boolean a(Message message) {
            return message.isAsynchronous();
        }

        @DoNotInline
        static void b(Message message, boolean z10) {
            message.setAsynchronous(z10);
        }
    }

    private q() {
    }

    @SuppressLint({"NewApi"})
    public static boolean a(@NonNull Message message) {
        return a.a(message);
    }

    @SuppressLint({"NewApi"})
    public static void b(@NonNull Message message, boolean z10) {
        a.b(message, z10);
    }
}
