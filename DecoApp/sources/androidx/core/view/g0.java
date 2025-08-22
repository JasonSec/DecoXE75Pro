package androidx.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;

public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9877a = "LayoutInflaterCompatHC";

    /* renamed from: b  reason: collision with root package name */
    private static Field f9878b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f9879c;

    static class a implements LayoutInflater.Factory2 {

        /* renamed from: a  reason: collision with root package name */
        final h0 f9880a;

        a(h0 h0Var) {
            this.f9880a = h0Var;
        }

        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.f9880a.onCreateView(view, str, context, attributeSet);
        }

        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.f9880a.onCreateView((View) null, str, context, attributeSet);
        }

        @NonNull
        public String toString() {
            return getClass().getName() + "{" + this.f9880a + "}";
        }
    }

    private g0() {
    }

    private static void a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        Class<LayoutInflater> cls = LayoutInflater.class;
        if (!f9879c) {
            try {
                Field declaredField = cls.getDeclaredField("mFactory2");
                f9878b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e(f9877a, "forceSetFactory2 Could not find field 'mFactory2' on class " + cls.getName() + "; inflation may have unexpected results.", e10);
            }
            f9879c = true;
        }
        Field field = f9878b;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e11) {
                Log.e(f9877a, "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e11);
            }
        }
    }

    @Deprecated
    public static h0 b(LayoutInflater layoutInflater) {
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof a) {
            return ((a) factory).f9880a;
        }
        return null;
    }

    @Deprecated
    public static void c(@NonNull LayoutInflater layoutInflater, @NonNull h0 h0Var) {
        layoutInflater.setFactory2(new a(h0Var));
    }

    public static void d(@NonNull LayoutInflater layoutInflater, @NonNull LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
    }
}
