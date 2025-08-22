package androidx.dynamicanimation.animation;

import android.util.FloatProperty;
import androidx.annotation.RequiresApi;

public abstract class d<T> {

    /* renamed from: a  reason: collision with root package name */
    final String f11110a;

    static class a extends d<T> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FloatProperty f11111b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, FloatProperty floatProperty) {
            super(str);
            this.f11111b = floatProperty;
        }

        public float b(T t10) {
            return ((Float) this.f11111b.get(t10)).floatValue();
        }

        public void c(T t10, float f10) {
            this.f11111b.setValue(t10, f10);
        }
    }

    public d(String str) {
        this.f11110a = str;
    }

    @RequiresApi(24)
    public static <T> d<T> a(FloatProperty<T> floatProperty) {
        return new a(floatProperty.getName(), floatProperty);
    }

    public abstract float b(T t10);

    public abstract void c(T t10, float f10);
}
