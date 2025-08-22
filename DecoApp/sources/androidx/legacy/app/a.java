package androidx.legacy.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import androidx.drawerlayout.widget.DrawerLayout;
import java.lang.reflect.Method;

@Deprecated
public class a implements DrawerLayout.e {

    /* renamed from: m  reason: collision with root package name */
    private static final String f11838m = "ActionBarDrawerToggle";

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f11839n = {16843531};

    /* renamed from: o  reason: collision with root package name */
    private static final float f11840o = 0.33333334f;

    /* renamed from: p  reason: collision with root package name */
    private static final int f11841p = 16908332;

    /* renamed from: a  reason: collision with root package name */
    final Activity f11842a;

    /* renamed from: b  reason: collision with root package name */
    private final C0102a f11843b;

    /* renamed from: c  reason: collision with root package name */
    private final DrawerLayout f11844c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11845d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11846e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f11847f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f11848g;

    /* renamed from: h  reason: collision with root package name */
    private d f11849h;

    /* renamed from: i  reason: collision with root package name */
    private final int f11850i;

    /* renamed from: j  reason: collision with root package name */
    private final int f11851j;

    /* renamed from: k  reason: collision with root package name */
    private final int f11852k;

    /* renamed from: l  reason: collision with root package name */
    private c f11853l;

    @Deprecated
    /* renamed from: androidx.legacy.app.a$a  reason: collision with other inner class name */
    public interface C0102a {
        void a(Drawable drawable, @StringRes int i10);

        @Nullable
        Drawable b();

        void c(@StringRes int i10);
    }

    @Deprecated
    public interface b {
        @Nullable
        C0102a a();
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        Method f11854a;

        /* renamed from: b  reason: collision with root package name */
        Method f11855b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f11856c;

