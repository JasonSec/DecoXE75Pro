package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tplink.apps.feature.smart.onboarding.c;
import sb.d;

public class TWSWiringValidatorListItemView extends RelativeLayout {

    /* renamed from: k  reason: collision with root package name */
    private static final int f41404k = 99;

    /* renamed from: a  reason: collision with root package name */
    private ImageView f41405a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f41406b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f41407c;

    /* renamed from: d  reason: collision with root package name */
    private ImageButton f41408d;

    /* renamed from: e  reason: collision with root package name */
    private ImageButton f41409e;

    /* renamed from: f  reason: collision with root package name */
    private int f41410f;

    /* renamed from: g  reason: collision with root package name */
    private c f41411g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public b f41412h;

    /* renamed from: i  reason: collision with root package name */
    private final View.OnClickListener f41413i = new a();

    /* renamed from: j  reason: collision with root package name */
    private final View.OnClickListener f41414j = new b();

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f41416b;

        a() {
        }

        public void onClick(View view) {
            if (this.f41416b == null) {
                this.f41416b = new sb.c();
            }
            if (!this.f41416b.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/wirestyle/wiringvalidator/TWSWiringValidatorListItemView$1", "onClick", new Object[]{view}))) {
                TWSWiringValidatorListItemView tWSWiringValidatorListItemView = TWSWiringValidatorListItemView.this;
                tWSWiringValidatorListItemView.h(TWSWiringValidatorListItemView.b(tWSWiringValidatorListItemView));
                if (TWSWiringValidatorListItemView.this.f41412h != null) {
                    TWSWiringValidatorListItemView.this.f41412h.a();
                }
            }
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f41418b;

        b() {
        }

        public void onClick(View view) {
            if (this.f41418b == null) {
                this.f41418b = new sb.c();
            }
            if (!this.f41418b.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/buildinpage/wirestyle/wiringvalidator/TWSWiringValidatorListItemView$2", "onClick", new Object[]{view}))) {
                TWSWiringValidatorListItemView tWSWiringValidatorListItemView = TWSWiringValidatorListItemView.this;
                tWSWiringValidatorListItemView.h(TWSWiringValidatorListItemView.a(tWSWiringValidatorListItemView));
                if (TWSWiringValidatorListItemView.this.f41412h != null) {
                    TWSWiringValidatorListItemView.this.f41412h.b();
                }
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41419a;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(3:25|26|28)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor[] r0 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41419a = r0
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.BLACK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.RED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.WHITE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.BROWN     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.ORANGE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.PURPLE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.DARK_BLUE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.LIGHT_BLUE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.GREY     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.YELLOW     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.GREEN_YELLOW     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.GREEN     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f41419a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor r1 = com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWireColor.COPPER     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidatorListItemView.c.<clinit>():void");
        }
    }

    public TWSWiringValidatorListItemView(Context context) {
        super(context);
    }

    public TWSWiringValidatorListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TWSWiringValidatorListItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    static /* synthetic */ int a(TWSWiringValidatorListItemView tWSWiringValidatorListItemView) {
        int i10 = tWSWiringValidatorListItemView.f41410f + 1;
        tWSWiringValidatorListItemView.f41410f = i10;
        return i10;
    }

    static /* synthetic */ int b(TWSWiringValidatorListItemView tWSWiringValidatorListItemView) {
        int i10 = tWSWiringValidatorListItemView.f41410f - 1;
        tWSWiringValidatorListItemView.f41410f = i10;
        return i10;
    }

    private int f(TWSWireColor tWSWireColor) {
        switch (c.f41419a[tWSWireColor.ordinal()]) {
            case 1:
                return c.i.mp_iot_quicksetup_switch_three_way_color_black;
            case 2:
                return c.i.mp_iot_onboarding_led_guide_red;
            case 3:
                return c.i.mp_iot_onboarding_led_guide_white;
            case 4:
                return c.i.mp_iot_quicksetup_switch_three_way_color_brown;
            case 5:
                return c.i.mp_iot_quicksetup_switch_three_way_color_orange;
            case 6:
                return c.i.mp_iot_onboarding_led_guide_purple;
            case 7:
                return c.i.mp_iot_quicksetup_switch_three_way_color_dark_blue;
            case 8:
                return c.i.mp_iot_quicksetup_switch_three_way_color_light_blue;
            case 9:
                return c.i.mp_iot_quicksetup_switch_three_way_color_grey;
            case 10:
                return c.i.mp_iot_onboarding_led_guide_yellow;
            case 11:
                return c.i.mp_iot_quicksetup_switch_three_way_color_green_yellow;
            case 12:
                return c.i.mp_iot_onboarding_led_guide_green;
            case 13:
                return c.i.mp_iot_quicksetup_switch_three_way_color_copper;
            default:
                return c.i.mp_iot_quicksetup_switch_three_way_color_black;
        }
    }

    private int g(TWSWireColor tWSWireColor) {
        switch (c.f41419a[tWSWireColor.ordinal()]) {
            case 1:
                return c.h.mp_iot_pill_bg_black;
            case 2:
                return c.h.mp_iot_pill_bg_red;
            case 3:
                return c.h.mp_iot_pill_bg_white;
            case 4:
                return c.h.mp_iot_pill_bg_brown;
            case 5:
                return c.h.mp_iot_pill_bg_orange;
            case 6:
                return c.h.mp_iot_pill_bg_purple;
            case 7:
                return c.h.mp_iot_pill_bg_dark_blue;
            case 8:
                return c.h.mp_iot_pill_bg_light_blue;
            case 9:
                return c.h.mp_iot_pill_bg_grey;
            case 10:
                return c.h.mp_iot_pill_bg_yellow;
            case 11:
                return c.h.mp_iot_pill_bg_green_yellow;
            case 12:
                return c.h.mp_iot_pill_bg_green;
            case 13:
                return c.h.mp_iot_pill_bg_copper;
            default:
                return c.h.mp_iot_pill_bg_black;
        }
    }

    /* access modifiers changed from: private */
    public void h(int i10) {
        this.f41406b.setText(String.valueOf(i10));
        this.f41411g.d(i10);
        boolean z10 = true;
        this.f41408d.setEnabled(i10 > 0);
        ImageButton imageButton = this.f41409e;
        if (i10 >= 99) {
            z10 = false;
        }
        imageButton.setEnabled(z10);
    }

    public void e(c cVar) {
        this.f41405a.setImageResource(g(cVar.a()));
        int b10 = cVar.b();
        this.f41410f = b10;
        this.f41406b.setText(String.valueOf(b10));
        this.f41407c.setText(f(cVar.a()));
        this.f41411g = cVar;
        this.f41408d.setOnClickListener(this.f41413i);
        this.f41408d.setEnabled(this.f41410f > 0);
        this.f41409e.setOnClickListener(this.f41414j);
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f41405a = (ImageView) findViewById(c.d.pill_background);
        this.f41406b = (TextView) findViewById(c.d.wire_count);
        this.f41407c = (TextView) findViewById(c.d.color_text);
        this.f41408d = (ImageButton) findViewById(c.d.subtract_button);
        this.f41409e = (ImageButton) findViewById(c.d.add_button);
    }

    public void setListItemDelegate(b bVar) {
        this.f41412h = bVar;
    }
}
