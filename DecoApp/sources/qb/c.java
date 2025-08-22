package qb;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002J\u001c\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002J\u001e\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00062\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002R\u0014\u0010\u000e\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lqb/c;", "", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Lkotlin/d1;", "c", "Landroid/os/Bundle;", "outState", "g", "savedInstanceState", "e", "", "b", "Ljava/lang/String;", "SAVED_STATE", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f51834a = new c();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f51835b = "saved_behavior_state";

    private c() {
    }

    /* access modifiers changed from: private */
    public static final void d(BottomSheetBehavior bottomSheetBehavior) {
        f0.p(bottomSheetBehavior, "$behavior");
        bottomSheetBehavior.b(5);
    }

    /* access modifiers changed from: private */
    public static final void f(Bundle bundle, BottomSheetBehavior bottomSheetBehavior) {
        int i10 = bundle.getInt(f51835b);
        if (i10 == 3 && bottomSheetBehavior != null) {
            bottomSheetBehavior.b(i10);
        }
    }

    public final void c(@NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        f0.p(bottomSheetBehavior, "behavior");
        new Handler(Looper.getMainLooper()).postDelayed(new a(bottomSheetBehavior), 300);
    }

    public final void e(@Nullable Bundle bundle, @Nullable BottomSheetBehavior<?> bottomSheetBehavior) {
        if (bundle != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new b(bundle, bottomSheetBehavior), 300);
        }
    }

    public final void g(@Nullable Bundle bundle, @NotNull BottomSheetBehavior<?> bottomSheetBehavior) {
        f0.p(bottomSheetBehavior, "behavior");
        if (bundle != null) {
            bundle.putInt(f51835b, bottomSheetBehavior.getState());
        }
    }
}