        c(Activity activity) {
            Class<ActionBar> cls = ActionBar.class;
            try {
                this.f11854a = cls.getDeclaredMethod("setHomeAsUpIndicator", new Class[]{Drawable.class});
                this.f11855b = cls.getDeclaredMethod("setHomeActionContentDescription", new Class[]{Integer.TYPE});
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(a.f11841p);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        childAt = childAt.getId() == a.f11841p ? viewGroup.getChildAt(1) : childAt;
                        if (childAt instanceof ImageView) {
                            this.f11856c = (ImageView) childAt;
                        }
                    }
                }
            }
        }
    }

    private class d extends InsetDrawable implements Drawable.Callback {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f11857a = true;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f11858b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        private float f11859c;

        /* renamed from: d  reason: collision with root package name */
        private float f11860d;

        d(Drawable drawable) {
            super(drawable, 0);
        }

        public float a() {
            return this.f11859c;
        }

        public void b(float f10) {
            this.f11860d = f10;
            invalidateSelf();
        }

        public void c(float f10) {
            this.f11859c = f10;
            invalidateSelf();
        }

        public void draw(@NonNull Canvas canvas) {
            copyBounds(this.f11858b);
            canvas.save();
            int i10 = 1;
            boolean z10 = ViewCompat.Z(a.this.f11842a.getWindow().getDecorView()) == 1;
            if (z10) {
                i10 = -1;
            }
            float width = (float) this.f11858b.width();
            canvas.translate((-this.f11860d) * width * this.f11859c * ((float) i10), 0.0f);
            if (z10 && !this.f11857a) {
                canvas.translate(width, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }
    }

    public a(Activity activity, DrawerLayout drawerLayout, @DrawableRes int i10, @StringRes int i11, @StringRes int i12) {
        this(activity, drawerLayout, !e(activity), i10, i11, i12);
    }

    public a(Activity activity, DrawerLayout drawerLayout, boolean z10, @DrawableRes int i10, @StringRes int i11, @StringRes int i12) {
        this.f11845d = true;
        this.f11842a = activity;
        this.f11843b = activity instanceof b ? ((b) activity).a() : null;
        this.f11844c = drawerLayout;
        this.f11850i = i10;
        this.f11851j = i11;
        this.f11852k = i12;
        this.f11847f = f();
        this.f11848g = ContextCompat.getDrawable(activity, i10);
        d dVar = new d(this.f11848g);
        this.f11849h = dVar;
        dVar.b(z10 ? f11840o : 0.0f);
    }

    private static boolean e(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 21;
    }

    private Drawable f() {
        C0102a aVar = this.f11843b;
        if (aVar != null) {
            return aVar.b();
        }
        ActionBar actionBar = this.f11842a.getActionBar();
        TypedArray obtainStyledAttributes = (actionBar != null ? actionBar.getThemedContext() : this.f11842a).obtainStyledAttributes((AttributeSet) null, f11839n, 16843470, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
    }

    private void j(int i10) {
        C0102a aVar = this.f11843b;
        if (aVar != null) {
            aVar.c(i10);
            return;
        }
        ActionBar actionBar = this.f11842a.getActionBar();
        if (actionBar != null) {
            actionBar.setHomeActionContentDescription(i10);
        }
    }

    private void k(Drawable drawable, int i10) {
        C0102a aVar = this.f11843b;
        if (aVar != null) {
            aVar.a(drawable, i10);
            return;
        }
        ActionBar actionBar = this.f11842a.getActionBar();
        if (actionBar != null) {
            actionBar.setHomeAsUpIndicator(drawable);
            actionBar.setHomeActionContentDescription(i10);
        }
    }

    public void a(View view) {
        this.f11849h.c(1.0f);
        if (this.f11845d) {
            j(this.f11852k);
        }
    }

    public void b(View view) {
        this.f11849h.c(0.0f);
        if (this.f11845d) {
            j(this.f11851j);
        }
    }

    public void c(int i10) {
    }

    public void d(View view, float f10) {
        float a10 = this.f11849h.a();
        this.f11849h.c(f10 > 0.5f ? Math.max(a10, Math.max(0.0f, f10 - 0.5f) * 2.0f) : Math.min(a10, f10 * 2.0f));
    }

    public boolean g() {
        return this.f11845d;
    }

    public void h(Configuration configuration) {
        if (!this.f11846e) {
            this.f11847f = f();
        }
        this.f11848g = ContextCompat.getDrawable(this.f11842a, this.f11850i);
        o();
    }

    public boolean i(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != f11841p || !this.f11845d) {
            return false;
        }
        if (this.f11844c.F(d0.f9814b)) {
            this.f11844c.d(d0.f9814b);
            return true;
        }
        this.f11844c.K(d0.f9814b);
        return true;
    }

    public void l(boolean z10) {
        int i10;
        Drawable drawable;
        if (z10 != this.f11845d) {
            if (z10) {
                drawable = this.f11849h;
                i10 = this.f11844c.C(d0.f9814b) ? this.f11852k : this.f11851j;
            } else {
                drawable = this.f11847f;
                i10 = 0;
            }
            k(drawable, i10);
            this.f11845d = z10;
        }
    }

    public void m(int i10) {
        n(i10 != 0 ? ContextCompat.getDrawable(this.f11842a, i10) : null);
    }

    public void n(Drawable drawable) {
        if (drawable == null) {
            this.f11847f = f();
            this.f11846e = false;
        } else {
            this.f11847f = drawable;
            this.f11846e = true;
        }
        if (!this.f11845d) {
            k(this.f11847f, 0);
        }
    }

    public void o() {
        float f10;
        d dVar;
        if (this.f11844c.C(d0.f9814b)) {
            dVar = this.f11849h;
            f10 = 1.0f;
        } else {
            dVar = this.f11849h;
            f10 = 0.0f;
        }
        dVar.c(f10);
        if (this.f11845d) {
            k(this.f11849h, this.f11844c.C(d0.f9814b) ? this.f11852k : this.f11851j);
        }
    }
}
