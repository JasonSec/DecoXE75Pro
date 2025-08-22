package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Process;
import android.os.UserHandle;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

public final class a0 {

    @RequiresApi(16)
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Object f9154a = new Object();

        /* renamed from: b  reason: collision with root package name */
        private static Method f9155b;

        /* renamed from: c  reason: collision with root package name */
        private static boolean f9156c;

        private a() {
        }

        @SuppressLint({"PrivateApi"})
        static boolean a(int i10) {
            try {
                synchronized (f9154a) {
                    if (!f9156c) {
                        f9156c = true;
                        f9155b = Class.forName("android.os.UserId").getDeclaredMethod("isApp", new Class[]{Integer.TYPE});
                    }
                }
                Method method = f9155b;
                if (method != null) {
                    Boolean bool = (Boolean) method.invoke((Object) null, new Object[]{Integer.valueOf(i10)});
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    throw new NullPointerException();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return true;
        }
    }

    @RequiresApi(17)
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final Object f9157a = new Object();

        /* renamed from: b  reason: collision with root package name */
        private static Method f9158b;

        /* renamed from: c  reason: collision with root package name */
        private static boolean f9159c;

        private b() {
        }

        @SuppressLint({"DiscouragedPrivateApi"})
        static boolean a(int i10) {
            try {
                synchronized (f9157a) {
                    if (!f9159c) {
                        f9159c = true;
                        f9158b = UserHandle.class.getDeclaredMethod("isApp", new Class[]{Integer.TYPE});
                    }
                }
                Method method = f9158b;
                if (method != null) {
                    Boolean bool = (Boolean) method.invoke((Object) null, new Object[]{Integer.valueOf(i10)});
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    throw new NullPointerException();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return true;
        }
    }

    @RequiresApi(24)
    static class c {
        private c() {
        }

        static boolean a(int i10) {
            return Process.isApplicationUid(i10);
        }
    }

    private a0() {
    }

    public static boolean a(int i10) {
        return c.a(i10);
    }
}
