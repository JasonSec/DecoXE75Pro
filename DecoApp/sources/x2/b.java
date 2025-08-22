package x2;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.annotation.ArrayRes;
import androidx.annotation.AttrRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.c;
import androidx.appcompat.view.d;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.n;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import v2.a;

public class b extends c.a {
    @AttrRes

    /* renamed from: e  reason: collision with root package name */
    private static final int f35207e = a.c.alertDialogStyle;
    @StyleRes

    /* renamed from: f  reason: collision with root package name */
    private static final int f35208f = a.n.MaterialAlertDialog_MaterialComponents;
    @AttrRes

    /* renamed from: g  reason: collision with root package name */
    private static final int f35209g = a.c.materialAlertDialogTheme;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Drawable f35210c;
    @NonNull
    @Dimension

    /* renamed from: d  reason: collision with root package name */
    private final Rect f35211d;

    public b(@NonNull Context context) {
        this(context, 0);
    }

    public b(@NonNull Context context, int i10) {
        super(P(context), S(context, i10));
        Context b10 = b();
        Resources.Theme theme = b10.getTheme();
        int i11 = f35207e;
        int i12 = f35208f;
        this.f35211d = c.a(b10, i11, i12);
        int c10 = n.c(b10, a.c.colorSurface, getClass().getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(b10, (AttributeSet) null, i11, i12);
        materialShapeDrawable.Z(b10);
        materialShapeDrawable.o0(ColorStateList.valueOf(c10));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(16844145, typedValue, true);
            float dimension = typedValue.getDimension(b().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                materialShapeDrawable.k0(dimension);
            }
        }
        this.f35210c = materialShapeDrawable;
    }

    private static Context P(@NonNull Context context) {
        int R = R(context);
        Context c10 = d3.a.c(context, (AttributeSet) null, f35207e, f35208f);
        return R == 0 ? c10 : new d(c10, R);
    }

    private static int R(@NonNull Context context) {
        TypedValue a10 = com.google.android.material.resources.b.a(context, f35209g);
        if (a10 == null) {
            return 0;
        }
        return a10.data;
    }

    private static int S(@NonNull Context context, int i10) {
        return i10 == 0 ? R(context) : i10;
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: A0 */
    public b G(@Nullable Cursor cursor, int i10, @NonNull String str, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.G(cursor, i10, str, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: B0 */
    public b H(@Nullable ListAdapter listAdapter, int i10, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.H(listAdapter, i10, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: C0 */
    public b I(@Nullable CharSequence[] charSequenceArr, int i10, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.I(charSequenceArr, i10, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: D0 */
    public b J(@StringRes int i10) {
        return (b) super.J(i10);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: E0 */
    public b K(@Nullable CharSequence charSequence) {
        return (b) super.K(charSequence);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: F0 */
    public b L(int i10) {
        return (b) super.L(i10);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: G0 */
    public b M(@Nullable View view) {
        return (b) super.M(view);
    }

    @Nullable
    public Drawable Q() {
        return this.f35210c;
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: T */
    public b c(@Nullable ListAdapter listAdapter, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.c(listAdapter, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    public b U(@Nullable Drawable drawable) {
        this.f35210c = drawable;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public b V(@Px int i10) {
        this.f35211d.bottom = i10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public b W(@Px int i10) {
        if (b().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.f35211d.left = i10;
        } else {
            this.f35211d.right = i10;
        }
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public b X(@Px int i10) {
        if (b().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.f35211d.right = i10;
        } else {
            this.f35211d.left = i10;
        }
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public b Y(@Px int i10) {
        this.f35211d.top = i10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: Z */
    public b d(boolean z10) {
        return (b) super.d(z10);
    }

    @NonNull
    public c a() {
        c a10 = super.a();
        Window window = a10.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f35210c;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).n0(ViewCompat.R(decorView));
        }
        window.setBackgroundDrawable(c.b(this.f35210c, this.f35211d));
        decorView.setOnTouchListener(new a(a10, this.f35211d));
        return a10;
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: a0 */
    public b e(@Nullable Cursor cursor, @Nullable DialogInterface.OnClickListener onClickListener, @NonNull String str) {
        return (b) super.e(cursor, onClickListener, str);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: b0 */
    public b f(@Nullable View view) {
        return (b) super.f(view);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: c0 */
    public b g(@DrawableRes int i10) {
        return (b) super.g(i10);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: d0 */
    public b h(@Nullable Drawable drawable) {
        return (b) super.h(drawable);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: e0 */
    public b i(@AttrRes int i10) {
        return (b) super.i(i10);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: f0 */
    public b k(@ArrayRes int i10, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.k(i10, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: g0 */
    public b l(@Nullable CharSequence[] charSequenceArr, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.l(charSequenceArr, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: h0 */
    public b m(@StringRes int i10) {
        return (b) super.m(i10);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: i0 */
    public b n(@Nullable CharSequence charSequence) {
        return (b) super.n(charSequence);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: j0 */
    public b o(@ArrayRes int i10, @Nullable boolean[] zArr, @Nullable DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (b) super.o(i10, zArr, onMultiChoiceClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: k0 */
    public b p(@Nullable Cursor cursor, @NonNull String str, @NonNull String str2, @Nullable DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (b) super.p(cursor, str, str2, onMultiChoiceClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: l0 */
    public b q(@Nullable CharSequence[] charSequenceArr, @Nullable boolean[] zArr, @Nullable DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (b) super.q(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: m0 */
    public b r(@StringRes int i10, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.r(i10, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: n0 */
    public b s(@Nullable CharSequence charSequence, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.s(charSequence, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: o0 */
    public b t(@Nullable Drawable drawable) {
        return (b) super.t(drawable);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: p0 */
    public b u(@StringRes int i10, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.u(i10, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: q0 */
    public b v(@Nullable CharSequence charSequence, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.v(charSequence, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: r0 */
    public b w(@Nullable Drawable drawable) {
        return (b) super.w(drawable);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: s0 */
    public b x(@Nullable DialogInterface.OnCancelListener onCancelListener) {
        return (b) super.x(onCancelListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: t0 */
    public b y(@Nullable DialogInterface.OnDismissListener onDismissListener) {
        return (b) super.y(onDismissListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: u0 */
    public b z(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        return (b) super.z(onItemSelectedListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: v0 */
    public b A(@Nullable DialogInterface.OnKeyListener onKeyListener) {
        return (b) super.A(onKeyListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: w0 */
    public b B(@StringRes int i10, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.B(i10, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: x0 */
    public b C(@Nullable CharSequence charSequence, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.C(charSequence, onClickListener);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: y0 */
    public b D(@Nullable Drawable drawable) {
        return (b) super.D(drawable);
    }

    @NonNull
    @CanIgnoreReturnValue
    /* renamed from: z0 */
    public b F(@ArrayRes int i10, int i11, @Nullable DialogInterface.OnClickListener onClickListener) {
        return (b) super.F(i10, i11, onClickListener);
    }
}
