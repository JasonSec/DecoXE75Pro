package com.tplink.design.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import com.tplink.design.picker.internal.j;
import com.zyyoona7.wheel.WheelView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\bu\u0010vJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J*\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\u001a\u0010\u0010\u001a\u00020\u0002\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u001a\u0010\u0011\u001a\u00020\u0002\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u000e\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\bJ\u0010\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\bJ\u000e\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u001bJ\u000e\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#J\u000e\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u001bJ\u0010\u0010*\u001a\u00020\u00022\b\b\u0001\u0010)\u001a\u00020\bJ\u000e\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0012J\u000e\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\bJ\u000e\u00100\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\bJ\u000e\u00101\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\bJ\u000e\u00103\u001a\u00020\u00022\u0006\u00102\u001a\u00020\bJ\u000e\u00105\u001a\u00020\u00022\u0006\u00104\u001a\u00020\bJ\u000e\u00106\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\bJ\u0010\u00108\u001a\u00020\u00022\b\b\u0001\u00107\u001a\u00020\bJ\u0010\u0010:\u001a\u00020\u00022\b\b\u0001\u00109\u001a\u00020\bJ\u0010\u0010;\u001a\u00020\u00022\b\b\u0001\u00109\u001a\u00020\bJ\u000e\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<J\u0006\u0010?\u001a\u00020<J\u000e\u0010@\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<J\u0006\u0010A\u001a\u00020<J\u000e\u0010B\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<J\u000e\u0010C\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<J\u0010\u0010F\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010DJ\u0010\u0010G\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010DJ\u000e\u0010I\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\bJ\u000e\u0010J\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\bJ\u0006\u0010K\u001a\u00020\bJ\u0006\u0010L\u001a\u00020\bJ\b\u0010M\u001a\u0004\u0018\u00010<J\b\u0010N\u001a\u0004\u0018\u00010<R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010UR\u0016\u0010W\u001a\u00020<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010UR\u0016\u0010X\u001a\u00020<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010UR\u0016\u0010Z\u001a\u00020<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0016\u0010]\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0014\u0010f\u001a\u00020c8\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020c8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010eR$\u0010m\u001a\u0012\u0012\u0004\u0012\u00020<0ij\b\u0012\u0004\u0012\u00020<`j8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010lR$\u0010o\u001a\u0012\u0012\u0004\u0012\u00020<0ij\b\u0012\u0004\u0012\u00020<`j8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u0018\u0010r\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010q¨\u0006w"}, d2 = {"Lcom/tplink/design/picker/TPTimePeriodPickerView;", "Landroid/widget/LinearLayout;", "Lkotlin/d1;", "e", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "d", "c", "T", "", "data", "setHourWheelData", "setMinuteWheelData", "", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "paddingPx", "setWheelDividerPadding", "paddingDp", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "curtainPrimaryColor", "setCurtainPrimaryColor", "show", "setShowCurtain", "visibleItems", "setVisibleItems", "textSizePx", "setTextSize", "setTextPadding", "gravity", "setRightTextGravity", "marginLeftPx", "setRightTextMarginLeft", "setRightTextSize", "color", "setRightTextColor", "textColor", "setNormalTextColor", "setSelectedTextColor", "", "text", "setHourWheelFirstString", "getHourWheelFirstString", "setMinuteWheelFirstString", "getMinuteWheelFirstString", "setHourRightText", "setMinuteRightText", "Lvk/b;", "listener", "setHourWheelOnSelectListener", "setMinuteWheelOnSelectListener", "position", "setHourWheelSelectPosition", "setMinuteWheelSelectPosition", "getHourWheelSelectPosition", "getMinuteWheelSelectPosition", "getHourSelectedItem", "getMinuteSelectedItem", "a", "Landroid/content/Context;", "Lcom/tplink/design/picker/internal/j;", "b", "Lcom/tplink/design/picker/internal/j;", "viewHelper", "Ljava/lang/String;", "hourRightText", "minuteRightText", "hourFirstText", "f", "minuteFirstText", "g", "Z", "widthWeightMode", "h", "F", "hourWeight", "i", "minuteWeight", "Lcom/tplink/design/picker/TPWheelView;", "j", "Lcom/tplink/design/picker/TPWheelView;", "hourWheel", "k", "minuteWheel", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "hourList", "m", "minuteList", "n", "Lvk/b;", "hourViewChangeListener", "o", "minuteViewChangeListener", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPTimePeriodPickerView extends LinearLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f46459a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final j f46460b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f46461c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f46462d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private String f46463e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private String f46464f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f46465g;

    /* renamed from: h  reason: collision with root package name */
    private float f46466h;

    /* renamed from: i  reason: collision with root package name */
    private float f46467i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final TPWheelView f46468j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final TPWheelView f46469k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final ArrayList<String> f46470l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final ArrayList<String> f46471m;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public vk.b f46472n;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public vk.b f46473o;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/design/picker/TPTimePeriodPickerView$a", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f46474a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTimePeriodPickerView f46475b;

        a(String str, TPTimePeriodPickerView tPTimePeriodPickerView) {
            this.f46474a = str;
            this.f46475b = tPTimePeriodPickerView;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            if (this.f46474a.length() > 0) {
                this.f46475b.setHourRightText(this.f46474a);
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/design/picker/TPTimePeriodPickerView$b", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f46476a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTimePeriodPickerView f46477b;

        b(String str, TPTimePeriodPickerView tPTimePeriodPickerView) {
            this.f46476a = str;
            this.f46477b = tPTimePeriodPickerView;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            if (this.f46476a.length() > 0) {
                this.f46477b.setMinuteRightText(this.f46476a);
            }
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"com/tplink/design/picker/TPTimePeriodPickerView$c", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "", "h", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTimePeriodPickerView f46478a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ vk.b f46479b;

        c(TPTimePeriodPickerView tPTimePeriodPickerView, vk.b bVar) {
            this.f46478a = tPTimePeriodPickerView;
            this.f46479b = bVar;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            vk.b a10 = this.f46478a.f46472n;
            if (a10 != null) {
                a10.b(wheelView, aVar, i10);
            }
            this.f46479b.b(wheelView, aVar, i10);
        }

        @NotNull
        public String h(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            return this.f46479b.h(wheelView, aVar, i10);
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"com/tplink/design/picker/TPTimePeriodPickerView$d", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "", "h", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTimePeriodPickerView f46480a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ vk.b f46481b;

        d(TPTimePeriodPickerView tPTimePeriodPickerView, vk.b bVar) {
            this.f46480a = tPTimePeriodPickerView;
            this.f46481b = bVar;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            vk.b b10 = this.f46480a.f46473o;
            if (b10 != null) {
                b10.b(wheelView, aVar, i10);
            }
            this.f46481b.b(wheelView, aVar, i10);
        }

        @NotNull
        public String h(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            return this.f46481b.h(wheelView, aVar, i10);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTimePeriodPickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTimePeriodPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTimePeriodPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTimePeriodPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(yb.b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46459a = context;
        this.f46461c = "";
        this.f46462d = "";
        this.f46463e = "";
        this.f46464f = "";
        this.f46465g = true;
        this.f46466h = 1.0f;
        this.f46467i = 1.0f;
        this.f46470l = new ArrayList<>();
        this.f46471m = new ArrayList<>();
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.f46459a = context2;
        View inflate = View.inflate(context2, b.k.tpds_picker_time_period_view, this);
        View findViewById = inflate.findViewById(b.h.wheel_hour);
        f0.o(findViewById, "rootView.findViewById(R.id.wheel_hour)");
        this.f46468j = (TPWheelView) findViewById;
        View findViewById2 = inflate.findViewById(b.h.wheel_minute);
        f0.o(findViewById2, "rootView.findViewById(R.id.wheel_minute)");
        this.f46469k = (TPWheelView) findViewById2;
        e();
        j jVar = new j(this);
        this.f46460b = jVar;
        jVar.a(attributeSet, i10, i11);
        d(this.f46459a, attributeSet, i10, i11);
        c();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTimePeriodPickerView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.timePeriodViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_Picker_Time_Period : i11);
    }

    private final void c() {
        int i10 = 0;
        setOrientation(0);
        if (!this.f46465g) {
            i10 = -2;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i10, -2);
        layoutParams.gravity = 16;
        layoutParams2.gravity = 16;
        if (this.f46465g) {
            layoutParams.weight = this.f46466h;
            layoutParams2.weight = this.f46467i;
        }
        removeAllViews();
        addView(this.f46468j, layoutParams);
        addView(this.f46469k, layoutParams2);
    }

    private final void d(Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPTimePeriodPickerView, i10, i11);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        int i12 = b.q.TPTimePeriodPickerView_tpwv_textPaddingLeft;
        if (obtainStyledAttributes.hasValue(i12)) {
            this.f46468j.setTextPaddingLeft(obtainStyledAttributes.getDimensionPixelSize(i12, WheelView.Companion.j()));
        }
        int i13 = b.q.TPTimePeriodPickerView_tpwv_textPaddingRight;
        if (obtainStyledAttributes.hasValue(i13)) {
            this.f46469k.setTextPaddingRight(obtainStyledAttributes.getDimensionPixelSize(i13, WheelView.Companion.j()));
        }
        CharSequence text = obtainStyledAttributes.getText(b.q.TPTimePeriodPickerView_tpwv_hourFirstText);
        String str = "";
        if (text == null) {
            text = str;
        }
        String str2 = (String) text;
        CharSequence text2 = obtainStyledAttributes.getText(b.q.TPTimePeriodPickerView_tpwv_minuteFirstText);
        if (text2 == null) {
            text2 = str;
        }
        setHourWheelFirstString(str2);
        setMinuteWheelFirstString((String) text2);
        int i14 = b.q.TPTimePeriodPickerView_tpwv_hourRightText;
        if (obtainStyledAttributes.hasValue(i14)) {
            CharSequence text3 = obtainStyledAttributes.getText(i14);
            if (text3 == null) {
                text3 = str;
            }
            String str3 = (String) text3;
            setHourRightText(str3);
            a aVar = new a(str3, this);
            this.f46472n = aVar;
            this.f46468j.setOnItemSelectedListener(aVar);
        }
        int i15 = b.q.TPTimePeriodPickerView_tpwv_minuteRightText;
        if (obtainStyledAttributes.hasValue(i15)) {
            String string = obtainStyledAttributes.getString(i15);
            if (string != null) {
                str = string;
            }
            setMinuteRightText(str);
            b bVar = new b(str, this);
            this.f46473o = bVar;
            this.f46469k.setOnItemSelectedListener(bVar);
        }
        boolean z10 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTimePeriodPickerView_tpwv_curtainCornerSize, 0);
        this.f46468j.setCurtainCornerSize(dimensionPixelSize);
        this.f46468j.setCurtainCornerTopLeft(!z10);
        this.f46468j.setCurtainCornerTopRight(z10);
        this.f46468j.setCurtainCornerBottomLeft(!z10);
        this.f46468j.setCurtainCornerBottomRight(z10);
        this.f46468j.setMinTextSize(0.0f);
        this.f46468j.setAutoFitTextSize(true);
        this.f46468j.setDividerOffsetY(2.5f);
        this.f46469k.setCurtainCornerSize(dimensionPixelSize);
        this.f46469k.setCurtainCornerTopLeft(z10);
        this.f46469k.setCurtainCornerTopRight(!z10);
        this.f46469k.setCurtainCornerBottomLeft(z10);
        this.f46469k.setCurtainCornerBottomRight(!z10);
        this.f46469k.setMinTextSize(0.0f);
        this.f46469k.setAutoFitTextSize(true);
        this.f46469k.setDividerOffsetY(2.5f);
        int i16 = b.q.TPTimePeriodPickerView_tpwv_curtainColorPrimary;
        if (obtainStyledAttributes.hasValue(i16)) {
            int color = obtainStyledAttributes.getColor(i16, 0);
            this.f46468j.setCurtainPrimaryColor(color);
            this.f46469k.setCurtainPrimaryColor(color);
        }
        obtainStyledAttributes.recycle();
    }

    private final void e() {
        for (int i10 = 0; i10 < 60; i10++) {
            if (i10 < 24) {
                this.f46470l.add(String.valueOf(i10));
            }
            this.f46471m.add(String.valueOf(i10));
        }
        this.f46468j.setData(this.f46470l);
        this.f46469k.setData(this.f46471m);
    }

    @Nullable
    public final String getHourSelectedItem() {
        return (String) this.f46468j.getSelectedItem();
    }

    @NotNull
    public final String getHourWheelFirstString() {
        return this.f46463e;
    }

    public final int getHourWheelSelectPosition() {
        return this.f46468j.getSelectedPosition();
    }

    @Nullable
    public final String getMinuteSelectedItem() {
        return (String) this.f46469k.getSelectedItem();
    }

    @NotNull
    public final String getMinuteWheelFirstString() {
        return this.f46464f;
    }

    public final int getMinuteWheelSelectPosition() {
        return this.f46469k.getSelectedPosition();
    }

    public final void setCurtainPrimaryColor(@ColorInt int i10) {
        this.f46468j.setCurtainPrimaryColor(i10);
        this.f46469k.setCurtainPrimaryColor(i10);
    }

    public final void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        this.f46468j.setDividerCap(cap);
        this.f46469k.setDividerCap(cap);
    }

    public final void setDividerColor(@ColorInt int i10) {
        this.f46468j.setDividerColor(i10);
        this.f46469k.setDividerColor(i10);
    }

    public final void setDividerColorRes(@ColorRes int i10) {
        this.f46468j.setDividerColorRes(i10);
        this.f46469k.setDividerColorRes(i10);
    }

    public final void setDividerHeight(float f10) {
        this.f46468j.setDividerHeight(f10);
        this.f46469k.setDividerHeight(f10);
    }

    public final void setDividerHeight(int i10) {
        this.f46468j.setDividerHeight(i10);
        this.f46469k.setDividerHeight(i10);
    }

    public final void setDividerOffsetY(float f10) {
        this.f46468j.setDividerOffsetY(f10);
        this.f46469k.setDividerOffsetY(f10);
    }

    public final void setDividerOffsetY(int i10) {
        this.f46468j.setDividerOffsetY(i10);
        this.f46469k.setDividerOffsetY(i10);
    }

    public final void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        this.f46468j.setDividerType(dividerType);
        this.f46469k.setDividerType(dividerType);
    }

    public final void setHourRightText(@NotNull String str) {
        f0.p(str, e.f16351i);
        this.f46461c = str;
        if (this.f46468j.getSelectedPosition() == 0) {
            if (!(this.f46463e.length() == 0)) {
                this.f46468j.setRightText("");
                return;
            }
        }
        this.f46468j.setRightText(str);
    }

    public final <T> void setHourWheelData(@NotNull List<? extends T> list) {
        f0.p(list, "data");
        this.f46468j.setData(list);
    }

    public final void setHourWheelFirstString(@NotNull String str) {
        f0.p(str, e.f16351i);
        this.f46463e = str;
        if (!(str.length() == 0)) {
            this.f46470l.add(0, str);
            this.f46468j.setData(this.f46470l);
        }
    }

    public final void setHourWheelOnSelectListener(@Nullable vk.b bVar) {
        if (bVar != null) {
            this.f46468j.setOnItemSelectedListener(new c(this, bVar));
        }
    }

    public final void setHourWheelSelectPosition(int i10) {
        WheelView.setSelectedPosition$default(this.f46468j, i10, false, 0, 6, (Object) null);
    }

    public final void setMinuteRightText(@NotNull String str) {
        f0.p(str, e.f16351i);
        this.f46462d = str;
        if (this.f46469k.getSelectedPosition() == 0) {
            if (!(this.f46464f.length() == 0)) {
                this.f46469k.setRightText("");
                return;
            }
        }
        this.f46469k.setRightText(str);
    }

    public final <T> void setMinuteWheelData(@NotNull List<? extends T> list) {
        f0.p(list, "data");
        this.f46469k.setData(list);
    }

    public final void setMinuteWheelFirstString(@NotNull String str) {
        f0.p(str, e.f16351i);
        this.f46464f = str;
        if (!(str.length() == 0)) {
            this.f46471m.add(0, str);
            this.f46469k.setData(this.f46471m);
        }
    }

    public final void setMinuteWheelOnSelectListener(@Nullable vk.b bVar) {
        if (bVar != null) {
            this.f46469k.setOnItemSelectedListener(new d(this, bVar));
        }
    }

    public final void setMinuteWheelSelectPosition(int i10) {
        WheelView.setSelectedPosition$default(this.f46469k, i10, false, 0, 6, (Object) null);
    }

    public final void setNormalTextColor(@ColorInt int i10) {
        this.f46468j.setNormalTextColor(i10);
        this.f46469k.setNormalTextColor(i10);
    }

    public final void setRightTextColor(@ColorInt int i10) {
        this.f46468j.setRightTextColor(i10);
        this.f46469k.setRightTextColor(i10);
    }

    public final void setRightTextGravity(int i10) {
        this.f46468j.setRightTextGravity(i10);
        this.f46469k.setRightTextGravity(i10);
    }

    public final void setRightTextMarginLeft(int i10) {
        this.f46468j.setRightTextMarginLeft(i10);
        this.f46469k.setRightTextMarginLeft(i10);
    }

    public final void setRightTextSize(int i10) {
        this.f46468j.setRightTextSize(i10);
        this.f46469k.setRightTextSize(i10);
    }

    public final void setSelectedTextColor(@ColorInt int i10) {
        this.f46468j.setSelectedTextColor(i10);
        this.f46469k.setSelectedTextColor(i10);
    }

    public final void setShowCurtain(boolean z10) {
        this.f46468j.setShowCurtain(z10);
        this.f46469k.setShowCurtain(z10);
    }

    public final void setShowDivider(boolean z10) {
        this.f46468j.setShowDivider(z10);
        this.f46469k.setShowDivider(z10);
    }

    public final void setTextPadding(int i10) {
        this.f46468j.setTextPaddingLeft(i10);
        this.f46468j.setTextPaddingRight(i10);
        this.f46469k.setTextPaddingLeft(i10);
        this.f46469k.setTextPaddingRight(i10);
    }

    public final void setTextSize(int i10) {
        this.f46468j.setTextSize(i10);
        this.f46469k.setTextSize(i10);
    }

    public final void setVisibleItems(int i10) {
        this.f46468j.setVisibleItems(i10);
        this.f46469k.setVisibleItems(i10);
    }

    public final void setWheelDividerPadding(float f10) {
        this.f46468j.setDividerPadding(f10);
        this.f46469k.setDividerPadding(f10);
    }

    public final void setWheelDividerPadding(int i10) {
        this.f46468j.setDividerPadding(i10);
        this.f46469k.setDividerPadding(i10);
    }
}
