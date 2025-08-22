package com.tplink.apps.feature.smart.smartaction.schedule.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.d;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotLightColorMode;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorModeFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.d1;
import p9.i;

public class e extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f42588a;

    /* renamed from: b  reason: collision with root package name */
    private final List<AutomationTaskBean> f42589b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f42590c = null;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f42591d = null;

    /* renamed from: e  reason: collision with root package name */
    private b f42592e = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42593a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42593a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42593a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42593a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.schedule.adapter.e.a.<clinit>():void");
        }
    }

    public interface b {
        void a(AutomationTaskBean automationTaskBean);

        void b(AutomationTaskBean automationTaskBean);

        void c(AutomationTaskBean automationTaskBean);
    }

    static class c extends RecyclerView.a0 {
        i I;

        public c(@NonNull i iVar) {
            super(iVar.getRoot());
            this.I = iVar;
        }
    }

    public e(Context context) {
        this.f42588a = context;
    }

    private void A(i iVar, ShortcutActionBean shortcutActionBean) {
        Object detail = shortcutActionBean.getDetail();
        if (detail instanceof LightStripDetail) {
            LightStripDetail lightStripDetail = (LightStripDetail) detail;
            iVar.f51455c.setText(n(lightStripDetail));
            B(iVar, lightStripDetail);
        }
    }

    private void B(i iVar, LightDetail lightDetail) {
        OnOffFunction onOffFunction = lightDetail.getOnOffFunction();
        if (onOffFunction == null || !onOffFunction.is_on().booleanValue()) {
            iVar.f51456d.setImageResource(c.b.mp_iot_svg_iot_smart_light_strip_off);
            iVar.f51458f.setVisibility(8);
            return;
        }
        iVar.f51456d.setImageResource(c.b.mp_iot_svg_smart_client_light_strip_base);
        iVar.f51458f.setVisibility(0);
        int p10 = p(lightDetail);
        if (p10 == 0) {
            iVar.f51458f.setImageResource(c.C0344c.mp_iot_svg_iot_smart_light_strip);
            return;
        }
        if (p10 == -1) {
            p10 = ContextCompat.getColor(this.f42588a, c.a.light_strip_replace_white_color);
        }
        Drawable b10 = e.a.b(this.f42588a, c.b.mp_iot_svg_smart_client_light_strip_color);
        if (b10 != null) {
            Drawable r10 = d.r(b10.mutate());
            d.n(r10, p10);
            iVar.f51458f.setImageDrawable(r10);
        }
    }

    private void C(i iVar, ShortcutActionBean shortcutActionBean) {
        Object detail = shortcutActionBean.getDetail();
        int subcategory = shortcutActionBean.getSubcategory();
        if (detail instanceof SwitchDetail) {
            SwitchDetail switchDetail = (SwitchDetail) detail;
            iVar.f51456d.setImageResource(l(switchDetail.getOnOffFunctionDetail(), subcategory));
            iVar.f51455c.setText(q(switchDetail));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0089, code lost:
        if (r6 > 255.0d) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0030, code lost:
        if (r10 > 255.0d) goto L_0x0016;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int j(int r15) {
        /*
            r14 = this;
            double r0 = (double) r15
            r2 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r0 = r0 / r2
            r2 = 4634344754052595712(0x4050800000000000, double:66.0)
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r4 = 4633641066610819072(0x404e000000000000, double:60.0)
            r6 = 0
            r8 = 4643176031446892544(0x406fe00000000000, double:255.0)
            if (r15 > 0) goto L_0x0018
        L_0x0016:
            r10 = r8
            goto L_0x0033
        L_0x0018:
            double r10 = r0 - r4
            r12 = -4629404809333063611(0xbfc10cda8237c045, double:-0.1332047592)
            double r10 = java.lang.Math.pow(r10, r12)
            r12 = 4644507737543448116(0x40749b2dfcd49634, double:329.698727446)
            double r10 = r10 * r12
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 >= 0) goto L_0x002e
            r10 = r6
        L_0x002e:
            int r12 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r12 <= 0) goto L_0x0033
            goto L_0x0016
        L_0x0033:
            if (r15 > 0) goto L_0x0046
            r4 = 4636700052397198078(0x4058de21a12b8afe, double:99.4708025861)
            double r12 = java.lang.Math.log(r0)
            double r12 = r12 * r4
            r4 = 4639872907401388378(0x406423d3809e615a, double:161.1195681661)
            double r12 = r12 - r4
            goto L_0x0057
        L_0x0046:
            double r4 = r0 - r4
            r12 = -4633266197844121933(0xbfb354f0efad26b3, double:-0.0755148492)
            double r4 = java.lang.Math.pow(r4, r12)
            r12 = 4643776315001473500(0x407201f4680909dc, double:288.1221695283)
            double r12 = r12 * r4
        L_0x0057:
            int r15 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r15 >= 0) goto L_0x005c
            r12 = r6
        L_0x005c:
            int r15 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r15 <= 0) goto L_0x0061
            r12 = r8
        L_0x0061:
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r15 < 0) goto L_0x0067
        L_0x0065:
            r6 = r8
            goto L_0x008c
        L_0x0067:
            r2 = 4626041242239631360(0x4033000000000000, double:19.0)
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r15 > 0) goto L_0x006e
            goto L_0x008c
        L_0x006e:
            r2 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r0 = r0 - r2
            r2 = 4639077675960494756(0x406150914111eaa4, double:138.5177312231)
            double r0 = java.lang.Math.log(r0)
            double r0 = r0 * r2
            r2 = 4644074020937209672(0x407310b778951748, double:305.0447927307)
            double r0 = r0 - r2
            int r15 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r15 >= 0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r6 = r0
        L_0x0087:
            int r15 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r15 <= 0) goto L_0x008c
            goto L_0x0065
        L_0x008c:
            int r15 = (int) r10
            int r0 = (int) r12
            int r1 = (int) r6
            r2 = 0
            int r15 = android.graphics.Color.argb(r2, r15, r0, r1)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.schedule.adapter.e.j(int):int");
    }

    private String k(AutomationTaskBean automationTaskBean) {
        boolean z10;
        int repeat_time = automationTaskBean.getRepeat_time();
        ArrayList<String> arrayList = new ArrayList<>();
        boolean z11 = false;
        if ((repeat_time & 1) > 0) {
            arrayList.add(this.f42588a.getString(c.f.mp_iot_family_care_weekdays_sun));
            z10 = true;
        } else {
            z10 = false;
        }
        if ((repeat_time & 2) > 0) {
            arrayList.add(this.f42588a.getString(c.f.mp_iot_family_care_weekdays_mon));
        }
        if ((repeat_time & 4) > 0) {
            arrayList.add(this.f42588a.getString(c.f.mp_iot_family_care_weekdays_tue));
        }
        if ((repeat_time & 8) > 0) {
            arrayList.add(this.f42588a.getString(c.f.mp_iot_family_care_weekdays_wed));
        }
        if ((repeat_time & 16) > 0) {
            arrayList.add(this.f42588a.getString(c.f.mp_iot_family_care_weekdays_thu));
        }
        if ((repeat_time & 32) > 0) {
            arrayList.add(this.f42588a.getString(c.f.mp_iot_family_care_weekdays_fri));
        }
        if ((repeat_time & 64) > 0) {
            arrayList.add(this.f42588a.getString(c.f.mp_iot_family_care_weekdays_sat));
            z11 = true;
        }
        if (arrayList.size() == 7) {
            return this.f42588a.getString(c.f.mp_iot_smart_device_schedule_repeat_everyday);
        }
        if (arrayList.size() == 5 && !z10 && !z11) {
            return this.f42588a.getString(c.f.mp_iot_smart_device_schedule_repeat_every_weekday);
        }
        if (arrayList.size() == 2 && z10 && z11) {
            return this.f42588a.getString(c.f.mp_iot_smart_device_schedule_repeat_every_weekend);
        }
        StringBuilder sb2 = new StringBuilder();
        for (String append : arrayList) {
            sb2.append(append);
            sb2.append(", ");
        }
        sb2.deleteCharAt(sb2.length() - 2);
        return sb2.toString();
    }

    private int m(int i10) {
        if (i10 > 16777215) {
            i10 = 16777215;
        } else if (i10 < 0) {
            i10 = 0;
        }
        return i10 | -16777216;
    }

    private String n(LightDetail lightDetail) {
        Context context;
        int i10;
        OnOffFunction onOffFunction = lightDetail.getOnOffFunction();
        DimingDegreeFunction dimingDegreeFunction = lightDetail.getDimingDegreeFunction();
        if (onOffFunction == null || !onOffFunction.is_on().booleanValue()) {
            context = this.f42588a;
            i10 = c.k.common_off;
        } else if (dimingDegreeFunction != null) {
            return o(dimingDegreeFunction);
        } else {
            context = this.f42588a;
            i10 = c.k.common_on;
        }
        return context.getString(i10);
    }

    private String o(DimingDegreeFunction dimingDegreeFunction) {
        int intValue = dimingDegreeFunction.getDiming_degree().intValue();
        if (intValue <= 0) {
            intValue = 1;
        } else if (intValue > 100) {
            intValue = 100;
        }
        return this.f42588a.getString(c.f.mp_iot_common_percent_format, new Object[]{Integer.valueOf(intValue)});
    }

    private int p(LightDetail lightDetail) {
        int j10;
        ColorFunction colorFunction = lightDetail.getColorFunction();
        ColorTemperatureFunction colorTemperatureFunction = lightDetail.getColorTemperatureFunction();
        ColorModeFunction colorModeFunction = lightDetail.getColorModeFunction();
        if (colorFunction == null || colorTemperatureFunction == null) {
            if (colorFunction == null) {
                if (colorTemperatureFunction == null) {
                    return 0;
                }
                j10 = j(colorTemperatureFunction.getColor_temperature().intValue());
                return m(j10);
            }
        } else if (colorModeFunction == null) {
            return 0;
        } else {
            if (!Objects.equals(colorModeFunction.getColor_mode(), EnumIotLightColorMode.COLOR.toString())) {
                if (!Objects.equals(colorModeFunction.getColor_mode(), EnumIotLightColorMode.TEMPERATURE.toString())) {
                    return 0;
                }
                j10 = j(colorTemperatureFunction.getColor_temperature().intValue());
                return m(j10);
            }
        }
        j10 = colorFunction.getColor().intValue();
        return m(j10);
    }

    private String q(SwitchDetail switchDetail) {
        Context context;
        int i10;
        if (switchDetail.is_on()) {
            context = this.f42588a;
            i10 = c.k.common_on;
        } else {
            context = this.f42588a;
            i10 = c.k.common_off;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ java.lang.String r(com.tplink.apps.feature.smart.smartaction.schedule.adapter.e.c r8) {
        /*
            r7 = this;
            p9.i r0 = r8.I
            android.widget.TextView r0 = r0.f51455c
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            android.content.Context r1 = r7.f42588a
            int r2 = com.tplink.apps.design.c.k.common_on
            java.lang.String r1 = r1.getString(r2)
            boolean r1 = r1.equals(r0)
            java.lang.String r2 = ": "
            if (r1 == 0) goto L_0x0025
            android.content.Context r0 = r7.f42588a
            int r1 = com.tplink.apps.design.c.k.common_turn_on
        L_0x0020:
            java.lang.String r0 = r0.getString(r1)
            goto L_0x0052
        L_0x0025:
            android.content.Context r1 = r7.f42588a
            int r3 = com.tplink.apps.design.c.k.common_off
            java.lang.String r1 = r1.getString(r3)
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0038
            android.content.Context r0 = r7.f42588a
            int r1 = com.tplink.apps.design.c.k.common_turn_off
            goto L_0x0020
        L_0x0038:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            android.content.Context r3 = r7.f42588a
            int r4 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_action_complete_light_brightness
            java.lang.String r3 = r3.getString(r4)
            r1.append(r3)
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L_0x0052:
            p9.i r1 = r8.I
            android.widget.TextView r1 = r1.f51459g
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x0061
            android.content.Context r1 = r7.f42588a
            int r3 = com.tplink.apps.design.c.k.common_disabled
            goto L_0x0065
        L_0x0061:
            android.content.Context r1 = r7.f42588a
            int r3 = com.tplink.apps.design.c.k.common_enabled
        L_0x0065:
            java.lang.String r1 = r1.getString(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            p9.i r4 = r8.I
            android.widget.TextView r4 = r4.f51460h
            java.lang.CharSequence r4 = r4.getText()
            r3.append(r4)
            java.lang.String r4 = ". "
            r3.append(r4)
            android.content.Context r5 = r7.f42588a
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_repeat
            java.lang.String r5 = r5.getString(r6)
            r3.append(r5)
            r3.append(r2)
            p9.i r8 = r8.I
            android.widget.TextView r8 = r8.f51461i
            java.lang.CharSequence r8 = r8.getText()
            r3.append(r8)
            r3.append(r4)
            r3.append(r0)
            r3.append(r4)
            r3.append(r1)
            java.lang.String r8 = r3.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.schedule.adapter.e.r(com.tplink.apps.feature.smart.smartaction.schedule.adapter.e$c):java.lang.String");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 s(c cVar) {
        if (this.f42592e == null) {
            return null;
        }
        this.f42592e.c((AutomationTaskBean) cVar.f13134a.getTag());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 t(c cVar) {
        if (this.f42592e == null) {
            return null;
        }
        this.f42592e.a((AutomationTaskBean) cVar.f13134a.getTag());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 u(c cVar) {
        if (this.f42592e == null) {
            return null;
        }
        this.f42592e.b((AutomationTaskBean) cVar.f13134a.getTag());
        return null;
    }

    private void x(i iVar, ShortcutActionBean shortcutActionBean) {
        EnumIotCategoryType category = shortcutActionBean.getCategory();
        if (category != null) {
            int i10 = a.f42593a[category.ordinal()];
            if (i10 == 1) {
                A(iVar, shortcutActionBean);
            } else if (i10 != 2) {
                C(iVar, shortcutActionBean);
            } else {
                y(iVar, shortcutActionBean);
            }
        }
    }

    private void y(i iVar, ShortcutActionBean shortcutActionBean) {
        Object detail = shortcutActionBean.getDetail();
        if (detail instanceof LightDetail) {
            LightDetail lightDetail = (LightDetail) detail;
            iVar.f51455c.setText(n(lightDetail));
            z(iVar, lightDetail);
        }
    }

    private void z(i iVar, LightDetail lightDetail) {
        OnOffFunction onOffFunction = lightDetail.getOnOffFunction();
        if (onOffFunction == null || !onOffFunction.is_on().booleanValue()) {
            iVar.f51456d.setImageResource(c.b.mp_iot_svg_iot_smart_light_off);
            iVar.f51458f.setVisibility(8);
            return;
        }
        iVar.f51456d.setImageResource(c.e.mp_iot_ic_smart_client_bulb_base);
        iVar.f51458f.setVisibility(0);
        int p10 = p(lightDetail);
        if (p10 == 0) {
            iVar.f51458f.setImageResource(c.C0344c.mp_iot_svg_iot_smart_light);
            return;
        }
        Drawable b10 = e.a.b(this.f42588a, c.b.mp_iot_svg_smart_client_bulb_color);
        if (b10 != null) {
            Drawable r10 = d.r(b10.mutate());
            d.n(r10, p10);
            iVar.f51458f.setImageDrawable(r10);
        }
    }

    public void D(View.OnClickListener onClickListener) {
        this.f42590c = onClickListener;
    }

    public void E(View.OnLongClickListener onLongClickListener) {
        this.f42591d = onLongClickListener;
    }

    public void F(List<AutomationTaskBean> list) {
        if (!list.isEmpty()) {
            this.f42589b.clear();
            this.f42589b.addAll(list);
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f42589b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void i(b bVar) {
        this.f42592e = bVar;
    }

    public int l(OnOffFunction onOffFunction, int i10) {
        return (i10 & 4) > 0 ? (onOffFunction == null || !onOffFunction.is_on().booleanValue()) ? c.b.mp_iot_svg_iot_smart_plug_off : c.C0344c.mp_iot_svg_iot_smart_plug : (onOffFunction == null || !onOffFunction.is_on().booleanValue()) ? c.b.mp_iot_svg_iot_smart_switch_off : c.C0344c.mp_iot_svg_iot_smart_switch;
    }

    /* renamed from: v */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        gm.a aVar;
        String str;
        int i11;
        AutomationTaskBean automationTaskBean = this.f42589b.get(i10);
        if (!automationTaskBean.getAction_list().isEmpty()) {
            ShortcutActionBean shortcutActionBean = automationTaskBean.getAction_list().get(0);
            cVar.I.f51460h.setText(b7.b.v(this.f42588a, automationTaskBean.getFrom_time() / 60));
            cVar.I.f51461i.setText(k(automationTaskBean));
            cVar.I.f51459g.setVisibility(!automationTaskBean.is_enable() ? 0 : 8);
            x(cVar.I, shortcutActionBean);
            cVar.f13134a.setTag(automationTaskBean);
            cVar.f13134a.setOnClickListener(this.f42590c);
            cVar.f13134a.setOnLongClickListener(this.f42591d);
            if (i10 == this.f42589b.size() - 1) {
                cVar.I.f51454b.setVisibility(8);
            } else {
                cVar.I.f51454b.setVisibility(0);
            }
            com.tplink.design.util.accessibility.d r10 = g.g(cVar.f13134a).r(new a(this, cVar));
            if (cVar.I.f51459g.getVisibility() == 0) {
                i11 = c.k.advanced_notify_enable;
                str = this.f42588a.getString(i11);
                aVar = new b(this, cVar);
            } else {
                i11 = c.k.advanced_notify_disable;
                str = this.f42588a.getString(i11);
                aVar = new c(this, cVar);
            }
            r10.q(i11, str, aVar);
            int i12 = c.k.common_delete;
            r10.q(i12, this.f42588a.getString(i12), new d(this, cVar));
        }
    }

    @NonNull
    /* renamed from: w */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new c(i.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }
}
