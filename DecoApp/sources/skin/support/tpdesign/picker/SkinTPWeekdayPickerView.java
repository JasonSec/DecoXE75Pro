package skin.support.tpdesign.picker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.core.view.ViewCompat;
import com.tplink.design.picker.TPWeekdayPickerView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\u0016\u0010\u0012\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011¨\u0006 "}, d2 = {"Lskin/support/tpdesign/picker/SkinTPWeekdayPickerView;", "Lcom/tplink/design/picker/TPWeekdayPickerView;", "Lskin/support/widget/h;", "", "colorRes", "Lkotlin/d1;", "setItemTextInvalidColor", "setItemTextSelectedColor", "setItemFillInvalidColor", "setItemFillSelectedColor", "Landroid/content/res/ColorStateList;", "getItemTextInvalidColorStateList", "getItemTextSelectedColorStateList", "getItemFillInvalidColorStateList", "getItemFillSelectedColorStateList", "applySkin", "w2", "I", "mInvalidDayTextColor", "x2", "mInvalidDayFillColor", "y2", "mSelectedDayTextColor", "O2", "mSelectedDayFillColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPWeekdayPickerView extends TPWeekdayPickerView implements h {
    private int O2;

    /* renamed from: w2  reason: collision with root package name */
    private int f104174w2;

    /* renamed from: x2  reason: collision with root package name */
    private int f104175x2;

    /* renamed from: y2  reason: collision with root package name */
    private int f104176y2;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPWeekdayPickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPWeekdayPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPWeekdayPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int s10;
        int s11;
        f0.p(context, "context");
        Context context2 = getContext();
        int[] iArr = b.q.SkinTPWeekdayPickerView;
        m E = m.E(context2, attributeSet, iArr, i10, 0);
        ViewCompat.z1(this, getContext(), iArr, attributeSet, E.z(), i10, 0);
        int i11 = b.q.SkinTPWeekdayPickerView_dayInvalidStyle;
        if (E.A(i11) && (s11 = E.s(i11, 0)) != 0) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(s11, iArr);
            f0.o(obtainStyledAttributes, "getContext().obtainStyle….SkinTPWeekdayPickerView)");
            this.f104174w2 = obtainStyledAttributes.getResourceId(b.q.SkinTPWeekdayPickerView_itemTextColor, 0);
            this.f104175x2 = obtainStyledAttributes.getResourceId(b.q.SkinTPWeekdayPickerView_itemFillColor, 0);
            obtainStyledAttributes.recycle();
        }
        int i12 = b.q.SkinTPWeekdayPickerView_daySelectedStyle;
        if (E.A(i12) && (s10 = E.s(i12, 0)) != 0) {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(s10, iArr);
            f0.o(obtainStyledAttributes2, "getContext().obtainStyle….SkinTPWeekdayPickerView)");
            this.f104176y2 = obtainStyledAttributes2.getResourceId(b.q.SkinTPWeekdayPickerView_itemTextColor, 0);
            this.O2 = obtainStyledAttributes2.getResourceId(b.q.SkinTPWeekdayPickerView_itemFillColor, 0);
            obtainStyledAttributes2.recycle();
        }
        E.G();
        applySkin();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPWeekdayPickerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public void applySkin() {
        R();
    }

    @Nullable
    public ColorStateList getItemFillInvalidColorStateList() {
        int b10 = d.b(this.f104175x2);
        this.f104175x2 = b10;
        return b10 != 0 ? e.f(getContext(), this.f104175x2) : super.getItemFillInvalidColorStateList();
    }

    @Nullable
    public ColorStateList getItemFillSelectedColorStateList() {
        int b10 = d.b(this.O2);
        this.O2 = b10;
        return b10 != 0 ? e.f(getContext(), this.O2) : super.getItemFillSelectedColorStateList();
    }

    @Nullable
    public ColorStateList getItemTextInvalidColorStateList() {
        int b10 = d.b(this.f104174w2);
        this.f104174w2 = b10;
        return b10 != 0 ? e.f(getContext(), this.f104174w2) : super.getItemTextInvalidColorStateList();
    }

    @Nullable
    public ColorStateList getItemTextSelectedColorStateList() {
        int b10 = d.b(this.f104176y2);
        this.f104176y2 = b10;
        return b10 != 0 ? e.f(getContext(), this.f104176y2) : super.getItemTextSelectedColorStateList();
    }

    public void setItemFillInvalidColor(int i10) {
        this.f104175x2 = i10;
        applySkin();
    }

    public void setItemFillSelectedColor(int i10) {
        this.O2 = i10;
        applySkin();
    }

    public void setItemTextInvalidColor(int i10) {
        this.f104174w2 = i10;
        applySkin();
    }

    public void setItemTextSelectedColor(int i10) {
        this.f104176y2 = i10;
        applySkin();
    }
}
