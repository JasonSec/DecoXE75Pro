package com.tplink.design.searchview;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import ub.b;
import yb.g;

@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0011\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t¢\u0006\u0006\b \u0001\u0010¡\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0017J\u0010\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010 \u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0017J\u0010\u0010!\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0017J\u000e\u0010%\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001cJ\u000e\u0010&\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0017J\u000e\u0010'\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0017J\u000e\u0010(\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017J\u0010\u0010+\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010)J\u0010\u0010.\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010,J&\u00103\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0017J\u0017\u00106\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0014\u0010:\u001a\u00020\u00032\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u000008J\u000e\u0010=\u001a\u00020\u00032\u0006\u0010<\u001a\u00020;J\u000e\u0010?\u001a\u00020\u00032\u0006\u0010<\u001a\u00020>J\u000e\u0010A\u001a\u00020\u00032\u0006\u0010<\u001a\u00020@J\u000e\u0010B\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010D\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u001cJ\u0010\u0010E\u001a\u00020\u00032\b\u0010C\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010H\u001a\u00020\u00032\u0006\u0010G\u001a\u00020FJ\u000e\u0010J\u001a\u00020\u00032\u0006\u0010I\u001a\u000204J\u000e\u0010L\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0017J\u001a\u0010Q\u001a\u00020\u00032\u0006\u0010N\u001a\u00020M2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016R\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000R8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bS\u0010TR\u001e\u0010Y\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010`\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010[R\u0018\u0010c\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010[R\u0018\u0010g\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010bR\u0016\u0010i\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010[R\u0016\u0010k\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010bR\u0016\u0010l\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010[R\u0018\u0010o\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010r\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010u\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010[R\u0016\u0010y\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010[R\u0016\u0010{\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010bR\u0018\u0010}\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010bR\u0016\u0010\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010[R \u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010tR\u001a\u0010\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010tR\u001a\u0010\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010tR\u001a\u0010\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010tR \u00109\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/tplink/design/searchview/TPModalSearchView;", "T", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lkotlin/d1;", "v0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "onStart", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "", "resId", "B0", "descId", "A0", "", "desc", "z0", "E0", "D0", "C0", "color", "V0", "hint", "L0", "J0", "W0", "S0", "Landroid/graphics/drawable/Drawable;", "drawable", "R0", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "T0", "marginLeft", "marginTop", "marginRight", "marginBottom", "U0", "", "isEnable", "Q0", "(Ljava/lang/Boolean;)V", "Lub/b;", "adapter", "P0", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "listener", "N0", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$i;", "K0", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "O0", "H0", "text", "I0", "G0", "Landroid/view/View$OnClickListener;", "l", "F0", "isLink", "x0", "length", "M0", "Landroidx/fragment/app/FragmentManager;", "manager", "", "tag", "show", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView;", "b", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView;", "materialSearchView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "c", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "mBottomSheetBehavior", "d", "I", "searchBackIconId", "e", "closeIconId", "f", "closeDescId", "g", "Ljava/lang/CharSequence;", "closeDesc", "h", "searchBackDescId", "i", "searchBackDesc", "j", "searchTextColor", "k", "searchHint", "searchHintColor", "m", "Ljava/lang/Integer;", "tinTBackgroundColor", "n", "Landroid/graphics/drawable/Drawable;", "suggestionBg", "o", "Ljava/lang/Boolean;", "hasSetSuggestionBg", "p", "suggestionBgId", "q", "searchEmptyIconId", "r", "searchEmptyText", "s", "searchEmptyActionText", "t", "maxInputLength", "", "u", "[Ljava/lang/Integer;", "suggestViewMargins", "v", "hasSetSuggestionMargin", "w", "suggestionAnimatorEnable", "x", "hasSetLayoutManager", "y", "markActionAsLink", "z", "Lub/b;", "A", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "B", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "onQueryListener", "C", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$i;", "textChangeListener", "D", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "searchViewListener", "E", "Landroid/view/View$OnClickListener;", "emptyActionBtnClickListener", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "F", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "mBottomSheetBehaviorCallback", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPModalSearchView<T> extends BottomSheetDialogFragment {
    private static c G;
    @Nullable
    private RecyclerView.LayoutManager A;
    @Nullable
    private TPMaterialSearchView.f B;
    @Nullable
    private TPMaterialSearchView.i C;
    @Nullable
    private TPMaterialSearchView.g D;
    @Nullable
    private View.OnClickListener E;
    @NotNull
    private final BottomSheetBehavior.f F = new a(this);

    /* renamed from: b  reason: collision with root package name */
    private TPMaterialSearchView<T> f46629b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public BottomSheetBehavior<View> f46630c;

    /* renamed from: d  reason: collision with root package name */
    private int f46631d;

    /* renamed from: e  reason: collision with root package name */
    private int f46632e;

    /* renamed from: f  reason: collision with root package name */
    private int f46633f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private CharSequence f46634g;

    /* renamed from: h  reason: collision with root package name */
    private int f46635h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private CharSequence f46636i;

    /* renamed from: j  reason: collision with root package name */
    private int f46637j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f46638k = "";

    /* renamed from: l  reason: collision with root package name */
    private int f46639l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Integer f46640m = 0;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private Drawable f46641n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Boolean f46642o;

    /* renamed from: p  reason: collision with root package name */
    private int f46643p;

    /* renamed from: q  reason: collision with root package name */
    private int f46644q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f46645r = "";
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f46646s = "";

    /* renamed from: t  reason: collision with root package name */
    private int f46647t = -1;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private Integer[] f46648u = {0, 0, 0, 0};
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private Boolean f46649v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private Boolean f46650w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private Boolean f46651x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private Boolean f46652y;
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private b<T> f46653z;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001a\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/design/searchview/TPModalSearchView$a", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Landroid/view/View;", "bottomSheet", "", "newState", "Lkotlin/d1;", "c", "", "slideOffset", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends BottomSheetBehavior.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPModalSearchView<T> f46654a;

        a(TPModalSearchView<T> tPModalSearchView) {
            this.f46654a = tPModalSearchView;
        }

        public void b(@NotNull @NonNull View view, float f10) {
            f0.p(view, "bottomSheet");
        }

        public void c(@NotNull @NonNull View view, int i10) {
            BottomSheetBehavior u02;
            f0.p(view, "bottomSheet");
            if (i10 == 1 && (u02 = this.f46654a.f46630c) != null) {
                u02.b(4);
            }
        }
    }

    private final void v0() {
        TPMaterialSearchView<T> tPMaterialSearchView = null;
        if (this.f46631d != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView2 = this.f46629b;
            if (tPMaterialSearchView2 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView2 = null;
            }
            tPMaterialSearchView2.setBackIconResource(this.f46631d);
        }
        if (this.f46636i != null) {
            TPMaterialSearchView<T> tPMaterialSearchView3 = this.f46629b;
            if (tPMaterialSearchView3 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView3 = null;
            }
            tPMaterialSearchView3.setBackDescResource(this.f46636i);
        }
        if (this.f46635h != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView4 = this.f46629b;
            if (tPMaterialSearchView4 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView4 = null;
            }
            tPMaterialSearchView4.setBackDescResource(getString(this.f46635h));
        }
        if (this.f46634g != null) {
            TPMaterialSearchView<T> tPMaterialSearchView5 = this.f46629b;
            if (tPMaterialSearchView5 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView5 = null;
            }
            tPMaterialSearchView5.setClearDescResource(this.f46634g);
        }
        if (this.f46633f != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView6 = this.f46629b;
            if (tPMaterialSearchView6 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView6 = null;
            }
            tPMaterialSearchView6.setClearDescResource(getString(this.f46633f));
        }
        if (this.f46632e != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView7 = this.f46629b;
            if (tPMaterialSearchView7 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView7 = null;
            }
            tPMaterialSearchView7.setCloseIconResource(this.f46632e);
        }
        if (this.f46637j != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView8 = this.f46629b;
            if (tPMaterialSearchView8 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView8 = null;
            }
            tPMaterialSearchView8.setTextColor(this.f46637j);
        }
        boolean z10 = true;
        if (this.f46638k.length() > 0) {
            TPMaterialSearchView<T> tPMaterialSearchView9 = this.f46629b;
            if (tPMaterialSearchView9 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView9 = null;
            }
            tPMaterialSearchView9.setHint(this.f46638k);
        }
        if (this.f46639l != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView10 = this.f46629b;
            if (tPMaterialSearchView10 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView10 = null;
            }
            tPMaterialSearchView10.setHintTextColor(this.f46639l);
        }
        if (this.f46643p != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView11 = this.f46629b;
            if (tPMaterialSearchView11 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView11 = null;
            }
            tPMaterialSearchView11.setSuggestionBackgroundResource(this.f46643p);
        }
        Boolean bool = this.f46642o;
        Boolean bool2 = Boolean.TRUE;
        if (f0.g(bool, bool2)) {
            TPMaterialSearchView<T> tPMaterialSearchView12 = this.f46629b;
            if (tPMaterialSearchView12 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView12 = null;
            }
            tPMaterialSearchView12.setSuggestionBackground(this.f46641n);
        }
        if (f0.g(this.f46649v, bool2)) {
            TPMaterialSearchView<T> tPMaterialSearchView13 = this.f46629b;
            if (tPMaterialSearchView13 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView13 = null;
            }
            tPMaterialSearchView13.setSuggestionLayoutMargin(this.f46648u[0].intValue(), this.f46648u[1].intValue(), this.f46648u[2].intValue(), this.f46648u[3].intValue());
        }
        if (this.f46650w != null) {
            TPMaterialSearchView<T> tPMaterialSearchView14 = this.f46629b;
            if (tPMaterialSearchView14 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView14 = null;
            }
            Boolean bool3 = this.f46650w;
            f0.m(bool3);
            tPMaterialSearchView14.setSuggestionAnimatorEnable(bool3.booleanValue());
        }
        if (f0.g(this.f46651x, bool2)) {
            TPMaterialSearchView<T> tPMaterialSearchView15 = this.f46629b;
            if (tPMaterialSearchView15 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView15 = null;
            }
            tPMaterialSearchView15.setSuggestionLayoutManager(this.A);
        }
        if (this.f46644q != 0) {
            TPMaterialSearchView<T> tPMaterialSearchView16 = this.f46629b;
            if (tPMaterialSearchView16 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView16 = null;
            }
            tPMaterialSearchView16.setEmptyIconResource(this.f46644q);
        }
        if (this.f46645r.length() > 0) {
            TPMaterialSearchView<T> tPMaterialSearchView17 = this.f46629b;
            if (tPMaterialSearchView17 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView17 = null;
            }
            tPMaterialSearchView17.setEmptyText(this.f46645r);
        }
        CharSequence charSequence = this.f46646s;
        if (charSequence != null) {
            f0.m(charSequence);
            if (charSequence.length() <= 0) {
                z10 = false;
            }
            if (z10) {
                TPMaterialSearchView<T> tPMaterialSearchView18 = this.f46629b;
                if (tPMaterialSearchView18 == null) {
                    f0.S("materialSearchView");
                    tPMaterialSearchView18 = null;
                }
                tPMaterialSearchView18.setEmptyActionBtnText(this.f46646s);
            }
        }
        TPMaterialSearchView<T> tPMaterialSearchView19 = this.f46629b;
        if (tPMaterialSearchView19 == null) {
            f0.S("materialSearchView");
            tPMaterialSearchView19 = null;
        }
        tPMaterialSearchView19.t(f0.g(this.f46652y, bool2));
        TPMaterialSearchView<T> tPMaterialSearchView20 = this.f46629b;
        if (tPMaterialSearchView20 == null) {
            f0.S("materialSearchView");
            tPMaterialSearchView20 = null;
        }
        tPMaterialSearchView20.setMaxLength(this.f46647t);
        View.OnClickListener onClickListener = this.E;
        if (onClickListener != null) {
            TPMaterialSearchView<T> tPMaterialSearchView21 = this.f46629b;
            if (tPMaterialSearchView21 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView21 = null;
            }
            tPMaterialSearchView21.setEmptyActionBtnClickListener(onClickListener);
        }
        TPMaterialSearchView.f fVar = this.B;
        if (fVar != null) {
            TPMaterialSearchView<T> tPMaterialSearchView22 = this.f46629b;
            if (tPMaterialSearchView22 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView22 = null;
            }
            tPMaterialSearchView22.setOnQueryTextListener(fVar);
        }
        TPMaterialSearchView.i iVar = this.C;
        if (iVar != null) {
            TPMaterialSearchView<T> tPMaterialSearchView23 = this.f46629b;
            if (tPMaterialSearchView23 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView23 = null;
            }
            tPMaterialSearchView23.setIsTextChangeListener(iVar);
        }
        TPMaterialSearchView.g gVar = this.D;
        if (gVar != null) {
            TPMaterialSearchView<T> tPMaterialSearchView24 = this.f46629b;
            if (tPMaterialSearchView24 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView24 = null;
            }
            tPMaterialSearchView24.setOnSearchViewListener(gVar);
        }
        b<T> bVar = this.f46653z;
        if (bVar != null) {
            TPMaterialSearchView<T> tPMaterialSearchView25 = this.f46629b;
            if (tPMaterialSearchView25 == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView25 = null;
            }
            tPMaterialSearchView25.setSearchViewAdapter(bVar);
        }
        TPMaterialSearchView<T> tPMaterialSearchView26 = this.f46629b;
        if (tPMaterialSearchView26 == null) {
            f0.S("materialSearchView");
            tPMaterialSearchView26 = null;
        }
        tPMaterialSearchView26.setBackOnClickListener(new b(this));
        TPMaterialSearchView<T> tPMaterialSearchView27 = this.f46629b;
        if (tPMaterialSearchView27 == null) {
            f0.S("materialSearchView");
        } else {
            tPMaterialSearchView = tPMaterialSearchView27;
        }
        tPMaterialSearchView.z(false);
    }

    /* access modifiers changed from: private */
    public static final void w0(TPModalSearchView tPModalSearchView, View view) {
        if (G == null) {
            G = new c();
        }
        if (!G.b(d.b("com/tplink/design/searchview/TPModalSearchView", "initView$lambda$7", new Object[]{view}))) {
            f0.p(tPModalSearchView, "this$0");
            tPModalSearchView.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(View view, TPModalSearchView tPModalSearchView) {
        f0.p(tPModalSearchView, "this$0");
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.c f10 = ((CoordinatorLayout.e) layoutParams).f();
        f0.n(f10, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<@[FlexibleNullability] android.view.View?>");
        BottomSheetBehavior<View> bottomSheetBehavior = (BottomSheetBehavior) f10;
        tPModalSearchView.f46630c = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.d0(tPModalSearchView.F);
        }
        BottomSheetBehavior<View> bottomSheetBehavior2 = tPModalSearchView.f46630c;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.g1(view.getMeasuredHeight());
        }
        BottomSheetBehavior<View> bottomSheetBehavior3 = tPModalSearchView.f46630c;
        if (bottomSheetBehavior3 != null) {
            bottomSheetBehavior3.b(3);
        }
        Integer num = tPModalSearchView.f46640m;
        if (num != null) {
            view2.setBackgroundColor(num.intValue());
        }
    }

    public final void A0(int i10) {
        if (getContext() == null) {
            this.f46635h = i10;
        } else {
            z0(getResources().getString(i10));
        }
    }

    public final void B0(int i10) {
        this.f46631d = i10;
    }

    public final void C0(@Nullable CharSequence charSequence) {
        this.f46634g = charSequence;
    }

    public final void D0(int i10) {
        if (getContext() == null) {
            this.f46633f = i10;
        } else {
            C0(getResources().getString(i10));
        }
    }

    public final void E0(int i10) {
        this.f46632e = i10;
    }

    public final void F0(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, "l");
        this.E = onClickListener;
    }

    public final void G0(@Nullable CharSequence charSequence) {
        this.f46646s = charSequence;
    }

    public final void H0(int i10) {
        this.f46644q = i10;
    }

    public final void I0(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.f46645r = charSequence;
    }

    public final void J0(int i10) {
        this.f46639l = i10;
    }

    public final void K0(@NotNull TPMaterialSearchView.i iVar) {
        f0.p(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.C = iVar;
    }

    public final void L0(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "hint");
        this.f46638k = charSequence;
    }

    public final void M0(int i10) {
        this.f46647t = i10;
    }

    public final void N0(@NotNull TPMaterialSearchView.f fVar) {
        f0.p(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.B = fVar;
    }

    public final void O0(@NotNull TPMaterialSearchView.g gVar) {
        f0.p(gVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.D = gVar;
    }

    public final void P0(@NotNull b<T> bVar) {
        f0.p(bVar, "adapter");
        this.f46653z = bVar;
    }

    public final void Q0(@Nullable Boolean bool) {
        this.f46650w = bool;
    }

    public final void R0(@Nullable Drawable drawable) {
        this.f46641n = drawable;
        this.f46642o = Boolean.TRUE;
    }

    public final void S0(int i10) {
        this.f46643p = i10;
    }

    public final void T0(@Nullable RecyclerView.LayoutManager layoutManager) {
        this.A = layoutManager;
        this.f46651x = Boolean.TRUE;
    }

    public final void U0(int i10, int i11, int i12, int i13) {
        this.f46648u[0] = Integer.valueOf(i10);
        this.f46648u[1] = Integer.valueOf(i11);
        this.f46648u[2] = Integer.valueOf(i12);
        this.f46648u[3] = Integer.valueOf(i13);
        this.f46649v = Boolean.TRUE;
    }

    public final void V0(int i10) {
        this.f46637j = i10;
    }

    public final void W0(int i10) {
        this.f46640m = Integer.valueOf(i10);
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        f0.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (isAdded() && isVisible()) {
            onStart();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, g.f53357a.f() ? b.p.ThemeOverlay_TPDesign_BottomSheetDialog_SearchView_HighContrast : b.p.ThemeOverlay_TPDesign_BottomSheetDialog_SearchView);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        return layoutInflater.inflate(b.k.tpds_modal_search_view, viewGroup, false);
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        TPMaterialSearchView<T> tPMaterialSearchView = this.f46629b;
        if (tPMaterialSearchView != null) {
            if (tPMaterialSearchView == null) {
                f0.S("materialSearchView");
                tPMaterialSearchView = null;
            }
            tPMaterialSearchView.j();
        }
    }

    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.findViewById(b.h.design_bottom_sheet).getLayoutParams().height = -1;
            if (dialog.getWindow() != null) {
                Window window = dialog.getWindow();
                f0.m(window);
                window.clearFlags(131080);
                Window window2 = dialog.getWindow();
                f0.m(window2);
                window2.setSoftInputMode(21);
            }
            Context context = getContext();
            TPMaterialSearchView<T> tPMaterialSearchView = null;
            InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
            TPMaterialSearchView<T> tPMaterialSearchView2 = this.f46629b;
            if (tPMaterialSearchView2 == null) {
                f0.S("materialSearchView");
            } else {
                tPMaterialSearchView = tPMaterialSearchView2;
            }
            T findViewById = tPMaterialSearchView.findViewById(b.h.searchTextView);
            f0.o(findViewById, "materialSearchView.findV…ById(R.id.searchTextView)");
            EditText editText = (EditText) findViewById;
            editText.requestFocus();
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 0);
            }
        }
        View view = getView();
        if (view != null) {
            view.post(new a(view, this));
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.onViewCreated(view, bundle);
        View findViewById = view.findViewById(b.h.material_search_view);
        f0.o(findViewById, "view.findViewById(R.id.material_search_view)");
        this.f46629b = (TPMaterialSearchView) findViewById;
        if (this.f46653z == null || this.B == null || this.C == null) {
            dismiss();
        } else {
            v0();
        }
    }

    public void show(@NotNull FragmentManager fragmentManager, @Nullable String str) {
        f0.p(fragmentManager, "manager");
        if (!fragmentManager.V0() && fragmentManager.s0(str) == null) {
            super.show(fragmentManager, str);
        }
    }

    public final void x0(boolean z10) {
        this.f46652y = Boolean.valueOf(z10);
    }

    public final void z0(@Nullable CharSequence charSequence) {
        this.f46636i = charSequence;
    }
}
