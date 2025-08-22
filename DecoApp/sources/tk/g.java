package tk;

import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.zyyoona7.wheel.WheelView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b\u0015\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH&J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\nH&J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H&J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\bH&J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H&J\u0012\u0010\u0019\u001a\u00020\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u0002H&J\u0012\u0010\u001b\u001a\u00020\u00042\b\b\u0001\u0010\u001a\u001a\u00020\u0002H&J\u0012\u0010\u001c\u001a\u00020\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u0002H&J\u0012\u0010\u001d\u001a\u00020\u00042\b\b\u0001\u0010\u001a\u001a\u00020\u0002H&J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0002H&J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\bH&J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0002H&J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\bH&J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0002H&J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\bH&J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H&J\u0018\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020\nH&J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\nH&J\u0012\u0010.\u001a\u00020\u00042\b\b\u0001\u0010-\u001a\u00020\u0002H&J\u0012\u00100\u001a\u00020\u00042\b\b\u0001\u0010/\u001a\u00020\u0002H&J\u0010\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0002H&J\u0010\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\bH&J\u0010\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u000204H&J\u0010\u00107\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0002H&J\u0010\u00107\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\bH&J\u0010\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u000208H&J\u0010\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0002H&J\u0010\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\bH&J\u0010\u0010?\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\nH&J\u0012\u0010A\u001a\u00020\u00042\b\b\u0001\u0010@\u001a\u00020\u0002H&J\u0012\u0010C\u001a\u00020\u00042\b\b\u0001\u0010B\u001a\u00020\u0002H&J\u0010\u0010E\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\nH&J\u0010\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH&J\u0010\u0010J\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\bH&J\u0010\u0010L\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\bH&J\u0010\u0010N\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\nH&J\u0012\u0010P\u001a\u00020\u00042\b\b\u0001\u0010O\u001a\u00020\u0002H&J\u0010\u0010R\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\bH&J\u0010\u0010T\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\nH&J\u0010\u0010W\u001a\u00020\u00042\u0006\u0010V\u001a\u00020UH&J\u0010\u0010X\u001a\u00020\u00042\u0006\u0010V\u001a\u00020UH&J\u0010\u0010Y\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H&J\u0010\u0010Y\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH&J\u0010\u0010Z\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H&J\u0010\u0010Z\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH&J\u0012\u0010\\\u001a\u00020\u00042\b\b\u0001\u0010[\u001a\u00020\u0002H&J\u0012\u0010^\u001a\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\u0002H&J\u0012\u0010_\u001a\u00020\u00042\b\b\u0001\u0010[\u001a\u00020\u0002H&J\u0012\u0010`\u001a\u00020\u00042\b\b\u0001\u0010]\u001a\u00020\u0002H&J\u0010\u0010b\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u0002H&J\u0010\u0010b\u001a\u00020\u00042\u0006\u0010c\u001a\u00020\bH&J\u0010\u0010e\u001a\u00020\u00042\u0006\u0010d\u001a\u00020\u0002H&J\u0010\u0010e\u001a\u00020\u00042\u0006\u0010f\u001a\u00020\bH&J\u0010\u0010h\u001a\u00020\u00042\u0006\u0010g\u001a\u00020\u0002H&J\u0010\u0010i\u001a\u00020\u00042\u0006\u0010g\u001a\u00020\u0002H&¨\u0006jÀ\u0006\u0003"}, d2 = {"Ltk/g;", "", "", "visibleItems", "Lkotlin/d1;", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "setRightText", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public interface g {
    void setAutoFitTextSize(boolean z10);

    void setCurtainColor(@ColorInt int i10);

    void setCurtainColorRes(@ColorRes int i10);

    void setCurved(boolean z10);

    void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection);

    void setCurvedArcDirectionFactor(float f10);

    void setCyclic(boolean z10);

    void setDividerCap(@NotNull Paint.Cap cap);

    void setDividerColor(@ColorInt int i10);

    void setDividerColorRes(@ColorRes int i10);

    void setDividerHeight(float f10);

    void setDividerHeight(int i10);

    void setDividerOffsetY(float f10);

    void setDividerOffsetY(int i10);

    void setDividerType(@NotNull WheelView.DividerType dividerType);

    void setLeftText(@NotNull CharSequence charSequence);

    void setLeftTextColor(@ColorInt int i10);

    void setLeftTextColorRes(@ColorRes int i10);

    void setLeftTextGravity(int i10);

    void setLeftTextMarginRight(float f10);

    void setLeftTextMarginRight(int i10);

    void setLeftTextSize(float f10);

    void setLeftTextSize(int i10);

    void setLineSpacing(float f10);

    void setLineSpacing(int i10);

    void setMinTextSize(float f10);

    void setMinTextSize(int i10);

    void setNormalTextColor(@ColorInt int i10);

    void setNormalTextColorRes(@ColorRes int i10);

    void setRefractRatio(float f10);

    void setResetSelectedPosition(boolean z10);

    void setRightText(@NotNull CharSequence charSequence);

    void setRightTextColor(@ColorInt int i10);

    void setRightTextColorRes(@ColorRes int i10);

    void setRightTextGravity(int i10);

    void setRightTextMarginLeft(float f10);

    void setRightTextMarginLeft(int i10);

    void setRightTextSize(float f10);

    void setRightTextSize(int i10);

    void setSelectedTextColor(@ColorInt int i10);

    void setSelectedTextColorRes(@ColorRes int i10);

    void setShowCurtain(boolean z10);

    void setShowDivider(boolean z10);

    void setSoundEffect(boolean z10);

    void setSoundResource(@RawRes int i10);

    void setSoundVolume(float f10);

    void setTextAlign(@NotNull Paint.Align align);

    void setTextPadding(float f10);

    void setTextPadding(int i10);

    void setTextPaddingLeft(float f10);

    void setTextPaddingLeft(int i10);

    void setTextPaddingRight(float f10);

    void setTextPaddingRight(int i10);

    void setTextSize(float f10);

    void setTextSize(int i10);

    void setTypeface(@NotNull Typeface typeface);

    void setTypeface(@NotNull Typeface typeface, boolean z10);

    void setVisibleItems(int i10);

    void setWheelDividerPadding(float f10);

    void setWheelDividerPadding(int i10);
}
