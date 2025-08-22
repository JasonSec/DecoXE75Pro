package androidx.core.os;

import android.os.UserHandle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

@RequiresApi(17)
public class h0 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private static Method f9174a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private static Constructor<UserHandle> f9175b;

    @RequiresApi(24)
    private static class a {
        private a() {
        }

        @NonNull
        static UserHandle a(int i10) {
            return UserHandle.getUserHandleForUid(i10);
        }
    }

    private h0() {
    }

    private static Method a() throws NoSuchMethodException {
        if (f9174a == null) {
            Method declaredMethod = UserHandle.class.getDeclaredMethod("getUserId", new Class[]{Integer.TYPE});
            f9174a = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return f9174a;
    }

    private static Constructor<UserHandle> b() throws NoSuchMethodException {
        if (f9175b == null) {
            Constructor<UserHandle> declaredConstructor = UserHandle.class.getDeclaredConstructor(new Class[]{Integer.TYPE});
            f9175b = declaredConstructor;
            declaredConstructor.setAccessible(true);
        }
        return f9175b;
    }

    @NonNull
    public static UserHandle c(int i10) {
        return a.a(i10);
    }
}
