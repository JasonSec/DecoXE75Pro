package androidx.core.os;

import android.content.Context;
import android.os.UserManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public class i0 {

    @RequiresApi(24)
    static class a {
        private a() {
        }

        @DoNotInline
        static boolean a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    private i0() {
    }

    public static boolean a(@NonNull Context context) {
        return a.a(context);
    }
}
