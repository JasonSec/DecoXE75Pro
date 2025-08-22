package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class b1 extends ContextWrapper {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f1374c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static ArrayList<WeakReference<b1>> f1375d;

    /* renamed from: a  reason: collision with root package name */
    private final Resources f1376a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources.Theme f1377b;

    private b1(@NonNull Context context) {
        super(context);
        if (o1.d()) {
            o1 o1Var = new o1(this, context.getResources());
            this.f1376a = o1Var;
            Resources.Theme newTheme = o1Var.newTheme();
            this.f1377b = newTheme;
            newTheme.setTo(context.getTheme());
            return;
        }
        this.f1376a = new d1(this, context.getResources());
        this.f1377b = null;
    }

    private static boolean a(@NonNull Context context) {
        return !(context instanceof b1) && !(context.getResources() instanceof d1) && !(context.getResources() instanceof o1) && o1.d();
    }

    public static Context b(@NonNull Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1374c) {
            ArrayList<WeakReference<b1>> arrayList = f1375d;
            if (arrayList == null) {
                f1375d = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference weakReference = f1375d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f1375d.remove(size);
                    }
                }
                for (int size2 = f1375d.size() - 1; size2 >= 0; size2--) {
                    WeakReference weakReference2 = f1375d.get(size2);
                    b1 b1Var = weakReference2 != null ? (b1) weakReference2.get() : null;
                    if (b1Var != null && b1Var.getBaseContext() == context) {
                        return b1Var;
                    }
                }
            }
            b1 b1Var2 = new b1(context);
            f1375d.add(new WeakReference(b1Var2));
            return b1Var2;
        }
    }

    public AssetManager getAssets() {
        return this.f1376a.getAssets();
    }

    public Resources getResources() {
        return this.f1376a;
    }

    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1377b;
        return theme == null ? super.getTheme() : theme;
    }

    public void setTheme(int i10) {
        Resources.Theme theme = this.f1377b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
