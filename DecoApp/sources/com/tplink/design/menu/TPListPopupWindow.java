package com.tplink.design.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.ListPopupWindow;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010#\u001a\u00020 ¢\u0006\u0004\b9\u0010:J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010*R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010*¨\u0006;"}, d2 = {"Lcom/tplink/design/menu/TPListPopupWindow;", "", "Landroid/widget/ListAdapter;", "listAdapter", "", "j", "popupStyleAttr", "q", "popupStyleRes", "r", "adapter", "k", "gravity", "l", "Landroid/widget/AdapterView$OnItemClickListener;", "clickListener", "o", "Landroid/widget/AdapterView$OnItemSelectedListener;", "selectedListener", "p", "Landroid/widget/PopupWindow$OnDismissListener;", "listener", "n", "offset", "m", "Landroidx/appcompat/widget/ListPopupWindow;", "f", "s", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroid/view/View;", "b", "Landroid/view/View;", "anchor", "c", "Lkotlin/p;", "i", "()Landroidx/appcompat/widget/ListPopupWindow;", "listPopupWindow", "d", "I", "defStyleAttr", "e", "defStyleRes", "Landroid/widget/ListAdapter;", "g", "dropDownGravity", "h", "Landroid/widget/AdapterView$OnItemClickListener;", "itemClickListener", "Landroid/widget/AdapterView$OnItemSelectedListener;", "itemSelectedListener", "Landroid/widget/PopupWindow$OnDismissListener;", "onDismissListener", "hOffset", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPListPopupWindow {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f46411a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final View f46412b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f46413c = r.a(new TPListPopupWindow$listPopupWindow$2(this));
    /* access modifiers changed from: private */
    @AttrRes

    /* renamed from: d  reason: collision with root package name */
    public int f46414d = b.c.listPopupWindowStyle;
    /* access modifiers changed from: private */
    @StyleRes

    /* renamed from: e  reason: collision with root package name */
    public int f46415e = b.p.Widget_TPDesign_PopupMenu_ListPopupWindow;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private ListAdapter f46416f;

    /* renamed from: g  reason: collision with root package name */
    private int f46417g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private AdapterView.OnItemClickListener f46418h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f46419i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private PopupWindow.OnDismissListener f46420j;

    /* renamed from: k  reason: collision with root package name */
    private int f46421k;

    public TPListPopupWindow(@NotNull Context context, @NotNull View view) {
        f0.p(context, "context");
        f0.p(view, "anchor");
        this.f46411a = context;
        this.f46412b = view;
    }

    /* access modifiers changed from: private */
    public static final void g(TPListPopupWindow tPListPopupWindow, Ref.ObjectRef objectRef, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(tPListPopupWindow, "this$0");
        f0.p(objectRef, "$exitTransitionDuration");
        tPListPopupWindow.i().dismiss();
        if (objectRef.element != null) {
            tPListPopupWindow.f46412b.postDelayed(new a(tPListPopupWindow, adapterView, view, i10, j10), ((Number) objectRef.element).longValue() + ((long) 10));
            return;
        }
        AdapterView.OnItemClickListener onItemClickListener = tPListPopupWindow.f46418h;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i10, j10);
        }
    }

    /* access modifiers changed from: private */
    public static final void h(TPListPopupWindow tPListPopupWindow, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(tPListPopupWindow, "this$0");
        AdapterView.OnItemClickListener onItemClickListener = tPListPopupWindow.f46418h;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i10, j10);
        }
    }

    private final ListPopupWindow i() {
        return (ListPopupWindow) this.f46413c.getValue();
    }

    private final int j(ListAdapter listAdapter) {
        int dimensionPixelSize = this.f46411a.getResources().getDimensionPixelSize(b.f.tpds_all_dp_160);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i10 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = listAdapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(this.f46411a);
            }
            view = listAdapter.getView(i11, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth > dimensionPixelSize) {
                dimensionPixelSize = measuredWidth;
            }
        }
        return dimensionPixelSize;
    }

    @NotNull
    public final ListPopupWindow f() {
        Transition inflateTransition;
        i().R(this.f46412b);
        i().n(this.f46416f);
        ListAdapter listAdapter = this.f46416f;
        if (listAdapter != null) {
            i().m0(j(listAdapter));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TypedArray obtainStyledAttributes = this.f46411a.obtainStyledAttributes(this.f46415e, new int[]{16844064});
        f0.o(obtainStyledAttributes, "context.obtainStyledAttributes(defStyleRes, attr)");
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        if (!(resourceId == 0 || resourceId == 17760256 || (inflateTransition = TransitionInflater.from(this.f46411a).inflateTransition(resourceId)) == null || ((inflateTransition instanceof TransitionSet) && ((TransitionSet) inflateTransition).getTransitionCount() == 0))) {
            objectRef.element = Long.valueOf(inflateTransition.getDuration());
        }
        i().V(this.f46417g);
        i().e0(new b(this, objectRef));
        i().f0(this.f46419i);
        i().d0(this.f46420j);
        if (this.f46421k != 0) {
            i().e(this.f46421k);
        }
        i().c0(true);
        return i();
    }

    @NotNull
    public final TPListPopupWindow k(@Nullable ListAdapter listAdapter) {
        this.f46416f = listAdapter;
        return this;
    }

    @NotNull
    public final TPListPopupWindow l(int i10) {
        this.f46417g = i10;
        return this;
    }

    @NotNull
    public final TPListPopupWindow m(int i10) {
        boolean z10 = true;
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) != 1) {
            z10 = false;
        }
        if (z10) {
            i10 = -i10;
        }
        this.f46421k = i10;
        return this;
    }

    @NotNull
    public final TPListPopupWindow n(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f46420j = onDismissListener;
        return this;
    }

    @NotNull
    public final TPListPopupWindow o(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.f46418h = onItemClickListener;
        return this;
    }

    @NotNull
    public final TPListPopupWindow p(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f46419i = onItemSelectedListener;
        return this;
    }

    @NotNull
    public final TPListPopupWindow q(@AttrRes int i10) {
        this.f46414d = i10;
        return this;
    }

    @NotNull
    public final TPListPopupWindow r(@StyleRes int i10) {
        this.f46415e = i10;
        return this;
    }

    @NotNull
    public final ListPopupWindow s() {
        f().a();
        return i();
    }
}
