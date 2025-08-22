package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.w0;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import skin.support.b;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.h;

@SuppressLint({"RestrictedApi"})
public class s extends AppCompatDelegateImpl {

    /* renamed from: jd  reason: collision with root package name */
    private static final int f437jd = b.h.skin_common_attr;

    /* renamed from: kd  reason: collision with root package name */
    private static final Map<Context, WeakReference<s>> f438kd = new WeakHashMap();

    /* renamed from: hd  reason: collision with root package name */
    private t f439hd;

    /* renamed from: id  reason: collision with root package name */
    private final List<WeakReference<h>> f440id = new CopyOnWriteArrayList();

    private s(Activity activity, d dVar) {
        super(activity, dVar);
        w0.j();
    }

    private s(Context context, Window window, d dVar) {
        super(context, window, dVar);
        w0.j();
    }

    private void A1(View view, int i10) {
        if (i10 != 0) {
            view.setFitsSystemWindows(e.d(view.getContext(), i10));
        }
    }

    private void B1(View view, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, new int[]{16842973});
        int b10 = d.b(obtainStyledAttributes.getResourceId(0, 0));
        obtainStyledAttributes.recycle();
        view.setTag(f437jd, Integer.valueOf(b10));
        A1(view, b10);
    }

    private void C1(h hVar) {
        if (hVar instanceof View) {
            View view = (View) hVar;
            int i10 = f437jd;
            if (view.getTag(i10) != null) {
                A1(view, ((Integer) view.getTag(i10)).intValue());
            }
        }
    }

    @NonNull
    private Configuration E1(@NonNull Context context, int i10) {
        int i11 = i10 != 1 ? i10 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i11 | (configuration.uiMode & -49);
        return configuration;
    }

    private View F1(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        if (this.f439hd == null) {
            this.f439hd = new t();
        }
        return this.f439hd.r(view, str, context, attributeSet, false, false, true, false);
    }

    public static s G1(Activity activity, d dVar) {
        return H1(activity, (Window) null, dVar);
    }

    public static s H1(Context context, Window window, d dVar) {
        s sVar;
        Map<Context, WeakReference<s>> map = f438kd;
        WeakReference weakReference = map.get(context);
        s sVar2 = weakReference == null ? null : (s) weakReference.get();
        if (sVar2 == null) {
            if (context instanceof Activity) {
                if (dVar == null && (context instanceof AppCompatActivity)) {
                    dVar = (AppCompatActivity) context;
                }
                sVar = new s((Activity) context, dVar);
            } else {
                sVar = new s(context, window, dVar);
            }
            map.put(context, new WeakReference(sVar2));
        }
        return sVar2;
    }

    public static void I1(Context context) {
        f438kd.remove(context);
        e.B(context);
    }

    public /* bridge */ /* synthetic */ ActionBar C() {
        return super.C();
    }

    public /* bridge */ /* synthetic */ boolean D(int i10) {
        return super.D(i10);
    }

    public void D1() {
        if (!this.f440id.isEmpty()) {
            for (WeakReference next : this.f440id) {
                if (!(next == null || next.get() == null)) {
                    ((h) next.get()).applySkin();
                    C1((h) next.get());
                }
            }
        }
    }

    public void E() {
        super.E();
    }

    public /* bridge */ /* synthetic */ void F() {
        super.F();
    }

    public /* bridge */ /* synthetic */ boolean I() {
        return super.I();
    }

    public void L(Configuration configuration) {
        super.L(configuration);
        w0.c().i(this.f306w);
    }

    public /* bridge */ /* synthetic */ void M(Bundle bundle) {
        super.M(bundle);
    }

    public /* bridge */ /* synthetic */ void N() {
        super.N();
    }

    public /* bridge */ /* synthetic */ void O(Bundle bundle) {
        super.O(bundle);
    }

    public /* bridge */ /* synthetic */ void P() {
        super.P();
    }

    public /* bridge */ /* synthetic */ void Q(Bundle bundle) {
        super.Q(bundle);
    }

    public /* bridge */ /* synthetic */ void R() {
        super.R();
    }

    public /* bridge */ /* synthetic */ void S() {
        super.S();
    }

    public /* bridge */ /* synthetic */ boolean V(int i10) {
        return super.V(i10);
    }

    public /* bridge */ /* synthetic */ void Z(int i10) {
        super.Z(i10);
    }

    public /* bridge */ /* synthetic */ boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
        return super.a(fVar, menuItem);
    }

    public /* bridge */ /* synthetic */ void a0(View view) {
        super.a0(view);
    }

    public /* bridge */ /* synthetic */ void b(@NonNull f fVar) {
        super.b(fVar);
    }

    public /* bridge */ /* synthetic */ void b0(View view, ViewGroup.LayoutParams layoutParams) {
        super.b0(view, layoutParams);
    }

    public /* bridge */ /* synthetic */ void d0(boolean z10) {
        super.d0(z10);
    }

    public /* bridge */ /* synthetic */ void f(View view, ViewGroup.LayoutParams layoutParams) {
        super.f(view, layoutParams);
    }

    @RequiresApi(17)
    public /* bridge */ /* synthetic */ void f0(int i10) {
        super.f0(i10);
    }

    @RequiresApi(33)
    public /* bridge */ /* synthetic */ void g0(@Nullable OnBackInvokedDispatcher onBackInvokedDispatcher) {
        super.g0(onBackInvokedDispatcher);
    }

    public /* bridge */ /* synthetic */ boolean h() {
        return super.h();
    }

    public /* bridge */ /* synthetic */ void h0(Toolbar toolbar) {
        super.h0(toolbar);
    }

    public /* bridge */ /* synthetic */ void i0(@StyleRes int i10) {
        super.i0(i10);
    }

    public /* bridge */ /* synthetic */ androidx.appcompat.view.b k0(@NonNull b.a aVar) {
        return super.k0(aVar);
    }

    @CallSuper
    @NonNull
    public /* bridge */ /* synthetic */ Context m(@NonNull Context context) {
        return super.m(context);
    }

    public /* bridge */ /* synthetic */ View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return super.onCreateView(str, context, attributeSet);
    }

    public View r(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View F1 = F1(view, str, context, attributeSet);
        if (F1 instanceof h) {
            this.f440id.add(new WeakReference((h) F1));
        }
        if (F1 == null) {
            return super.r(view, str, context, attributeSet);
        }
        B1(F1, attributeSet);
        return F1;
    }

    @Nullable
    public /* bridge */ /* synthetic */ View s(@IdRes int i10) {
        return super.s(i10);
    }

    public /* bridge */ /* synthetic */ Context u() {
        return super.u();
    }

    public /* bridge */ /* synthetic */ int x() {
        return super.x();
    }

    public MenuInflater z() {
        if (this.B == null) {
            super.z();
            ActionBar actionBar = this.A;
            this.B = new androidx.appcompat.view.e(actionBar != null ? actionBar.A() : this.f306w);
        }
        return this.B;
    }
}
