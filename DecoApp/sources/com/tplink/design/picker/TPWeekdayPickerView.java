package com.tplink.design.picker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.IntRange;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.tplink.design.tooltip.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import uk.d;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001=B)\b\u0007\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u0010:\u001a\u00020\u0004¢\u0006\u0004\b;\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u0006\u0010\u0017\u001a\u00020\u0002J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!J\u0012\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0001\u0010$\u001a\u00020\u0004R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0007R\u0016\u0010)\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0007R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0007R\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0018\u0010.\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010-R0\u00105\u001a\b\u0012\u0004\u0012\u00020\u00040/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040/8F@FX\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006>"}, d2 = {"Lcom/tplink/design/picker/TPWeekdayPickerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "G", "", "dayValue", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "I", "itemView", "", "selected", "S", "Landroid/graphics/drawable/Drawable;", "K", "Landroidx/constraintlayout/widget/ConstraintLayout$b;", "H", "Landroid/content/res/ColorStateList;", "O", "P", "day", "Q", "M", "L", "R", "colorRes", "setItemTextInvalidColor", "setItemTextSelectedColor", "setItemFillInvalidColor", "setItemFillSelectedColor", "getItemTextInvalidColorStateList", "getItemTextSelectedColorStateList", "getItemFillInvalidColorStateList", "getItemFillSelectedColorStateList", "Luk/d;", "listener", "setOnDaySelectedListener", "value", "Landroid/widget/CheckBox;", "N", "mStartDayValue", "J", "mInvalidDayTextColor", "mInvalidDayFillColor", "mSelectedDayTextColor", "mSelectedDayFillColor", "Luk/d;", "mOnDaySelectedListener", "", "selectedDays", "getSelectedDay", "()Ljava/util/List;", "setSelectedDay", "(Ljava/util/List;)V", "selectedDay", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWeekdayPickerView extends ConstraintLayout {
    @NotNull
    public static final a Q = new a((u) null);
    public static final int S = 1;
    public static final int V1 = 7;
    public static final int W = 2;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f46527b1 = 3;
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    private static final Map<Integer, String> f46528b2 = new HashMap(7);

    /* renamed from: i1  reason: collision with root package name */
    public static final int f46529i1 = 4;
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    private static final Map<Integer, String> f46530i2 = new HashMap(7);

    /* renamed from: v1  reason: collision with root package name */
    public static final int f46531v1 = 5;
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private static final Map<Integer, Boolean> f46532v2 = new HashMap(7);

    /* renamed from: x1  reason: collision with root package name */
    public static final int f46533x1 = 6;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f46534y1 = 7;
    @IntRange(from = 1, to = 7)
    private final int I;
    private int J;
    private int K;
    private int L;
    private int M;
    @Nullable
    private d P;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/tplink/design/picker/TPWeekdayPickerView$a;", "", "", "FRIDAY_VALUE", "I", "MONDAY_VALUE", "SATURDAY_VALUE", "SUNDAY_VALUE", "THURSDAY_VALUE", "TUESDAY_VALUE", "WEDNESDAY_VALUE", "", "", "WEEKDAYS_CONTENT_DESCRIPTION_VALUE", "Ljava/util/Map;", "", "WEEKDAYS_SELECTED_VALUE", "WEEKDAYS_VALUE", "WEEK_DAY_COUNTS", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @JvmOverloads
    public TPWeekdayPickerView(@Nullable Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
    }

    @JvmOverloads
    public TPWeekdayPickerView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWeekdayPickerView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.m(context);
        Context context2 = getContext();
        int[] iArr = b.q.TPWeekdayPickerView;
        AttributeSet attributeSet2 = attributeSet;
        int i11 = i10;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, iArr, i11, b.p.Widget_TPDesign_TPWeekdayPickerView);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…ekdayPickerView\n        )");
        ViewCompat.z1(this, getContext(), iArr, attributeSet2, obtainStyledAttributes, i11, 0);
        this.I = obtainStyledAttributes.getInt(b.q.TPWeekdayPickerView_weekFirstDay, 7);
        String string = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_mondayText);
        String string2 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_tuesdayText);
        String string3 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_wednesdayText);
        String string4 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_thursdayText);
        String string5 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_fridayText);
        String string6 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_saturdayText);
        String string7 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_sundayText);
        Map<Integer, String> map = f46528b2;
        map.put(1, string == null || string.length() == 0 ? "M" : string);
        map.put(2, string2 == null || string2.length() == 0 ? ExifInterface.GPS_DIRECTION_TRUE : string2);
        map.put(3, string3 == null || string3.length() == 0 ? ExifInterface.LONGITUDE_WEST : string3);
        map.put(4, string4 == null || string4.length() == 0 ? ExifInterface.GPS_DIRECTION_TRUE : string4);
        map.put(5, string5 == null || string5.length() == 0 ? "F" : string5);
        map.put(6, string6 == null || string6.length() == 0 ? ExifInterface.LATITUDE_SOUTH : string6);
        map.put(7, string7 == null || string7.length() == 0 ? ExifInterface.LATITUDE_SOUTH : string7);
        String string8 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_mondayContentDescription);
        String string9 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_tuesdayContentDescription);
        String string10 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_wednesdayContentDescription);
        String string11 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_thursdayContentDescription);
        String string12 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_fridayContentDescription);
        String string13 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_saturdayContentDescription);
        String string14 = obtainStyledAttributes.getString(b.q.TPWeekdayPickerView_sundayContentDescription);
        Map<Integer, String> map2 = f46530i2;
        map2.put(1, string8 == null || string8.length() == 0 ? getContext().getString(b.o.tpds_monday) : string8);
        map2.put(2, string9 == null || string9.length() == 0 ? getContext().getString(b.o.tpds_tuesday) : string9);
        map2.put(3, string10 == null || string10.length() == 0 ? getContext().getString(b.o.tpds_wednesday) : string10);
        map2.put(4, string11 == null || string11.length() == 0 ? getContext().getString(b.o.tpds_thursday) : string11);
        map2.put(5, string12 == null || string12.length() == 0 ? getContext().getString(b.o.tpds_friday) : string12);
        map2.put(6, string13 == null || string13.length() == 0 ? getContext().getString(b.o.tpds_saturday) : string13);
        map2.put(7, string14 == null || string14.length() == 0 ? getContext().getString(b.o.tpds_sunday) : string14);
        boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPWeekdayPickerView_mondaySelected, false);
        boolean z11 = obtainStyledAttributes.getBoolean(b.q.TPWeekdayPickerView_tuesdaySelected, false);
        boolean z12 = obtainStyledAttributes.getBoolean(b.q.TPWeekdayPickerView_wednesdaySelected, false);
        boolean z13 = obtainStyledAttributes.getBoolean(b.q.TPWeekdayPickerView_thursdaySelected, false);
        boolean z14 = obtainStyledAttributes.getBoolean(b.q.TPWeekdayPickerView_fridaySelected, false);
        boolean z15 = obtainStyledAttributes.getBoolean(b.q.TPWeekdayPickerView_saturdaySelected, false);
        boolean z16 = obtainStyledAttributes.getBoolean(b.q.TPWeekdayPickerView_sundaySelected, false);
        Boolean valueOf = Boolean.valueOf(z10);
        Map<Integer, Boolean> map3 = f46532v2;
        map3.put(1, valueOf);
        map3.put(2, Boolean.valueOf(z11));
        map3.put(3, Boolean.valueOf(z12));
        map3.put(4, Boolean.valueOf(z13));
        map3.put(5, Boolean.valueOf(z14));
        map3.put(6, Boolean.valueOf(z15));
        map3.put(7, Boolean.valueOf(z16));
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPWeekdayPickerView_dayInvalidStyle, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPWeekdayPickerView_daySelectedStyle, 0);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(resourceId, iArr);
            f0.o(obtainStyledAttributes2, "getContext().obtainStyle…able.TPWeekdayPickerView)");
            this.J = obtainStyledAttributes2.getResourceId(b.q.TPWeekdayPickerView_itemTextColor, 0);
            this.K = obtainStyledAttributes2.getResourceId(b.q.TPWeekdayPickerView_itemFillColor, 0);
            obtainStyledAttributes2.recycle();
        }
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes3 = getContext().obtainStyledAttributes(resourceId2, iArr);
            f0.o(obtainStyledAttributes3, "getContext().obtainStyle…able.TPWeekdayPickerView)");
            this.L = obtainStyledAttributes3.getResourceId(b.q.TPWeekdayPickerView_itemTextColor, 0);
            this.M = obtainStyledAttributes3.getResourceId(b.q.TPWeekdayPickerView_itemFillColor, 0);
            obtainStyledAttributes3.recycle();
        }
        G();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWeekdayPickerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void G() {
        for (int i10 = this.I; i10 < 8; i10++) {
            addView(I(i10), H(i10));
        }
        int i11 = this.I;
        if (i11 > 1) {
            for (int i12 = 1; i12 < i11; i12++) {
                addView(I(i12), H(i12));
            }
        }
    }

    private final ConstraintLayout.b H(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(b.f.tpds_all_dp_36);
        Constraints.a aVar = new Constraints.a(dimensionPixelSize, dimensionPixelSize);
        aVar.f7597i = getId();
        aVar.f7603l = getId();
        int M2 = M(i10);
        int L2 = L(i10);
        if (M2 == getId()) {
            aVar.f7619t = M2;
        } else {
            aVar.f7617s = M2;
        }
        if (L2 == getId()) {
            aVar.f7623v = L2;
        } else {
            aVar.f7621u = L2;
        }
        aVar.N = 0;
        return aVar;
    }

    private final MaterialCheckBox I(int i10) {
        MaterialCheckBox materialCheckBox = new MaterialCheckBox(getContext(), (AttributeSet) null, b.c.checkboxStyle);
        materialCheckBox.setButtonIconDrawable((Drawable) null);
        materialCheckBox.setButtonDrawable((Drawable) null);
        materialCheckBox.setGravity(17);
        materialCheckBox.setOnCheckedChangeListener(new k(i10, materialCheckBox, this));
        S(materialCheckBox, f0.g(f46532v2.get(Integer.valueOf(i10)), Boolean.TRUE));
        materialCheckBox.setText(f46528b2.get(Integer.valueOf(i10)));
        materialCheckBox.setTextSize(0, getResources().getDimension(b.f.tpds_all_dp_16));
        Map<Integer, String> map = f46530i2;
        materialCheckBox.setContentDescription(map.get(Integer.valueOf(i10)));
        materialCheckBox.setId(Q(i10));
        materialCheckBox.setSingleLine(true);
        materialCheckBox.setEllipsize(TextUtils.TruncateAt.END);
        if (getContext().getResources().getConfiguration().fontScale > 1.0f) {
            c.h(materialCheckBox, map.get(Integer.valueOf(i10)));
        }
        return materialCheckBox;
    }

    /* access modifiers changed from: private */
    public static final void J(int i10, MaterialCheckBox materialCheckBox, TPWeekdayPickerView tPWeekdayPickerView, CompoundButton compoundButton, boolean z10) {
        f0.p(materialCheckBox, "$itemView");
        f0.p(tPWeekdayPickerView, "this$0");
        f46532v2.put(Integer.valueOf(i10), Boolean.valueOf(z10));
        materialCheckBox.setBackgroundDrawable(tPWeekdayPickerView.K(z10));
        materialCheckBox.setTextColor(tPWeekdayPickerView.P(z10));
        d dVar = tPWeekdayPickerView.P;
        if (dVar != null) {
            dVar.a(tPWeekdayPickerView.getSelectedDay());
        }
    }

    private final Drawable K(boolean z10) {
        n m10 = new n().v().q(0, 1000.0f).m();
        f0.o(m10, "ShapeAppearanceModel()\n …00f)\n            .build()");
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.setShapeAppearanceModel(m10);
        materialShapeDrawable.o0(O(z10));
        return materialShapeDrawable;
    }

    private final int L(int i10) {
        int i11 = this.I + 6;
        if (i11 > 7) {
            i11 -= 7;
        }
        if (i10 == i11) {
            return getId();
        }
        int i12 = i10 + 1;
        if (i12 > 7) {
            i12 -= 7;
        }
        return Q(i12);
    }

    private final int M(int i10) {
        if (i10 == this.I) {
            return getId();
        }
        int i11 = i10 - 1;
        if (i11 < 1) {
            i11 += 7;
        }
        return Q(i11);
    }

    private final ColorStateList O(boolean z10) {
        return z10 ? getItemFillSelectedColorStateList() : getItemFillInvalidColorStateList();
    }

    private final ColorStateList P(boolean z10) {
        return z10 ? getItemTextSelectedColorStateList() : getItemTextInvalidColorStateList();
    }

    private final int Q(int i10) {
        switch (i10) {
            case 1:
                return b.h.tpds_weekday_monday;
            case 2:
                return b.h.tpds_weekday_tuesday;
            case 3:
                return b.h.tpds_weekday_wednesday;
            case 4:
                return b.h.tpds_weekday_thursday;
            case 5:
                return b.h.tpds_weekday_friday;
            case 6:
                return b.h.tpds_weekday_saturday;
            default:
                return b.h.tpds_weekday_sunday;
        }
    }

    private final void S(MaterialCheckBox materialCheckBox, boolean z10) {
        materialCheckBox.setBackgroundDrawable(K(z10));
        materialCheckBox.setTextColor(P(z10));
        materialCheckBox.setChecked(z10);
    }

    @Nullable
    public final CheckBox N(@IntRange(from = 1, to = 7) int i10) {
        return (CheckBox) findViewById(Q(i10));
    }

    public final void R() {
        for (Map.Entry next : f46532v2.entrySet()) {
            int intValue = ((Number) next.getKey()).intValue();
            boolean booleanValue = ((Boolean) next.getValue()).booleanValue();
            MaterialCheckBox materialCheckBox = (MaterialCheckBox) findViewById(Q(intValue));
            if (materialCheckBox != null) {
                S(materialCheckBox, booleanValue);
            }
        }
    }

    @Nullable
    public ColorStateList getItemFillInvalidColorStateList() {
        return ContextCompat.getColorStateList(getContext(), this.K);
    }

    @Nullable
    public ColorStateList getItemFillSelectedColorStateList() {
        return ContextCompat.getColorStateList(getContext(), this.M);
    }

    @Nullable
    public ColorStateList getItemTextInvalidColorStateList() {
        return ContextCompat.getColorStateList(getContext(), this.J);
    }

    @Nullable
    public ColorStateList getItemTextSelectedColorStateList() {
        return ContextCompat.getColorStateList(getContext(), this.L);
    }

    @NotNull
    public final List<Integer> getSelectedDay() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : f46532v2.entrySet()) {
            int intValue = ((Number) next.getKey()).intValue();
            if (((Boolean) next.getValue()).booleanValue()) {
                arrayList.add(Integer.valueOf(intValue));
            }
        }
        return arrayList;
    }

    public void setItemFillInvalidColor(int i10) {
        this.K = i10;
        R();
    }

    public void setItemFillSelectedColor(int i10) {
        this.M = i10;
        R();
    }

    public void setItemTextInvalidColor(int i10) {
        this.J = i10;
        R();
    }

    public void setItemTextSelectedColor(int i10) {
        this.L = i10;
        R();
    }

    public final void setOnDaySelectedListener(@NotNull d dVar) {
        f0.p(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.P = dVar;
    }

    public final void setSelectedDay(@NotNull List<Integer> list) {
        f0.p(list, "selectedDays");
        for (Map.Entry<Integer, Boolean> key : f46532v2.entrySet()) {
            int intValue = ((Number) key.getKey()).intValue();
            f46532v2.put(Integer.valueOf(intValue), Boolean.valueOf(list.contains(Integer.valueOf(intValue))));
        }
        R();
    }
}
