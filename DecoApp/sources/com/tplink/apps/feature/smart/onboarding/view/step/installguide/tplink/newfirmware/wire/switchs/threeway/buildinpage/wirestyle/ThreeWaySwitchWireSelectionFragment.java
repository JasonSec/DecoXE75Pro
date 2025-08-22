package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.UnExpectedWiresDeadEndFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireType;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.d;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class ThreeWaySwitchWireSelectionFragment extends PagerStaticPageFragment {
    public static final String D = "EXTRA_IS_FIRST_SWITCH";
    public static final String E = "EXTRA_WIRE_VIEW_MODELS";
    private static final int F = 2;
    private static final int G = 99;
    private final View.OnClickListener A = new d(this);
    private final View.OnClickListener B = new b();
    private sb.c C;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public b f41385p;

    /* renamed from: q  reason: collision with root package name */
    private RecyclerView f41386q;

    /* renamed from: r  reason: collision with root package name */
    private d f41387r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public List<com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c> f41388s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.a f41389t;

    /* renamed from: u  reason: collision with root package name */
    private Button f41390u;

    /* renamed from: v  reason: collision with root package name */
    private TextView f41391v;

    /* renamed from: w  reason: collision with root package name */
    private int f41392w = 0;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public boolean f41393x;

    /* renamed from: y  reason: collision with root package name */
    private final com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.b f41394y = new a();

    /* renamed from: z  reason: collision with root package name */
    private final View.OnClickListener f41395z = new c(this);

    class a implements com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.b {
        a() {
        }

        public void a() {
            ThreeWaySwitchWireSelectionFragment.A1(ThreeWaySwitchWireSelectionFragment.this);
            ThreeWaySwitchWireSelectionFragment.this.U1();
        }

        public void b() {
            ThreeWaySwitchWireSelectionFragment.z1(ThreeWaySwitchWireSelectionFragment.this);
            ThreeWaySwitchWireSelectionFragment.this.U1();
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f41398b;

        b() {
        }

        public void onClick(View view) {
            a aVar;
            if (this.f41398b == null) {
                this.f41398b = new sb.c();
            }
            if (!this.f41398b.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/wirestyle/ThreeWaySwitchWireSelectionFragment$2", "onClick", new Object[]{view})) && ThreeWaySwitchWireSelectionFragment.this.f29659l != null && ThreeWaySwitchWireSelectionFragment.this.M1()) {
                if (ThreeWaySwitchWireSelectionFragment.this.f41389t.a(ThreeWaySwitchWireSelectionFragment.this.f41388s) > 0) {
                    if (ThreeWaySwitchWireSelectionFragment.this.f41393x) {
                        aVar = new a();
                        aVar.c(true);
                    } else {
                        aVar = ThreeWaySwitchWireSelectionFragment.this.f41385p == null ? null : ThreeWaySwitchWireSelectionFragment.this.f41385p.getData();
                        if (aVar == null) {
                            aVar = new a();
                        }
                        aVar.d(true);
                    }
                    if (ThreeWaySwitchWireSelectionFragment.this.f41385p != null) {
                        ThreeWaySwitchWireSelectionFragment.this.f41385p.l0(aVar);
                    }
                }
                ThreeWaySwitchWireSelectionFragment.this.f29659l.f();
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41399a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState[] r0 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41399a = r0
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState.UNUSUAL_WIRING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41399a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState.INCOMPATIBLE_VOLTAGE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41399a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState.NOT_A_THREE_WAY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41399a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState.TOO_MANY_WIRES     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41399a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidationState.VALID     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.ThreeWaySwitchWireSelectionFragment.c.<clinit>():void");
        }
    }

    static /* synthetic */ int A1(ThreeWaySwitchWireSelectionFragment threeWaySwitchWireSelectionFragment) {
        int i10 = threeWaySwitchWireSelectionFragment.f41392w;
        threeWaySwitchWireSelectionFragment.f41392w = i10 - 1;
        return i10;
    }

    private void J1() {
        this.f41387r.h();
    }

    private List<com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c> K1() {
        ArrayList arrayList = new ArrayList();
        TWSWireColor tWSWireColor = TWSWireColor.BLACK;
        TWSWireType tWSWireType = TWSWireType.VALID;
        arrayList.add(new com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c(0, tWSWireColor, tWSWireType));
        arrayList.add(new com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c(0, TWSWireColor.RED, tWSWireType));
        arrayList.add(new com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c(0, TWSWireColor.WHITE, tWSWireType));
        arrayList.add(new com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c(0, TWSWireColor.COPPER, TWSWireType.GROUND));
        return arrayList;
    }

    private void L1() {
        if (getArguments() != null && getArguments().containsKey(D)) {
            this.f41393x = getArguments().getBoolean(D);
        }
    }

    /* access modifiers changed from: private */
    public boolean M1() {
        h hVar;
        String str;
        if (this.f29659l == null) {
            return false;
        }
        int i10 = c.f41399a[this.f41389t.c(this.f41388s).ordinal()];
        if (i10 == 1) {
            hVar = this.f29659l;
            str = UnExpectedWiresDeadEndFragment.f41353o;
        } else if (i10 == 2) {
            hVar = this.f29659l;
            str = UnExpectedWiresDeadEndFragment.f41354p;
        } else if (i10 == 3) {
            hVar = this.f29659l;
            str = UnExpectedWiresDeadEndFragment.f41355q;
        } else if (i10 != 4) {
            return i10 == 5;
        } else {
            hVar = this.f29659l;
            str = UnExpectedWiresDeadEndFragment.f41356r;
        }
        hVar.k(str);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.C == null) {
            this.C = new sb.c();
        }
        if (!this.C.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/wirestyle/ThreeWaySwitchWireSelectionFragment", "lambda$new$0", new Object[]{view}))) {
            J1();
            S1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        h hVar;
        if (this.C == null) {
            this.C = new sb.c();
        }
        if (!this.C.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/wirestyle/ThreeWaySwitchWireSelectionFragment", "lambda$new$1", new Object[]{view})) && (hVar = this.f29659l) != null) {
            hVar.k(UnExpectedWiresDeadEndFragment.f41352n);
        }
    }

    public static ThreeWaySwitchWireSelectionFragment P1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(D, z10);
        ThreeWaySwitchWireSelectionFragment threeWaySwitchWireSelectionFragment = new ThreeWaySwitchWireSelectionFragment();
        threeWaySwitchWireSelectionFragment.setArguments(bundle);
        return threeWaySwitchWireSelectionFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        if (r5 == null) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Q1(android.os.Bundle r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0017
            java.lang.String r0 = "EXTRA_WIRE_VIEW_MODELS"
            boolean r1 = r5.containsKey(r0)
            if (r1 == 0) goto L_0x0017
            java.lang.Class<com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c> r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c.class
            r2 = 0
            java.lang.Class<java.util.ArrayList> r3 = java.util.ArrayList.class
            java.lang.Object r5 = com.tplink.apps.design.view.flow.content.b.c(r5, r0, r3, r1, r2)
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L_0x001b
        L_0x0017:
            java.util.List r5 = r4.K1()
        L_0x001b:
            r4.f41388s = r5
            com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.d r5 = new com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.d
            java.util.List<com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.c> r0 = r4.f41388s
            com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.b r1 = r4.f41394y
            r5.<init>(r0, r1)
            r4.f41387r = r5
            androidx.recyclerview.widget.RecyclerView r0 = r4.f41386q
            r0.setAdapter(r5)
            androidx.recyclerview.widget.RecyclerView r5 = r4.f41386q
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r1 = r4.getContext()
            r0.<init>(r1)
            r5.setLayoutManager(r0)
            com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.a r5 = new com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.a
            r5.<init>()
            r4.f41389t = r5
            com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.d r0 = r4.f41387r
            java.util.List r0 = r0.e()
            int r5 = r5.b(r0)
            r4.f41392w = r5
            r4.R1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.ThreeWaySwitchWireSelectionFragment.Q1(android.os.Bundle):void");
    }

    private void R1() {
        U1();
        T1();
    }

    private void S1() {
        this.f41391v.setText(c.i.mp_iot_quicksetup_switch_three_way_button_switch_wiring_sub);
        this.f41391v.setOnClickListener(this.A);
    }

    private void T1() {
        if (this.f41388s.size() > 6) {
            S1();
        }
    }

    /* access modifiers changed from: private */
    public void U1() {
        Button button = this.f41390u;
        int i10 = this.f41392w;
        button.setEnabled(i10 >= 2 && i10 <= 99);
    }

    static /* synthetic */ int z1(ThreeWaySwitchWireSelectionFragment threeWaySwitchWireSelectionFragment) {
        int i10 = threeWaySwitchWireSelectionFragment.f41392w;
        threeWaySwitchWireSelectionFragment.f41392w = i10 + 1;
        return i10;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        L1();
        this.f29658k = new DefaultPagerPageViewModel.b().j(new IoTPageViewModel.b().q0(this.f41393x ? c.i.mp_iot_quicksetup_switch_three_way_first_switch_wiring_title : c.i.mp_iot_quicksetup_switch_three_way_second_switch_wiring_title).T(this.f41393x ? c.i.mp_iot_quicksetup_switch_three_way_first_switch_wiring_detail : c.i.mp_iot_quicksetup_switch_three_way_second_switch_wiring_detail).P(c.f.mp_iot_layout_iot_wire_in_guide_wire_selection).d0(c.k.common_next).b0(this.B).V(c.i.mp_iot_quicksetup_switch_three_way_button_more_color).W(this.f41395z).I()).i(new a.b().f().c()).e();
        return layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_svg_template, viewGroup, false);
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Log.d("ThreeWay ", "onSaveInstanceState called");
        com.tplink.apps.design.view.flow.content.b.e(bundle, E, this.f41388s);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getParentFragment() instanceof b) {
            this.f41385p = (b) getParentFragment();
        }
        this.f41386q = (RecyclerView) view.findViewById(c.d.iot_wire_in_guide_recycler_view);
        this.f41390u = (Button) view.findViewById(c.d.primary_button);
        this.f41391v = (TextView) view.findViewById(c.d.link_text_button);
        Q1(bundle);
    }
}
