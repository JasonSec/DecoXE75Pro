package com.tplink.design.radio;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.card.f;
import com.tplink.design.list.TPListItemView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0003\u001d!&B)\b\u0007\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\u0004¢\u0006\u0004\b=\u0010>J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0014J \u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0019\u001a\u00020\u0002J\u0010\u0010\u001b\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048G@BX\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00102\u001a\b\u0018\u000100R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u00101R\"\u00109\u001a\u0002038\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0019\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006?"}, d2 = {"Lcom/tplink/design/radio/TPListViewRadioGroup;", "Landroid/widget/LinearLayout;", "Lkotlin/d1;", "h", "", "id", "setCheckedId", "viewId", "", "checked", "i", "Landroid/content/res/ColorStateList;", "backgroundColor", "setBackgroundColorResource", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "listener", "setOnHierarchyChangeListener", "onFinishInflate", "Landroid/view/View;", "child", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "f", "g", "Lcom/tplink/design/radio/TPListViewRadioGroup$b;", "setOnCheckedChangeListener", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "<set-?>", "b", "I", "getCheckedItemViewId", "()I", "checkedItemViewId", "c", "Z", "mProtectFromCheckedChange", "d", "Lcom/tplink/design/radio/TPListViewRadioGroup$b;", "mOnCheckedChangeListener", "Landroid/view/View$OnClickListener;", "e", "Landroid/view/View$OnClickListener;", "mChildOnCheckedChangeListener", "Lcom/tplink/design/radio/TPListViewRadioGroup$c;", "Lcom/tplink/design/radio/TPListViewRadioGroup$c;", "mPassThroughListener", "", "F", "getMCardRadius", "()F", "setMCardRadius", "(F)V", "mCardRadius", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPListViewRadioGroup extends LinearLayout {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Context f46617a;

    /* renamed from: b  reason: collision with root package name */
    private int f46618b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f46619c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private b f46620d;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public View.OnClickListener f46621e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private c f46622f;

    /* renamed from: g  reason: collision with root package name */
    private float f46623g;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/design/radio/TPListViewRadioGroup$a;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "itemView", "Lkotlin/d1;", "onClick", "<init>", "(Lcom/tplink/design/radio/TPListViewRadioGroup;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    private final class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f46625b;

        public a() {
        }

        public void onClick(@NotNull View view) {
            if (this.f46625b == null) {
                this.f46625b = new sb.c();
            }
            if (!this.f46625b.b(d.b("com/tplink/design/radio/TPListViewRadioGroup$CheckedStateTracker", "onClick", new Object[]{view}))) {
                f0.p(view, "itemView");
                if ((view instanceof TPListItemView) && !TPListViewRadioGroup.this.f46619c) {
                    TPListViewRadioGroup.this.f46619c = true;
                    if (TPListViewRadioGroup.this.getCheckedItemViewId() != -1) {
                        TPListViewRadioGroup tPListViewRadioGroup = TPListViewRadioGroup.this;
                        tPListViewRadioGroup.i(tPListViewRadioGroup.getCheckedItemViewId(), false);
                    }
                    TPListViewRadioGroup.this.f46619c = false;
                    TPListViewRadioGroup.this.setCheckedId(view.getId());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/design/radio/TPListViewRadioGroup$b;", "", "Lcom/tplink/design/radio/TPListViewRadioGroup;", "group", "", "checkedId", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable TPListViewRadioGroup tPListViewRadioGroup, @IdRes int i10);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/design/radio/TPListViewRadioGroup$c;", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "Landroid/view/View;", "parent", "child", "Lkotlin/d1;", "onChildViewAdded", "onChildViewRemoved", "a", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "()Landroid/view/ViewGroup$OnHierarchyChangeListener;", "b", "(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V", "mOnHierarchyChangeListener", "<init>", "(Lcom/tplink/design/radio/TPListViewRadioGroup;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    private final class c implements ViewGroup.OnHierarchyChangeListener {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private ViewGroup.OnHierarchyChangeListener f46626a;

        public c() {
        }

        @Nullable
        public final ViewGroup.OnHierarchyChangeListener a() {
            return this.f46626a;
        }

        public final void b(@Nullable ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
            this.f46626a = onHierarchyChangeListener;
        }

        public void onChildViewAdded(@NotNull View view, @NotNull View view2) {
            f0.p(view, "parent");
            f0.p(view2, "child");
            if (view == TPListViewRadioGroup.this && (view2 instanceof TPListItemView)) {
                if (view2.getId() == -1) {
                    view2.setId(View.generateViewId());
                }
                view2.setOnClickListener(TPListViewRadioGroup.this.f46621e);
                TPListItemView tPListItemView = (TPListItemView) view2;
                tPListItemView.setActionCheckedChangeListener((com.tplink.design.extentions.b) null);
                tPListItemView.getActionRadio().setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f46626a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        public void onChildViewRemoved(@NotNull View view, @NotNull View view2) {
            f0.p(view, "parent");
            f0.p(view2, "child");
            if (view == TPListViewRadioGroup.this && (view2 instanceof TPListItemView)) {
                view2.setOnClickListener((View.OnClickListener) null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f46626a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    @JvmOverloads
    public TPListViewRadioGroup(@Nullable Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
    }

    @JvmOverloads
    public TPListViewRadioGroup(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
    }

    @JvmOverloads
    public TPListViewRadioGroup(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ColorStateList colorStateList;
        int i11;
        Resources resources;
        this.f46617a = context;
        this.f46618b = -1;
        this.f46617a = getContext();
        setOrientation(1);
        Context context2 = getContext();
        int[] iArr = b.q.TPListViewRadioGroup;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, b.p.Widget_TPDesign_TPListViewRadioGroup);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…tViewRadioGroup\n        )");
        ViewCompat.z1(this, getContext(), iArr, attributeSet, obtainStyledAttributes, i10, 0);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPListViewRadioGroup_checkedItemId, -1);
        if (resourceId != -1) {
            this.f46618b = resourceId;
        }
        int i12 = b.q.TPListViewRadioGroup_cardBackgroundColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            colorStateList = obtainStyledAttributes.getColorStateList(i12);
        } else {
            float[] fArr = new float[3];
            Color.colorToHSV(obtainStyledAttributes.getColor(b.q.TPListViewRadioGroup_android_colorBackground, 0), fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i11 = b.e.cardview_light_background;
            } else {
                resources = getResources();
                i11 = b.e.cardview_dark_background;
            }
            colorStateList = ColorStateList.valueOf(resources.getColor(i11));
        }
        this.f46623g = obtainStyledAttributes.getDimension(b.q.TPListViewRadioGroup_cardCornerRadius, 0.0f);
        setBackgroundColorResource(colorStateList);
        obtainStyledAttributes.recycle();
        h();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPListViewRadioGroup(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.cardViewStyle : i10);
    }

    private final void h() {
        this.f46621e = new a();
        c cVar = new c();
        this.f46622f = cVar;
        super.setOnHierarchyChangeListener(cVar);
    }

    /* access modifiers changed from: private */
    public final void i(int i10, boolean z10) {
        View findViewById = findViewById(i10);
        if (findViewById instanceof TPListItemView) {
            ((TPListItemView) findViewById).setActionChecked(z10);
        }
    }

    /* access modifiers changed from: private */
    public final void setCheckedId(@IdRes int i10) {
        this.f46618b = i10;
        b bVar = this.f46620d;
        if (bVar != null) {
            bVar.a(this, i10);
        }
        i(i10, true);
    }

    public void addView(@NotNull View view, int i10, @NotNull ViewGroup.LayoutParams layoutParams) {
        f0.p(view, "child");
        f0.p(layoutParams, "params");
        if (view instanceof TPListItemView) {
            TPListItemView tPListItemView = (TPListItemView) view;
            tPListItemView.setActionMode(1);
            tPListItemView.getActionRadio().setClickable(false);
            ViewCompat.n2(tPListItemView.getActionRadio(), false);
            if (tPListItemView.I()) {
                this.f46619c = true;
                int i11 = this.f46618b;
                if (i11 != -1) {
                    i(i11, false);
                }
                this.f46619c = false;
                setCheckedId(tPListItemView.getId());
            }
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new RuntimeException("TPListViewGroup's child must be a subclass of TPListItemView");
    }

    public final void f(@IdRes int i10) {
        if (i10 == -1 || i10 != this.f46618b) {
            int i11 = this.f46618b;
            if (i11 != -1) {
                i(i11, false);
            }
            if (i10 != -1) {
                i(i10, true);
            }
            setCheckedId(i10);
        }
    }

    public final void g() {
        f(-1);
    }

    @IdRes
    public final int getCheckedItemViewId() {
        return this.f46618b;
    }

    /* access modifiers changed from: protected */
    public final float getMCardRadius() {
        return this.f46623g;
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f46618b;
        if (i10 != -1) {
            this.f46619c = true;
            i(i10, true);
            this.f46619c = false;
            setCheckedId(this.f46618b);
        }
    }

    public final void setBackgroundColorResource(@Nullable ColorStateList colorStateList) {
        setClipToOutline(true);
        if (colorStateList != null) {
            setBackground(new f(colorStateList, this.f46623g));
        }
    }

    /* access modifiers changed from: protected */
    public final void setMCardRadius(float f10) {
        this.f46623g = f10;
    }

    public final void setOnCheckedChangeListener(@Nullable b bVar) {
        this.f46620d = bVar;
    }

    public void setOnHierarchyChangeListener(@NotNull ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        f0.p(onHierarchyChangeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        c cVar = this.f46622f;
        f0.m(cVar);
        cVar.b(onHierarchyChangeListener);
    }
}
