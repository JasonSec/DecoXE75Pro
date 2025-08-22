package androidx.core.telephony;

import android.os.Build;
import android.telephony.SubscriptionManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(22)
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static Method f9292a;

    @RequiresApi(29)
    private static class a {
        private a() {
        }

        @DoNotInline
        static int a(int i10) {
            return SubscriptionManager.getSlotIndex(i10);
        }
    }

    private b() {
    }

    public static int a(int i10) {
        Method declaredMethod;
        if (i10 == -1) {
            return -1;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            return a.a(i10);
        }
        try {
            if (f9292a == null) {
                Class<SubscriptionManager> cls = SubscriptionManager.class;
                if (i11 >= 26) {
                    declaredMethod = cls.getDeclaredMethod("getSlotIndex", new Class[]{Integer.TYPE});
                } else {
                    declaredMethod = cls.getDeclaredMethod("getSlotId", new Class[]{Integer.TYPE});
                }
                f9292a = declaredMethod;
                f9292a.setAccessible(true);
            }
            Integer num = (Integer) f9292a.invoke((Object) null, new Object[]{Integer.valueOf(i10)});
            if (num != null) {
                return num.intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return -1;
    }
}
