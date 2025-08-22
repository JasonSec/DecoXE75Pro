package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.l;
import androidx.core.util.r;
import androidx.lifecycle.a1;
import androidx.lifecycle.z0;
import androidx.loader.app.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private final k<?> f11751a;

    private i(k<?> kVar) {
        this.f11751a = kVar;
    }

    @NonNull
    public static i b(@NonNull k<?> kVar) {
        return new i((k) r.m(kVar, "callbacks == null"));
    }

    @Nullable
    public Fragment A(@NonNull String str) {
        return this.f11751a.f11779e.t0(str);
    }

    @NonNull
    public List<Fragment> B(@SuppressLint({"UnknownNullness"}) List<Fragment> list) {
        return this.f11751a.f11779e.z0();
    }

    public int C() {
        return this.f11751a.f11779e.y0();
    }

    @NonNull
    public FragmentManager D() {
        return this.f11751a.f11779e;
    }

    @SuppressLint({"UnknownNullness"})
    @Deprecated
    public a E() {
        throw new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
    }

    public void F() {
        this.f11751a.f11779e.n1();
    }

    @Nullable
    public View G(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f11751a.f11779e.K0().onCreateView(view, str, context, attributeSet);
    }

    @Deprecated
    public void H() {
    }

    @Deprecated
    public void I(@Nullable Parcelable parcelable, @Nullable w wVar) {
        this.f11751a.f11779e.I1(parcelable, wVar);
    }

    @Deprecated
    public void J(@Nullable Parcelable parcelable, @Nullable List<Fragment> list) {
        this.f11751a.f11779e.I1(parcelable, new w(list, (Map<String, w>) null, (Map<String, z0>) null));
    }

    @Deprecated
    public void K(@SuppressLint({"UnknownNullness"}) l<String, a> lVar) {
    }

    @Deprecated
    public void L(@Nullable Parcelable parcelable) {
        k<?> kVar = this.f11751a;
        if (kVar instanceof a1) {
            kVar.f11779e.L1(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    @Deprecated
    @Nullable
    public l<String, a> M() {
        return null;
    }

    @Deprecated
    @Nullable
    public w N() {
        return this.f11751a.f11779e.N1();
    }

    @Deprecated
    @Nullable
    public List<Fragment> O() {
        w N1 = this.f11751a.f11779e.N1();
        if (N1 == null || N1.b() == null) {
            return null;
        }
        return new ArrayList(N1.b());
    }

    @Deprecated
    @Nullable
    public Parcelable P() {
        return this.f11751a.f11779e.P1();
    }

    public void a(@Nullable Fragment fragment) {
        k<?> kVar = this.f11751a;
        kVar.f11779e.s(kVar, kVar, fragment);
    }

    public void c() {
        this.f11751a.f11779e.F();
    }

    @Deprecated
    public void d(@NonNull Configuration configuration) {
        this.f11751a.f11779e.H(configuration, true);
    }

    public boolean e(@NonNull MenuItem menuItem) {
        return this.f11751a.f11779e.I(menuItem);
    }

    public void f() {
        this.f11751a.f11779e.J();
    }

    @Deprecated
    public boolean g(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        return this.f11751a.f11779e.K(menu, menuInflater);
    }

    public void h() {
        this.f11751a.f11779e.L();
    }

    public void i() {
        this.f11751a.f11779e.M();
    }

    @Deprecated
    public void j() {
        this.f11751a.f11779e.N(true);
    }

    @Deprecated
    public void k(boolean z10) {
        this.f11751a.f11779e.O(z10, true);
    }

    @Deprecated
    public boolean l(@NonNull MenuItem menuItem) {
        return this.f11751a.f11779e.R(menuItem);
    }

    @Deprecated
    public void m(@NonNull Menu menu) {
        this.f11751a.f11779e.S(menu);
    }

    public void n() {
        this.f11751a.f11779e.U();
    }

    @Deprecated
    public void o(boolean z10) {
        this.f11751a.f11779e.V(z10, true);
    }

    @Deprecated
    public boolean p(@NonNull Menu menu) {
        return this.f11751a.f11779e.W(menu);
    }

    @Deprecated
    public void q() {
    }

    public void r() {
        this.f11751a.f11779e.Y();
    }

    public void s() {
        this.f11751a.f11779e.Z();
    }

    public void t() {
        this.f11751a.f11779e.b0();
    }

    @Deprecated
    public void u() {
    }

    @Deprecated
    public void v() {
    }

    @Deprecated
    public void w() {
    }

    @Deprecated
    public void x(boolean z10) {
    }

    @Deprecated
    public void y(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    public boolean z() {
        return this.f11751a.f11779e.j0(true);
    }
}
