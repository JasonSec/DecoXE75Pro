package tk;

import com.zyyoona7.wheel.WheelView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uk.e;
import uk.f;
import uk.h;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u001e\u0010\r\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH&J\u001e\u0010\r\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000eH&J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H&J \u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H&J \u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017H&J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H&J \u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0001H&J(\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017H&J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH&J \u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH&J\u0012\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H&J\u0012\u0010%\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010$H&J \u0010*\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&H&J \u0010+\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&H&J\u0017\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010,H&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010,H&¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010,H&¢\u0006\u0004\b0\u0010.J\b\u00102\u001a\u000201H&J\b\u00103\u001a\u000201H&J\b\u00104\u001a\u000201H&¨\u00065À\u0006\u0003"}, d2 = {"Ltk/c;", "", "Lcom/zyyoona7/wheel/formatter/c;", "textFormatter", "Lkotlin/d1;", "setTextFormatter", "setLinkage1TextFormatter", "setLinkage2TextFormatter", "setLinkage3TextFormatter", "", "firstData", "Luk/e;", "doubleLoadDataListener", "setData", "Luk/h;", "tripleLoadDataListener", "", "linkage1Pos", "linkage2Pos", "setSelectedPosition", "linkage3Pos", "linkage1Item", "linkage2Item", "", "isCompareFormatText", "setSelectedItem", "linkage3Item", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setMaxTextWidthMeasureType", "linkage1Type", "linkage2Type", "linkage3Type", "Lvk/c;", "listener", "setOnScrollChangedListener", "Luk/f;", "setOnLinkageSelectedListener", "", "linkage1Text", "linkage2Text", "linkage3Text", "setLeftText", "setRightText", "T", "getLinkage1SelectedItem", "()Ljava/lang/Object;", "getLinkage2SelectedItem", "getLinkage3SelectedItem", "Lcom/zyyoona7/wheel/WheelView;", "getLinkage1WheelView", "getLinkage2WheelView", "getLinkage3WheelView", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public interface c {
    @Nullable
    <T> T getLinkage1SelectedItem();

    @NotNull
    WheelView getLinkage1WheelView();

    @Nullable
    <T> T getLinkage2SelectedItem();

    @NotNull
    WheelView getLinkage2WheelView();

    @Nullable
    <T> T getLinkage3SelectedItem();

    @NotNull
    WheelView getLinkage3WheelView();

    void setData(@NotNull List<? extends Object> list, @NotNull e eVar);

    void setData(@NotNull List<? extends Object> list, @NotNull h hVar);

    void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3);

    void setLinkage1TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar);

    void setLinkage2TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar);

    void setLinkage3TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar);

    void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3);

    void setOnLinkageSelectedListener(@Nullable f fVar);

    void setOnScrollChangedListener(@Nullable vk.c cVar);

    void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3);

    void setSelectedItem(@NotNull Object obj, @NotNull Object obj2);

    void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, @NotNull Object obj3);

    void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, @NotNull Object obj3, boolean z10);

    void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, boolean z10);

    void setSelectedPosition(int i10, int i11);

    void setSelectedPosition(int i10, int i11, int i12);

    void setTextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar);
}
