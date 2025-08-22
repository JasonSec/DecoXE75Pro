package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.m;
import androidx.core.view.p3;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface b0 {
    void A();

    View B();

    void C(ScrollingTabContainerView scrollingTabContainerView);

    void D(Drawable drawable);

    void E(Drawable drawable);

    void F(SparseArray<Parcelable> sparseArray);

    boolean G();

    void H(int i10);

    void I(int i10);

    void J(m.a aVar, f.a aVar2);

    void K(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener);

    void L(SparseArray<Parcelable> sparseArray);

    CharSequence M();

    int N();

    void O(View view);

    void P();

    void Q(Drawable drawable);

    boolean a();

    void b(Drawable drawable);

    boolean c();

    void collapseActionView();

    boolean d();

    boolean e();

    boolean f();

    boolean g();

    Context getContext();

    int getHeight();

    CharSequence getTitle();

    int getVisibility();

    boolean h();

    boolean i();

    boolean j();

    void k(int i10);

    void l(CharSequence charSequence);

    void m(CharSequence charSequence);

    void n(int i10);

    Menu o();

    int p();

    p3 q(int i10, long j10);

    void r(int i10);

    ViewGroup s();

    void setIcon(int i10);

    void setIcon(Drawable drawable);

    void setLogo(int i10);

    void setMenu(Menu menu, m.a aVar);

    void setMenuPrepared();

    void setTitle(CharSequence charSequence);

    void setVisibility(int i10);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    void t(boolean z10);

    int u();

    void v(int i10);

    void w();

    int x();

    void y(boolean z10);

    void z(int i10);
}
