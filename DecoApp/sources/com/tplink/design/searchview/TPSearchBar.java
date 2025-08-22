package com.tplink.design.searchview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 r*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001sB1\b\u0007\u0012\u0006\u0010<\u001a\u000209\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010l\u0012\b\b\u0002\u0010n\u001a\u00020\u001d\u0012\b\b\u0002\u0010o\u001a\u00020\u001d¢\u0006\u0004\bp\u0010qJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nJ\u0014\u0010\u000f\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0015J\u0010\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J(\u0010\"\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0016J\u0017\u0010%\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u000e\u0010(\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u001dJ\u0010\u0010*\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u001dH\u0016J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u001dH\u0016J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u001dH\u0016J\u000e\u0010/\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-J\u0006\u00100\u001a\u00020\u0003J\u000e\u00102\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u001dJ\u0010\u00103\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u000e\u00106\u001a\u00020\u00032\u0006\u00105\u001a\u000204J\u000e\u00108\u001a\u00020\u00032\u0006\u00107\u001a\u00020#R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000=8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010>R\u0014\u0010A\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010.\u001a\u00020-8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0018\u0010T\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010LR\u0018\u0010[\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010LR\u0018\u0010_\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010LR\u0018\u0010a\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010LR\u0018\u0010c\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010LR\u0018\u0010e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010LR\u0018\u0010g\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010ZR\u0018\u0010i\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010ZR\u0018\u0010k\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010L¨\u0006t"}, d2 = {"Lcom/tplink/design/searchview/TPSearchBar;", "T", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "K", "", "getAccessibilityClassName", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "", "text", "setPreSearchViewText", "Lub/b;", "adapter", "setSearchViewAdapter", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "listener", "setOnQueryTextListener", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$i;", "setTextChangeListener", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "setSearchViewListener", "Landroid/graphics/drawable/Drawable;", "drawable", "setSuggestionBackground", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "setSuggestionLayoutManager", "", "marginLeft", "marginTop", "marginRight", "marginBottom", "setSuggestionLayoutMargin", "", "isEnable", "setSuggestionAnimatorEnable", "(Ljava/lang/Boolean;)V", "resId", "setSuggestionBackgroundResource", "color", "setSearchTextColor", "setSearchHintTextColor", "setTintBackground", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "setManager", "J", "length", "setMaxInputLength", "setEmptyActionBtnText", "Landroid/view/View$OnClickListener;", "l", "setEmptyActionBtnClickListener", "isLink", "L", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Lcom/tplink/design/searchview/TPModalSearchView;", "Lcom/tplink/design/searchview/TPModalSearchView;", "searchView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "preSearchContainer", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "preSearchViewIcon", "Landroid/widget/TextView;", "M", "Landroid/widget/TextView;", "preSearchText", "P", "Landroidx/fragment/app/FragmentManager;", "Q", "Ljava/lang/Integer;", "preSearchIcon", "S", "preSearchBg", "W", "laterSearchBackIcon", "b1", "Ljava/lang/CharSequence;", "searchViewBackDesc", "i1", "searchViewClearDesc", "v1", "laterCloseIcon", "x1", "Ljava/lang/String;", "laterSearchHint", "y1", "laterSearchTextColor", "V1", "laterSearchHintColor", "b2", "tinTBackgroundColor", "i2", "suggestionBackground", "v2", "searchEmptyIcon", "w2", "searchEmptyText", "x2", "searchEmptyActionText", "y2", "maxInputLength", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "O2", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPSearchBar<T> extends ConstraintLayout {
    private static c E3 = null;
    @NotNull
    public static final a O2 = new a((u) null);
    /* access modifiers changed from: private */
    public static final int V2 = b.p.Widget_TPDesign_SearchBar;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final String f46655w3 = "TPSearchBar";
    @NotNull
    private Context I;
    @NotNull
    private final TPModalSearchView<T> J;
    @NotNull
    private final ConstraintLayout K;
    @NotNull
    private final ImageView L;
    /* access modifiers changed from: private */
    @NotNull
    public final TextView M;
    private FragmentManager P;
    @Nullable
    @DrawableRes
    private Integer Q;
    @Nullable
    @DrawableRes
    private Integer S;
    @Nullable
    private Integer V1;
    @Nullable
    @DrawableRes
    private Integer W;
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    private CharSequence f46656b1;
    @Nullable

    /* renamed from: b2  reason: collision with root package name */
    private Integer f46657b2;
    @Nullable

    /* renamed from: i1  reason: collision with root package name */
    private CharSequence f46658i1;
    @Nullable

    /* renamed from: i2  reason: collision with root package name */
    private Integer f46659i2;
    @Nullable
    @DrawableRes

    /* renamed from: v1  reason: collision with root package name */
    private Integer f46660v1;
    @Nullable
    @DrawableRes

    /* renamed from: v2  reason: collision with root package name */
    private Integer f46661v2;
    @Nullable

    /* renamed from: w2  reason: collision with root package name */
    private String f46662w2;
    @Nullable

    /* renamed from: x1  reason: collision with root package name */
    private String f46663x1;
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    private String f46664x2;
    @Nullable

    /* renamed from: y1  reason: collision with root package name */
    private Integer f46665y1;
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private Integer f46666y2;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/design/searchview/TPSearchBar$a;", "", "", "DEF_STYLE_RES", "I", "a", "()I", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final int a() {
            return TPSearchBar.V2;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSearchBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSearchBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSearchBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSearchBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(yb.b.a(context, attributeSet, i10, i11), attributeSet, i10, i11 == 0 ? V2 : i11);
        f0.p(context, "context");
        this.I = context;
        this.J = new TPModalSearchView<>();
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.I = context2;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPSearchBar, i10, i11 == 0 ? V2 : i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…lse defStyleRes\n        )");
        this.Q = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_searchViewIcon, 0));
        this.S = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_searchViewBackground, 0));
        this.W = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_searchViewBackIcon, 0));
        this.f46656b1 = obtainStyledAttributes.getText(b.q.TPSearchBar_searchViewBackDescRes);
        this.f46658i1 = obtainStyledAttributes.getText(b.q.TPSearchBar_searchViewClearDescRes);
        this.f46660v1 = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_searchViewCloseIcon, 0));
        int i12 = b.q.TPSearchBar_android_textColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            this.f46665y1 = Integer.valueOf(obtainStyledAttributes.getResourceId(i12, 0));
        }
        this.f46663x1 = obtainStyledAttributes.getString(b.q.TPSearchBar_android_hint);
        this.V1 = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_android_textColorHint, 0));
        this.f46657b2 = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_searchViewTintBackground, 0));
        this.f46659i2 = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_searchViewSuggestionBackground, 0));
        this.f46661v2 = Integer.valueOf(obtainStyledAttributes.getResourceId(b.q.TPSearchBar_searchViewEmptyIcon, 0));
        this.f46662w2 = obtainStyledAttributes.getString(b.q.TPSearchBar_searchViewEmptyText);
        this.f46664x2 = obtainStyledAttributes.getString(b.q.TPSearchBar_searchViewEmptyActionText);
        this.f46666y2 = Integer.valueOf(obtainStyledAttributes.getInt(b.q.TPSearchBar_android_maxLength, -1));
        obtainStyledAttributes.recycle();
        View inflate = View.inflate(getContext(), b.k.tpds_search_view, this);
        View findViewById = inflate.findViewById(b.h.container);
        f0.o(findViewById, "view.findViewById(R.id.container)");
        this.K = (ConstraintLayout) findViewById;
        View findViewById2 = inflate.findViewById(b.h.search_view_icon);
        f0.o(findViewById2, "view.findViewById(R.id.search_view_icon)");
        this.L = (ImageView) findViewById2;
        View findViewById3 = inflate.findViewById(b.h.search_view_tv);
        f0.o(findViewById3, "view.findViewById(R.id.search_view_tv)");
        this.M = (TextView) findViewById3;
        setOnClickListener(new c(this));
        g.g(this).r(new gm.a<String>(this) {
            final /* synthetic */ TPSearchBar<T> this$0;

            {
                this.this$0 = r1;
            }

            @Nullable
            /* renamed from: a */
            public final String invoke() {
                return this.this$0.M.getText().toString();
            }
        });
        K();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSearchBar(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.searchBarStyle : i10, (i12 & 8) != 0 ? V2 : i11);
    }

    /* access modifiers changed from: private */
    public static final void G(TPSearchBar tPSearchBar, View view) {
        if (E3 == null) {
            E3 = new c();
        }
        if (!E3.b(d.b("com/tplink/design/searchview/TPSearchBar", "_init_$lambda$0", new Object[]{view}))) {
            f0.p(tPSearchBar, "this$0");
            TPModalSearchView<T> tPModalSearchView = tPSearchBar.J;
            FragmentManager fragmentManager = tPSearchBar.P;
            if (fragmentManager == null) {
                f0.S("supportFragmentManager");
                fragmentManager = null;
            }
            tPModalSearchView.show(fragmentManager, f46655w3);
        }
    }

    private final void K() {
        int intValue;
        int intValue2;
        int intValue3;
        Integer num = this.Q;
        if (num != null) {
            this.L.setBackgroundResource(num.intValue());
        }
        Integer num2 = this.S;
        if (num2 != null) {
            this.K.setBackgroundResource(num2.intValue());
        }
        Integer num3 = this.W;
        if (num3 != null) {
            this.J.B0(num3.intValue());
        }
        CharSequence charSequence = this.f46656b1;
        if (charSequence != null) {
            this.J.z0(charSequence);
        }
        CharSequence charSequence2 = this.f46658i1;
        if (charSequence2 != null) {
            this.J.C0(charSequence2);
        }
        Integer num4 = this.f46660v1;
        if (num4 != null) {
            this.J.E0(num4.intValue());
        }
        Integer num5 = this.f46665y1;
        if (num5 != null && (intValue3 = num5.intValue()) > 0) {
            this.J.V0(ContextCompat.getColor(this.I, intValue3));
        }
        String str = this.f46663x1;
        if (str != null) {
            this.J.L0(str);
        }
        Integer num6 = this.V1;
        if (num6 != null && (intValue2 = num6.intValue()) > 0) {
            this.J.J0(ContextCompat.getColor(this.I, intValue2));
        }
        Integer num7 = this.f46657b2;
        if (num7 != null && (intValue = num7.intValue()) > 0) {
            this.J.W0(ContextCompat.getColor(this.I, intValue));
        }
        Integer num8 = this.f46659i2;
        if (num8 != null) {
            this.J.S0(num8.intValue());
        }
        Integer num9 = this.f46661v2;
        if (num9 != null) {
            this.J.H0(num9.intValue());
        }
        String str2 = this.f46662w2;
        if (str2 != null) {
            this.J.I0(str2);
        }
        String str3 = this.f46664x2;
        if (str3 != null) {
            this.J.G0(str3);
        }
        Integer num10 = this.f46666y2;
        if (num10 != null) {
            this.J.M0(num10.intValue());
        }
    }

    public final void J() {
        this.J.dismiss();
    }

    public final void L(boolean z10) {
        this.J.x0(z10);
    }

    @Nullable
    public CharSequence getAccessibilityClassName() {
        return EditText.class.getName();
    }

    public void onInitializeAccessibilityNodeInfo(@Nullable AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        }
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setEditable(true);
        }
    }

    public final void setEmptyActionBtnClickListener(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, "l");
        this.J.F0(onClickListener);
    }

    public final void setEmptyActionBtnText(@Nullable CharSequence charSequence) {
        this.J.G0(charSequence);
    }

    public final void setManager(@NotNull FragmentManager fragmentManager) {
        f0.p(fragmentManager, "supportFragmentManager");
        this.P = fragmentManager;
    }

    public final void setMaxInputLength(int i10) {
        this.J.M0(i10);
    }

    public final void setOnQueryTextListener(@NotNull TPMaterialSearchView.f fVar) {
        f0.p(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.J.N0(fVar);
    }

    public final void setPreSearchViewText(@NotNull String str) {
        f0.p(str, e.f16351i);
        this.M.setText(str);
    }

    public void setSearchHintTextColor(int i10) {
        this.J.J0(i10);
    }

    public void setSearchTextColor(int i10) {
        this.J.V0(i10);
    }

    public final void setSearchViewAdapter(@NotNull ub.b<T> bVar) {
        f0.p(bVar, "adapter");
        this.J.P0(bVar);
    }

    public final void setSearchViewListener(@NotNull TPMaterialSearchView.g gVar) {
        f0.p(gVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.J.O0(gVar);
    }

    public final void setSuggestionAnimatorEnable(@Nullable Boolean bool) {
        this.J.Q0(bool);
    }

    public final void setSuggestionBackground(@Nullable Drawable drawable) {
        this.J.R0(drawable);
    }

    public final void setSuggestionBackgroundResource(int i10) {
        this.J.S0(i10);
    }

    public void setSuggestionLayoutManager(@Nullable RecyclerView.LayoutManager layoutManager) {
        this.J.T0(layoutManager);
    }

    public void setSuggestionLayoutMargin(int i10, int i11, int i12, int i13) {
        this.J.U0(i10, i11, i12, i13);
    }

    public final void setTextChangeListener(@NotNull TPMaterialSearchView.i iVar) {
        f0.p(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.J.K0(iVar);
    }

    public void setTintBackground(int i10) {
        this.J.W0(i10);
    }
}
