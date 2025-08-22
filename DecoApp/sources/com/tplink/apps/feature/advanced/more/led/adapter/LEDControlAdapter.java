package com.tplink.apps.feature.advanced.more.led.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPListItemView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.zyyoona7.wheel.WheelView;
import gm.l;
import java.util.List;
import k7.q;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002*+B\u000f\u0012\u0006\u0010'\u001a\u00020\u000b¢\u0006\u0004\b(\u0010)J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J$\u0010\r\u001a\u00020\u0007*\u00020\t2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0002J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000bR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001e¨\u0006,"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter;", "Landroidx/recyclerview/widget/t;", "Ll7/a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$b;", "holder", "item", "Lkotlin/d1;", "n", "Lcom/tplink/design/list/TPListItemView;", "Lkotlin/Function1;", "", "listener", "q", "u", "Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$a;", "p", "", "position", "getItemViewType", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "onBindViewHolder", "mIs24Hour", "t", "editable", "v", "c", "Z", "isNightModeEditable", "d", "isFromUser", "e", "is24Hour", "f", "Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$a;", "g", "isReadOnly", "<init>", "(Z)V", "a", "b", "more_release"}, k = 1, mv = {1, 7, 1})
public final class LEDControlAdapter extends t<l7.a, RecyclerView.a0> {

    /* renamed from: h  reason: collision with root package name */
    private static sb.c f30014h;

    /* renamed from: c  reason: collision with root package name */
    private boolean f30015c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f30016d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f30017e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public a f30018f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f30019g;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0004H&J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&J(\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$a;", "", "", "isEnable", "Lkotlin/d1;", "F", "U", "b0", "", "hourOfDay", "minute", "L", "hour", "", "v", "f0", "startHour", "startMinute", "endHour", "endMinute", "x", "Lcom/tplink/apps/data/advanced/more/led/model/c;", "D", "more_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        @Nullable
        com.tplink.apps.data.advanced.more.led.model.c D();

        void F(boolean z10);

        void L(int i10, int i11);

        void U();

        void b0();

        void f0(int i10, int i11);

        @NotNull
        String v(int i10, int i11);

        @NotNull
        String x(int i10, int i11, int i12, int i13);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk7/q;", "I", "Lk7/q;", "T", "()Lk7/q;", "binding", "<init>", "(Lk7/q;)V", "J", "a", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        public static final a J = new a((u) null);
        @NotNull
        private final q I;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$b$a;", "", "Landroid/view/ViewGroup;", "parent", "Lcom/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$b;", "a", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }

            @JvmStatic
            @NotNull
            public final b a(@NotNull ViewGroup viewGroup) {
                f0.p(viewGroup, "parent");
                q d10 = q.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                f0.o(d10, "inflate(\n               …lse\n                    )");
                return new b(d10, (u) null);
            }
        }

        private b(q qVar) {
            super(qVar.getRoot());
            this.I = qVar;
        }

        public /* synthetic */ b(q qVar, u uVar) {
            this(qVar);
        }

        @JvmStatic
        @NotNull
        public static final b S(@NotNull ViewGroup viewGroup) {
            return J.a(viewGroup);
        }

