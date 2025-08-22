package com.tplink.design.toast;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import gm.l;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 .2\u00020\u0001:\u0002\u0007\rB\u0011\b\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)B{\b\u0012\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010%\u001a\u00020\u0012\u0012\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b(\u0010*B\u0011\b\u0012\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b(\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010%\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0014¨\u0006/"}, d2 = {"Lcom/tplink/design/toast/TPToast;", "", "Lkotlin/d1;", "i", "j", "e", "Landroid/content/Context;", "a", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "context", "Landroid/widget/Toast;", "b", "Lkotlin/p;", "h", "()Landroid/widget/Toast;", "toast", "", "c", "Ljava/lang/Integer;", "imageRes", "Landroid/view/animation/Animation;", "d", "Landroid/view/animation/Animation;", "imageAnimation", "contentRes", "", "f", "Ljava/lang/CharSequence;", "content", "contentColorRes", "", "Ljava/lang/Float;", "contentSize", "backgroundRes", "I", "duration", "k", "themeResId", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Ljava/lang/Integer;Landroid/view/animation/Animation;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;ILjava/lang/Integer;)V", "Lcom/tplink/design/toast/TPToast$a;", "builder", "(Lcom/tplink/design/toast/TPToast$a;)V", "l", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPToast {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final b f46872l = new b((u) null);

    /* renamed from: m  reason: collision with root package name */
    private static final int f46873m = b.p.Widget_TPDesign_Toast;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public static WeakReference<TPToast> f46874n;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f46875a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f46876b;
    @Nullable
    @DrawableRes

    /* renamed from: c  reason: collision with root package name */
    private Integer f46877c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Animation f46878d;
    @Nullable
    @StringRes

    /* renamed from: e  reason: collision with root package name */
    private Integer f46879e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f46880f;
    @Nullable
    @ColorInt

    /* renamed from: g  reason: collision with root package name */
    private Integer f46881g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Float f46882h;
    @Nullable
    @DrawableRes

    /* renamed from: i  reason: collision with root package name */
    private Integer f46883i;

    /* renamed from: j  reason: collision with root package name */
    private int f46884j;
    @StyleRes
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Integer f46885k;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b7\u00108J\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR$\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0012\u0010\u001f\"\u0004\b \u0010!R$\u0010%\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000b\u001a\u0004\b\u0019\u0010\r\"\u0004\b$\u0010\u000fR$\u0010+\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b#\u0010(\"\u0004\b)\u0010*R$\u0010.\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b-\u0010\u000fR\"\u00103\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010/\u001a\u0004\b,\u00100\"\u0004\b1\u00102R$\u00106\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b4\u0010\r\"\u0004\b5\u0010\u000f¨\u00069"}, d2 = {"Lcom/tplink/design/toast/TPToast$a;", "", "Lcom/tplink/design/toast/TPToast;", "a", "Landroid/content/Context;", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "context", "", "b", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "s", "(Ljava/lang/Integer;)V", "imageRes", "Landroid/view/animation/Animation;", "c", "Landroid/view/animation/Animation;", "i", "()Landroid/view/animation/Animation;", "r", "(Landroid/view/animation/Animation;)V", "imageAnimation", "d", "e", "o", "contentRes", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "m", "(Ljava/lang/CharSequence;)V", "content", "f", "n", "contentColorRes", "", "Ljava/lang/Float;", "()Ljava/lang/Float;", "p", "(Ljava/lang/Float;)V", "contentSize", "h", "l", "backgroundRes", "I", "()I", "q", "(I)V", "duration", "k", "t", "themeResId", "<init>", "(Landroid/content/Context;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f46886a;
        @Nullable
        @DrawableRes

        /* renamed from: b  reason: collision with root package name */
        private Integer f46887b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Animation f46888c;
        @Nullable
        @StringRes

        /* renamed from: d  reason: collision with root package name */
        private Integer f46889d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private CharSequence f46890e;
        @Nullable
        @ColorInt

        /* renamed from: f  reason: collision with root package name */
        private Integer f46891f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private Float f46892g;
        @Nullable
        @DrawableRes

        /* renamed from: h  reason: collision with root package name */
        private Integer f46893h;

        /* renamed from: i  reason: collision with root package name */
        private int f46894i;
        @StyleRes
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private Integer f46895j;

        public a(@NotNull Context context) {
            f0.p(context, "context");
            this.f46886a = context;
        }

        @NotNull
        public final TPToast a() {
            return new TPToast(this, (u) null);
        }

        @Nullable
        public final Integer b() {
            return this.f46893h;
        }

        @Nullable
        public final CharSequence c() {
            return this.f46890e;
        }

        @Nullable
        public final Integer d() {
            return this.f46891f;
        }

        @Nullable
        public final Integer e() {
            return this.f46889d;
        }

        @Nullable
        public final Float f() {
            return this.f46892g;
        }

        @NotNull
        public final Context g() {
            return this.f46886a;
        }

        public final int h() {
            return this.f46894i;
        }

        @Nullable
        public final Animation i() {
            return this.f46888c;
        }

        @Nullable
        public final Integer j() {
            return this.f46887b;
        }

        @Nullable
        public final Integer k() {
            return this.f46895j;
        }

        public final void l(@Nullable Integer num) {
            this.f46893h = num;
        }

        public final void m(@Nullable CharSequence charSequence) {
            this.f46890e = charSequence;
        }

        public final void n(@Nullable Integer num) {
            this.f46891f = num;
        }

        public final void o(@Nullable Integer num) {
            this.f46889d = num;
        }

        public final void p(@Nullable Float f10) {
            this.f46892g = f10;
        }

        public final void q(int i10) {
            this.f46894i = i10;
        }

        public final void r(@Nullable Animation animation) {
            this.f46888c = animation;
        }

        public final void s(@Nullable Integer num) {
            this.f46887b = num;
        }

        public final void t(@Nullable Integer num) {
            this.f46895j = num;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJH\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0007J-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0007J-\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0007J-\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0007J\b\u0010\u0013\u001a\u00020\nH\u0007R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/design/toast/TPToast$b;", "", "Landroid/content/Context;", "context", "", "imageRes", "Landroid/view/animation/Animation;", "imageAnimation", "Lkotlin/Function1;", "Lcom/tplink/design/toast/TPToast$a;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "block", "h", "(Landroid/content/Context;Ljava/lang/Integer;Landroid/view/animation/Animation;Lgm/l;)V", "c", "n", "f", "k", "a", "DEF_STYLE_RES", "I", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/design/toast/TPToast;", "TOAST_INSTANCE", "Ljava/lang/ref/WeakReference;", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        public static /* synthetic */ void d(b bVar, Context context, l lVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                lVar = null;
            }
            bVar.c(context, lVar);
        }

        public static /* synthetic */ void g(b bVar, Context context, l lVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                lVar = null;
            }
            bVar.f(context, lVar);
        }

        private final void h(Context context, Integer num, Animation animation, l<? super a, d1> lVar) {
            TPToast tPToast;
            TPToast tPToast2;
            TPToast tPToast3;
            WeakReference b10 = TPToast.f46874n;
            if (!(b10 == null || (tPToast3 = (TPToast) b10.get()) == null)) {
                tPToast3.e();
            }
            if (lVar == null) {
                a aVar = new a(context);
                if (aVar.j() == null) {
                    aVar.s(num);
                }
                aVar.r(animation);
                tPToast = aVar.a();
            } else {
                a aVar2 = new a(context);
                lVar.invoke(aVar2);
                if (aVar2.j() == null) {
                    aVar2.s(num);
                }
                aVar2.r(animation);
                tPToast = aVar2.a();
            }
            TPToast.f46874n = new WeakReference(tPToast);
            WeakReference b11 = TPToast.f46874n;
            if (b11 != null && (tPToast2 = (TPToast) b11.get()) != null) {
                tPToast2.j();
            }
        }

        static /* synthetic */ void i(b bVar, Context context, Integer num, Animation animation, l lVar, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                lVar = null;
            }
            bVar.h(context, num, animation, lVar);
        }

        public static /* synthetic */ void l(b bVar, Context context, l lVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                lVar = null;
            }
            bVar.k(context, lVar);
        }

        public static /* synthetic */ void o(b bVar, Context context, l lVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                lVar = null;
            }
            bVar.n(context, lVar);
        }

        @JvmStatic
        public final void a() {
            TPToast tPToast;
            WeakReference b10 = TPToast.f46874n;
            if (b10 != null && (tPToast = (TPToast) b10.get()) != null) {
                tPToast.e();
            }
        }

        @JvmStatic
        @JvmOverloads
        public final void b(@NotNull Context context) {
            f0.p(context, "context");
            d(this, context, (l) null, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void c(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
            f0.p(context, "context");
            h(context, (Integer) null, (Animation) null, lVar);
        }

        @JvmStatic
        @JvmOverloads
        public final void e(@NotNull Context context) {
            f0.p(context, "context");
            g(this, context, (l) null, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void f(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
            f0.p(context, "context");
            h(context, Integer.valueOf(b.g.tpds_ic_toast_fail), (Animation) null, lVar);
        }

        @JvmStatic
        @JvmOverloads
        public final void j(@NotNull Context context) {
            f0.p(context, "context");
            l(this, context, (l) null, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void k(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
            f0.p(context, "context");
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setRepeatMode(1);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            h(context, Integer.valueOf(b.m.tpds_ic_toast_loading), rotateAnimation, lVar);
        }

        @JvmStatic
        @JvmOverloads
        public final void m(@NotNull Context context) {
            f0.p(context, "context");
            o(this, context, (l) null, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void n(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
            f0.p(context, "context");
            h(context, Integer.valueOf(b.g.tpds_ic_toast_success), (Animation) null, lVar);
        }
    }

    private TPToast(Context context) {
        this.f46875a = context;
        this.f46876b = r.a(new TPToast$toast$2(this));
    }

    private TPToast(Context context, @DrawableRes Integer num, Animation animation, @StringRes Integer num2, CharSequence charSequence, @ColorInt Integer num3, Float f10, @DrawableRes Integer num4, int i10, @StyleRes Integer num5) {
        this(context);
        this.f46877c = num;
        this.f46878d = animation;
        this.f46879e = num2;
        this.f46880f = charSequence;
        this.f46881g = num3;
        this.f46882h = f10;
        this.f46883i = num4;
        this.f46884j = i10;
        this.f46885k = num5;
        i();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    /* synthetic */ TPToast(android.content.Context r11, java.lang.Integer r12, android.view.animation.Animation r13, java.lang.Integer r14, java.lang.CharSequence r15, java.lang.Integer r16, java.lang.Float r17, java.lang.Integer r18, int r19, java.lang.Integer r20, int r21, kotlin.jvm.internal.u r22) {
        /*
            r10 = this;
            r0 = r21
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r13
        L_0x0011:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r14
        L_0x0018:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r15
        L_0x001f:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0027
        L_0x0025:
            r6 = r16
        L_0x0027:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x002d
            r7 = r2
            goto L_0x002f
        L_0x002d:
            r7 = r17
        L_0x002f:
            r8 = r0 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x0035
            r8 = r2
            goto L_0x0037
        L_0x0035:
            r8 = r18
        L_0x0037:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x003d
            r9 = 0
            goto L_0x003f
        L_0x003d:
            r9 = r19
        L_0x003f:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            r2 = r20
        L_0x0046:
            r12 = r10
            r13 = r11
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.toast.TPToast.<init>(android.content.Context, java.lang.Integer, android.view.animation.Animation, java.lang.Integer, java.lang.CharSequence, java.lang.Integer, java.lang.Float, java.lang.Integer, int, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    private TPToast(a aVar) {
        this(aVar.g(), aVar.j(), aVar.i(), aVar.e(), aVar.c(), aVar.d(), aVar.f(), aVar.b(), aVar.h(), aVar.k());
    }

    public /* synthetic */ TPToast(a aVar, u uVar) {
        this(aVar);
    }

    /* access modifiers changed from: private */
    public final void e() {
        h().cancel();
        Animation animation = this.f46878d;
        if (animation != null) {
            animation.cancel();
        }
    }

    @JvmStatic
    public static final void f() {
        f46872l.a();
    }

    private final Toast h() {
        return (Toast) this.f46876b.getValue();
    }

    private final void i() {
        int i10;
        View inflate = View.inflate(this.f46875a, b.k.tpds_toast_view, (ViewGroup) null);
        View findViewById = inflate.findViewById(b.h.text);
        f0.o(findViewById, "view.findViewById(R.id.text)");
        TextView textView = (TextView) findViewById;
        View findViewById2 = inflate.findViewById(b.h.image);
        f0.o(findViewById2, "view.findViewById(R.id.image)");
        ImageView imageView = (ImageView) findViewById2;
        View findViewById3 = inflate.findViewById(b.h.content_cl);
        f0.o(findViewById3, "view.findViewById(R.id.content_cl)");
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById3;
        constraintLayout.setMinWidth(inflate.getContext().getResources().getDimensionPixelOffset(b.f.tpds_toast_min_width));
        constraintLayout.setMinHeight(inflate.getContext().getResources().getDimensionPixelOffset(b.f.tpds_toast_min_height));
        TypedValue typedValue = new TypedValue();
        boolean z10 = true;
        if (this.f46885k == null) {
            this.f46875a.getTheme().resolveAttribute(b.c.toastStyle, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 == 0) {
                i11 = f46873m;
            }
            this.f46885k = Integer.valueOf(i11);
        }
        Integer num = this.f46885k;
        if (num != null) {
            TypedArray obtainStyledAttributes = this.f46875a.obtainStyledAttributes(num.intValue(), b.q.TPToast);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…(it, R.styleable.TPToast)");
            if (this.f46877c == null) {
                this.f46877c = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPToast_android_src, -1));
            }
            if (this.f46881g == null) {
                this.f46881g = Integer.valueOf(obtainStyledAttributes.getColor(b.q.TPToast_android_textColor, -1));
            }
            i10 = obtainStyledAttributes.getResourceId(b.q.TPToast_android_textAppearance, -1);
            obtainStyledAttributes.recycle();
        } else {
            i10 = -1;
        }
        Integer num2 = this.f46883i;
        if (num2 != null) {
            inflate.setBackgroundResource(num2.intValue());
        }
        if (i10 != -1) {
            TextViewCompat.E(textView, i10);
        }
        Integer num3 = this.f46881g;
        if (num3 != null) {
            textView.setTextColor(num3.intValue());
        }
        Float f10 = this.f46882h;
        if (f10 != null) {
            textView.setTextSize(f10.floatValue());
        }
        Integer num4 = this.f46879e;
        if (num4 != null) {
            f0.m(num4);
            textView.setText(num4.intValue());
        } else {
            CharSequence charSequence = this.f46880f;
            if (charSequence != null) {
                textView.setText(charSequence);
            }
        }
        CharSequence text = textView.getText();
        if (!(text == null || text.length() == 0)) {
            z10 = false;
        }
        int i12 = 8;
        textView.setVisibility(z10 ? 8 : 0);
        Integer num5 = this.f46877c;
        if (num5 != null) {
            imageView.setImageResource(num5.intValue());
        }
        Animation animation = this.f46878d;
        if (animation != null) {
            imageView.setAnimation(animation);
        }
        if (this.f46877c != null) {
            i12 = 0;
        }
        imageView.setVisibility(i12);
        h().setView(inflate);
        h().setDuration(this.f46884j);
        h().setGravity(17, 0, 0);
    }

    /* access modifiers changed from: private */
    public final void j() {
        Animation animation = this.f46878d;
        if (animation != null) {
            animation.reset();
        }
        Animation animation2 = this.f46878d;
        if (animation2 != null) {
            animation2.start();
        }
        h().show();
    }

    @JvmStatic
    @JvmOverloads
    public static final void k(@NotNull Context context) {
        f46872l.b(context);
    }

    @JvmStatic
    @JvmOverloads
    public static final void l(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
        f46872l.c(context, lVar);
    }

    @JvmStatic
    @JvmOverloads
    public static final void m(@NotNull Context context) {
        f46872l.e(context);
    }

    @JvmStatic
    @JvmOverloads
    public static final void n(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
        f46872l.f(context, lVar);
    }

    @JvmStatic
    @JvmOverloads
    public static final void o(@NotNull Context context) {
        f46872l.j(context);
    }

    @JvmStatic
    @JvmOverloads
    public static final void p(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
        f46872l.k(context, lVar);
    }

    @JvmStatic
    @JvmOverloads
    public static final void q(@NotNull Context context) {
        f46872l.m(context);
    }

    @JvmStatic
    @JvmOverloads
    public static final void r(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
        f46872l.n(context, lVar);
    }

    @NotNull
    public final Context g() {
        return this.f46875a;
    }
}
