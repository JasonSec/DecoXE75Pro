package androidx.appcompat.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.reflect.Method;

class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f385a = "ActionBarDrawerToggleHC";

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f386b = {16843531};

    static class a {

        /* renamed from: a  reason: collision with root package name */
        public Method f387a;

        /* renamed from: b  reason: collision with root package name */
        public Method f388b;

        /* renamed from: c  reason: collision with root package name */
        public ImageView f389c;

        a(Activity activity) {
            Class<ActionBar> cls = ActionBar.class;
            try {
                this.f387a = cls.getDeclaredMethod("setHomeAsUpIndicator", new Class[]{Drawable.class});
                this.f388b = cls.getDeclaredMethod("setHomeActionContentDescription", new Class[]{Integer.TYPE});
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(16908332);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        childAt = childAt.getId() == 16908332 ? viewGroup.getChildAt(1) : childAt;
                        if (childAt instanceof ImageView) {
                            this.f389c = (ImageView) childAt;
                        }
                    }
                }
            }
        }
    }

    private b() {
    }

    public static Drawable a(Activity activity) {
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(f386b);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
    }

    public static a b(a aVar, Activity activity, int i10) {
        if (aVar == null) {
            aVar = new a(activity);
        }
        if (aVar.f387a != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                aVar.f388b.invoke(actionBar, new Object[]{Integer.valueOf(i10)});
            } catch (Exception e10) {
                Log.w(f385a, "Couldn't set content description via JB-MR2 API", e10);
            }
        }
        return aVar;
    }

    public static a c(Activity activity, Drawable drawable, int i10) {
        a aVar = new a(activity);
        if (aVar.f387a != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                aVar.f387a.invoke(actionBar, new Object[]{drawable});
                aVar.f388b.invoke(actionBar, new Object[]{Integer.valueOf(i10)});
            } catch (Exception e10) {
                Log.w(f385a, "Couldn't set home-as-up indicator via JB-MR2 API", e10);
            }
        } else {
            ImageView imageView = aVar.f389c;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            } else {
                Log.w(f385a, "Couldn't set home-as-up indicator");
            }
        }
        return aVar;
    }
}
