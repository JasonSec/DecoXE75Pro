package com.zyyoona7.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.zyyoona7.wheel.WheelView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import tk.c;
import tk.d;
import tk.g;
import uk.e;
import uk.f;
import uk.h;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B*\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\t\b\u0002\u0010¢\u0001\u001a\u00020\u0018¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001e\u0010\u0015\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u001e\u0010\u0015\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J \u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0016J\u0018\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0011H\u0016J \u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0016J \u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0011H\u0016J(\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0016J\u0012\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010'\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016J \u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020(H\u0016J\u0017\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010.H\u0016¢\u0006\u0004\b1\u00100J\u0017\u00102\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010.H\u0016¢\u0006\u0004\b2\u00100J\b\u00104\u001a\u000203H\u0016J\b\u00105\u001a\u000203H\u0016J\b\u00106\u001a\u000203H\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0018H\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0018H\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u0010<\u001a\u00020;H\u0016J\u0010\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020 H\u0016J\u0010\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0018H\u0016J\u0010\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020;H\u0016J\u0010\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020 H\u0016J\u0010\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020\u0018H\u0016J\u0010\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020;H\u0016J\u0010\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020GH\u0016J\u0012\u0010K\u001a\u00020\b2\b\b\u0001\u0010J\u001a\u00020\u0018H\u0016J\u0012\u0010M\u001a\u00020\b2\b\b\u0001\u0010L\u001a\u00020\u0018H\u0016J\u0012\u0010N\u001a\u00020\b2\b\b\u0001\u0010J\u001a\u00020\u0018H\u0016J\u0012\u0010O\u001a\u00020\b2\b\b\u0001\u0010L\u001a\u00020\u0018H\u0016J\u0010\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u0018H\u0016J\u0010\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u00020;H\u0016J\u0010\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u0018H\u0016J\u0010\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020;H\u0016J\u0010\u0010W\u001a\u00020\b2\u0006\u0010V\u001a\u00020\u0018H\u0016J\u0010\u0010W\u001a\u00020\b2\u0006\u0010X\u001a\u00020;H\u0016J\u0010\u0010[\u001a\u00020\b2\u0006\u0010Z\u001a\u00020YH\u0016J\u0018\u0010[\u001a\u00020\b2\u0006\u0010Z\u001a\u00020Y2\u0006\u0010\\\u001a\u00020 H\u0016J\u0010\u0010^\u001a\u00020\b2\u0006\u0010]\u001a\u00020 H\u0016J\u0012\u0010`\u001a\u00020\b2\b\b\u0001\u0010_\u001a\u00020\u0018H\u0016J\u0012\u0010b\u001a\u00020\b2\b\b\u0001\u0010a\u001a\u00020\u0018H\u0016J\u0010\u0010d\u001a\u00020\b2\u0006\u0010c\u001a\u00020\u0018H\u0016J\u0010\u0010d\u001a\u00020\b2\u0006\u0010e\u001a\u00020;H\u0016J\u0010\u0010h\u001a\u00020\b2\u0006\u0010g\u001a\u00020fH\u0016J\u0010\u0010i\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u0018H\u0016J\u0010\u0010i\u001a\u00020\b2\u0006\u0010R\u001a\u00020;H\u0016J\u0010\u0010l\u001a\u00020\b2\u0006\u0010k\u001a\u00020jH\u0016J\u0010\u0010n\u001a\u00020\b2\u0006\u0010m\u001a\u00020\u0018H\u0016J\u0010\u0010n\u001a\u00020\b2\u0006\u0010o\u001a\u00020;H\u0016J\u0010\u0010q\u001a\u00020\b2\u0006\u0010p\u001a\u00020 H\u0016J\u0012\u0010s\u001a\u00020\b2\b\b\u0001\u0010r\u001a\u00020\u0018H\u0016J\u0012\u0010u\u001a\u00020\b2\b\b\u0001\u0010t\u001a\u00020\u0018H\u0016J\u0010\u0010w\u001a\u00020\b2\u0006\u0010v\u001a\u00020 H\u0016J\u0010\u0010z\u001a\u00020\b2\u0006\u0010y\u001a\u00020xH\u0016J\u0010\u0010|\u001a\u00020\b2\u0006\u0010{\u001a\u00020;H\u0016J\u0010\u0010~\u001a\u00020\b2\u0006\u0010}\u001a\u00020;H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010\u001a\u00020 H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u0018H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020;H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020 H\u0016J\u0013\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0013\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0018H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010A\u001a\u00020;H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0018H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010A\u001a\u00020;H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u0018H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u0018H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u0018H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u0018H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\u0018H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020;H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\u0018H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020;H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\u0018H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\u0018H\u0016R\u0017\u0010¡\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b\t\u0010 \u0001¨\u0006¥\u0001"}, d2 = {"Lcom/zyyoona7/picker/LinkagePickerView;", "Landroid/widget/LinearLayout;", "Ltk/c;", "Ltk/g;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "a", "Lcom/zyyoona7/wheel/formatter/c;", "textFormatter", "setTextFormatter", "setLinkage1TextFormatter", "setLinkage2TextFormatter", "setLinkage3TextFormatter", "", "", "firstData", "Luk/e;", "doubleLoadDataListener", "setData", "Luk/h;", "tripleLoadDataListener", "", "linkage1Pos", "linkage2Pos", "setSelectedPosition", "linkage3Pos", "linkage1Item", "linkage2Item", "setSelectedItem", "", "isCompareFormatText", "linkage3Item", "Lvk/c;", "listener", "setOnScrollChangedListener", "Luk/f;", "setOnLinkageSelectedListener", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setMaxTextWidthMeasureType", "linkage1Type", "linkage2Type", "linkage3Type", "T", "getLinkage1SelectedItem", "()Ljava/lang/Object;", "getLinkage2SelectedItem", "getLinkage3SelectedItem", "Lcom/zyyoona7/wheel/WheelView;", "getLinkage1WheelView", "getLinkage2WheelView", "getLinkage3WheelView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "linkage1Text", "linkage2Text", "linkage3Text", "setRightText", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "Ltk/d;", "Ltk/d;", "linkagePickerHelper", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class LinkagePickerView extends LinearLayout implements c, g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f80174a;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LinkagePickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LinkagePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LinkagePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        Context context2 = context;
        WheelView wheelView = new WheelView(context2, (AttributeSet) null, 0, 6, (u) null);
        WheelView wheelView2 = new WheelView(context2, (AttributeSet) null, 0, 6, (u) null);
        WheelView wheelView3 = new WheelView(context2, (AttributeSet) null, 0, 6, (u) null);
        wheelView.setId(b.h.wheel_linkage1);
        wheelView2.setId(b.h.wheel_linkage2);
        wheelView3.setId(b.h.wheel_linkage3);
        this.f80174a = new d(wheelView, wheelView2, wheelView3);
        if (attributeSet != null) {
            a(context, attributeSet);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 16;
        addView(wheelView, layoutParams);
        addView(wheelView2, layoutParams);
        addView(wheelView3, layoutParams);
        setMaxTextWidthMeasureType(WheelView.MeasureType.MAX_LENGTH);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkagePickerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.LinkagePickerView);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…leable.LinkagePickerView)");
        setVisibleItems(obtainStyledAttributes.getInt(b.q.LinkagePickerView_lpv_visibleItems, 5));
        int i10 = b.q.LinkagePickerView_lpv_lineSpacing;
        WheelView.a aVar = WheelView.Companion;
        setLineSpacing(obtainStyledAttributes.getDimensionPixelSize(i10, aVar.h()));
        setCyclic(obtainStyledAttributes.getBoolean(b.q.LinkagePickerView_lpv_cyclic, false));
        setTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_textSize, aVar.k()));
        setTextAlign(aVar.d(obtainStyledAttributes.getInt(b.q.LinkagePickerView_lpv_textAlign, 1)));
        setTextPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_textPadding, aVar.j()));
        CharSequence text = obtainStyledAttributes.getText(b.q.LinkagePickerView_lpv_linkage1LeftText);
        CharSequence charSequence = "";
        if (text == null) {
            text = charSequence;
        }
        CharSequence text2 = obtainStyledAttributes.getText(b.q.LinkagePickerView_lpv_linkage2LeftText);
        if (text2 == null) {
            text2 = charSequence;
        }
        CharSequence text3 = obtainStyledAttributes.getText(b.q.LinkagePickerView_lpv_linkage3LeftText);
        if (text3 == null) {
            text3 = charSequence;
        }
        setLeftText(text, text2, text3);
        CharSequence text4 = obtainStyledAttributes.getText(b.q.LinkagePickerView_lpv_linkage1RightText);
        if (text4 == null) {
            text4 = charSequence;
        }
        CharSequence text5 = obtainStyledAttributes.getText(b.q.LinkagePickerView_lpv_linkage2RightText);
        if (text5 == null) {
            text5 = charSequence;
        }
        CharSequence text6 = obtainStyledAttributes.getText(b.q.LinkagePickerView_lpv_linkage3RightText);
        if (text6 != null) {
            charSequence = text6;
        }
        setRightText(text4, text5, charSequence);
        setLeftTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_leftTextSize, aVar.k()));
        setRightTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_rightTextSize, aVar.k()));
        setLeftTextMarginRight(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_leftTextMarginRight, aVar.j()));
        setRightTextMarginLeft(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_rightTextMarginLeft, aVar.j()));
        setLeftTextColor(obtainStyledAttributes.getColor(b.q.LinkagePickerView_lpv_leftTextColor, -16777216));
        setRightTextColor(obtainStyledAttributes.getColor(b.q.LinkagePickerView_lpv_rightTextColor, -16777216));
        setLeftTextGravity(aVar.e(obtainStyledAttributes.getInt(b.q.LinkagePickerView_lpv_leftTextGravity, 0)));
        setRightTextGravity(aVar.e(obtainStyledAttributes.getInt(b.q.LinkagePickerView_lpv_rightTextGravity, 0)));
        setNormalTextColor(obtainStyledAttributes.getColor(b.q.LinkagePickerView_lpv_normalTextColor, WheelView.DEFAULT_NORMAL_TEXT_COLOR));
        setSelectedTextColor(obtainStyledAttributes.getColor(b.q.LinkagePickerView_lpv_selectedTextColor, -16777216));
        setShowDivider(obtainStyledAttributes.getBoolean(b.q.LinkagePickerView_lpv_showDivider, false));
        setDividerType(aVar.c(obtainStyledAttributes.getInt(b.q.LinkagePickerView_lpv_dividerType, 0)));
        setDividerColor(obtainStyledAttributes.getColor(b.q.LinkagePickerView_lpv_dividerColor, -16777216));
        setDividerHeight(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_dividerHeight, aVar.g()));
        setWheelDividerPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.LinkagePickerView_lpv_dividerPadding, aVar.j()));
        setDividerOffsetY(obtainStyledAttributes.getDimensionPixelOffset(b.q.LinkagePickerView_lpv_dividerOffsetY, 0));
        setCurved(obtainStyledAttributes.getBoolean(b.q.LinkagePickerView_lpv_curved, true));
        setCurvedArcDirection(aVar.b(obtainStyledAttributes.getInt(b.q.LinkagePickerView_lpv_curvedArcDirection, 1)));
        setCurvedArcDirectionFactor(obtainStyledAttributes.getFloat(b.q.LinkagePickerView_lpv_curvedArcDirectionFactor, 0.75f));
        setShowCurtain(obtainStyledAttributes.getBoolean(b.q.LinkagePickerView_lpv_showCurtain, false));
        setCurtainColor(obtainStyledAttributes.getColor(b.q.LinkagePickerView_lpv_curtainColor, 0));
        obtainStyledAttributes.recycle();
    }

    @Nullable
    public <T> T getLinkage1SelectedItem() {
        return this.f80174a.getLinkage1SelectedItem();
    }

    @NotNull
    public WheelView getLinkage1WheelView() {
        return this.f80174a.getLinkage1WheelView();
    }

    @Nullable
    public <T> T getLinkage2SelectedItem() {
        return this.f80174a.getLinkage2SelectedItem();
    }

    @NotNull
    public WheelView getLinkage2WheelView() {
        return this.f80174a.getLinkage2WheelView();
    }

    @Nullable
    public <T> T getLinkage3SelectedItem() {
        return this.f80174a.getLinkage3SelectedItem();
    }

    @NotNull
    public WheelView getLinkage3WheelView() {
        return this.f80174a.getLinkage3WheelView();
    }

    public void setAutoFitTextSize(boolean z10) {
        this.f80174a.setAutoFitTextSize(z10);
    }

    public void setCurtainColor(@ColorInt int i10) {
        this.f80174a.setCurtainColor(i10);
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        this.f80174a.setCurtainColorRes(i10);
    }

    public void setCurved(boolean z10) {
        this.f80174a.setCurved(z10);
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        this.f80174a.setCurvedArcDirection(curvedArcDirection);
    }

    public void setCurvedArcDirectionFactor(float f10) {
        this.f80174a.setCurvedArcDirectionFactor(f10);
    }

    public void setCyclic(boolean z10) {
        this.f80174a.setCyclic(z10);
    }

    public void setData(@NotNull List<? extends Object> list, @NotNull e eVar) {
        f0.p(list, "firstData");
        f0.p(eVar, "doubleLoadDataListener");
        this.f80174a.setData(list, eVar);
    }

    public void setData(@NotNull List<? extends Object> list, @NotNull h hVar) {
        f0.p(list, "firstData");
        f0.p(hVar, "tripleLoadDataListener");
        this.f80174a.setData(list, hVar);
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        this.f80174a.setDividerCap(cap);
    }

    public void setDividerColor(@ColorInt int i10) {
        this.f80174a.setDividerColor(i10);
    }

    public void setDividerColorRes(@ColorRes int i10) {
        this.f80174a.setDividerColorRes(i10);
    }

    public void setDividerHeight(float f10) {
        this.f80174a.setDividerHeight(f10);
    }

    public void setDividerHeight(int i10) {
        this.f80174a.setDividerHeight(i10);
    }

    public void setDividerOffsetY(float f10) {
        this.f80174a.setDividerOffsetY(f10);
    }

    public void setDividerOffsetY(int i10) {
        this.f80174a.setDividerOffsetY(i10);
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        this.f80174a.setDividerType(dividerType);
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        this.f80174a.setLeftText(charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "linkage1Text");
        f0.p(charSequence2, "linkage2Text");
        f0.p(charSequence3, "linkage3Text");
        this.f80174a.setLeftText(charSequence, charSequence2, charSequence3);
    }

    public void setLeftTextColor(@ColorInt int i10) {
        this.f80174a.setLeftTextColor(i10);
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        this.f80174a.setLeftTextColorRes(i10);
    }

    public void setLeftTextGravity(int i10) {
        this.f80174a.setLeftTextGravity(i10);
    }

    public void setLeftTextMarginRight(float f10) {
        this.f80174a.setLeftTextMarginRight(f10);
    }

    public void setLeftTextMarginRight(int i10) {
        this.f80174a.setLeftTextMarginRight(i10);
    }

    public void setLeftTextSize(float f10) {
        this.f80174a.setLeftTextSize(f10);
    }

    public void setLeftTextSize(int i10) {
        this.f80174a.setLeftTextSize(i10);
    }

    public void setLineSpacing(float f10) {
        this.f80174a.setLineSpacing(f10);
    }

    public void setLineSpacing(int i10) {
        this.f80174a.setLineSpacing(i10);
    }

    public void setLinkage1TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        this.f80174a.setLinkage1TextFormatter(cVar);
    }

    public void setLinkage2TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        this.f80174a.setLinkage2TextFormatter(cVar);
    }

    public void setLinkage3TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        this.f80174a.setLinkage3TextFormatter(cVar);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80174a.setMaxTextWidthMeasureType(measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3) {
        f0.p(measureType, "linkage1Type");
        f0.p(measureType2, "linkage2Type");
        f0.p(measureType3, "linkage3Type");
        this.f80174a.setMaxTextWidthMeasureType(measureType, measureType2, measureType3);
    }

    public void setMinTextSize(float f10) {
        this.f80174a.setMinTextSize(f10);
    }

    public void setMinTextSize(int i10) {
        this.f80174a.setMinTextSize(i10);
    }

    public void setNormalTextColor(@ColorInt int i10) {
        this.f80174a.setNormalTextColor(i10);
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        this.f80174a.setNormalTextColorRes(i10);
    }

    public void setOnLinkageSelectedListener(@Nullable f fVar) {
        this.f80174a.setOnLinkageSelectedListener(fVar);
    }

    public void setOnScrollChangedListener(@Nullable vk.c cVar) {
        this.f80174a.setOnScrollChangedListener(cVar);
    }

    public void setRefractRatio(float f10) {
        this.f80174a.setRefractRatio(f10);
    }

    public void setResetSelectedPosition(boolean z10) {
        this.f80174a.setResetSelectedPosition(z10);
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        this.f80174a.setRightText(charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "linkage1Text");
        f0.p(charSequence2, "linkage2Text");
        f0.p(charSequence3, "linkage3Text");
        this.f80174a.setRightText(charSequence, charSequence2, charSequence3);
    }

    public void setRightTextColor(@ColorInt int i10) {
        this.f80174a.setRightTextColor(i10);
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        this.f80174a.setRightTextColorRes(i10);
    }

    public void setRightTextGravity(int i10) {
        this.f80174a.setRightTextGravity(i10);
    }

    public void setRightTextMarginLeft(float f10) {
        this.f80174a.setRightTextMarginLeft(f10);
    }

    public void setRightTextMarginLeft(int i10) {
        this.f80174a.setRightTextMarginLeft(i10);
    }

    public void setRightTextSize(float f10) {
        this.f80174a.setRightTextSize(f10);
    }

    public void setRightTextSize(int i10) {
        this.f80174a.setRightTextSize(i10);
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2) {
        f0.p(obj, "linkage1Item");
        f0.p(obj2, "linkage2Item");
        this.f80174a.setSelectedItem(obj, obj2);
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, @NotNull Object obj3) {
        f0.p(obj, "linkage1Item");
        f0.p(obj2, "linkage2Item");
        f0.p(obj3, "linkage3Item");
        this.f80174a.setSelectedItem(obj, obj2, obj3);
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, @NotNull Object obj3, boolean z10) {
        f0.p(obj, "linkage1Item");
        f0.p(obj2, "linkage2Item");
        f0.p(obj3, "linkage3Item");
        this.f80174a.setSelectedItem(obj, obj2, obj3, z10);
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, boolean z10) {
        f0.p(obj, "linkage1Item");
        f0.p(obj2, "linkage2Item");
        this.f80174a.setSelectedItem(obj, obj2, z10);
    }

    public void setSelectedPosition(int i10, int i11) {
        this.f80174a.setSelectedPosition(i10, i11);
    }

    public void setSelectedPosition(int i10, int i11, int i12) {
        this.f80174a.setSelectedPosition(i10, i11, i12);
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        this.f80174a.setSelectedTextColor(i10);
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        this.f80174a.setSelectedTextColorRes(i10);
    }

    public void setShowCurtain(boolean z10) {
        this.f80174a.setShowCurtain(z10);
    }

    public void setShowDivider(boolean z10) {
        this.f80174a.setShowDivider(z10);
    }

    public void setSoundEffect(boolean z10) {
        this.f80174a.setSoundEffect(z10);
    }

    public void setSoundResource(@RawRes int i10) {
        this.f80174a.setSoundResource(i10);
    }

    public void setSoundVolume(float f10) {
        this.f80174a.setSoundVolume(f10);
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        this.f80174a.setTextAlign(align);
    }

    public void setTextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        this.f80174a.setTextFormatter(cVar);
    }

    public void setTextPadding(float f10) {
        this.f80174a.setTextPadding(f10);
    }

    public void setTextPadding(int i10) {
        this.f80174a.setTextPadding(i10);
    }

    public void setTextPaddingLeft(float f10) {
        this.f80174a.setTextPaddingLeft(f10);
    }

    public void setTextPaddingLeft(int i10) {
        this.f80174a.setTextPaddingLeft(i10);
    }

    public void setTextPaddingRight(float f10) {
        this.f80174a.setTextPaddingRight(f10);
    }

    public void setTextPaddingRight(int i10) {
        this.f80174a.setTextPaddingRight(i10);
    }

    public void setTextSize(float f10) {
        this.f80174a.setTextSize(f10);
    }

    public void setTextSize(int i10) {
        this.f80174a.setTextSize(i10);
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        this.f80174a.setTypeface(typeface);
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        this.f80174a.setTypeface(typeface, z10);
    }

    public void setVisibleItems(int i10) {
        this.f80174a.setVisibleItems(i10);
    }

    public void setWheelDividerPadding(float f10) {
        this.f80174a.setWheelDividerPadding(f10);
    }

    public void setWheelDividerPadding(int i10) {
        this.f80174a.setWheelDividerPadding(i10);
    }
}
