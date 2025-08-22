package androidx.emoji2.viewsintegration;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.emoji2.text.o;

final class b extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f11400a = new Object();
    @GuardedBy("INSTANCE_LOCK")

    /* renamed from: b  reason: collision with root package name */
    private static volatile Editable.Factory f11401b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f11402c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f11402c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f11401b == null) {
            synchronized (f11400a) {
                if (f11401b == null) {
                    f11401b = new b();
                }
            }
        }
        return f11401b;
    }

    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f11402c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
