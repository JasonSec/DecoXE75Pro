package androidx.core.view.accessibility;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.List;

public class l0 {

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityRecord f9760a;

    @RequiresApi(15)
    static class a {
        private a() {
        }

        @DoNotInline
        static int a(AccessibilityRecord accessibilityRecord) {
            return accessibilityRecord.getMaxScrollX();
        }

        @DoNotInline
        static int b(AccessibilityRecord accessibilityRecord) {
            return accessibilityRecord.getMaxScrollY();
        }

        @DoNotInline
        static void c(AccessibilityRecord accessibilityRecord, int i10) {
            accessibilityRecord.setMaxScrollX(i10);
        }

        @DoNotInline
        static void d(AccessibilityRecord accessibilityRecord, int i10) {
            accessibilityRecord.setMaxScrollY(i10);
        }
    }

    @RequiresApi(16)
    static class b {
        private b() {
        }

        @DoNotInline
        static void a(AccessibilityRecord accessibilityRecord, View view, int i10) {
            accessibilityRecord.setSource(view, i10);
        }
    }

    @Deprecated
    public l0(Object obj) {
        this.f9760a = (AccessibilityRecord) obj;
    }

    @Deprecated
    public static l0 A(l0 l0Var) {
        return new l0(AccessibilityRecord.obtain(l0Var.f9760a));
    }

    public static void N(@NonNull AccessibilityRecord accessibilityRecord, int i10) {
        a.c(accessibilityRecord, i10);
    }

    public static void P(@NonNull AccessibilityRecord accessibilityRecord, int i10) {
        a.d(accessibilityRecord, i10);
    }

    public static void Y(@NonNull AccessibilityRecord accessibilityRecord, @Nullable View view, int i10) {
        b.a(accessibilityRecord, view, i10);
    }

    public static int j(@NonNull AccessibilityRecord accessibilityRecord) {
        return a.a(accessibilityRecord);
    }

    public static int l(@NonNull AccessibilityRecord accessibilityRecord) {
        return a.b(accessibilityRecord);
    }

    @Deprecated
    public static l0 z() {
        return new l0(AccessibilityRecord.obtain());
    }

    @Deprecated
    public void B() {
        this.f9760a.recycle();
    }

    @Deprecated
    public void C(int i10) {
        this.f9760a.setAddedCount(i10);
    }

    @Deprecated
    public void D(CharSequence charSequence) {
        this.f9760a.setBeforeText(charSequence);
    }

    @Deprecated
    public void E(boolean z10) {
        this.f9760a.setChecked(z10);
    }

    @Deprecated
    public void F(CharSequence charSequence) {
        this.f9760a.setClassName(charSequence);
    }

    @Deprecated
    public void G(CharSequence charSequence) {
        this.f9760a.setContentDescription(charSequence);
    }

    @Deprecated
    public void H(int i10) {
        this.f9760a.setCurrentItemIndex(i10);
    }

    @Deprecated
    public void I(boolean z10) {
        this.f9760a.setEnabled(z10);
    }

    @Deprecated
    public void J(int i10) {
        this.f9760a.setFromIndex(i10);
    }

    @Deprecated
    public void K(boolean z10) {
        this.f9760a.setFullScreen(z10);
    }

    @Deprecated
    public void L(int i10) {
        this.f9760a.setItemCount(i10);
    }

    @Deprecated
    public void M(int i10) {
        N(this.f9760a, i10);
    }

    @Deprecated
    public void O(int i10) {
        P(this.f9760a, i10);
    }

    @Deprecated
    public void Q(Parcelable parcelable) {
        this.f9760a.setParcelableData(parcelable);
    }

    @Deprecated
    public void R(boolean z10) {
        this.f9760a.setPassword(z10);
    }

    @Deprecated
    public void S(int i10) {
        this.f9760a.setRemovedCount(i10);
    }

    @Deprecated
    public void T(int i10) {
        this.f9760a.setScrollX(i10);
    }

    @Deprecated
    public void U(int i10) {
        this.f9760a.setScrollY(i10);
    }

    @Deprecated
    public void V(boolean z10) {
        this.f9760a.setScrollable(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public void W(View view) {
        this.f9760a.setSource(view);
    }

    @Deprecated
    public void X(View view, int i10) {
        Y(this.f9760a, view, i10);
    }

    @Deprecated
    public void Z(int i10) {
        this.f9760a.setToIndex(i10);
    }

    @Deprecated
    public int a() {
        return this.f9760a.getAddedCount();
    }

    @Deprecated
    public CharSequence b() {
        return this.f9760a.getBeforeText();
    }

    @Deprecated
    public CharSequence c() {
        return this.f9760a.getClassName();
    }

    @Deprecated
    public CharSequence d() {
        return this.f9760a.getContentDescription();
    }

    @Deprecated
    public int e() {
        return this.f9760a.getCurrentItemIndex();
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        AccessibilityRecord accessibilityRecord = this.f9760a;
        AccessibilityRecord accessibilityRecord2 = ((l0) obj).f9760a;
        return accessibilityRecord == null ? accessibilityRecord2 == null : accessibilityRecord.equals(accessibilityRecord2);
    }

    @Deprecated
    public int f() {
        return this.f9760a.getFromIndex();
    }

    @Deprecated
    public Object g() {
        return this.f9760a;
    }

    @Deprecated
    public int h() {
        return this.f9760a.getItemCount();
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f9760a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public int i() {
        return j(this.f9760a);
    }

    @Deprecated
    public int k() {
        return l(this.f9760a);
    }

    @Deprecated
    public Parcelable m() {
        return this.f9760a.getParcelableData();
    }

    @Deprecated
    public int n() {
        return this.f9760a.getRemovedCount();
    }

    @Deprecated
    public int o() {
        return this.f9760a.getScrollX();
    }

    @Deprecated
    public int p() {
        return this.f9760a.getScrollY();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public f0 q() {
        return f0.d2(this.f9760a.getSource());
    }

    @Deprecated
    public List<CharSequence> r() {
        return this.f9760a.getText();
    }

    @Deprecated
    public int s() {
        return this.f9760a.getToIndex();
    }

    @Deprecated
    public int t() {
        return this.f9760a.getWindowId();
    }

    @Deprecated
    public boolean u() {
        return this.f9760a.isChecked();
    }

    @Deprecated
    public boolean v() {
        return this.f9760a.isEnabled();
    }

    @Deprecated
    public boolean w() {
        return this.f9760a.isFullScreen();
    }

    @Deprecated
    public boolean x() {
        return this.f9760a.isPassword();
    }

    @Deprecated
    public boolean y() {
        return this.f9760a.isScrollable();
    }
}