        @NotNull
        public final q T() {
            return this.I;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30020a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType[] r0 = com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType r1 = com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType.FROM     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType r1 = com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType.TO     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType r1 = com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType.FROM_PICKER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType r1 = com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType.TO_PICKER     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f30020a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.led.adapter.LEDControlAdapter.c.<clinit>():void");
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$d", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LEDControlAdapter f30021a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f30022b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l7.a f30023c;

        d(LEDControlAdapter lEDControlAdapter, b bVar, l7.a aVar) {
            this.f30021a = lEDControlAdapter;
            this.f30022b = bVar;
            this.f30023c = aVar;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            this.f30021a.u(this.f30022b, this.f30023c);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$e", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LEDControlAdapter f30024a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f30025b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l7.a f30026c;

        e(LEDControlAdapter lEDControlAdapter, b bVar, l7.a aVar) {
            this.f30024a = lEDControlAdapter;
            this.f30025b = bVar;
            this.f30026c = aVar;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            this.f30024a.u(this.f30025b, this.f30026c);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$f", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LEDControlAdapter f30027a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f30028b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l7.a f30029c;

        f(LEDControlAdapter lEDControlAdapter, b bVar, l7.a aVar) {
            this.f30027a = lEDControlAdapter;
            this.f30028b = bVar;
            this.f30029c = aVar;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            this.f30027a.u(this.f30028b, this.f30029c);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter$g", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LEDControlAdapter f30030a;

        g(LEDControlAdapter lEDControlAdapter) {
            this.f30030a = lEDControlAdapter;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            a l10;
            f0.p(compoundButton, a0.B);
            if (z11 && (l10 = this.f30030a.f30018f) != null) {
                l10.F(z10);
            }
        }
    }

    public LEDControlAdapter(boolean z10) {
        super(new c());
        this.f30019g = z10;
    }

    private final void n(b bVar, l7.a aVar) {
        bVar.T().f33765c.getTPWheelHourView().setOnItemSelectedListener(new d(this, bVar, aVar));
        bVar.T().f33765c.getTPWheelMinuteView().setOnItemSelectedListener(new e(this, bVar, aVar));
        bVar.T().f33765c.getTPWheelAmPmView().setOnItemSelectedListener(new f(this, bVar, aVar));
    }

    /* access modifiers changed from: private */
    public static final void o(l7.a aVar, LEDControlAdapter lEDControlAdapter, View view) {
        a aVar2;
        if (f30014h == null) {
            f30014h = new sb.c();
        }
        if (!f30014h.b(sb.d.b("com/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter", "onBindViewHolder$lambda$2", new Object[]{view}))) {
            f0.p(lEDControlAdapter, "this$0");
            int i10 = c.f30020a[aVar.j().ordinal()];
            if (i10 == 1) {
                a aVar3 = lEDControlAdapter.f30018f;
                if (aVar3 != null) {
                    aVar3.U();
                }
            } else if (i10 == 2 && (aVar2 = lEDControlAdapter.f30018f) != null) {
                aVar2.b0();
            }
        }
    }

    private final void q(TPListItemView tPListItemView, l<? super Boolean, d1> lVar) {
        if (lVar != null) {
            tPListItemView.setOnClickListener(new b(tPListItemView, lVar));
        }
    }

    static /* synthetic */ void r(LEDControlAdapter lEDControlAdapter, TPListItemView tPListItemView, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        lEDControlAdapter.q(tPListItemView, lVar);
    }

    /* access modifiers changed from: private */
    public static final void s(TPListItemView tPListItemView, l lVar, View view) {
        if (f30014h == null) {
            f30014h = new sb.c();
        }
        if (!f30014h.b(sb.d.b("com/tplink/apps/feature/advanced/more/led/adapter/LEDControlAdapter", "setClickToSwitch$lambda$7", new Object[]{view}))) {
            f0.p(tPListItemView, "$this_setClickToSwitch");
            TPSwitch actionSwitch = tPListItemView.getActionSwitch();
            actionSwitch.setChecked(!actionSwitch.isChecked());
            if (lVar != null) {
                lVar.invoke(Boolean.valueOf(actionSwitch.isChecked()));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void u(b bVar, l7.a aVar) {
        a aVar2;
        int selectedPosition = bVar.T().f33765c.getTPWheelHourView().getSelectedPosition();
        int selectedPosition2 = bVar.T().f33765c.getTPWheelMinuteView().getSelectedPosition();
        boolean z10 = bVar.T().f33765c.getTPWheelAmPmView().getSelectedPosition() == 0;
        if (!this.f30017e) {
            if (z10 && selectedPosition == 12) {
                selectedPosition = 0;
            } else if (!z10 && selectedPosition != 12) {
                selectedPosition += 12;
            }
        }
        aVar.n(String.valueOf((selectedPosition * 60) + selectedPosition2));
        int i10 = c.f30020a[aVar.j().ordinal()];
        if (i10 == 3) {
            a aVar3 = this.f30018f;
            if (aVar3 != null) {
                aVar3.L(selectedPosition, selectedPosition2);
            }
        } else if (i10 == 4 && (aVar2 = this.f30018f) != null) {
            aVar2.f0(selectedPosition, selectedPosition2);
        }
    }

    public int getItemViewType(int i10) {
        return ((l7.a) f(i10)).j().ordinal();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        View view;
        a aVar;
        f0.p(a0Var, "holder");
        l7.a aVar2 = (l7.a) f(i10);
        int i11 = 8;
        boolean z10 = true;
        if (a0Var instanceof com.tplink.design.list.c) {
            com.tplink.design.list.c cVar = (com.tplink.design.list.c) a0Var;
            cVar.T().setEnabled(!this.f30019g);
            TPSingleLineItemView T = cVar.T();
            T.K(i10 + 1 < getItemCount());
            T.getTitle().setText(aVar2.i());
            if (this.f30015c) {
                q(T, new LEDControlAdapter$onBindViewHolder$1$1(this));
                cVar.T().getActionSwitch().setVisibility(0);
                cVar.T().getActionSwitch().setEnabled(!this.f30019g);
                T.setActionMode(aVar2.h());
                T.getActionSwitch().setChecked(Boolean.parseBoolean(aVar2.k()));
                T.getActionSwitch().setOnUserCheckedChangeListener(new g(this));
                q(T, new LEDControlAdapter$onBindViewHolder$1$3(this));
                cVar.T().setClickable(!this.f30019g);
                return;
            }
            cVar.T().getActionSwitch().setVisibility(8);
            cVar.T().getActionSwitch().setEnabled(false);
            cVar.T().setClickable(false);
        } else if (a0Var instanceof com.tplink.design.list.e) {
            TPTwoLineItemView T2 = ((com.tplink.design.list.e) a0Var).T();
            T2.K(i10 + 1 < getItemCount());
            T2.getTitle().setText(aVar2.i());
            T2.setContentText(aVar2.k());
            if (this.f30015c) {
                a0Var.f13134a.setEnabled(!this.f30019g);
                ((com.tplink.design.list.e) a0Var).T().setClickable(!this.f30019g);
                view = a0Var.f13134a;
                aVar = new a(aVar2, this);
            } else {
                a0Var.f13134a.setEnabled(false);
                ((com.tplink.design.list.e) a0Var).T().setClickable(false);
                view = a0Var.f13134a;
                aVar = null;
            }
            view.setOnClickListener(aVar);
            List T4 = StringsKt__StringsKt.T4(aVar2.k(), new String[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR}, false, 0, 6, (Object) null);
            List T42 = StringsKt__StringsKt.T4((CharSequence) (CollectionsKt__CollectionsKt.H(T4) >= 0 ? T4.get(0) : aVar2.k()), new String[]{":"}, false, 0, 6, (Object) null);
            Object obj = "";
            String str = (String) (CollectionsKt__CollectionsKt.H(T42) >= 0 ? T42.get(0) : obj);
            if (1 <= CollectionsKt__CollectionsKt.H(T42)) {
                obj = T42.get(1);
            }
            View view2 = a0Var.f13134a;
            f0.o(view2, "holder.itemView");
            com.tplink.design.util.accessibility.g.g(view2).r(new LEDControlAdapter$onBindViewHolder$4(aVar2, str, (String) obj, a0Var));
            View view3 = a0Var.f13134a;
            f0.o(view3, "holder.itemView");
            com.tplink.design.util.accessibility.g.g(view3).h(new LEDControlAdapter$onBindViewHolder$5(aVar2, a0Var));
        } else if (a0Var instanceof b) {
            b bVar = (b) a0Var;
            MaterialDivider materialDivider = bVar.T().f33764b;
            f0.o(materialDivider, "holder.binding.divider");
            if (i10 + 1 >= getItemCount()) {
                z10 = false;
            }
            if (z10) {
                i11 = 0;
            }
            materialDivider.setVisibility(i11);
            TPTimePickerView tPTimePickerView = bVar.T().f33765c;
            tPTimePickerView.setTimeFor24(Integer.parseInt(aVar2.k()) / 60, Integer.parseInt(aVar2.k()) % 60, 0);
            tPTimePickerView.setShowSecond(false);
            tPTimePickerView.set24Hour(this.f30017e);
            f0.o(aVar2, "item");
            n(bVar, aVar2);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        boolean z10 = false;
        if (i10 == LEDIControlType.FROM.ordinal() || i10 == LEDIControlType.TO.ordinal()) {
            return com.tplink.design.list.e.J.a(viewGroup);
        }
        if (i10 == LEDIControlType.FROM_PICKER.ordinal() || i10 == LEDIControlType.TO_PICKER.ordinal()) {
            z10 = true;
        }
        return z10 ? b.J.a(viewGroup) : com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void p(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f30018f = aVar;
    }

    public final void t(boolean z10) {
        this.f30017e = z10;
    }

    public final void v(boolean z10) {
        this.f30015c = z10;
        notifyDataSetChanged();
    }
}
