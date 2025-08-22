package com.tplink.design.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.extentions.f;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import pb.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/design/dialog/b;", "", "<init>", "()V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46261a = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public static c f46262b = null;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final Handler f46263c = new Handler(Looper.getMainLooper());

    /* renamed from: d  reason: collision with root package name */
    private static final float f46264d = 360.0f;

    /* renamed from: e  reason: collision with root package name */
    private static final float f46265e = 0.5f;

    /* renamed from: f  reason: collision with root package name */
    private static final float f46266f = 0.5f;

    /* renamed from: g  reason: collision with root package name */
    private static final long f46267g = 1000;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b0\u00101JG\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000b2\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000b2\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001dJ=\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J9\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b!\u0010\u0011J=\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\"\u0010 J\b\u0010#\u001a\u00020\u0012H\u0007R\u0014\u0010%\u001a\u00020$8\u0002XT¢\u0006\u0006\n\u0004\b%\u0010\u0013R\u0014\u0010'\u001a\u00020&8\u0002XT¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020&8\u0002XT¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010*\u001a\u00020&8\u0002XT¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/tplink/design/dialog/b$a;", "", "Landroid/content/Context;", "context", "", "contentRes", "", "content", "imageRes", "Landroid/view/animation/Animation;", "imageAnimation", "Landroidx/appcompat/app/c;", "j", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;Landroid/view/animation/Animation;)Landroidx/appcompat/app/c;", "Lorg/libpag/PAGFile;", "pagFile", "k", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/CharSequence;Lorg/libpag/PAGFile;)Landroidx/appcompat/app/c;", "Lkotlin/d1;", "J", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;Landroid/view/animation/Animation;)V", "K", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/CharSequence;Lorg/libpag/PAGFile;)V", "dialog", "e", "(Landroidx/appcompat/app/c;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;Landroid/view/animation/Animation;)V", "f", "(Landroidx/appcompat/app/c;Ljava/lang/Integer;Ljava/lang/CharSequence;Lorg/libpag/PAGFile;)V", "H", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroidx/appcompat/app/c;", "u", "z", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;)Landroidx/appcompat/app/c;", "B", "q", "d", "", "ANIMATION_DURATION", "", "PIVOT_X_VALUE", "F", "PIVOT_Y_VALUE", "TO_DEGREES", "alertDialog", "Landroidx/appcompat/app/c;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/design/dialog/b$a$a", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.tplink.design.dialog.b$a$a  reason: collision with other inner class name */
        public static final class C0409a implements com.tplink.design.extentions.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Integer f46268a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ CharSequence f46269b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Integer f46270c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ Animation f46271d;

            C0409a(Integer num, CharSequence charSequence, Integer num2, Animation animation) {
                this.f46268a = num;
                this.f46269b = charSequence;
                this.f46270c = num2;
                this.f46271d = animation;
            }

            public void a(@NotNull c cVar) {
                f0.p(cVar, "dialog");
                b.f46261a.e(cVar, this.f46268a, this.f46269b, this.f46270c, this.f46271d);
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/design/dialog/b$a$b", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.tplink.design.dialog.b$a$b  reason: collision with other inner class name */
        public static final class C0410b implements com.tplink.design.extentions.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Integer f46272a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ CharSequence f46273b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ PAGFile f46274c;

            C0410b(Integer num, CharSequence charSequence, PAGFile pAGFile) {
                this.f46272a = num;
                this.f46273b = charSequence;
                this.f46274c = pAGFile;
            }

            public void a(@NotNull c cVar) {
                f0.p(cVar, "dialog");
                b.f46261a.f(cVar, this.f46272a, this.f46273b, this.f46274c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ c A(a aVar, Context context, Integer num, CharSequence charSequence, Integer num2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            if ((i10 & 8) != 0) {
                num2 = Integer.valueOf(b.m.tpds_ic_toast_loading);
            }
            return aVar.z(context, num, charSequence, num2);
        }

        public static /* synthetic */ c E(a aVar, Context context, Integer num, CharSequence charSequence, PAGFile pAGFile, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            return aVar.B(context, num, charSequence, pAGFile);
        }

        public static /* synthetic */ c I(a aVar, Context context, Integer num, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            return aVar.H(context, num, charSequence);
        }

        private final void J(Context context, @StringRes Integer num, CharSequence charSequence, @DrawableRes Integer num2, Animation animation) {
            x2.b Z = new x2.b(context, b.p.ThemeOverlay_TPDesign_Dialog_Transparent).L(b.k.tpds_toast_view).d(false);
            f0.o(Z, "MaterialAlertDialogBuild…    .setCancelable(false)");
            b.f46262b = f.o(Z, new C0409a(num, charSequence, num2, animation));
        }

        private final void K(Context context, @StringRes Integer num, CharSequence charSequence, PAGFile pAGFile) {
            x2.b Z = new x2.b(context, b.p.ThemeOverlay_TPDesign_Dialog_Transparent).L(b.k.tpds_toast_view).d(false);
            f0.o(Z, "MaterialAlertDialogBuild…    .setCancelable(false)");
            b.f46262b = f.o(Z, new C0410b(num, charSequence, pAGFile));
        }

        static /* synthetic */ void L(a aVar, Context context, Integer num, CharSequence charSequence, Integer num2, Animation animation, int i10, Object obj) {
            aVar.J(context, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : charSequence, num2, animation);
        }

        static /* synthetic */ void M(a aVar, Context context, Integer num, CharSequence charSequence, PAGFile pAGFile, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            aVar.K(context, num, charSequence, pAGFile);
        }

        /* access modifiers changed from: private */
        public final void e(c cVar, @StringRes Integer num, CharSequence charSequence, @DrawableRes Integer num2, Animation animation) {
            TextView textView = (TextView) cVar.findViewById(b.h.text);
            ImageView imageView = (ImageView) cVar.findViewById(b.h.image);
            PAGView pAGView = (PAGView) cVar.findViewById(b.h.loading_pag);
            ConstraintLayout constraintLayout = (ConstraintLayout) cVar.findViewById(b.h.content_cl);
            if (constraintLayout != null) {
                constraintLayout.setMinWidth(cVar.getContext().getResources().getDimensionPixelOffset(b.f.tpds_toast_min_width));
            }
            if (constraintLayout != null) {
                constraintLayout.setMinHeight(cVar.getContext().getResources().getDimensionPixelOffset(b.f.tpds_toast_min_height));
            }
            int i10 = 8;
            boolean z10 = false;
            if (imageView != null) {
                imageView.setVisibility(num2 != null ? 0 : 8);
            }
            if (pAGView != null) {
                pAGView.setVisibility(8);
            }
            if (imageView != null) {
                imageView.clearAnimation();
            }
            CharSequence charSequence2 = null;
            CharSequence text = textView != null ? textView.getText() : null;
            if (textView != null) {
                if (num != null) {
                    textView.setText(num.intValue());
                } else if (charSequence != null) {
                    textView.setText(charSequence);
                }
                Context context = cVar.getContext();
                f0.o(context, "dialog.context");
                if (g.q(context)) {
                    if (!(text == null || text.length() == 0) && !f0.g(text, textView.getText())) {
                        textView.announceForAccessibility(textView.getText());
                    }
                }
                CharSequence text2 = textView.getText();
                if (!(text2 == null || text2.length() == 0)) {
                    i10 = 0;
                }
                textView.setVisibility(i10);
            }
            if (imageView != null) {
                if (num2 != null) {
                    imageView.setImageResource(num2.intValue());
                }
                if (animation != null) {
                    imageView.startAnimation(animation);
                }
            }
            if (textView != null) {
                charSequence2 = textView.getText();
            }
            if (charSequence2 == null || charSequence2.length() == 0) {
                z10 = true;
            }
            if (!(!z10 || animation == null || imageView == null)) {
                imageView.setContentDescription(cVar.getContext().getString(b.o.tpds_common_loading));
            }
            if (animation == null) {
                b.f46263c.postDelayed(new a(), 2000);
            }
        }

        /* access modifiers changed from: private */
        public final void f(c cVar, @StringRes Integer num, CharSequence charSequence, PAGFile pAGFile) {
            TextView textView = (TextView) cVar.findViewById(b.h.text);
            ImageView imageView = (ImageView) cVar.findViewById(b.h.image);
            ConstraintLayout constraintLayout = (ConstraintLayout) cVar.findViewById(b.h.content_cl);
            if (constraintLayout != null) {
                constraintLayout.setMinWidth(cVar.getContext().getResources().getDimensionPixelOffset(b.f.tpds_toast_loading_min_width_pag));
            }
            if (constraintLayout != null) {
                constraintLayout.setMinHeight(cVar.getContext().getResources().getDimensionPixelOffset(b.f.tpds_toast_loading_min_height_pag));
            }
            if (textView != null) {
                if (num != null) {
                    textView.setText(num.intValue());
                } else if (charSequence != null) {
                    textView.setText(charSequence);
                }
                CharSequence text = textView.getText();
                textView.setVisibility(text == null || text.length() == 0 ? 8 : 0);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (imageView != null) {
                imageView.setImageResource(0);
            }
            PAGView pAGView = (PAGView) cVar.findViewById(b.h.loading_pag);
            d1 d1Var = null;
            if (pAGFile != null) {
                if (pAGView != null) {
                    pAGView.setVisibility(0);
                }
                if (pAGView != null) {
                    xb.a.f52693a.c(pAGFile, pAGView);
                    d1Var = d1.f92397a;
                }
            }
            if (d1Var == null) {
                if (pAGView != null) {
                    pAGView.setVisibility(8);
                }
                b.f46261a.d();
            }
        }

        static /* synthetic */ void g(a aVar, c cVar, Integer num, CharSequence charSequence, Integer num2, Animation animation, int i10, Object obj) {
            aVar.e(cVar, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : charSequence, num2, animation);
        }

        static /* synthetic */ void h(a aVar, c cVar, Integer num, CharSequence charSequence, PAGFile pAGFile, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            aVar.f(cVar, num, charSequence, pAGFile);
        }

        /* access modifiers changed from: private */
        public static final void i() {
            b.f46261a.d();
        }

        private final c j(Context context, @StringRes Integer num, CharSequence charSequence, @DrawableRes Integer num2, Animation animation) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isDestroyed() || activity.isFinishing()) {
                    d();
                    return null;
                }
            }
            if (b.f46262b != null) {
                c a10 = b.f46262b;
                f0.m(a10);
                if (a10.isShowing()) {
                    c a11 = b.f46262b;
                    f0.m(a11);
                    e(a11, num, charSequence, num2, animation);
                    return b.f46262b;
                }
            }
            d();
            J(context, num, charSequence, num2, animation);
            return b.f46262b;
        }

        private final c k(Context context, @StringRes Integer num, CharSequence charSequence, PAGFile pAGFile) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isDestroyed() || activity.isFinishing()) {
                    d();
                    return null;
                }
            }
            if (b.f46262b != null) {
                c a10 = b.f46262b;
                f0.m(a10);
                if (a10.isShowing()) {
                    c a11 = b.f46262b;
                    f0.m(a11);
                    f(a11, num, charSequence, pAGFile);
                    return b.f46262b;
                }
            }
            d();
            K(context, num, charSequence, pAGFile);
            return b.f46262b;
        }

        static /* synthetic */ c l(a aVar, Context context, Integer num, CharSequence charSequence, Integer num2, Animation animation, int i10, Object obj) {
            return aVar.j(context, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : charSequence, num2, animation);
        }

        static /* synthetic */ c m(a aVar, Context context, Integer num, CharSequence charSequence, PAGFile pAGFile, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            return aVar.k(context, num, charSequence, pAGFile);
        }

        public static /* synthetic */ c r(a aVar, Context context, Integer num, CharSequence charSequence, Integer num2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            if ((i10 & 8) != 0) {
                num2 = Integer.valueOf(b.g.tpds_ic_toast_success);
            }
            return aVar.q(context, num, charSequence, num2);
        }

        public static /* synthetic */ c v(a aVar, Context context, Integer num, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            if ((i10 & 4) != 0) {
                charSequence = null;
            }
            return aVar.u(context, num, charSequence);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c B(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence, @NotNull PAGFile pAGFile) {
            f0.p(context, "context");
            f0.p(pAGFile, "pagFile");
            return k(context, num, charSequence, pAGFile);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c C(@NotNull Context context, @Nullable @StringRes Integer num, @NotNull PAGFile pAGFile) {
            f0.p(context, "context");
            f0.p(pAGFile, "pagFile");
            return E(this, context, num, (CharSequence) null, pAGFile, 4, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c D(@NotNull Context context, @NotNull PAGFile pAGFile) {
            f0.p(context, "context");
            f0.p(pAGFile, "pagFile");
            return E(this, context, (Integer) null, (CharSequence) null, pAGFile, 6, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c F(@NotNull Context context) {
            f0.p(context, "context");
            return I(this, context, (Integer) null, (CharSequence) null, 6, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c G(@NotNull Context context, @Nullable @StringRes Integer num) {
            f0.p(context, "context");
            return I(this, context, num, (CharSequence) null, 4, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c H(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
            f0.p(context, "context");
            return j(context, num, charSequence, Integer.valueOf(b.g.tpds_ic_toast_success), (Animation) null);
        }

        @JvmStatic
        public final void d() {
            try {
                b.f46263c.removeCallbacksAndMessages((Object) null);
                c a10 = b.f46262b;
                if (a10 != null && a10.isShowing()) {
                    a10.dismiss();
                    a aVar = b.f46261a;
                    b.f46262b = null;
                    PAGView pAGView = (PAGView) a10.findViewById(b.h.loading_pag);
                    if (pAGView != null) {
                        xb.a.f52693a.a(pAGView);
                    }
                }
            } catch (Exception unused) {
            }
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c n(@NotNull Context context) {
            f0.p(context, "context");
            return r(this, context, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c o(@NotNull Context context, @Nullable @StringRes Integer num) {
            f0.p(context, "context");
            return r(this, context, num, (CharSequence) null, (Integer) null, 12, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c p(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
            f0.p(context, "context");
            return r(this, context, num, charSequence, (Integer) null, 8, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c q(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence, @Nullable @DrawableRes Integer num2) {
            f0.p(context, "context");
            return j(context, num, charSequence, num2, (Animation) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c s(@NotNull Context context) {
            f0.p(context, "context");
            return v(this, context, (Integer) null, (CharSequence) null, 6, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c t(@NotNull Context context, @Nullable @StringRes Integer num) {
            f0.p(context, "context");
            return v(this, context, num, (CharSequence) null, 4, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c u(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
            f0.p(context, "context");
            return j(context, num, charSequence, Integer.valueOf(b.g.tpds_ic_toast_fail), (Animation) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c w(@NotNull Context context) {
            f0.p(context, "context");
            return A(this, context, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c x(@NotNull Context context, @Nullable @StringRes Integer num) {
            f0.p(context, "context");
            return A(this, context, num, (CharSequence) null, (Integer) null, 12, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c y(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
            f0.p(context, "context");
            return A(this, context, num, charSequence, (Integer) null, 8, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final c z(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence, @Nullable @DrawableRes Integer num2) {
            Integer num3;
            Context context2 = context;
            f0.p(context2, "context");
            Integer num4 = null;
            boolean z10 = false;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes((AttributeSet) null, b.q.TPToastDialog, b.c.toastDialogStyle, 0);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…          0\n            )");
            String string = obtainStyledAttributes.getString(b.q.TPToastDialog_loadingPagFile);
            int i10 = obtainStyledAttributes.getInt(b.q.TPToastDialog_loadingMode, 0);
            int resourceId = obtainStyledAttributes.getResourceId(b.q.TPToastDialog_loadingIcon, 0);
            CharSequence text = obtainStyledAttributes.getText(b.q.TPToastDialog_loadingText);
            obtainStyledAttributes.recycle();
            if (charSequence == null) {
                if (text == null || text.length() == 0) {
                    text = null;
                }
            } else {
                text = charSequence;
            }
            if (num2 == null) {
                if (resourceId != 0) {
                    num4 = Integer.valueOf(resourceId);
                }
                num3 = num4;
            } else {
                num3 = num2;
            }
            if (i10 == 1) {
                if (string == null || string.length() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    PAGFile Load = PAGFile.Load(context.getAssets(), string);
                    f0.o(Load, "pagFile");
                    return k(context2, num, text, Load);
                }
            }
            Integer num5 = num;
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, b.f46264d, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setRepeatMode(1);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            return j(context, num, text, num3, rotateAnimation);
        }
    }

    @JvmStatic
    public static final void d() {
        f46261a.d();
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c e(@NotNull Context context) {
        return f46261a.n(context);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c f(@NotNull Context context, @Nullable @StringRes Integer num) {
        return f46261a.o(context, num);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c g(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
        return f46261a.p(context, num, charSequence);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c h(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence, @Nullable @DrawableRes Integer num2) {
        return f46261a.q(context, num, charSequence, num2);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c i(@NotNull Context context) {
        return f46261a.s(context);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c j(@NotNull Context context, @Nullable @StringRes Integer num) {
        return f46261a.t(context, num);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c k(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
        return f46261a.u(context, num, charSequence);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c l(@NotNull Context context) {
        return f46261a.w(context);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c m(@NotNull Context context, @Nullable @StringRes Integer num) {
        return f46261a.x(context, num);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c n(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
        return f46261a.y(context, num, charSequence);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c o(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence, @Nullable @DrawableRes Integer num2) {
        return f46261a.z(context, num, charSequence, num2);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c p(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence, @NotNull PAGFile pAGFile) {
        return f46261a.B(context, num, charSequence, pAGFile);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c q(@NotNull Context context, @Nullable @StringRes Integer num, @NotNull PAGFile pAGFile) {
        return f46261a.C(context, num, pAGFile);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c r(@NotNull Context context, @NotNull PAGFile pAGFile) {
        return f46261a.D(context, pAGFile);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c s(@NotNull Context context) {
        return f46261a.F(context);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c t(@NotNull Context context, @Nullable @StringRes Integer num) {
        return f46261a.G(context, num);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final c u(@NotNull Context context, @Nullable @StringRes Integer num, @Nullable CharSequence charSequence) {
        return f46261a.H(context, num, charSequence);
    }
}
