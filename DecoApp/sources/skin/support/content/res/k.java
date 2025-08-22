package skin.support.content.res;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.w0;

public class k implements l {

    /* renamed from: a  reason: collision with root package name */
    private static volatile k f104006a;

    private k() {
        e.h().a(this);
    }

    public static Drawable a(Context context, int i10) {
        return b().c(context, i10);
    }

    public static k b() {
        if (f104006a == null) {
            synchronized (k.class) {
                if (f104006a == null) {
                    f104006a = new k();
                }
            }
        }
        return f104006a;
    }

    private Drawable c(Context context, int i10) {
        if (AppCompatDelegate.H() && !e.h().y()) {
            try {
                return w0.c().d(context, i10);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return e.g(context, i10);
    }

    public void clear() {
        w0.c().b();
    }
}
