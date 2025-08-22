package z3;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b4.e;
import b4.g;
import b4.h;
import b4.j;
import com.scwang.smart.refresh.layout.constant.RefreshState;

public interface f {
    f A(@FloatRange(from = 0.0d, to = 1.0d) float f10);

    f B(boolean z10);

    f C(@IdRes int i10);

    f D(int i10);

    f E(@ColorRes int... iArr);

    f F(int i10);

    boolean G();

    f H(boolean z10);

    f I(boolean z10);

    f J(boolean z10);

    f K(boolean z10);

    f L(boolean z10);

    f M(boolean z10);

    f N(float f10);

    f O(int i10, boolean z10, Boolean bool);

    f P(g gVar);

    boolean Q();

    f R(boolean z10);

    f S(boolean z10);

    f T(e eVar);

    f U(boolean z10);

    boolean V(int i10);

    f W(boolean z10);

    f X();

    f Y(@NonNull c cVar);

    f Z(@IdRes int i10);

    f a(boolean z10);

    f a0(h hVar);

    f b(boolean z10);

    f b0();

    f c(j jVar);

    f c0(boolean z10);

    boolean d();

    f d0(int i10);

    f e(@NonNull d dVar, int i10, int i11);

    f e0(@FloatRange(from = 1.0d, to = 10.0d) float f10);

    f f(boolean z10);

    boolean f0(int i10, int i11, float f10, boolean z10);

    f g(@NonNull View view);

    boolean g0();

    @NonNull
    ViewGroup getLayout();

    @Nullable
    c getRefreshFooter();

    @Nullable
    d getRefreshHeader();

    @NonNull
    RefreshState getState();

    f h(@NonNull d dVar);

    f h0(int i10);

    f i(@FloatRange(from = 0.0d, to = 1.0d) float f10);

    f i0(int i10);

    boolean j(int i10);

    f j0(@NonNull View view, int i10, int i11);

    f k(boolean z10);

    f k0();

    f l(float f10);

    f l0(b4.f fVar);

    f m(@IdRes int i10);

    f m0(@FloatRange(from = 1.0d, to = 10.0d) float f10);

    f n(boolean z10);

    boolean n0();

    f o(int i10);

    f p();

    f p0(boolean z10);

    boolean q();

    f s(boolean z10);

    f s0();

    f setPrimaryColors(@ColorInt int... iArr);

    f t0(int i10, boolean z10, boolean z11);

    f u0(@NonNull Interpolator interpolator);

    f v(@NonNull c cVar, int i10, int i11);

    f v0(boolean z10);

    f w();

    f w0(@FloatRange(from = 0.0d, to = 1.0d) float f10);

    boolean x(int i10, int i11, float f10, boolean z10);

    f x0(int i10);

    f y(float f10);

    f y0(@IdRes int i10);

    f z(float f10);
}
