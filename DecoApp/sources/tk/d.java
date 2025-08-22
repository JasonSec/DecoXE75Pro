package tk;

import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.zyyoona7.wheel.WheelView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uk.e;
import uk.f;
import uk.h;
import vk.b;
import vk.c;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b(\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B*\u0012\t\u0010¤\u0001\u001a\u0004\u0018\u00010\u0005\u0012\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u0005\u0012\t\u0010§\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b±\u0001\u0010²\u0001J$\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u001e\u0010\u001c\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u001e\u0010\u001c\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0018\u0010!\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0016J \u0010!\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0016J\u0018\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0018H\u0016J \u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&H\u0016J \u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0018H\u0016J(\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&H\u0016J\u0012\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010,\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-H\u0016J \u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-H\u0016J\u0017\u00104\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u00103H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u00103H\u0016¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u00103H\u0016¢\u0006\u0004\b7\u00105J\b\u00108\u001a\u00020\u0005H\u0016J\b\u00109\u001a\u00020\u0005H\u0016J\b\u0010:\u001a\u00020\u0005H\u0016J\u0010\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\tH\u0016J\u0010\u0010>\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\tH\u0016J\u0010\u0010>\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020?H\u0016J\u0010\u0010B\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020&H\u0016J\u0010\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\tH\u0016J\u0010\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020?H\u0016J\u0010\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020&H\u0016J\u0010\u0010I\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\tH\u0016J\u0010\u0010I\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020?H\u0016J\u0010\u0010M\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020KH\u0016J\u0012\u0010O\u001a\u00020\u000b2\b\b\u0001\u0010N\u001a\u00020\tH\u0016J\u0012\u0010Q\u001a\u00020\u000b2\b\b\u0001\u0010P\u001a\u00020\tH\u0016J\u0012\u0010R\u001a\u00020\u000b2\b\b\u0001\u0010N\u001a\u00020\tH\u0016J\u0012\u0010S\u001a\u00020\u000b2\b\b\u0001\u0010P\u001a\u00020\tH\u0016J\u0010\u0010U\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\tH\u0016J\u0010\u0010U\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020?H\u0016J\u0010\u0010X\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\tH\u0016J\u0010\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020?H\u0016J\u0010\u0010[\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020\tH\u0016J\u0010\u0010[\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020?H\u0016J\u0010\u0010_\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020]H\u0016J\u0018\u0010_\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020&H\u0016J\u0010\u0010b\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020&H\u0016J\u0012\u0010d\u001a\u00020\u000b2\b\b\u0001\u0010c\u001a\u00020\tH\u0016J\u0012\u0010f\u001a\u00020\u000b2\b\b\u0001\u0010e\u001a\u00020\tH\u0016J\u0010\u0010h\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\tH\u0016J\u0010\u0010h\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020?H\u0016J\u0010\u0010l\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020jH\u0016J\u0010\u0010m\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\tH\u0016J\u0010\u0010m\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020?H\u0016J\u0010\u0010p\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020nH\u0016J\u0010\u0010r\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020\tH\u0016J\u0010\u0010r\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020?H\u0016J\u0010\u0010u\u001a\u00020\u000b2\u0006\u0010t\u001a\u00020&H\u0016J\u0012\u0010w\u001a\u00020\u000b2\b\b\u0001\u0010v\u001a\u00020\tH\u0016J\u0012\u0010y\u001a\u00020\u000b2\b\b\u0001\u0010x\u001a\u00020\tH\u0016J\u0010\u0010{\u001a\u00020\u000b2\u0006\u0010z\u001a\u00020&H\u0016J\u0010\u0010~\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020|H\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u001a\u00020?H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020?H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020&H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020?H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020&H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\tH\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020?H\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\tH\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020?H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020?H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020?H\u0016J\u0012\u0010¡\u0001\u001a\u00020\u000b2\u0007\u0010 \u0001\u001a\u00020\tH\u0016J\u0012\u0010¢\u0001\u001a\u00020\u000b2\u0007\u0010 \u0001\u001a\u00020\tH\u0016R\u001a\u0010¤\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u000e\u0010£\u0001R\u001a\u0010¥\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\f\u0010£\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010£\u0001R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001b\u0010®\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010­\u0001R\u001a\u0010°\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010¯\u0001¨\u0006³\u0001"}, d2 = {"Ltk/d;", "Lvk/b;", "Lvk/c;", "Ltk/c;", "Ltk/g;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "scrollOffsetY", "a", "state", "g", "Lcom/zyyoona7/wheel/formatter/c;", "textFormatter", "setTextFormatter", "setLinkage1TextFormatter", "setLinkage2TextFormatter", "setLinkage3TextFormatter", "", "", "firstData", "Luk/e;", "doubleLoadDataListener", "setData", "Luk/h;", "tripleLoadDataListener", "linkage1Pos", "linkage2Pos", "setSelectedPosition", "linkage3Pos", "linkage1Item", "linkage2Item", "setSelectedItem", "", "isCompareFormatText", "linkage3Item", "listener", "setOnScrollChangedListener", "Luk/f;", "setOnLinkageSelectedListener", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setMaxTextWidthMeasureType", "linkage1Type", "linkage2Type", "linkage3Type", "T", "getLinkage1SelectedItem", "()Ljava/lang/Object;", "getLinkage2SelectedItem", "getLinkage3SelectedItem", "getLinkage1WheelView", "getLinkage2WheelView", "getLinkage3WheelView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "linkage1Text", "linkage2Text", "linkage3Text", "setRightText", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "Lcom/zyyoona7/wheel/WheelView;", "wheelView1", "wheelView2", "c", "wheelView3", "d", "Luk/e;", "e", "Luk/h;", "f", "Lvk/c;", "scrollChangedListener", "Luk/f;", "linkageSelectedListener", "<init>", "(Lcom/zyyoona7/wheel/WheelView;Lcom/zyyoona7/wheel/WheelView;Lcom/zyyoona7/wheel/WheelView;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class d implements b, c, c, g {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private WheelView f87440a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private WheelView f87441b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private WheelView f87442c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private e f87443d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private h f87444e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private c f87445f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private f f87446g;

    public d(@Nullable WheelView wheelView, @Nullable WheelView wheelView2, @Nullable WheelView wheelView3) {
        this.f87440a = wheelView;
        this.f87441b = wheelView2;
        this.f87442c = wheelView3;
        if (wheelView != null) {
            wheelView.setOnItemSelectedListener(this);
        }
        WheelView wheelView4 = this.f87441b;
        if (wheelView4 != null) {
            wheelView4.setOnItemSelectedListener(this);
        }
        WheelView wheelView5 = this.f87442c;
        if (wheelView5 != null) {
            wheelView5.setOnItemSelectedListener(this);
        }
        WheelView wheelView6 = this.f87440a;
        if (wheelView6 != null) {
            wheelView6.setOnScrollChangedListener(this);
        }
        WheelView wheelView7 = this.f87441b;
        if (wheelView7 != null) {
            wheelView7.setOnScrollChangedListener(this);
        }
        WheelView wheelView8 = this.f87442c;
        if (wheelView8 != null) {
            wheelView8.setOnScrollChangedListener(this);
        }
        setAutoFitTextSize(true);
        setResetSelectedPosition(true);
    }

    public void a(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f87445f;
        if (cVar != null) {
            cVar.a(wheelView, i10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004d, code lost:
        if (r2 == null) goto L_0x004f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.NotNull com.zyyoona7.wheel.WheelView r2, @org.jetbrains.annotations.NotNull com.zyyoona7.wheel.adapter.a<?> r3, int r4) {
        /*
            r1 = this;
            java.lang.String r4 = "wheelView"
            kotlin.jvm.internal.f0.p(r2, r4)
            java.lang.String r4 = "adapter"
            kotlin.jvm.internal.f0.p(r3, r4)
            com.zyyoona7.wheel.WheelView r3 = r1.f87440a
            r4 = -1
            if (r3 == 0) goto L_0x0014
            int r3 = r3.getId()
            goto L_0x0015
        L_0x0014:
            r3 = r4
        L_0x0015:
            com.zyyoona7.wheel.WheelView r0 = r1.f87441b
            if (r0 == 0) goto L_0x001d
            int r4 = r0.getId()
        L_0x001d:
            int r2 = r2.getId()
            if (r2 != r3) goto L_0x006b
            uk.h r2 = r1.f87444e
            if (r2 == 0) goto L_0x004f
            com.zyyoona7.wheel.WheelView r3 = r1.f87441b
            if (r3 == 0) goto L_0x0036
            com.zyyoona7.wheel.WheelView r4 = r1.getLinkage1WheelView()
            java.util.List r4 = r2.a(r4)
            r3.setData(r4)
        L_0x0036:
            com.zyyoona7.wheel.WheelView r3 = r1.f87442c
            if (r3 == 0) goto L_0x004c
            com.zyyoona7.wheel.WheelView r4 = r1.getLinkage1WheelView()
            com.zyyoona7.wheel.WheelView r0 = r1.getLinkage2WheelView()
            java.util.List r2 = r2.b(r4, r0)
            r3.setData(r2)
            kotlin.d1 r2 = kotlin.d1.f92397a
            goto L_0x004d
        L_0x004c:
            r2 = 0
        L_0x004d:
            if (r2 != 0) goto L_0x0084
        L_0x004f:
            com.zyyoona7.wheel.WheelView r2 = r1.f87441b
            if (r2 == 0) goto L_0x0084
            uk.e r3 = r1.f87443d
            if (r3 == 0) goto L_0x0061
            com.zyyoona7.wheel.WheelView r4 = r1.getLinkage1WheelView()
            java.util.List r3 = r3.a(r4)
            if (r3 != 0) goto L_0x0065
        L_0x0061:
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0065:
            r2.setData(r3)
            kotlin.d1 r2 = kotlin.d1.f92397a
            goto L_0x0084
        L_0x006b:
            if (r2 != r4) goto L_0x0084
            uk.h r2 = r1.f87444e
            if (r2 == 0) goto L_0x0084
            com.zyyoona7.wheel.WheelView r3 = r1.f87442c
            if (r3 == 0) goto L_0x0084
            com.zyyoona7.wheel.WheelView r4 = r1.getLinkage1WheelView()
            com.zyyoona7.wheel.WheelView r0 = r1.getLinkage2WheelView()
            java.util.List r2 = r2.b(r4, r0)
            r3.setData(r2)
        L_0x0084:
            uk.f r2 = r1.f87446g
            if (r2 == 0) goto L_0x0093
            com.zyyoona7.wheel.WheelView r3 = r1.getLinkage1WheelView()
            com.zyyoona7.wheel.WheelView r4 = r1.f87441b
            com.zyyoona7.wheel.WheelView r0 = r1.f87442c
            r2.a(r3, r4, r0)
        L_0x0093:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tk.d.b(com.zyyoona7.wheel.WheelView, com.zyyoona7.wheel.adapter.a, int):void");
    }

    public void g(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f87445f;
        if (cVar != null) {
            cVar.g(wheelView, i10);
        }
    }

    @Nullable
    public <T> T getLinkage1SelectedItem() {
        return getLinkage1WheelView().getSelectedItem();
    }

    @NotNull
    public WheelView getLinkage1WheelView() {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            f0.m(wheelView);
            return wheelView;
        }
        throw new IllegalArgumentException("First WheelView is null.".toString());
    }

    @Nullable
    public <T> T getLinkage2SelectedItem() {
        return getLinkage2WheelView().getSelectedItem();
    }

    @NotNull
    public WheelView getLinkage2WheelView() {
        WheelView wheelView = this.f87441b;
        if (wheelView != null) {
            f0.m(wheelView);
            return wheelView;
        }
        throw new IllegalArgumentException("Second WheelView is null.".toString());
    }

    @Nullable
    public <T> T getLinkage3SelectedItem() {
        return getLinkage3WheelView().getSelectedItem();
    }

    @NotNull
    public WheelView getLinkage3WheelView() {
        WheelView wheelView = this.f87442c;
        if (wheelView != null) {
            f0.m(wheelView);
            return wheelView;
        }
        throw new IllegalArgumentException("Third WheelView is null.".toString());
    }

    public void setAutoFitTextSize(boolean z10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setAutoFitTextSize(z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setAutoFitTextSize(z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setAutoFitTextSize(z10);
        }
    }

    public void setCurtainColor(@ColorInt int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setCurtainColor(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setCurtainColor(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setCurtainColor(i10);
        }
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setCurtainColorRes(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setCurtainColorRes(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setCurtainColorRes(i10);
        }
    }

    public void setCurved(boolean z10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setCurved(z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setCurved(z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setCurved(z10);
        }
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setCurvedArcDirection(curvedArcDirection);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setCurvedArcDirection(curvedArcDirection);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setCurvedArcDirection(curvedArcDirection);
        }
    }

    public void setCurvedArcDirectionFactor(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setCurvedArcDirectionFactor(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setCurvedArcDirectionFactor(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setCurvedArcDirectionFactor(f10);
        }
    }

    public void setCyclic(boolean z10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setCyclic(z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setCyclic(z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setCyclic(z10);
        }
    }

    public void setData(@NotNull List<? extends Object> list, @NotNull e eVar) {
        List<Object> list2;
        f0.p(list, "firstData");
        f0.p(eVar, "doubleLoadDataListener");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setData(list);
        }
        this.f87443d = eVar;
        this.f87444e = null;
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            if (eVar == null || (list2 = eVar.a(getLinkage1WheelView())) == null) {
                list2 = CollectionsKt__CollectionsKt.F();
            }
            wheelView2.setData(list2);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setVisibility(8);
        }
    }

    public void setData(@NotNull List<? extends Object> list, @NotNull h hVar) {
        List<Object> list2;
        List<Object> list3;
        f0.p(list, "firstData");
        f0.p(hVar, "tripleLoadDataListener");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setData(list);
        }
        this.f87444e = hVar;
        this.f87443d = null;
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            if (hVar == null || (list3 = hVar.a(getLinkage1WheelView())) == null) {
                list3 = CollectionsKt__CollectionsKt.F();
            }
            wheelView2.setData(list3);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            h hVar2 = this.f87444e;
            if (hVar2 == null || (list2 = hVar2.b(getLinkage1WheelView(), getLinkage2WheelView())) == null) {
                list2 = CollectionsKt__CollectionsKt.F();
            }
            wheelView3.setData(list2);
        }
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerCap(cap);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerCap(cap);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerCap(cap);
        }
    }

    public void setDividerColor(@ColorInt int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerColor(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerColor(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerColor(i10);
        }
    }

    public void setDividerColorRes(@ColorRes int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerColorRes(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerColorRes(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerColorRes(i10);
        }
    }

    public void setDividerHeight(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerHeight(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerHeight(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerHeight(f10);
        }
    }

    public void setDividerHeight(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerHeight(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerHeight(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerHeight(i10);
        }
    }

    public void setDividerOffsetY(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerOffsetY(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerOffsetY(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerOffsetY(f10);
        }
    }

    public void setDividerOffsetY(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerOffsetY(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerOffsetY(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerOffsetY(i10);
        }
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerType(dividerType);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerType(dividerType);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerType(dividerType);
        }
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        setLeftText(charSequence, charSequence, charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "linkage1Text");
        f0.p(charSequence2, "linkage2Text");
        f0.p(charSequence3, "linkage3Text");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftText(charSequence);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftText(charSequence2);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftText(charSequence3);
        }
    }

    public void setLeftTextColor(@ColorInt int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftTextColor(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftTextColor(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftTextColor(i10);
        }
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftTextColorRes(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftTextColorRes(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftTextColorRes(i10);
        }
    }

    public void setLeftTextGravity(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftTextGravity(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftTextGravity(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftTextGravity(i10);
        }
    }

    public void setLeftTextMarginRight(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftTextMarginRight(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftTextMarginRight(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftTextMarginRight(f10);
        }
    }

    public void setLeftTextMarginRight(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftTextMarginRight(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftTextMarginRight(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftTextMarginRight(i10);
        }
    }

    public void setLeftTextSize(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftTextSize(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftTextSize(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftTextSize(f10);
        }
    }

    public void setLeftTextSize(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLeftTextSize(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLeftTextSize(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLeftTextSize(i10);
        }
    }

    public void setLineSpacing(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLineSpacing(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLineSpacing(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLineSpacing(f10);
        }
    }

    public void setLineSpacing(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setLineSpacing(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setLineSpacing(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setLineSpacing(i10);
        }
    }

    public void setLinkage1TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextFormatter(cVar);
        }
    }

    public void setLinkage2TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        WheelView wheelView = this.f87441b;
        if (wheelView != null) {
            wheelView.setTextFormatter(cVar);
        }
    }

    public void setLinkage3TextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        WheelView wheelView = this.f87442c;
        if (wheelView != null) {
            wheelView.setTextFormatter(cVar);
        }
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        setMaxTextWidthMeasureType(measureType, measureType, measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3) {
        f0.p(measureType, "linkage1Type");
        f0.p(measureType2, "linkage2Type");
        f0.p(measureType3, "linkage3Type");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setMaxTextWidthMeasureType(measureType);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setMaxTextWidthMeasureType(measureType2);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setMaxTextWidthMeasureType(measureType3);
        }
    }

    public void setMinTextSize(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setMinTextSize(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setMinTextSize(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setMinTextSize(f10);
        }
    }

    public void setMinTextSize(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setMinTextSize(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setMinTextSize(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setMinTextSize(i10);
        }
    }

    public void setNormalTextColor(@ColorInt int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setNormalTextColor(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setNormalTextColor(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setNormalTextColor(i10);
        }
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setNormalTextColorRes(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setNormalTextColorRes(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setNormalTextColorRes(i10);
        }
    }

    public void setOnLinkageSelectedListener(@Nullable f fVar) {
        this.f87446g = fVar;
    }

    public void setOnScrollChangedListener(@Nullable c cVar) {
        this.f87445f = cVar;
    }

    public void setRefractRatio(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRefractRatio(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRefractRatio(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRefractRatio(f10);
        }
    }

    public void setResetSelectedPosition(boolean z10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setResetSelectedPosition(z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setResetSelectedPosition(z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setResetSelectedPosition(z10);
        }
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        setRightText(charSequence, charSequence, charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "linkage1Text");
        f0.p(charSequence2, "linkage2Text");
        f0.p(charSequence3, "linkage3Text");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightText(charSequence);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightText(charSequence2);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightText(charSequence3);
        }
    }

    public void setRightTextColor(@ColorInt int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightTextColor(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightTextColor(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightTextColor(i10);
        }
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightTextColorRes(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightTextColorRes(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightTextColorRes(i10);
        }
    }

    public void setRightTextGravity(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightTextGravity(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightTextGravity(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightTextGravity(i10);
        }
    }

    public void setRightTextMarginLeft(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightTextMarginLeft(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightTextMarginLeft(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightTextMarginLeft(f10);
        }
    }

    public void setRightTextMarginLeft(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightTextMarginLeft(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightTextMarginLeft(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightTextMarginLeft(i10);
        }
    }

    public void setRightTextSize(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightTextSize(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightTextSize(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightTextSize(f10);
        }
    }

    public void setRightTextSize(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setRightTextSize(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setRightTextSize(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setRightTextSize(i10);
        }
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2) {
        f0.p(obj, "linkage1Item");
        f0.p(obj2, "linkage2Item");
        setSelectedItem(obj, obj2, false);
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, @NotNull Object obj3) {
        f0.p(obj, "linkage1Item");
        f0.p(obj2, "linkage2Item");
        f0.p(obj3, "linkage3Item");
        setSelectedItem(obj, obj2, obj3, false);
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, @NotNull Object obj3, boolean z10) {
        Object obj4 = obj;
        Object obj5 = obj2;
        Object obj6 = obj3;
        boolean z11 = z10;
        f0.p(obj4, "linkage1Item");
        f0.p(obj5, "linkage2Item");
        f0.p(obj6, "linkage3Item");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            WheelView.setSelectedPosition$default(wheelView, wheelView.indexOf(obj4, z11), false, 0, 6, (Object) null);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            WheelView.setSelectedPosition$default(wheelView2, wheelView2.indexOf(obj5, z11), false, 0, 6, (Object) null);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            WheelView.setSelectedPosition$default(wheelView3, wheelView3.indexOf(obj6, z11), false, 0, 6, (Object) null);
        }
    }

    public void setSelectedItem(@NotNull Object obj, @NotNull Object obj2, boolean z10) {
        f0.p(obj, "linkage1Item");
        f0.p(obj2, "linkage2Item");
        setSelectedItem(obj, obj2, "", z10);
    }

    public void setSelectedPosition(int i10, int i11) {
        setSelectedPosition(i10, i11, -1);
    }

    public void setSelectedPosition(int i10, int i11, int i12) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            WheelView.setSelectedPosition$default(wheelView, i10, false, 0, 6, (Object) null);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            WheelView.setSelectedPosition$default(wheelView2, i11, false, 0, 6, (Object) null);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            WheelView.setSelectedPosition$default(wheelView3, i12, false, 0, 6, (Object) null);
        }
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setSelectedTextColor(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setSelectedTextColor(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setSelectedTextColor(i10);
        }
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setSelectedTextColorRes(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setSelectedTextColorRes(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setSelectedTextColorRes(i10);
        }
    }

    public void setShowCurtain(boolean z10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setShowCurtain(z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setShowCurtain(z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setShowCurtain(z10);
        }
    }

    public void setShowDivider(boolean z10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setShowDivider(z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setShowDivider(z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setShowDivider(z10);
        }
    }

    public void setSoundEffect(boolean z10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setSoundEffect(z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setSoundEffect(z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setSoundEffect(z10);
        }
    }

    public void setSoundResource(@RawRes int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setSoundResource(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setSoundResource(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setSoundResource(i10);
        }
    }

    public void setSoundVolume(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setSoundVolume(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setSoundVolume(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setSoundVolume(f10);
        }
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextAlign(align);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextAlign(align);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextAlign(align);
        }
    }

    public void setTextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextFormatter(cVar);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextFormatter(cVar);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextFormatter(cVar);
        }
    }

    public void setTextPadding(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextPadding(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextPadding(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextPadding(f10);
        }
    }

    public void setTextPadding(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextPaddingLeft(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextPaddingLeft(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextPaddingLeft(i10);
        }
        WheelView wheelView4 = this.f87440a;
        if (wheelView4 != null) {
            wheelView4.setTextPaddingRight(i10);
        }
        WheelView wheelView5 = this.f87441b;
        if (wheelView5 != null) {
            wheelView5.setTextPaddingRight(i10);
        }
        WheelView wheelView6 = this.f87442c;
        if (wheelView6 != null) {
            wheelView6.setTextPaddingRight(i10);
        }
    }

    public void setTextPaddingLeft(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextPaddingLeft(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextPaddingLeft(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextPaddingLeft(f10);
        }
    }

    public void setTextPaddingLeft(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextPaddingLeft(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextPaddingLeft(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextPaddingLeft(i10);
        }
    }

    public void setTextPaddingRight(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextPaddingRight(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextPaddingRight(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextPaddingRight(f10);
        }
    }

    public void setTextPaddingRight(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextPaddingRight(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextPaddingRight(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextPaddingRight(i10);
        }
    }

    public void setTextSize(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextSize(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextSize(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextSize(f10);
        }
    }

    public void setTextSize(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTextSize(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTextSize(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTextSize(i10);
        }
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            WheelView.setTypeface$default(wheelView, typeface, false, 2, (Object) null);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            WheelView.setTypeface$default(wheelView2, typeface, false, 2, (Object) null);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            WheelView.setTypeface$default(wheelView3, typeface, false, 2, (Object) null);
        }
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setTypeface(typeface, z10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setTypeface(typeface, z10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setTypeface(typeface, z10);
        }
    }

    public void setVisibleItems(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setVisibleItems(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setVisibleItems(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setVisibleItems(i10);
        }
    }

    public void setWheelDividerPadding(float f10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerPadding(f10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerPadding(f10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerPadding(f10);
        }
    }

    public void setWheelDividerPadding(int i10) {
        WheelView wheelView = this.f87440a;
        if (wheelView != null) {
            wheelView.setDividerPadding(i10);
        }
        WheelView wheelView2 = this.f87441b;
        if (wheelView2 != null) {
            wheelView2.setDividerPadding(i10);
        }
        WheelView wheelView3 = this.f87442c;
        if (wheelView3 != null) {
            wheelView3.setDividerPadding(i10);
        }
    }
}
