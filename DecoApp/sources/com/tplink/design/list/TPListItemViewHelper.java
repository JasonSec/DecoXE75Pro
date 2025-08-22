package com.tplink.design.list;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.l;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.extentions.f;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextView;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 !2\u00020\u0001:\u0002}@B\u0019\u0012\u0006\u0010D\u001a\u00020?\u0012\b\b\u0001\u0010G\u001a\u00020\u000b¢\u0006\u0004\b{\u0010|J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u000e\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\"\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u001a\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000bJ\u0010\u0010\u001e\u001a\u00020\u00022\b\b\u0001\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010!\u001a\u00020 J\u000e\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020 J\u000e\u0010$\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020 J\u0010\u0010'\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%J\u0006\u0010(\u001a\u00020 J\u000e\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020 J\u0010\u0010-\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+J\u0010\u0010/\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010%J\u0010\u00100\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u000bJ\u000e\u00102\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u000bJ\u0010\u00104\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\u0006J\u0010\u00107\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u000105J\u0010\u00108\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010%J\u0010\u00109\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010:\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u000bJ\u0010\u0010;\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\u0006J\u0010\u0010<\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u000105J\u000e\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020 R\u0017\u0010D\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010G\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u00100\u001a\u0004\bE\u0010FR\u0017\u0010L\u001a\u00020H8\u0006¢\u0006\f\n\u0004\b\u0004\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010Q\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bN\u0010PR\u0017\u0010W\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\\\u001a\u00020X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\bS\u0010[R\u0017\u0010a\u001a\u00020]8\u0006¢\u0006\f\n\u0004\bJ\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010c\u001a\u00020]8\u0006¢\u0006\f\n\u0004\bU\u0010^\u001a\u0004\bb\u0010`R\u0017\u0010h\u001a\u00020d8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\be\u0010gR\u0017\u0010l\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bb\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010q\u001a\u00020m8\u0006¢\u0006\f\n\u0004\bB\u0010n\u001a\u0004\bo\u0010pR\u001c\u0010t\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\bE\u00100\u0012\u0004\br\u0010sR\u0016\u0010v\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010uR\u0016\u0010w\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u00100R\u0018\u0010y\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010xR\u0016\u0010z\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u00100¨\u0006~"}, d2 = {"Lcom/tplink/design/list/TPListItemViewHelper;", "", "Lkotlin/d1;", "y", "c", "w", "Landroid/content/res/ColorStateList;", "shapeColorList", "x", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "r", "Lcom/tplink/design/text/TPTextView;", "textView", "normalModeColor", "highContrastModeColor", "N", "resId", "O", "", "titleText", "Q", "", "P", "mode", "v", "shapeColorRes", "G", "H", "", "q", "enable", "F", "b", "Landroid/graphics/drawable/Drawable;", "loadingIcon", "u", "p", "actionChecked", "s", "Lcom/tplink/design/extentions/b;", "listener", "t", "icon", "J", "I", "tintResId", "K", "tint", "L", "Landroid/graphics/PorterDuff$Mode;", "tintMode", "M", "B", "A", "C", "D", "E", "show", "R", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Landroidx/constraintlayout/widget/ConstraintLayout;", "k", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "itemView", "l", "()I", "layoutRes", "Lcom/tplink/design/radio/TPRadioButton;", "Lcom/tplink/design/radio/TPRadioButton;", "g", "()Lcom/tplink/design/radio/TPRadioButton;", "actionRadio", "Lcom/tplink/design/checkbox/TPCheckbox;", "d", "Lcom/tplink/design/checkbox/TPCheckbox;", "()Lcom/tplink/design/checkbox/TPCheckbox;", "actionCheckbox", "Lcom/tplink/design/switchmaterial/TPSwitch;", "e", "Lcom/tplink/design/switchmaterial/TPSwitch;", "h", "()Lcom/tplink/design/switchmaterial/TPSwitch;", "actionSwitch", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "f", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "()Lcom/tplink/design/indicator/TPLoadingIndicator;", "actionLoading", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "n", "()Landroid/widget/ImageView;", "startIcon", "j", "endIcon", "Lcom/tplink/design/divider/MaterialDivider;", "i", "Lcom/tplink/design/divider/MaterialDivider;", "()Lcom/tplink/design/divider/MaterialDivider;", "divider", "Lcom/tplink/design/text/TPTextView;", "o", "()Lcom/tplink/design/text/TPTextView;", "title", "Landroidx/constraintlayout/helper/widget/Layer;", "Landroidx/constraintlayout/helper/widget/Layer;", "m", "()Landroidx/constraintlayout/helper/widget/Layer;", "shapeLayer", "getActionMode$annotations", "()V", "actionMode", "Z", "itemCardShapeEnable", "itemCardShapeTintId", "Landroid/content/res/ColorStateList;", "itemCardShapeColorStateList", "mBackgroundResId", "<init>", "(Landroidx/constraintlayout/widget/ConstraintLayout;I)V", "ActionMode", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPListItemViewHelper {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f46384q = new a((u) null);

    /* renamed from: r  reason: collision with root package name */
    public static final int f46385r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final int f46386s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final int f46387t = 2;

    /* renamed from: u  reason: collision with root package name */
    public static final int f46388u = 3;

    /* renamed from: v  reason: collision with root package name */
    public static final int f46389v = 4;

    /* renamed from: w  reason: collision with root package name */
    private static c f46390w;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f46391a;

    /* renamed from: b  reason: collision with root package name */
    private final int f46392b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPRadioButton f46393c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final TPCheckbox f46394d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final TPSwitch f46395e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final TPLoadingIndicator f46396f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ImageView f46397g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final ImageView f46398h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final MaterialDivider f46399i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final TPTextView f46400j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Layer f46401k;

    /* renamed from: l  reason: collision with root package name */
    private int f46402l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f46403m;

    /* renamed from: n  reason: collision with root package name */
    private int f46404n = -1;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private ColorStateList f46405o;

    /* renamed from: p  reason: collision with root package name */
    private int f46406p;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/tplink/design/list/TPListItemViewHelper$ActionMode;", "", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface ActionMode {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/design/list/TPListItemViewHelper$a;", "", "", "ACTION_MODE_CHECKBOX", "I", "ACTION_MODE_LOADING", "ACTION_MODE_NONE", "ACTION_MODE_RADIO", "ACTION_MODE_SWITCH", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public TPListItemViewHelper(@NotNull ConstraintLayout constraintLayout, @LayoutRes int i10) {
        f0.p(constraintLayout, "itemView");
        this.f46391a = constraintLayout;
        this.f46392b = i10;
        View.inflate(constraintLayout.getContext(), i10, constraintLayout);
        View findViewById = constraintLayout.findViewById(b.h.start_radio);
        f0.o(findViewById, "itemView.findViewById(R.id.start_radio)");
        this.f46393c = (TPRadioButton) findViewById;
        View findViewById2 = constraintLayout.findViewById(b.h.start_checkbox);
        f0.o(findViewById2, "itemView.findViewById(R.id.start_checkbox)");
        this.f46394d = (TPCheckbox) findViewById2;
        View findViewById3 = constraintLayout.findViewById(b.h.end_switch);
        f0.o(findViewById3, "itemView.findViewById(R.id.end_switch)");
        this.f46395e = (TPSwitch) findViewById3;
        View findViewById4 = constraintLayout.findViewById(b.h.end_loading);
        f0.o(findViewById4, "itemView.findViewById(R.id.end_loading)");
        this.f46396f = (TPLoadingIndicator) findViewById4;
        View findViewById5 = constraintLayout.findViewById(b.h.start_icon);
        f0.o(findViewById5, "itemView.findViewById(R.id.start_icon)");
        this.f46397g = (ImageView) findViewById5;
        View findViewById6 = constraintLayout.findViewById(b.h.end_icon);
        f0.o(findViewById6, "itemView.findViewById(R.id.end_icon)");
        this.f46398h = (ImageView) findViewById6;
        View findViewById7 = constraintLayout.findViewById(b.h.divider);
        f0.o(findViewById7, "itemView.findViewById(R.id.divider)");
        this.f46399i = (MaterialDivider) findViewById7;
        View findViewById8 = constraintLayout.findViewById(b.h.title);
        f0.o(findViewById8, "itemView.findViewById(R.id.title)");
        this.f46400j = (TPTextView) findViewById8;
        View findViewById9 = constraintLayout.findViewById(b.h.shape_layer);
        f0.o(findViewById9, "itemView.findViewById(R.id.shape_layer)");
        this.f46401k = (Layer) findViewById9;
    }

    private final void c() {
        if (this.f46403m) {
            w();
            return;
        }
        this.f46401k.setBackgroundColor(ContextCompat.getColor(this.f46391a.getContext(), b.e.tpds_transparent));
        if (this.f46406p != 0) {
            ConstraintLayout constraintLayout = this.f46391a;
            constraintLayout.setBackground(e.a.b(constraintLayout.getContext(), this.f46406p));
        }
    }

    private static /* synthetic */ void f() {
    }

    private final void w() {
        if (this.f46405o == null) {
            this.f46405o = ContextCompat.getColorStateList(this.f46391a.getContext(), this.f46404n);
        }
        ColorStateList colorStateList = this.f46405o;
        if (colorStateList != null) {
            x(colorStateList);
        }
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [android.graphics.drawable.LayerDrawable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void x(android.content.res.ColorStateList r6) {
        /*
            r5 = this;
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.f46391a
            android.content.Context r0 = r0.getContext()
            com.google.android.material.shape.n$b r1 = com.google.android.material.shape.n.a()
            android.content.res.Resources r2 = r0.getResources()
            int r3 = pb.b.f.tpds_card_view_corner_radius
            float r2 = r2.getDimension(r3)
            r3 = 0
            com.google.android.material.shape.n$b r1 = r1.q(r3, r2)
            com.google.android.material.shape.n r1 = r1.m()
            java.lang.String r2 = "builder()\n            .s…us))\n            .build()"
            kotlin.jvm.internal.f0.o(r1, r2)
            com.google.android.material.shape.MaterialShapeDrawable r2 = new com.google.android.material.shape.MaterialShapeDrawable
            r2.<init>((com.google.android.material.shape.n) r1)
            r2.o0(r6)
            int r6 = pb.b.g.tpds_all_item_corner_ripple
            android.graphics.drawable.Drawable r6 = e.a.b(r0, r6)
            if (r6 != 0) goto L_0x0033
            goto L_0x0041
        L_0x0033:
            android.graphics.drawable.LayerDrawable r1 = new android.graphics.drawable.LayerDrawable
            r4 = 2
            android.graphics.drawable.Drawable[] r4 = new android.graphics.drawable.Drawable[r4]
            r4[r3] = r2
            r2 = 1
            r4[r2] = r6
            r1.<init>(r4)
            r2 = r1
        L_0x0041:
            androidx.constraintlayout.helper.widget.Layer r6 = r5.f46401k
            r6.setBackground(r2)
            androidx.constraintlayout.widget.ConstraintLayout r6 = r5.f46391a
            int r1 = pb.b.e.tpds_transparent
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r1)
            r6.setBackgroundColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPListItemViewHelper.x(android.content.res.ColorStateList):void");
    }

    private final void y() {
        if (!this.f46391a.hasOnClickListeners()) {
            this.f46391a.setOnClickListener(new a(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void z(TPListItemViewHelper tPListItemViewHelper, View view) {
        if (f46390w == null) {
            f46390w = new c();
        }
        if (!f46390w.b(d.b("com/tplink/design/list/TPListItemViewHelper", "setClickListenerByMode$lambda$2", new Object[]{view}))) {
            f0.p(tPListItemViewHelper, "this$0");
            int i10 = tPListItemViewHelper.f46402l;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3 && tPListItemViewHelper.f46395e.isEnabled()) {
                        tPListItemViewHelper.f46395e.performClick();
                    }
                } else if (tPListItemViewHelper.f46394d.isEnabled()) {
                    tPListItemViewHelper.f46394d.performClick();
                }
            } else if (tPListItemViewHelper.f46393c.isEnabled()) {
                tPListItemViewHelper.f46393c.performClick();
            }
        }
    }

    public final void A(@DrawableRes int i10) {
        this.f46398h.setImageResource(i10);
        ImageView imageView = this.f46398h;
        imageView.setVisibility(imageView.getDrawable() == null ? 8 : 0);
    }

    public final void B(@Nullable Drawable drawable) {
        this.f46398h.setImageDrawable(drawable);
        this.f46398h.setVisibility(drawable == null ? 8 : 0);
    }

    public final void C(int i10) {
        D(e.a.a(this.f46398h.getContext(), i10));
    }

    public final void D(@Nullable ColorStateList colorStateList) {
        l.c(this.f46398h, colorStateList);
    }

    public final void E(@Nullable PorterDuff.Mode mode) {
        l.d(this.f46398h, mode);
    }

    public final void F(boolean z10) {
        this.f46403m = z10;
        c();
    }

    public final void G(@ColorRes int i10) {
        if (this.f46403m) {
            this.f46404n = i10;
            this.f46405o = ContextCompat.getColorStateList(this.f46391a.getContext(), i10);
            w();
        }
    }

    public final void H(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "shapeColorList");
        if (this.f46403m) {
            this.f46405o = colorStateList;
            w();
        }
    }

    public final void I(@DrawableRes int i10) {
        this.f46397g.setImageResource(i10);
        ImageView imageView = this.f46397g;
        imageView.setVisibility(imageView.getDrawable() == null ? 8 : 0);
    }

    public final void J(@Nullable Drawable drawable) {
        this.f46397g.setImageDrawable(drawable);
        this.f46397g.setVisibility(drawable == null ? 8 : 0);
    }

    public final void K(int i10) {
        L(e.a.a(this.f46397g.getContext(), i10));
    }

    public final void L(@Nullable ColorStateList colorStateList) {
        l.c(this.f46397g, colorStateList);
    }

    public final void M(@Nullable PorterDuff.Mode mode) {
        l.d(this.f46397g, mode);
    }

    public final void N(@NotNull TPTextView tPTextView, @Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        f0.p(tPTextView, "textView");
        if (colorStateList != null) {
            tPTextView.setTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            tPTextView.setTextColorResourceHighContrast(colorStateList2);
        }
    }

    public final void O(@StringRes int i10) {
        this.f46400j.setText(i10);
    }

    public final void P(@Nullable CharSequence charSequence) {
        this.f46400j.setText(charSequence);
    }

    public final void Q(@Nullable String str) {
        this.f46400j.setText(str);
    }

    public final void R(boolean z10) {
        this.f46399i.setVisibility(z10 ? 0 : 4);
    }

    public final void b(boolean z10) {
        this.f46393c.setLoadingEnable(z10);
        this.f46394d.setLoadingEnable(z10);
        this.f46395e.setLoadingEnable(z10);
    }

    @NotNull
    public final TPCheckbox d() {
        return this.f46394d;
    }

    @NotNull
    public final TPLoadingIndicator e() {
        return this.f46396f;
    }

    @NotNull
    public final TPRadioButton g() {
        return this.f46393c;
    }

    @NotNull
    public final TPSwitch h() {
        return this.f46395e;
    }

    @NotNull
    public final MaterialDivider i() {
        return this.f46399i;
    }

    @NotNull
    public final ImageView j() {
        return this.f46398h;
    }

    @NotNull
    public final ConstraintLayout k() {
        return this.f46391a;
    }

    public final int l() {
        return this.f46392b;
    }

    @NotNull
    public final Layer m() {
        return this.f46401k;
    }

    @NotNull
    public final ImageView n() {
        return this.f46397g;
    }

    @NotNull
    public final TPTextView o() {
        return this.f46400j;
    }

    public final boolean p() {
        CompoundButton compoundButton;
        int i10 = this.f46402l;
        if (i10 == 1) {
            compoundButton = this.f46393c;
        } else if (i10 == 2) {
            return this.f46394d.isChecked();
        } else {
            if (i10 != 3) {
                return false;
            }
            compoundButton = this.f46395e;
        }
        return compoundButton.isChecked();
    }

    public final boolean q() {
        return this.f46403m;
    }

    public final void r(@Nullable AttributeSet attributeSet, int i10, int i11) {
        int i12;
        AttributeSet attributeSet2 = attributeSet;
        TypedArray obtainStyledAttributes = this.f46391a.getContext().obtainStyledAttributes(attributeSet2, b.q.TPListItemView, i10, i11);
        f0.o(obtainStyledAttributes, "itemView.context.obtainS…tr, defStyleRes\n        )");
        this.f46402l = obtainStyledAttributes.getInt(b.q.TPListItemView_itemActionMode, 0);
        this.f46403m = obtainStyledAttributes.getBoolean(b.q.TPListItemView_itemCardShapeEnable, false);
        this.f46404n = obtainStyledAttributes.getResourceId(b.q.TPListItemView_itemCardShapeTint, b.e.tpds_color_surface);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(b.q.TPListItemView_android_minHeight, -1);
        int i13 = b.q.TPListItemView_itemActionLoadingIcon;
        boolean hasValue = obtainStyledAttributes.hasValue(i13);
        int resourceId = obtainStyledAttributes.getResourceId(i13, -1);
        Drawable b10 = resourceId != -1 ? e.a.b(this.f46391a.getContext(), resourceId) : null;
        boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPListItemView_itemActionLoadingEnable, false);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPListItemView_loadingIndicatorStyle, b.p.Widget_TPDesign_LoadingIndicator);
        boolean z11 = obtainStyledAttributes.getBoolean(b.q.TPListItemView_itemActionChecked, false);
        int resourceId3 = obtainStyledAttributes.getResourceId(b.q.TPListItemView_itemStartIcon, -1);
        Drawable b11 = resourceId3 != -1 ? e.a.b(this.f46391a.getContext(), resourceId3) : null;
        int i14 = b.q.TPListItemView_itemStartIconTint;
        ColorStateList colorStateList = obtainStyledAttributes.hasValue(i14) ? obtainStyledAttributes.getColorStateList(i14) : null;
        int i15 = b.q.TPListItemView_itemStartIconTintMode;
        PorterDuff.Mode g10 = obtainStyledAttributes.hasValue(i15) ? f.g(obtainStyledAttributes.getInt(i15, -1), (PorterDuff.Mode) null) : null;
        int resourceId4 = obtainStyledAttributes.getResourceId(b.q.TPListItemView_itemEndIcon, -1);
        Drawable b12 = resourceId4 != -1 ? e.a.b(this.f46391a.getContext(), resourceId4) : null;
        int i16 = b.q.TPListItemView_itemEndIconTint;
        ColorStateList colorStateList2 = obtainStyledAttributes.hasValue(i16) ? obtainStyledAttributes.getColorStateList(i16) : null;
        int i17 = b.q.TPListItemView_itemEndIconTintMode;
        PorterDuff.Mode g11 = obtainStyledAttributes.hasValue(i17) ? f.g(obtainStyledAttributes.getInt(i17, -1), (PorterDuff.Mode) null) : null;
        boolean z12 = obtainStyledAttributes.getBoolean(b.q.TPListItemView_itemDivider, true);
        String string = obtainStyledAttributes.getString(b.q.TPListItemView_itemTitle);
        ColorStateList colorStateList3 = obtainStyledAttributes.getColorStateList(b.q.TPListItemView_itemTitleTextColor);
        ColorStateList colorStateList4 = obtainStyledAttributes.getColorStateList(b.q.TPListItemView_itemTitleTextColorHighContrast);
        boolean z13 = z12;
        int resourceId5 = obtainStyledAttributes.getResourceId(b.q.TPListItemView_itemTitleTextAppearance, 0);
        int i18 = b.q.ViewBackgroundHelper_android_background;
        if (obtainStyledAttributes.hasValue(i18)) {
            i12 = resourceId5;
            this.f46406p = obtainStyledAttributes.getResourceId(i18, 0);
        } else {
            i12 = resourceId5;
        }
        obtainStyledAttributes.recycle();
        if (dimensionPixelSize != -1) {
            this.f46391a.setMinHeight(dimensionPixelSize);
        }
        v(this.f46402l);
        c();
        b(z10);
        if (hasValue) {
            u(b10);
        }
        TypedArray obtainStyledAttributes2 = this.f46391a.getContext().obtainStyledAttributes(attributeSet2, b.q.TPLoadingIndicator, 0, resourceId2);
        f0.o(obtainStyledAttributes2, "itemView.context.obtainS… indicatorStyle\n        )");
        String string2 = obtainStyledAttributes2.getString(b.q.TPLoadingIndicator_loadingPagFile);
        int i19 = obtainStyledAttributes2.getInt(b.q.TPLoadingIndicator_loadingMode, 0);
        obtainStyledAttributes2.recycle();
        this.f46396f.setPagFilePath(string2);
        this.f46396f.setLoadingMode(i19);
        s(z11);
        J(b11);
        L(colorStateList);
        M(g10);
        B(b12);
        D(colorStateList2);
        E(g11);
        R(z13);
        this.f46400j.setText(string);
        if (i12 > 0) {
            TextViewCompat.E(this.f46400j, i12);
        }
        N(this.f46400j, colorStateList3, colorStateList4);
        this.f46391a.setFocusable(true);
    }

    public final void s(boolean z10) {
        int i10 = this.f46402l;
        if (i10 == 1) {
            this.f46393c.setChecked(z10);
        } else if (i10 == 2) {
            this.f46394d.setChecked(z10);
        } else if (i10 == 3) {
            this.f46395e.setChecked(z10);
        }
    }

    public final void t(@Nullable com.tplink.design.extentions.b bVar) {
        int i10 = this.f46402l;
        if (i10 == 1) {
            this.f46393c.setOnUserCheckedChangeListener(bVar);
        } else if (i10 == 2) {
            this.f46394d.setOnUserCheckedChangeListener(bVar);
        } else if (i10 == 3) {
            this.f46395e.setOnUserCheckedChangeListener(bVar);
        }
    }

    public final void u(@Nullable Drawable drawable) {
        this.f46393c.setLoadingDrawable(drawable);
        this.f46394d.setLoadingDrawable(drawable);
        this.f46395e.setLoadingDrawable(drawable);
        this.f46396f.setLoadingIcon(drawable);
    }

    public final void v(int i10) {
        View view;
        int max = Math.max(0, i10);
        this.f46402l = max;
        if (max == 1) {
            this.f46393c.setVisibility(0);
            this.f46394d.setVisibility(8);
            this.f46395e.setVisibility(8);
            this.f46396f.setVisibility(8);
            this.f46393c.setClickable(false);
            view = this.f46393c;
        } else if (max == 2) {
            this.f46393c.setVisibility(8);
            this.f46394d.setVisibility(0);
            this.f46395e.setVisibility(8);
            this.f46396f.setVisibility(8);
            this.f46394d.setClickable(false);
            view = this.f46394d;
        } else if (max == 3) {
            this.f46393c.setVisibility(8);
            this.f46394d.setVisibility(8);
            this.f46395e.setVisibility(0);
            this.f46396f.setVisibility(8);
            this.f46395e.setClickable(false);
            view = this.f46395e;
        } else if (max != 4) {
            this.f46393c.setVisibility(8);
            this.f46394d.setVisibility(8);
            this.f46395e.setVisibility(8);
            this.f46396f.setVisibility(8);
            return;
        } else {
            this.f46393c.setVisibility(8);
            this.f46394d.setVisibility(8);
            this.f46395e.setVisibility(8);
            this.f46396f.setVisibility(0);
            return;
        }
        view.setFocusable(false);
        y();
    }
}
