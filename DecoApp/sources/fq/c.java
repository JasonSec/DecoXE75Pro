package fq;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.app.d;
import skin.support.tpdesign.blank.SkinTPBlankView;
import skin.support.tpdesign.bottomnavigation.SkinTPBottomNavigationView;
import skin.support.tpdesign.button.SkinTPCountdownButton;
import skin.support.tpdesign.button.SkinTPIndeterminateProgressButton;
import skin.support.tpdesign.button.SkinTPProgressButton;
import skin.support.tpdesign.button.SkinTPUnderlineButton;
import skin.support.tpdesign.card.SkinTPConstraintCardView;
import skin.support.tpdesign.checkbox.SkinTPCheckbox;
import skin.support.tpdesign.divider.SkinMaterialDivider;
import skin.support.tpdesign.image.SkinTPImageView;
import skin.support.tpdesign.indicator.SkinRecyclerViewPageIndicator;
import skin.support.tpdesign.indicator.SkinTPLoadingIndicator;
import skin.support.tpdesign.indicator.SkinTPWaveBallProgressIndicator;
import skin.support.tpdesign.indicator.SkinViewPager2PageIndicator;
import skin.support.tpdesign.indicator.SkinViewPagerPageIndicator;
import skin.support.tpdesign.layout.SkinTPCollapsingToolbarLayout;
import skin.support.tpdesign.layout.SkinTPContrastLayout;
import skin.support.tpdesign.layout.SkinTPImmersiveCoordinatorLayout;
import skin.support.tpdesign.layout.SkinTPView;
import skin.support.tpdesign.list.SkinTPListSectionView;
import skin.support.tpdesign.list.SkinTPSingleLineItemView;
import skin.support.tpdesign.list.SkinTPThreeLineItemView;
import skin.support.tpdesign.list.SkinTPTwoLineItemView;
import skin.support.tpdesign.picker.SkinTPDatePickerView;
import skin.support.tpdesign.picker.SkinTPListTimePickerView;
import skin.support.tpdesign.picker.SkinTPTimePeriodPickerView;
import skin.support.tpdesign.picker.SkinTPTimePickerView;
import skin.support.tpdesign.picker.SkinTPWeekdayPickerView;
import skin.support.tpdesign.picker.SkinTPWheelAmPmView;
import skin.support.tpdesign.picker.SkinTPWheelDayView;
import skin.support.tpdesign.picker.SkinTPWheelHourView;
import skin.support.tpdesign.picker.SkinTPWheelMinuteView;
import skin.support.tpdesign.picker.SkinTPWheelMonthView;
import skin.support.tpdesign.picker.SkinTPWheelSecondView;
import skin.support.tpdesign.picker.SkinTPWheelView;
import skin.support.tpdesign.picker.SkinTPWheelYearView;
import skin.support.tpdesign.radio.SkinTPListViewRadioGroup;
import skin.support.tpdesign.radio.SkinTPRadioButton;
import skin.support.tpdesign.searchview.SkinTPMaterialSearchView;
import skin.support.tpdesign.searchview.SkinTPSearchBar;
import skin.support.tpdesign.switchmaterial.SkinTPSwitch;
import skin.support.tpdesign.tablayout.SkinTPTabLayout;
import skin.support.tpdesign.text.SkinTPIndicatorInnerErrorTextField;
import skin.support.tpdesign.text.SkinTPIndicatorTextField;
import skin.support.tpdesign.text.SkinTPInnerErrorTextField;
import skin.support.tpdesign.text.SkinTPTextField;
import skin.support.tpdesign.text.SkinTPTextFieldStrengthIndicator;
import skin.support.tpdesign.text.SkinTPTextView;
import skin.support.tpdesign.text.SkinTPTextViewDrawable;
import skin.support.tpdesign.topbar.SkinTPTopBar;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"Lfq/c;", "Lskin/support/app/d;", "Landroid/content/Context;", "context", "", "name", "Landroid/util/AttributeSet;", "attrs", "Landroid/view/View;", "a", "<init>", "()V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class c implements d {
    @Nullable
    public View a(@NotNull Context context, @NotNull String str, @NotNull AttributeSet attributeSet) {
        f0.p(context, "context");
        f0.p(str, "name");
        f0.p(attributeSet, "attrs");
        switch (str.hashCode()) {
            case -2029831917:
                if (str.equals("com.tplink.design.searchview.TPSearchBar")) {
                    return new SkinTPSearchBar(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -2016947581:
                if (str.equals("com.tplink.design.list.TPThreeLineItemView")) {
                    return new SkinTPThreeLineItemView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -1857045494:
                if (str.equals("com.tplink.design.text.TPTextView")) {
                    return new SkinTPTextView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -1748612043:
                if (str.equals("com.tplink.design.text.TPTextField")) {
                    return new SkinTPTextField(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -1742983016:
                if (str.equals("com.tplink.design.divider.MaterialDivider")) {
                    return new SkinMaterialDivider(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -1719419080:
                if (str.equals("com.tplink.design.picker.TPDatePickerView")) {
                    return new SkinTPDatePickerView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -1581724859:
                if (str.equals("com.tplink.design.list.TPListSectionView")) {
                    return new SkinTPListSectionView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -1538133684:
                if (str.equals("com.tplink.design.image.TPImageView")) {
                    return new SkinTPImageView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -1492755166:
                if (str.equals("com.tplink.design.picker.internal.TPWheelSecondView")) {
                    return new SkinTPWheelSecondView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -1375341984:
                if (str.equals("com.tplink.design.layout.TPCollapsingToolbarLayout")) {
                    return new SkinTPCollapsingToolbarLayout(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -1323895096:
                if (str.equals("com.tplink.design.text.TPTextViewDrawable")) {
                    return new SkinTPTextViewDrawable(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -1115623144:
                if (str.equals("com.tplink.design.picker.internal.TPWheelDayView")) {
                    return new SkinTPWheelDayView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -641377992:
                if (str.equals("com.tplink.design.picker.TPTimePeriodPickerView")) {
                    return new SkinTPTimePeriodPickerView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -446411517:
                if (str.equals("com.tplink.design.text.TPInnerErrorTextField")) {
                    return new SkinTPInnerErrorTextField(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -389812418:
                if (str.equals("com.tplink.design.blank.TPBlankView")) {
                    return new SkinTPBlankView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -251050057:
                if (str.equals("com.tplink.design.picker.internal.TPWheelAmPmView")) {
                    return new SkinTPWheelAmPmView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -174258281:
                if (str.equals("com.tplink.design.picker.TPTimePickerView")) {
                    return new SkinTPTimePickerView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -144651131:
                if (str.equals("com.tplink.design.checkbox.TPCheckbox")) {
                    return new SkinTPCheckbox(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -134468842:
                if (str.equals("com.tplink.design.text.TPIndicatorTextField")) {
                    return new SkinTPIndicatorTextField(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -86478746:
                if (str.equals("com.tplink.design.indicator.ViewPagerPageIndicator")) {
                    return new SkinViewPagerPageIndicator(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case -80822626:
                if (str.equals("com.tplink.design.switchmaterial.TPSwitch")) {
                    return new SkinTPSwitch(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case -54726974:
                if (str.equals("com.tplink.design.picker.internal.TPWheelMinuteView")) {
                    return new SkinTPWheelMinuteView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 114212423:
                if (str.equals("com.tplink.design.layout.TPContrastLayout")) {
                    return new SkinTPContrastLayout(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 185396491:
                if (str.equals("com.tplink.design.button.TPUnderlineButton")) {
                    return new SkinTPUnderlineButton(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 312909159:
                if (str.equals("com.tplink.design.card.TPConstraintCardView")) {
                    return new SkinTPConstraintCardView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 377425321:
                if (str.equals("com.tplink.design.picker.TPWheelView")) {
                    return new SkinTPWheelView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 467549802:
                if (str.equals("com.tplink.design.bottomnavigation.TPBottomNavigationView")) {
                    return new SkinTPBottomNavigationView(context, attributeSet);
                }
                break;
            case 566587640:
                if (str.equals("com.tplink.design.indicator.RecyclerViewPageIndicator")) {
                    return new SkinRecyclerViewPageIndicator(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 607943339:
                if (str.equals("com.tplink.design.picker.internal.TPWheelYearView")) {
                    return new SkinTPWheelYearView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 668307515:
                if (str.equals("com.tplink.design.radio.TPListViewRadioGroup")) {
                    return new SkinTPListViewRadioGroup(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 684011002:
                if (str.equals("com.tplink.design.layout.TPImmersiveCoordinatorLayout")) {
                    return new SkinTPImmersiveCoordinatorLayout(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 698342513:
                if (str.equals("com.tplink.design.list.TPTwoLineItemView")) {
                    return new SkinTPTwoLineItemView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 754248100:
                if (str.equals("com.tplink.design.picker.TPWeekdayPickerView")) {
                    return new SkinTPWeekdayPickerView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 849418378:
                if (str.equals("com.tplink.design.indicator.TPWaveBallProgressIndicator")) {
                    return new SkinTPWaveBallProgressIndicator(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 855190588:
                if (str.equals("com.tplink.design.picker.internal.TPWheelMonthView")) {
                    return new SkinTPWheelMonthView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 904955141:
                if (str.equals("com.tplink.design.searchview.internal.TPMaterialSearchView")) {
                    return new SkinTPMaterialSearchView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 998939824:
                if (str.equals("com.tplink.design.button.TPCountdownButton")) {
                    return new SkinTPCountdownButton(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 999249376:
                if (str.equals("com.tplink.design.layout.TPView")) {
                    return new SkinTPView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 1122994969:
                if (str.equals("com.tplink.design.text.TPTextFieldStrengthIndicator")) {
                    return new SkinTPTextFieldStrengthIndicator(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 1129288347:
                if (str.equals("com.tplink.design.list.TPSingleLineItemView")) {
                    return new SkinTPSingleLineItemView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 1160229426:
                if (str.equals("com.tplink.design.button.TPProgressButton")) {
                    return new SkinTPProgressButton(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 1258226771:
                if (str.equals("com.tplink.design.indicator.TPLoadingIndicator")) {
                    return new SkinTPLoadingIndicator(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 1261122543:
                if (str.equals("com.tplink.design.tablayout.TPTabLayout")) {
                    return new SkinTPTabLayout(context, attributeSet);
                }
                break;
            case 1479218521:
                if (str.equals("com.tplink.design.radio.TPRadioButton")) {
                    return new SkinTPRadioButton(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 1606809031:
                if (str.equals("com.tplink.design.button.TPIndeterminateProgressButton")) {
                    return new SkinTPIndeterminateProgressButton(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 1743106472:
                if (str.equals("com.tplink.design.indicator.ViewPager2PageIndicator")) {
                    return new SkinViewPager2PageIndicator(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 1777032709:
                if (str.equals("com.tplink.design.topbar.TPTopBar")) {
                    return new SkinTPTopBar(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
            case 1902623954:
                if (str.equals("com.tplink.design.picker.internal.TPWheelHourView")) {
                    return new SkinTPWheelHourView(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 2002634404:
                if (str.equals("com.tplink.design.text.TPIndicatorInnerErrorTextField")) {
                    return new SkinTPIndicatorInnerErrorTextField(context, attributeSet, 0, 4, (u) null);
                }
                break;
            case 2038690901:
                if (str.equals("com.tplink.design.picker.TPListTimePickerView")) {
                    return new SkinTPListTimePickerView(context, attributeSet, 0, 0, 12, (u) null);
                }
                break;
        }
        return null;
    }
}
