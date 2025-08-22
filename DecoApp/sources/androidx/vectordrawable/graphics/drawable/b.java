package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public interface b extends Animatable {

    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        Animatable2.AnimationCallback f14837a;

        /* renamed from: androidx.vectordrawable.graphics.drawable.b$a$a  reason: collision with other inner class name */
        class C0143a extends Animatable2.AnimationCallback {
            C0143a() {
            }

            public void onAnimationEnd(Drawable drawable) {
                a.this.b(drawable);
            }

            public void onAnimationStart(Drawable drawable) {
                a.this.c(drawable);
            }
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(23)
        public Animatable2.AnimationCallback a() {
            if (this.f14837a == null) {
                this.f14837a = new C0143a();
            }
            return this.f14837a;
        }

        public void b(Drawable drawable) {
        }

        public void c(Drawable drawable) {
        }
    }

    void b(@NonNull a aVar);

    void c();

    boolean d(@NonNull a aVar);
}
