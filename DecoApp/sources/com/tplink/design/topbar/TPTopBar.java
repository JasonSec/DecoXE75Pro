package com.tplink.design.topbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d0;
import androidx.core.widget.TextViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 \u00012\u00020\u0001:\n\u0001\u0001\u0001\u0001\u0001B7\b\u0007\u0012\u0006\u0010\\\u001a\u00020[\u0012\f\b\u0002\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\t\b\u0002\u0010\u0001\u001a\u00020\u0012\u0012\t\b\u0002\u0010\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u0001\u0010\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J$\u0010\u0017\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002JR\u0010\u001f\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012H\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J\u0012\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010$\u001a\u00020\u0012H\u0002J\u0014\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010(\u001a\u00020\u0004H\u0002J\b\u0010)\u001a\u00020\u0004H\u0002J\u000e\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*J\u0006\u0010-\u001a\u00020\u0016J\u0006\u0010.\u001a\u00020\u0007J\u0006\u0010/\u001a\u00020\u0007J\u000e\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200J\u000e\u00104\u001a\u00020\u00042\u0006\u00101\u001a\u000203J\u000e\u00106\u001a\u00020\u00042\u0006\u00101\u001a\u000205J\u000e\u00108\u001a\u00020\u00042\u0006\u00101\u001a\u000207J\u000e\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0012J\u0010\u0010:\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010\u0010J\u000e\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0012J\u0010\u0010=\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0010J\u000e\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u0012J\u0010\u0010@\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u000e\u0010A\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0012H\u0016J\u0012\u0010C\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010E\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u0012H\u0016J\u0012\u0010E\u001a\u00020\u00042\b\u0010F\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010H\u001a\u00020\u00042\b\u0010G\u001a\u0004\u0018\u00010\u001bH\u0016J\u000e\u0010I\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010K\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u0012J\u0010\u0010K\u001a\u00020\u00042\b\u0010L\u001a\u0004\u0018\u00010\u0010J\u000e\u0010M\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u0012J\u0010\u0010M\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0010\u0010N\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0012H\u0016J\u0012\u0010N\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010O\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u0012H\u0016J\u0012\u0010O\u001a\u00020\u00042\b\u0010F\u001a\u0004\u0018\u00010\u0014H\u0016J\u000e\u0010P\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010Q\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010S\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0002J\u000e\u0010T\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0002J\u000e\u0010V\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u0012J\u0010\u0010V\u001a\u00020\u00042\b\u0010W\u001a\u0004\u0018\u00010\u0010J\u0010\u0010Y\u001a\u00020\u00042\b\b\u0001\u0010X\u001a\u00020\u0012J\u0010\u0010Y\u001a\u00020\u00042\b\u0010X\u001a\u0004\u0018\u00010ZJ\u0016\u0010^\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0012J\u0016\u0010_\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0012J\u0016\u0010`\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0012J\u0010\u0010b\u001a\u00020\u00042\b\u0010a\u001a\u0004\u0018\u00010\u0010J\u0010\u0010c\u001a\u00020\u00042\b\u0010a\u001a\u0004\u0018\u00010\u0010J\u0010\u0010d\u001a\u00020\u00042\b\u0010a\u001a\u0004\u0018\u00010\u0010R\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010m\u001a\u00020\u00168\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010t\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0016\u0010w\u001a\u00020u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010vR\"\u0010z\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b \u0010o\u001a\u0004\bx\u0010q\"\u0004\by\u0010sR\u0016\u0010{\u001a\u00020u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010vR\u0016\u0010}\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010|R\u0015\u0010\u0001\u001a\u00020~8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010¨\u0006\u0001"}, d2 = {"Lcom/tplink/design/topbar/TPTopBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "visible", "Lkotlin/d1;", "setStartOptionTextVisible", "setStartOptionIconVisible", "Lcom/google/android/material/button/MaterialButton;", "iconView", "O", "setEndOptionTextVisible", "setEndOptionIconVisible", "L", "V", "Landroidx/constraintlayout/widget/ConstraintLayout$b;", "R", "", "text", "", "textAppearance", "Landroid/content/res/ColorStateList;", "textColor", "Landroid/widget/TextView;", "Q", "Landroid/graphics/drawable/Drawable;", "icon", "iconTint", "Landroid/graphics/PorterDuff$Mode;", "iconTintMode", "paddingStart", "paddingEnd", "P", "M", "textView", "", "N", "getScreenWidth", "drawable", "Landroid/graphics/drawable/BitmapDrawable;", "S", "U", "T", "Lcom/tplink/design/topbar/TPTopBar$TitleViewType;", "type", "setTitleViewType", "getTitleView", "getStartOptionView", "getEndOptionView", "Landroid/view/View$OnClickListener;", "listener", "setTitleListener", "Lcom/tplink/design/topbar/TPTopBar$c;", "setActionListener", "Lcom/tplink/design/topbar/TPTopBar$e;", "setStartActionListener", "Lcom/tplink/design/topbar/TPTopBar$d;", "setEndActionListener", "titleId", "setTitle", "title", "titleContentId", "setTitleContentDescription", "titleContent", "resId", "setStartOptionText", "setStartOptionVisible", "iconId", "setStartOptionIcon", "tintResId", "setStartOptionIconTint", "tint", "tintMode", "setStartOptionIconTintMode", "setStartOptionLoadingIndicatorVisible", "startContentId", "setStartContentDescription", "startContent", "setEndOptionText", "setEndOptionIcon", "setEndOptionIconTint", "setEndOptionVisible", "setEndOptionLoadingIndicatorVisible", "enable", "setStartOptionEnable", "setEndOptionEnable", "endContentId", "setEndContentDescription", "endContent", "description", "setOptionLoadingDescription", "", "Landroid/content/Context;", "context", "ap", "setTitleTextAppearance", "setStartOptionTextAppearance", "setEndOptionTextAppearance", "tooltip", "setTitleZoomToolTip", "setStartOptionZoomToolTip", "setEndOptionZoomToolTip", "I", "Landroid/content/Context;", "J", "Landroid/widget/TextView;", "getMTitleTv", "()Landroid/widget/TextView;", "setMTitleTv", "(Landroid/widget/TextView;)V", "mTitleTv", "K", "Lcom/google/android/material/button/MaterialButton;", "getMStartOptionIconView", "()Lcom/google/android/material/button/MaterialButton;", "setMStartOptionIconView", "(Lcom/google/android/material/button/MaterialButton;)V", "mStartOptionIconView", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "Lcom/tplink/design/indicator/TPLoadingIndicator;", "mStartOptionLoadingIndicator", "getMEndOptionIconView", "setMEndOptionIconView", "mEndOptionIconView", "mEndOptionLoadingIndicator", "Lcom/tplink/design/topbar/TPTopBar$TitleViewType;", "mTitleViewType", "Lcom/tplink/design/topbar/k;", "Lcom/tplink/design/topbar/k;", "topBarHelper", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "W", "b", "c", "d", "e", "TitleViewType", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"RestrictedApi"})
public class TPTopBar extends ConstraintLayout {
    @NotNull
    public static final b W = new b((u) null);
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public static final int f46929b1 = b.p.Widget_TPDesign_TopBar;

    /* renamed from: i1  reason: collision with root package name */
    private static sb.c f46930i1;
    @NotNull
    private Context I;
    @NotNull
    private TextView J;
    @NotNull
    private MaterialButton K;
    @NotNull
    private TPLoadingIndicator L;
    @NotNull
    private MaterialButton M;
    @NotNull
    private TPLoadingIndicator P;
    @NotNull
    private TitleViewType Q;
    @NotNull
    private final k S;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/design/topbar/TPTopBar$TitleViewType;", "", "(Ljava/lang/String;I)V", "TITLE_CENTER", "TITLE_START", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum TitleViewType {
        TITLE_CENTER,
        TITLE_START
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/topbar/TPTopBar$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTopBar f46931a;

        a(TPTopBar tPTopBar) {
            this.f46931a = tPTopBar;
        }

        public void onGlobalLayout() {
            this.f46931a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f46931a.V();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/design/topbar/TPTopBar$b;", "", "", "DEF_STYLE_RES", "I", "a", "()I", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        public final int a() {
            return TPTopBar.f46929b1;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/tplink/design/topbar/TPTopBar$c;", "", "Lkotlin/d1;", "b", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void a();

        void b();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/tplink/design/topbar/TPTopBar$d;", "", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface d {
        void a();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/tplink/design/topbar/TPTopBar$e;", "", "Lkotlin/d1;", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface e {
        void b();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTopBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTopBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTopBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TPTopBar(@org.jetbrains.annotations.NotNull android.content.Context r20, @org.jetbrains.annotations.Nullable android.util.AttributeSet r21, int r22, int r23) {
        /*
            r19 = this;
            r9 = r19
            r0 = r20
            r10 = r21
            r1 = r22
            r2 = r23
            java.lang.String r3 = "context"
            kotlin.jvm.internal.f0.p(r0, r3)
            if (r2 != 0) goto L_0x0014
            int r3 = f46929b1
            goto L_0x0015
        L_0x0014:
            r3 = r2
        L_0x0015:
            android.content.Context r3 = yb.b.a(r0, r10, r1, r3)
            if (r2 != 0) goto L_0x001e
            int r4 = f46929b1
            goto L_0x001f
        L_0x001e:
            r4 = r2
        L_0x001f:
            r9.<init>(r3, r10, r1, r4)
            r9.I = r0
            com.tplink.design.topbar.TPTopBar$TitleViewType r0 = com.tplink.design.topbar.TPTopBar.TitleViewType.TITLE_CENTER
            r9.Q = r0
            com.tplink.design.topbar.k r0 = new com.tplink.design.topbar.k
            r0.<init>(r9)
            r9.S = r0
            android.content.Context r3 = r19.getContext()
            java.lang.String r11 = "getContext()"
            kotlin.jvm.internal.f0.o(r3, r11)
            r9.I = r3
            r0.e(r10, r1, r2)
            android.content.Context r0 = r9.I
            int[] r3 = pb.b.q.TPTopBar
            android.content.res.TypedArray r12 = r0.obtainStyledAttributes(r10, r3, r1, r2)
            java.lang.String r0 = "context.obtainStyledAttr…tr, defStyleRes\n        )"
            kotlin.jvm.internal.f0.o(r12, r0)
            int r0 = pb.b.q.TPTopBar_optionTextAllCaps
            r1 = 1
            boolean r13 = r12.getBoolean(r0, r1)
            int r0 = pb.b.q.TPTopBar_title
            java.lang.String r0 = r12.getString(r0)
            int r1 = pb.b.q.TPTopBar_titleTextAppearance
            r14 = 0
            int r1 = r12.getResourceId(r1, r14)
            int r2 = pb.b.q.TPTopBar_titleTextColor
            android.content.res.ColorStateList r2 = r12.getColorStateList(r2)
            android.widget.TextView r0 = r9.Q(r0, r1, r2)
            r9.J = r0
            int r0 = pb.b.q.TPTopBar_startOptionIcon
            r15 = -1
            int r0 = r12.getResourceId(r0, r15)
            r16 = 0
            if (r0 == r15) goto L_0x007f
            android.content.Context r1 = r19.getContext()
            android.graphics.drawable.Drawable r0 = e.a.b(r1, r0)
            r1 = r0
            goto L_0x0081
        L_0x007f:
            r1 = r16
        L_0x0081:
            int r0 = pb.b.q.TPTopBar_startOptionIconTint
            android.content.res.ColorStateList r2 = r12.getColorStateList(r0)
            int r0 = pb.b.q.TPTopBar_startOptionIconTintMode
            int r0 = r12.getInt(r0, r15)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r3 = com.google.android.material.internal.j0.r(r0, r3)
            int r0 = pb.b.q.TPTopBar_startOptionText
            java.lang.String r4 = r12.getString(r0)
            int r0 = pb.b.q.TPTopBar_startOptionTextAppearance
            int r5 = r12.getResourceId(r0, r14)
            int r0 = pb.b.q.TPTopBar_startOptionTextColor
            android.content.res.ColorStateList r6 = r12.getColorStateList(r0)
            android.content.res.Resources r0 = r19.getResources()
            int r8 = pb.b.f.tpds_topbar_option_margin
            int r7 = r0.getDimensionPixelSize(r8)
            r17 = 0
            r0 = r19
            r18 = r8
            r8 = r17
            com.google.android.material.button.MaterialButton r0 = r0.P(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.K = r0
            r0.setAllCaps(r13)
            com.tplink.design.indicator.TPLoadingIndicator r0 = new com.tplink.design.indicator.TPLoadingIndicator
            android.content.Context r2 = r19.getContext()
            kotlin.jvm.internal.f0.o(r2, r11)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 14
            r7 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r9.L = r0
            android.content.res.Resources r1 = r19.getResources()
            int r8 = pb.b.f.tpds_loading_indicator_menu_padding
            int r1 = r1.getDimensionPixelSize(r8)
            r0.setPadding(r1, r1, r1, r1)
            int r0 = pb.b.q.TPTopBar_endOptionIcon
            int r0 = r12.getResourceId(r0, r15)
            if (r0 == r15) goto L_0x00f4
            android.content.Context r1 = r19.getContext()
            android.graphics.drawable.Drawable r0 = e.a.b(r1, r0)
            r1 = r0
            goto L_0x00f6
        L_0x00f4:
            r1 = r16
        L_0x00f6:
            int r0 = pb.b.q.TPTopBar_endOptionIconTint
            android.content.res.ColorStateList r2 = r12.getColorStateList(r0)
            int r0 = pb.b.q.TPTopBar_endOptionText
            java.lang.String r4 = r12.getString(r0)
            int r0 = pb.b.q.TPTopBar_endOptionTextAppearance
            int r5 = r12.getResourceId(r0, r14)
            int r0 = pb.b.q.TPTopBar_endOptionTextColor
            android.content.res.ColorStateList r6 = r12.getColorStateList(r0)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            r7 = 0
            android.content.res.Resources r0 = r19.getResources()
            r15 = r18
            int r15 = r0.getDimensionPixelSize(r15)
            r0 = r19
            r14 = r8
            r8 = r15
            com.google.android.material.button.MaterialButton r0 = r0.P(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.M = r0
            r0.setAllCaps(r13)
            com.tplink.design.indicator.TPLoadingIndicator r0 = new com.tplink.design.indicator.TPLoadingIndicator
            android.content.Context r2 = r19.getContext()
            kotlin.jvm.internal.f0.o(r2, r11)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 14
            r7 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r9.P = r0
            android.content.res.Resources r1 = r19.getResources()
            int r1 = r1.getDimensionPixelSize(r14)
            r0.setPadding(r1, r1, r1, r1)
            int r0 = pb.b.q.TPTopBar_loadingIndicatorStyle
            int r1 = pb.b.p.Widget_TPDesign_LoadingIndicator
            int r0 = r12.getResourceId(r0, r1)
            android.content.Context r1 = r19.getContext()
            int[] r2 = pb.b.q.TPLoadingIndicator
            r3 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r10, r2, r3, r0)
            java.lang.String r1 = "getContext().obtainStyle… indicatorStyle\n        )"
            kotlin.jvm.internal.f0.o(r0, r1)
            int r1 = pb.b.q.TPLoadingIndicator_loadingPagFile
            java.lang.String r1 = r0.getString(r1)
            int r2 = pb.b.q.TPLoadingIndicator_loadingMode
            int r2 = r0.getInt(r2, r3)
            int r3 = pb.b.q.TPLoadingIndicator_loadingDescription
            java.lang.CharSequence r3 = r0.getText(r3)
            r0.recycle()
            com.tplink.design.indicator.TPLoadingIndicator r0 = r9.L
            r0.setPagFilePath(r1)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r9.L
            r0.setLoadingMode(r2)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r9.P
            r0.setPagFilePath(r1)
            com.tplink.design.indicator.TPLoadingIndicator r0 = r9.P
            r0.setLoadingMode(r2)
            r9.setOptionLoadingDescription((java.lang.CharSequence) r3)
            r19.L()
            r12.recycle()
            android.view.ViewTreeObserver r0 = r19.getViewTreeObserver()
            com.tplink.design.topbar.TPTopBar$a r1 = new com.tplink.design.topbar.TPTopBar$a
            r1.<init>(r9)
            r0.addOnGlobalLayoutListener(r1)
            r19.T()
            r19.U()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.topbar.TPTopBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTopBar(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.topBarStyle : i10, (i12 & 8) != 0 ? f46929b1 : i11);
    }

    private final void L() {
        MaterialButton materialButton = this.K;
        int i10 = b.h.tpds_iv_topbar_start_option;
        materialButton.setId(i10);
        materialButton.setMaxWidth(getResources().getDimensionPixelOffset(b.f.tpds_topbar_option_max_width));
        ConstraintLayout.b bVar = new ConstraintLayout.b(-2, -2);
        bVar.f7597i = getId();
        bVar.f7619t = getId();
        bVar.f7603l = getId();
        addView(materialButton, bVar);
        TPLoadingIndicator tPLoadingIndicator = this.L;
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f7597i = i10;
        bVar2.f7619t = i10;
        bVar2.f7603l = i10;
        bVar2.f7623v = i10;
        bVar2.G = 0.0f;
        tPLoadingIndicator.setVisibility(8);
        tPLoadingIndicator.setFocusable(true);
        addView(tPLoadingIndicator, bVar2);
        MaterialButton materialButton2 = this.M;
        int i11 = b.h.tpds_iv_topbar_end_option;
        materialButton2.setId(i11);
        materialButton2.setMaxWidth((int) (((double) getScreenWidth()) * 0.6d));
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(-2, -2);
        bVar3.f7597i = getId();
        bVar3.f7623v = getId();
        bVar3.f7603l = getId();
        addView(materialButton2, bVar3);
        TPLoadingIndicator tPLoadingIndicator2 = this.P;
        ConstraintLayout.b bVar4 = new ConstraintLayout.b(-2, -2);
        bVar4.f7597i = i11;
        bVar4.f7619t = i11;
        bVar4.f7603l = i11;
        bVar4.f7623v = i11;
        bVar4.G = 1.0f;
        tPLoadingIndicator2.setVisibility(8);
        tPLoadingIndicator2.setFocusable(true);
        addView(tPLoadingIndicator2, bVar4);
        TextView textView = this.J;
        textView.setId(b.h.tpds_all_tv_title);
        addView(textView, R());
    }

    private final void M() {
        int i10;
        int screenWidth = getScreenWidth();
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(b.f.tpds_topbar_option_margin);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(b.f.tpds_topbar_option_max_width);
        if (this.K.getIcon() != null) {
            i10 = this.K.getWidth();
        } else if (!TextUtils.isEmpty(this.K.getText())) {
            int i11 = dimensionPixelOffset * 2;
            i10 = Math.min((int) (N(this.K) + ((float) i11)), this.K.getMaxWidth() + i11);
        } else {
            i10 = dimensionPixelOffset;
        }
        if (this.M.getIcon() != null) {
            dimensionPixelOffset = this.M.getWidth();
        } else if (!TextUtils.isEmpty(this.M.getText())) {
            int i12 = dimensionPixelOffset * 2;
            dimensionPixelOffset = Math.min((int) (N(this.M) + ((float) i12)), this.M.getMaxWidth() + i12);
        }
        int max = Math.max(i10, dimensionPixelOffset);
        if (max > screenWidth / 2 || (!TextUtils.isEmpty(this.M.getText()) && dimensionPixelOffset >= dimensionPixelOffset2)) {
            this.J.setGravity(d0.f9814b);
            this.J.setMaxWidth((screenWidth - i10) - dimensionPixelOffset);
            return;
        }
        this.J.setGravity(17);
        this.J.setMaxWidth(screenWidth - (max * 2));
    }

    private final float N(TextView textView) {
        if (textView == null) {
            return 0.0f;
        }
        Paint paint = new Paint();
        paint.setTextSize(textView.getTextSize());
        return paint.measureText(textView.getText().toString());
    }

    private final void O(MaterialButton materialButton) {
        materialButton.setImportantForAccessibility((materialButton.isEnabled() || !TextUtils.isEmpty(materialButton.getText()) || !TextUtils.isEmpty(materialButton.getContentDescription())) ? 1 : 2);
    }

    private final MaterialButton P(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode, String str, int i10, ColorStateList colorStateList2, int i11, int i12) {
        MaterialButton materialButton = new MaterialButton(this.I, (AttributeSet) null, b.c.toolbarNavigationButtonStyle);
        materialButton.setIcon(S(drawable));
        materialButton.setIconTint(colorStateList);
        materialButton.setIconTintMode(mode);
        materialButton.setIconGravity(4);
        int i13 = 0;
        materialButton.setIconPadding(0);
        materialButton.setTextAlignment(4);
        Resources resources = getResources();
        int i14 = b.f.tpds_btn_min_height;
        materialButton.setMinHeight(resources.getDimensionPixelSize(i14));
        materialButton.setMinWidth(getResources().getDimensionPixelSize(i14));
        int dimensionPixelSize = getResources().getDimensionPixelSize(b.f.tpds_topbar_option_padding);
        int u10 = u.u(i11, i12);
        if (drawable == null) {
            materialButton.setText(str);
            materialButton.setPaddingRelative(u10, dimensionPixelSize, u10, dimensionPixelSize);
        } else {
            materialButton.setPaddingRelative(materialButton.getPaddingStart(), dimensionPixelSize, materialButton.getPaddingEnd(), dimensionPixelSize);
        }
        TextViewCompat.E(materialButton, i10);
        materialButton.setTextColor(colorStateList2);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setClickable(true);
        materialButton.setGravity(17);
        if (drawable == null && TextUtils.isEmpty(str)) {
            i13 = 8;
        }
        materialButton.setVisibility(i13);
        O(materialButton);
        return materialButton;
    }

    private final TextView Q(String str, int i10, ColorStateList colorStateList) {
        MaterialTextView materialTextView = new MaterialTextView(this.I);
        materialTextView.setText(str);
        materialTextView.setEllipsize(TextUtils.TruncateAt.END);
        TextViewCompat.E(materialTextView, i10);
        materialTextView.setTextColor(colorStateList);
        materialTextView.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        return materialTextView;
    }

    private final ConstraintLayout.b R() {
        if (TitleViewType.TITLE_CENTER == this.Q) {
            M();
            ConstraintLayout.b bVar = new ConstraintLayout.b(-2, -2);
            bVar.f7597i = getId();
            bVar.f7603l = getId();
            bVar.f7582a0 = true;
            if (this.J.getGravity() == 17) {
                bVar.f7619t = getId();
                bVar.f7623v = getId();
                return bVar;
            }
            bVar.f7617s = b.h.tpds_iv_topbar_start_option;
            bVar.f7621u = b.h.tpds_iv_topbar_end_option;
            bVar.setMarginStart(getResources().getDimensionPixelOffset(b.f.tpds_topbar_option_margin));
            bVar.G = 0.0f;
            return bVar;
        }
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        this.J.setGravity(d0.f9814b);
        bVar2.f7597i = getId();
        bVar2.f7603l = getId();
        bVar2.f7582a0 = true;
        bVar2.f7617s = b.h.tpds_iv_topbar_start_option;
        bVar2.f7621u = b.h.tpds_iv_topbar_end_option;
        bVar2.G = 0.0f;
        Resources resources = getResources();
        int i10 = b.f.tpds_topbar_option_margin;
        bVar2.A = resources.getDimensionPixelOffset(i10);
        bVar2.B = getResources().getDimensionPixelOffset(i10);
        return bVar2;
    }

    private final BitmapDrawable S(Drawable drawable) {
        if (drawable != null && (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0)) {
            return null;
        }
        Bitmap d10 = drawable != null ? androidx.core.graphics.drawable.e.d(drawable, 0, 0, (Bitmap.Config) null, 7, (Object) null) : null;
        if (d10 == null) {
            return null;
        }
        Resources resources = this.I.getResources();
        f0.o(resources, "context.resources");
        return new BitmapDrawable(resources, d10);
    }

    private final void T() {
        if (!this.S.o() || this.I.getResources().getConfiguration().fontScale <= 1.0f) {
            com.tplink.design.tooltip.c.h(getTitleView(), (CharSequence) null);
        } else {
            TextView titleView = getTitleView();
            CharSequence d10 = this.S.d();
            if (d10 == null) {
                d10 = getTitleView().getText();
            }
            com.tplink.design.tooltip.c.h(titleView, d10);
        }
        if (!this.S.n() || this.I.getResources().getConfiguration().fontScale <= 1.0f) {
            com.tplink.design.tooltip.c.h(getStartOptionView(), (CharSequence) null);
        } else {
            MaterialButton startOptionView = getStartOptionView();
            CharSequence b10 = this.S.b();
            if (b10 == null) {
                b10 = getStartOptionView().getText();
            }
            com.tplink.design.tooltip.c.h(startOptionView, b10);
        }
        if (!this.S.m() || this.I.getResources().getConfiguration().fontScale <= 1.0f) {
            com.tplink.design.tooltip.c.h(getEndOptionView(), (CharSequence) null);
            return;
        }
        MaterialButton endOptionView = getEndOptionView();
        CharSequence a10 = this.S.a();
        if (a10 == null) {
            a10 = getEndOptionView().getText();
        }
        com.tplink.design.tooltip.c.h(endOptionView, a10);
    }

    private final void U() {
        g.g(this.J).t().o(new TPTopBar$markTitleAsHeader$1(this));
    }

    /* access modifiers changed from: private */
    public final void V() {
        this.J.setLayoutParams(R());
    }

    /* access modifiers changed from: private */
    public static final void W(c cVar, View view) {
        if (f46930i1 == null) {
            f46930i1 = new sb.c();
        }
        if (!f46930i1.b(sb.d.b("com/tplink/design/topbar/TPTopBar", "setActionListener$lambda$0", new Object[]{view}))) {
            f0.p(cVar, "$listener");
            cVar.b();
        }
    }

    /* access modifiers changed from: private */
    public static final void X(c cVar, View view) {
        if (f46930i1 == null) {
            f46930i1 = new sb.c();
        }
        if (!f46930i1.b(sb.d.b("com/tplink/design/topbar/TPTopBar", "setActionListener$lambda$1", new Object[]{view}))) {
            f0.p(cVar, "$listener");
            cVar.a();
        }
    }

    /* access modifiers changed from: private */
    public static final void Y(d dVar, View view) {
        if (f46930i1 == null) {
            f46930i1 = new sb.c();
        }
        if (!f46930i1.b(sb.d.b("com/tplink/design/topbar/TPTopBar", "setEndActionListener$lambda$3", new Object[]{view}))) {
            f0.p(dVar, "$listener");
            dVar.a();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z(e eVar, View view) {
        if (f46930i1 == null) {
            f46930i1 = new sb.c();
        }
        if (!f46930i1.b(sb.d.b("com/tplink/design/topbar/TPTopBar", "setStartActionListener$lambda$2", new Object[]{view}))) {
            f0.p(eVar, "$listener");
            eVar.b();
        }
    }

    private final int getScreenWidth() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    private final void setEndOptionIconVisible(boolean z10) {
        if (z10) {
            this.M.setText("");
            int i10 = 0;
            this.M.setVisibility(0);
            MaterialButton materialButton = this.M;
            TitleViewType titleViewType = this.Q;
            TitleViewType titleViewType2 = TitleViewType.TITLE_START;
            int dimensionPixelSize = titleViewType == titleViewType2 ? getResources().getDimensionPixelSize(b.f.tpds_all_dp_8) : 0;
            int paddingTop = this.M.getPaddingTop();
            if (this.Q == titleViewType2) {
                i10 = getResources().getDimensionPixelSize(b.f.tpds_all_dp_8);
            }
            materialButton.setPaddingRelative(dimensionPixelSize, paddingTop, i10, this.M.getPaddingBottom());
            if (this.Q == titleViewType2) {
                ViewGroup.LayoutParams layoutParams = this.M.getLayoutParams();
                f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ConstraintLayout.b) layoutParams).setMarginEnd(getResources().getDimensionPixelSize(b.f.tpds_all_dp_8));
            }
        } else {
            this.M.setVisibility(8);
        }
        O(this.M);
        V();
    }

    private final void setEndOptionTextVisible(boolean z10) {
        if (z10) {
            this.M.setIcon((Drawable) null);
            this.M.setVisibility(0);
            MaterialButton materialButton = this.M;
            Resources resources = getResources();
            int i10 = b.f.tpds_topbar_option_margin;
            materialButton.setPaddingRelative(resources.getDimensionPixelSize(i10), this.M.getPaddingTop(), getResources().getDimensionPixelSize(i10), this.M.getPaddingBottom());
        } else {
            this.M.setVisibility(8);
        }
        O(this.M);
        V();
    }

    private final void setStartOptionIconVisible(boolean z10) {
        if (z10) {
            this.K.setText("");
            int i10 = 0;
            this.K.setVisibility(0);
            MaterialButton materialButton = this.K;
            TitleViewType titleViewType = this.Q;
            TitleViewType titleViewType2 = TitleViewType.TITLE_START;
            int dimensionPixelSize = titleViewType == titleViewType2 ? getResources().getDimensionPixelSize(b.f.tpds_all_dp_8) : 0;
            int paddingTop = this.K.getPaddingTop();
            if (this.Q == titleViewType2) {
                i10 = getResources().getDimensionPixelSize(b.f.tpds_all_dp_8);
            }
            materialButton.setPaddingRelative(dimensionPixelSize, paddingTop, i10, this.K.getPaddingBottom());
            if (this.Q == titleViewType2) {
                ViewGroup.LayoutParams layoutParams = this.K.getLayoutParams();
                f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ConstraintLayout.b) layoutParams).setMarginStart(getResources().getDimensionPixelSize(b.f.tpds_all_dp_8));
            }
        } else {
            this.K.setVisibility(8);
        }
        O(this.K);
        V();
    }

    private final void setStartOptionTextVisible(boolean z10) {
        if (z10) {
            this.K.setIcon((Drawable) null);
            this.K.setVisibility(0);
            MaterialButton materialButton = this.K;
            Resources resources = getResources();
            int i10 = b.f.tpds_topbar_option_margin;
            materialButton.setPaddingRelative(resources.getDimensionPixelSize(i10), this.K.getPaddingTop(), getResources().getDimensionPixelSize(i10), this.K.getPaddingBottom());
        } else {
            this.K.setVisibility(8);
        }
        O(this.K);
        V();
    }

    @NotNull
    public final MaterialButton getEndOptionView() {
        return this.M;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final MaterialButton getMEndOptionIconView() {
        return this.M;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final MaterialButton getMStartOptionIconView() {
        return this.K;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final TextView getMTitleTv() {
        return this.J;
    }

    @NotNull
    public final MaterialButton getStartOptionView() {
        return this.K;
    }

    @NotNull
    public final TextView getTitleView() {
        return this.J;
    }

    public final void setActionListener(@NotNull c cVar) {
        f0.p(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.K.setOnClickListener(new i(cVar));
        this.M.setOnClickListener(new j(cVar));
    }

    public final void setEndActionListener(@NotNull d dVar) {
        f0.p(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.M.setOnClickListener(new h(dVar));
    }

    public final void setEndContentDescription(int i10) {
        setEndContentDescription(this.I.getString(i10));
    }

    public final void setEndContentDescription(@Nullable String str) {
        this.M.setContentDescription(str);
        O(this.M);
    }

    public final void setEndOptionEnable(boolean z10) {
        this.M.setEnabled(z10);
        O(this.M);
    }

    public void setEndOptionIcon(int i10) {
        setEndOptionIcon(e.a.b(this.I, i10));
    }

    public void setEndOptionIcon(@Nullable Drawable drawable) {
        this.M.setIcon(S(drawable));
        setEndOptionIconVisible(drawable != null);
        T();
    }

    public void setEndOptionIconTint(int i10) {
        setEndOptionIconTint(i10 == 0 ? null : e.a.a(this.I, i10));
    }

    public void setEndOptionIconTint(@Nullable ColorStateList colorStateList) {
        this.M.setIconTint(colorStateList);
    }

    public final void setEndOptionLoadingIndicatorVisible(boolean z10) {
        View view;
        if (z10) {
            boolean isAccessibilityFocused = this.M.isAccessibilityFocused();
            this.M.setVisibility(4);
            this.P.setVisibility(0);
            if (isAccessibilityFocused) {
                view = this.P;
            } else {
                return;
            }
        } else {
            boolean isAccessibilityFocused2 = this.P.isAccessibilityFocused();
            this.M.setVisibility(0);
            this.P.setVisibility(8);
            if (isAccessibilityFocused2) {
                view = this.M;
            } else {
                return;
            }
        }
        view.sendAccessibilityEvent(128);
    }

    public final void setEndOptionText(int i10) {
        setEndOptionText(getResources().getString(i10));
    }

    public final void setEndOptionText(@Nullable String str) {
        this.M.setText(str);
        setEndOptionTextVisible(!TextUtils.isEmpty(str));
        T();
    }

    public final void setEndOptionTextAppearance(@NotNull Context context, int i10) {
        f0.p(context, "context");
        getEndOptionView().setTextAppearance(context, i10);
        this.S.g(context, i10);
        T();
    }

    public final void setEndOptionVisible(boolean z10) {
        MaterialButton materialButton;
        int i10;
        if (z10) {
            materialButton = this.M;
            i10 = 0;
        } else {
            materialButton = this.M;
            i10 = 8;
        }
        materialButton.setVisibility(i10);
        V();
    }

    public final void setEndOptionZoomToolTip(@Nullable String str) {
        this.S.h(str);
        T();
    }

    /* access modifiers changed from: protected */
    public final void setMEndOptionIconView(@NotNull MaterialButton materialButton) {
        f0.p(materialButton, "<set-?>");
        this.M = materialButton;
    }

    /* access modifiers changed from: protected */
    public final void setMStartOptionIconView(@NotNull MaterialButton materialButton) {
        f0.p(materialButton, "<set-?>");
        this.K = materialButton;
    }

    /* access modifiers changed from: protected */
    public final void setMTitleTv(@NotNull TextView textView) {
        f0.p(textView, "<set-?>");
        this.J = textView;
    }

    public final void setOptionLoadingDescription(@StringRes int i10) {
        this.L.setLoadingDescription(i10);
        this.P.setLoadingDescription(i10);
    }

    public final void setOptionLoadingDescription(@Nullable CharSequence charSequence) {
        this.L.setLoadingDescription(charSequence);
        this.P.setLoadingDescription(charSequence);
    }

    public final void setStartActionListener(@NotNull e eVar) {
        f0.p(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.K.setOnClickListener(new g(eVar));
    }

    public final void setStartContentDescription(int i10) {
        setStartContentDescription(this.I.getString(i10));
    }

    public final void setStartContentDescription(@Nullable String str) {
        this.K.setContentDescription(str);
        O(this.K);
    }

    public final void setStartOptionEnable(boolean z10) {
        this.K.setEnabled(z10);
        O(this.K);
    }

    public void setStartOptionIcon(int i10) {
        setStartOptionIcon(e.a.b(this.I, i10));
    }

    public void setStartOptionIcon(@Nullable Drawable drawable) {
        this.K.setIcon(S(drawable));
        setStartOptionIconVisible(drawable != null);
        T();
    }

    public void setStartOptionIconTint(int i10) {
        setStartOptionIconTint(i10 == 0 ? null : e.a.a(this.I, i10));
    }

    public void setStartOptionIconTint(@Nullable ColorStateList colorStateList) {
        this.K.setIconTint(colorStateList);
    }

    public void setStartOptionIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.K.setIconTintMode(mode);
    }

    public final void setStartOptionLoadingIndicatorVisible(boolean z10) {
        View view;
        if (z10) {
            boolean isAccessibilityFocused = this.K.isAccessibilityFocused();
            this.K.setVisibility(4);
            this.L.setVisibility(0);
            if (isAccessibilityFocused) {
                view = this.L;
            } else {
                return;
            }
        } else {
            boolean isAccessibilityFocused2 = this.L.isAccessibilityFocused();
            this.K.setVisibility(0);
            this.L.setVisibility(8);
            if (isAccessibilityFocused2) {
                view = this.K;
            } else {
                return;
            }
        }
        view.sendAccessibilityEvent(128);
    }

    public final void setStartOptionText(int i10) {
        setStartOptionText(getResources().getString(i10));
    }

    public final void setStartOptionText(@Nullable String str) {
        this.K.setText(str);
        setStartOptionTextVisible(!TextUtils.isEmpty(str));
        T();
    }

    public final void setStartOptionTextAppearance(@NotNull Context context, int i10) {
        f0.p(context, "context");
        getStartOptionView().setTextAppearance(context, i10);
        this.S.i(context, i10);
        T();
    }

    public final void setStartOptionVisible(boolean z10) {
        MaterialButton materialButton;
        int i10;
        if (z10) {
            materialButton = this.K;
            i10 = 0;
        } else {
            materialButton = this.K;
            i10 = 8;
        }
        materialButton.setVisibility(i10);
        V();
    }

    public final void setStartOptionZoomToolTip(@Nullable String str) {
        this.S.j(str);
        T();
    }

    public final void setTitle(int i10) {
        setTitle(getResources().getString(i10));
    }

    public final void setTitle(@Nullable String str) {
        this.J.setText(str);
        this.J.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        T();
    }

    public final void setTitleContentDescription(int i10) {
        setTitleContentDescription(this.I.getString(i10));
    }

    public final void setTitleContentDescription(@Nullable String str) {
        this.J.setContentDescription(str);
    }

    public final void setTitleListener(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.J.setOnClickListener(onClickListener);
    }

    public final void setTitleTextAppearance(@NotNull Context context, int i10) {
        f0.p(context, "context");
        getTitleView().setTextAppearance(context, i10);
        this.S.k(context, i10);
        T();
    }

    public final void setTitleViewType(@NotNull TitleViewType titleViewType) {
        f0.p(titleViewType, "type");
        this.Q = titleViewType;
        V();
        if (this.Q == TitleViewType.TITLE_START) {
            this.K.setMinWidth(0);
            this.K.setMinimumWidth(0);
            this.M.setMinWidth(0);
            this.M.setMinimumWidth(0);
        }
    }

    public final void setTitleZoomToolTip(@Nullable String str) {
        this.S.l(str);
        T();
    }
}
