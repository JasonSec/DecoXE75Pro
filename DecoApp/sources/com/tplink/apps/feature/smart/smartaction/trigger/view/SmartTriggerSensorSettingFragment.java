package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.lifecycle.w0;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSensorDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerTemperatureFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerBatterySensorFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerCOSmokeSensorFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerContactSensorFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerFireSensorFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerMotionSensorFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerStandCIESensorFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerWaterSensorFunction;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.trigger.adapter.h;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SelectSensorBean;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import p9.f0;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartTriggerSensorSettingFragment extends i<f0> {
    private h G5;
    /* access modifiers changed from: private */
    public double G6 = 0.0d;
    private SmartClientViewModel M4;
    /* access modifiers changed from: private */
    public double M5 = 0.0d;
    private boolean P7 = false;
    private String P9 = "F";
    private List<SelectSensorBean> S4 = new ArrayList();
    private boolean S7 = false;

    /* renamed from: sa  reason: collision with root package name */
    private c f42846sa;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable == null || editable.toString().isEmpty()) {
                ((f0) SmartTriggerSensorSettingFragment.this.Y).f51416l.setError((CharSequence) null);
                SmartTriggerSensorSettingFragment.this.h2(Boolean.FALSE);
            } else if (SmartTriggerSensorSettingFragment.this.q4(Double.valueOf(Double.parseDouble(editable.toString())))) {
                ((f0) SmartTriggerSensorSettingFragment.this.Y).f51416l.setError((CharSequence) SmartTriggerSensorSettingFragment.this.o4());
                SmartTriggerSensorSettingFragment.this.h2(Boolean.FALSE);
            } else {
                double unused = SmartTriggerSensorSettingFragment.this.M5 = Double.parseDouble(editable.toString());
                ((f0) SmartTriggerSensorSettingFragment.this.Y).f51416l.setError((CharSequence) null);
                if (SmartTriggerSensorSettingFragment.this.I4()) {
                    SmartTriggerSensorSettingFragment.this.h2(Boolean.TRUE);
                }
            }
            SmartTriggerSensorSettingFragment.this.F4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable == null || editable.toString().isEmpty()) {
                ((f0) SmartTriggerSensorSettingFragment.this.Y).f51413i.setError((CharSequence) null);
                SmartTriggerSensorSettingFragment.this.h2(Boolean.FALSE);
            } else if (SmartTriggerSensorSettingFragment.this.q4(Double.valueOf(Double.parseDouble(editable.toString())))) {
                ((f0) SmartTriggerSensorSettingFragment.this.Y).f51413i.setError((CharSequence) SmartTriggerSensorSettingFragment.this.o4());
                SmartTriggerSensorSettingFragment.this.h2(Boolean.FALSE);
            } else {
                double unused = SmartTriggerSensorSettingFragment.this.G6 = Double.parseDouble(editable.toString());
                ((f0) SmartTriggerSensorSettingFragment.this.Y).f51413i.setError((CharSequence) null);
                if (SmartTriggerSensorSettingFragment.this.I4()) {
                    SmartTriggerSensorSettingFragment.this.h2(Boolean.TRUE);
                }
            }
            SmartTriggerSensorSettingFragment.this.F4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static SmartTriggerSensorSettingFragment A4(String str, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartTriggerBaseSettingFragment.f42523v2, str);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartTriggerSensorSettingFragment smartTriggerSensorSettingFragment = new SmartTriggerSensorSettingFragment();
        smartTriggerSensorSettingFragment.setArguments(bundle);
        return smartTriggerSensorSettingFragment;
    }

    private void B4() {
        List<SelectSensorBean> list = this.S4;
        if (list != null && list.size() > 0) {
            for (SelectSensorBean select : this.S4) {
                select.setSelect(false);
            }
        }
        this.G5.notifyDataSetChanged();
    }

    private void C4() {
        Object obj;
        List<SelectSensorBean> list = this.S4;
        if (list != null && list.size() > 0) {
            int m42 = m4();
            if (m42 == -1) {
                obj = this.S4.get(0);
            } else {
                for (int i10 = 0; i10 < this.S4.size(); i10++) {
                    this.S4.get(i10).setSelect(false);
                }
                obj = this.S4.get(m42);
            }
            ((SelectSensorBean) obj).setSelect(true);
        }
        this.G5.notifyDataSetChanged();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d2, code lost:
        r1.setOpen(r2);
        r0.setTriggerContactSensorFunction(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0104, code lost:
        r1.setBattery(r2);
        r0.setTriggerBatterySensorFunction(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0118, code lost:
        r4.f42527b2.getTriggerBean().setDetail(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void D4() {
        /*
            r4 = this;
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSensorDetailBean r0 = new com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSensorDetailBean
            r0.<init>()
            com.tplink.apps.feature.smart.smartaction.trigger.adapter.h r1 = r4.G5
            com.tplink.apps.feature.smart.smartaction.trigger.bean.SelectSensorBean r1 = r1.f()
            if (r1 == 0) goto L_0x0121
            java.lang.String r2 = r1.getSensor()
            if (r2 != 0) goto L_0x0015
            goto L_0x0121
        L_0x0015:
            java.lang.String r1 = r1.getSensor()
            r1.hashCode()
            int r2 = r1.hashCode()
            r3 = -1
            switch(r2) {
                case -1335220573: goto L_0x008f;
                case -1039745817: goto L_0x0084;
                case -997443620: goto L_0x0079;
                case 107348: goto L_0x006e;
                case 3143222: goto L_0x0063;
                case 3417674: goto L_0x0058;
                case 92895825: goto L_0x004d;
                case 94756344: goto L_0x0042;
                case 112903447: goto L_0x0034;
                case 321701236: goto L_0x0026;
                default: goto L_0x0024;
            }
        L_0x0024:
            goto L_0x0099
        L_0x0026:
            java.lang.String r2 = "temperature"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0030
            goto L_0x0099
        L_0x0030:
            r3 = 9
            goto L_0x0099
        L_0x0034:
            java.lang.String r2 = "water"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x003e
            goto L_0x0099
        L_0x003e:
            r3 = 8
            goto L_0x0099
        L_0x0042:
            java.lang.String r2 = "close"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x004b
            goto L_0x0099
        L_0x004b:
            r3 = 7
            goto L_0x0099
        L_0x004d:
            java.lang.String r2 = "alarm"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0056
            goto L_0x0099
        L_0x0056:
            r3 = 6
            goto L_0x0099
        L_0x0058:
            java.lang.String r2 = "open"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0061
            goto L_0x0099
        L_0x0061:
            r3 = 5
            goto L_0x0099
        L_0x0063:
            java.lang.String r2 = "fire"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x006c
            goto L_0x0099
        L_0x006c:
            r3 = 4
            goto L_0x0099
        L_0x006e:
            java.lang.String r2 = "low"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0077
            goto L_0x0099
        L_0x0077:
            r3 = 3
            goto L_0x0099
        L_0x0079:
            java.lang.String r2 = "co_smoke"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0082
            goto L_0x0099
        L_0x0082:
            r3 = 2
            goto L_0x0099
        L_0x0084:
            java.lang.String r2 = "normal"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x008d
            goto L_0x0099
        L_0x008d:
            r3 = 1
            goto L_0x0099
        L_0x008f:
            java.lang.String r2 = "detect"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0098
            goto L_0x0099
        L_0x0098:
            r3 = 0
        L_0x0099:
            switch(r3) {
                case 0: goto L_0x010b;
                case 1: goto L_0x00fd;
                case 2: goto L_0x00ef;
                case 3: goto L_0x00e7;
                case 4: goto L_0x00d9;
                case 5: goto L_0x00cb;
                case 6: goto L_0x00bd;
                case 7: goto L_0x00b5;
                case 8: goto L_0x00a7;
                case 9: goto L_0x009e;
                default: goto L_0x009c;
            }
        L_0x009c:
            goto L_0x0118
        L_0x009e:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerTemperatureFunction r1 = r4.f4()
            r0.setTriggerTemperatureFunction(r1)
            goto L_0x0118
        L_0x00a7:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerWaterSensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerWaterSensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            r1.setWater(r2)
            r0.setTriggerWaterSensorFunction(r1)
            goto L_0x0118
        L_0x00b5:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerContactSensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerContactSensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.CLOSE
            goto L_0x00d2
        L_0x00bd:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerStandCIESensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerStandCIESensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            r1.setAlarm(r2)
            r0.setTriggerStandCIESensorFunction(r1)
            goto L_0x0118
        L_0x00cb:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerContactSensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerContactSensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.OPEN
        L_0x00d2:
            r1.setOpen(r2)
            r0.setTriggerContactSensorFunction(r1)
            goto L_0x0118
        L_0x00d9:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerFireSensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerFireSensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            r1.setFire(r2)
            r0.setTriggerFireSensorFunction(r1)
            goto L_0x0118
        L_0x00e7:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerBatterySensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerBatterySensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.LOW
            goto L_0x0104
        L_0x00ef:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerCOSmokeSensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerCOSmokeSensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            r1.setCo_smoke(r2)
            r0.setTriggerCOSmokeSensorFunction(r1)
            goto L_0x0118
        L_0x00fd:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerBatterySensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerBatterySensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.NORMAL
        L_0x0104:
            r1.setBattery(r2)
            r0.setTriggerBatterySensorFunction(r1)
            goto L_0x0118
        L_0x010b:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerMotionSensorFunction r1 = new com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerMotionSensorFunction
            r1.<init>()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r2 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.DETECT
            r1.setPresence(r2)
            r0.setTriggerMotionSensorFunction(r1)
        L_0x0118:
            com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean r1 = r4.f42527b2
            com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean r1 = r1.getTriggerBean()
            r1.setDetail(r0)
        L_0x0121:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.trigger.view.SmartTriggerSensorSettingFragment.D4():void");
    }

    private void E4(Object obj) {
        TriggerTemperatureFunction triggerTemperatureFunction;
        this.M5 = (double) k4();
        this.G6 = (double) j4();
        boolean z10 = true;
        this.S7 = true;
        boolean z11 = false;
        if ((obj instanceof TriggerSensorDetailBean) && (triggerTemperatureFunction = ((TriggerSensorDetailBean) obj).getTriggerTemperatureFunction()) != null) {
            if (triggerTemperatureFunction.getTemp_scale() != null) {
                this.P9 = triggerTemperatureFunction.getTemp_scale();
            }
            if (q4(Double.valueOf(triggerTemperatureFunction.getAmb_temp_min())) || q4(Double.valueOf(triggerTemperatureFunction.getAmb_temp_max()))) {
                z10 = false;
            }
            this.M5 = q4(Double.valueOf(triggerTemperatureFunction.getAmb_temp_min())) ? (double) k4() : triggerTemperatureFunction.getAmb_temp_min();
            this.G6 = q4(Double.valueOf(triggerTemperatureFunction.getAmb_temp_max())) ? (double) j4() : triggerTemperatureFunction.getAmb_temp_max();
            z11 = z10;
        }
        ((f0) this.Y).f51416l.setText(Double.toString(this.M5));
        ((f0) this.Y).f51413i.setText(Double.toString(this.G6));
        ((f0) this.Y).f51416l.getEditText().setSelection(Double.toString(this.M5).length());
        ((f0) this.Y).f51413i.getEditText().setSelection(Double.toString(this.G6).length());
        this.S4.add(new SelectSensorBean("temperature", l4(c.g.mp_iot_m6_iot_space_detail_display_temp), z11));
    }

    /* access modifiers changed from: private */
    public void F4() {
        String str;
        Editable text = ((f0) this.Y).f51416l.getEditText().getText();
        Editable text2 = ((f0) this.Y).f51413i.getEditText().getText();
        if (text == null || text2 == null) {
            ((f0) this.Y).f51414j.setVisibility(8);
            return;
        }
        String obj = text.toString();
        String obj2 = text.toString();
        if (TextUtils.isEmpty(obj) || TextUtils.isEmpty(obj2)) {
            ((f0) this.Y).f51414j.setVisibility(8);
            return;
        }
        double parseDouble = Double.parseDouble(obj);
        double parseDouble2 = Double.parseDouble(obj2);
        if (q4(Double.valueOf(parseDouble)) || q4(Double.valueOf(parseDouble2))) {
            ((f0) this.Y).f51414j.setVisibility(8);
            return;
        }
        ((f0) this.Y).f51414j.setVisibility(0);
        if (this.M5 < this.G6) {
            int i10 = c.f.mp_iot_smart_trigger_setting_sensor_temperature_limit_tip_between;
            str = getString(i10, Double.toString(this.M5) + n4(), Double.toString(this.G6) + n4());
        } else {
            int i11 = c.f.mp_iot_smart_trigger_setting_sensor_temperature_limit_tip_or;
            str = getString(i11, Double.toString(this.M5) + n4(), Double.toString(this.G6) + n4());
        }
        ((f0) this.Y).f51414j.setText(str);
    }

    private void G4() {
        ((f0) this.Y).f51416l.getEditText().setGravity(d0.f9815c);
        ((f0) this.Y).f51413i.getEditText().setGravity(d0.f9815c);
        ((f0) this.Y).f51416l.addTextChangedListener(new a());
        ((f0) this.Y).f51413i.addTextChangedListener(new b());
    }

    private void H4(boolean z10) {
        int i10 = 8;
        ((f0) this.Y).f51417m.setVisibility(z10 ? 0 : 8);
        ((f0) this.Y).f51415k.setVisibility(z10 ? 0 : 8);
        MaterialCardView materialCardView = ((f0) this.Y).f51412h;
        if (z10) {
            i10 = 0;
        }
        materialCardView.setVisibility(i10);
        G4();
        p4();
        if (z10) {
            String string = getString(c.f.mp_iot_smart_trigger_setting_sensor_temperature_limit, Integer.valueOf(i4()), Integer.valueOf(h4()));
            ((f0) this.Y).f51416l.getEditText().setHint(string);
            ((f0) this.Y).f51413i.getEditText().setHint(string);
            ((f0) this.Y).f51416l.setSuffixText(n4());
            ((f0) this.Y).f51413i.setSuffixText(n4());
        }
    }

    /* access modifiers changed from: private */
    public boolean I4() {
        Editable text = ((f0) this.Y).f51416l.getEditText().getText();
        Editable text2 = ((f0) this.Y).f51413i.getEditText().getText();
        return text2 != null && text != null && !q4(Double.valueOf(Double.parseDouble(text.toString()))) && !q4(Double.valueOf(Double.parseDouble(text2.toString())));
    }

    private TriggerTemperatureFunction f4() {
        TriggerTemperatureFunction triggerTemperatureFunction = new TriggerTemperatureFunction();
        triggerTemperatureFunction.setTemp_scale(this.P9);
        triggerTemperatureFunction.setAmb_temp_min(this.M5);
        triggerTemperatureFunction.setAmb_temp_max(this.G6);
        return triggerTemperatureFunction;
    }

    private void g4() {
        TriggerCOSmokeSensorFunction triggerCOSmokeSensorFunction;
        TriggerBatterySensorFunction triggerBatterySensorFunction;
        TriggerWaterSensorFunction triggerWaterSensorFunction;
        TriggerFireSensorFunction triggerFireSensorFunction;
        TriggerContactSensorFunction triggerContactSensorFunction;
        TriggerMotionSensorFunction triggerMotionSensorFunction;
        TriggerStandCIESensorFunction triggerStandCIESensorFunction;
        this.P7 = false;
        this.S4.clear();
        this.G5.notifyDataSetChanged();
        AutomationTriggerBean triggerBean = this.f42527b2.getTriggerBean();
        if (triggerBean != null) {
            List<TriggerActionClientBean> iot_client_list = this.f42527b2.getTriggerBean().getIot_client_list();
            String name = (iot_client_list == null || iot_client_list.isEmpty()) ? "" : iot_client_list.get(0).getName();
            if (name == null || name.isEmpty()) {
                name = this.f42527b2.getTriggerBean().getTrigger_name();
            }
            ((f0) this.Y).f51410f.setContentText(name);
            Object detail = triggerBean.getDetail();
            int trigger_type = triggerBean.getTrigger_type();
            if ((trigger_type & 1) > 0) {
                this.S4.add(new SelectSensorBean("alarm", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_standard), (detail == null || !(detail instanceof TriggerSensorDetailBean) || (triggerStandCIESensorFunction = ((TriggerSensorDetailBean) detail).getTriggerStandCIESensorFunction()) == null || triggerStandCIESensorFunction.getAlarm() == null || triggerStandCIESensorFunction.getAlarm() != EnumIotSensorStatus.ALL) ? false : true));
            }
            if ((trigger_type & 2) > 0) {
                this.S4.add(new SelectSensorBean("detect", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_motion), (detail == null || !(detail instanceof TriggerSensorDetailBean) || (triggerMotionSensorFunction = ((TriggerSensorDetailBean) detail).getTriggerMotionSensorFunction()) == null || triggerMotionSensorFunction.getPresence() == null || triggerMotionSensorFunction.getPresence() != EnumIotSensorStatus.DETECT) ? false : true));
            }
            if ((trigger_type & 4) > 0) {
                boolean z10 = detail == null || !(detail instanceof TriggerSensorDetailBean) || !((triggerContactSensorFunction = ((TriggerSensorDetailBean) detail).getTriggerContactSensorFunction()) == null || triggerContactSensorFunction.getOpen() == null || triggerContactSensorFunction.getOpen() != EnumIotSensorStatus.OPEN);
                this.S4.add(new SelectSensorBean("open", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_open), z10));
                this.S4.add(new SelectSensorBean("close", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_close), !z10));
            }
            if ((trigger_type & 8) > 0) {
                this.S4.add(new SelectSensorBean("fire", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_fire), (detail == null || !(detail instanceof TriggerSensorDetailBean) || (triggerFireSensorFunction = ((TriggerSensorDetailBean) detail).getTriggerFireSensorFunction()) == null || triggerFireSensorFunction.getFire() == null || triggerFireSensorFunction.getFire() != EnumIotSensorStatus.ALL) ? false : true));
            }
            if ((trigger_type & 16) > 0) {
                this.S4.add(new SelectSensorBean("water", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_water), (detail == null || !(detail instanceof TriggerSensorDetailBean) || (triggerWaterSensorFunction = ((TriggerSensorDetailBean) detail).getTriggerWaterSensorFunction()) == null || triggerWaterSensorFunction.getWater() == null || triggerWaterSensorFunction.getWater() != EnumIotSensorStatus.ALL) ? false : true));
            }
            if ((trigger_type & 128) > 0) {
                boolean z11 = detail == null || !(detail instanceof TriggerSensorDetailBean) || !((triggerBatterySensorFunction = ((TriggerSensorDetailBean) detail).getTriggerBatterySensorFunction()) == null || triggerBatterySensorFunction.getBattery() == null || triggerBatterySensorFunction.getBattery() != EnumIotSensorStatus.NORMAL);
                this.S4.add(new SelectSensorBean("normal", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_normal_battery), z11));
                this.S4.add(new SelectSensorBean("low", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_low_battery), !z11));
            }
            if ((trigger_type & 512) > 0) {
                this.S4.add(new SelectSensorBean("co_smoke", l4(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_co_smoke), (detail == null || !(detail instanceof TriggerSensorDetailBean) || (triggerCOSmokeSensorFunction = ((TriggerSensorDetailBean) detail).getTriggerCOSmokeSensorFunction()) == null || triggerCOSmokeSensorFunction.getCo_smoke() == null || triggerCOSmokeSensorFunction.getCo_smoke() != EnumIotSensorStatus.ALL) ? false : true));
            }
            if ((trigger_type & 256) > 0) {
                this.P7 = true;
                List<TriggerActionClientBean> iot_client_list2 = triggerBean.getIot_client_list();
                this.P9 = this.M4.L((iot_client_list2 == null || iot_client_list2.isEmpty()) ? null : iot_client_list2.get(0));
                E4(detail);
                String str = this.P9;
                if (str == null || !str.equals("C")) {
                    this.P9 = "F";
                } else {
                    this.P9 = "C";
                }
            }
            C4();
            if (z4()) {
                H4(true);
                F4();
            } else {
                H4(false);
                ((f0) this.Y).f51414j.setVisibility(8);
            }
            h2(Boolean.TRUE);
        }
    }

    private int h4() {
        return r4() ? 203 : 95;
    }

    private int i4() {
        return r4() ? 41 : 5;
    }

    private int j4() {
        return r4() ? 73 : 23;
    }

    private int k4() {
        return r4() ? 70 : 21;
    }

    private String l4(int i10) {
        return getString(c.f.mp_iot_smart_trigger_sensor_detected, getString(i10));
    }

    private int m4() {
        for (int i10 = 0; i10 < this.S4.size(); i10++) {
            if (this.S4.get(i10).isSelect()) {
                return i10;
            }
        }
        return -1;
    }

    private String n4() {
        return r4() ? "°F" : "°C";
    }

    /* access modifiers changed from: private */
    public String o4() {
        return getString(c.f.mp_iot_smart_trigger_setting_sensor_temperature_limit_error, Integer.valueOf(i4()), Integer.valueOf(h4()), n4());
    }

    private void p4() {
        ((f0) this.Y).f51406b.setVisibility(this.f42528i2.y() ? 0 : 8);
        if (((f0) this.Y).f51416l.getEditText() != null) {
            ((f0) this.Y).f51416l.getEditText().setFocusableInTouchMode(!this.f42528i2.y());
        }
        if (((f0) this.Y).f51413i.getEditText() != null) {
            ((f0) this.Y).f51413i.getEditText().setFocusableInTouchMode(!this.f42528i2.y());
        }
        if (this.f42528i2.y()) {
            ((f0) this.Y).f51416l.setOnClickListener(new j1(this));
            ((f0) this.Y).f51413i.setOnClickListener(new k1(this));
        }
    }

    /* access modifiers changed from: private */
    public boolean q4(Double d10) {
        String str = this.P9;
        return (str == null || !str.equals("C")) ? d10.doubleValue() < 41.0d || d10.doubleValue() > 203.0d : d10.doubleValue() < 5.0d || d10.doubleValue() > 95.0d;
    }

    private boolean r4() {
        String str = this.P9;
        return str == null || !str.equals("C");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(View view) {
        if (this.f42846sa == null) {
            this.f42846sa = new sb.c();
        }
        if (!this.f42846sa.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerSensorSettingFragment", "lambda$initManagerFeature$4", new Object[]{view}))) {
            l3(((f0) this.Y).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        if (this.f42846sa == null) {
            this.f42846sa = new sb.c();
        }
        if (!this.f42846sa.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerSensorSettingFragment", "lambda$initManagerFeature$5", new Object[]{view}))) {
            l3(((f0) this.Y).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(View view) {
        if (this.f42846sa == null) {
            this.f42846sa = new sb.c();
        }
        if (!this.f42846sa.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerSensorSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((f0) this.Y).getRoot());
            } else {
                SmartTriggerDeviceListFragment.f4(this.f42527b2, SmartBaseDeviceListFragment.E3).show(getParentFragmentManager(), SmartTriggerDeviceListFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(View view) {
        if (this.f42846sa == null) {
            this.f42846sa = new sb.c();
        }
        if (!this.f42846sa.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/view/SmartTriggerSensorSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f42528i2.y()) {
                l3(((f0) this.Y).getRoot());
                return;
            }
            SelectSensorBean selectSensorBean = (SelectSensorBean) view.getTag();
            if (!selectSensorBean.isSelect()) {
                for (SelectSensorBean select : this.S4) {
                    select.setSelect(false);
                }
                selectSensorBean.setSelect(true);
                this.G5.notifyDataSetChanged();
                y4(selectSensorBean);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(Boolean bool) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(List list) {
        this.f42527b2.getTriggerBean().setIot_client_list(list);
        this.f42527b2.getTriggerBean().setTrigger_type(com.tplink.apps.feature.smart.smartaction.utils.b.j(list));
        g4();
    }

    private void y4(SelectSensorBean selectSensorBean) {
        if ("temperature".equals(selectSensorBean.getSensor())) {
            h2(Boolean.valueOf(I4()));
            H4(true);
            ((f0) this.Y).f51414j.setVisibility(0);
            F4();
            return;
        }
        h2(Boolean.TRUE);
        H4(false);
        ((f0) this.Y).f51414j.setVisibility(8);
    }

    private boolean z4() {
        int m42;
        if (!this.P7 || !this.S7 || (m42 = m4()) < 0 || m42 >= this.S4.size()) {
            return false;
        }
        return "temperature".equals(this.S4.get(m42).getSensor());
    }

    /* access modifiers changed from: protected */
    public void B3() {
        this.M4 = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        this.f42528i2.o().j(this, new n1(this));
        this.f42528i2.l().j(this, new o1(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: e4 */
    public f0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return f0.a(view);
    }

    /* access modifiers changed from: protected */
    public int t3() {
        return c.d.mp_iot_sheet_smart_trigger_sensor_setting;
    }

    /* access modifiers changed from: protected */
    public void u3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.f42527b2 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
            if (getArguments().containsKey(SmartTriggerBaseSettingFragment.f42523v2)) {
                this.V1 = getArguments().getString(SmartTriggerBaseSettingFragment.f42523v2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public TempSmartBean v3() {
        D4();
        return this.f42527b2;
    }

    /* access modifiers changed from: protected */
    public void y3(View view) {
        ((f0) this.Y).f51410f.setOnClickListener(new l1(this));
        h hVar = new h(this.S4);
        this.G5 = hVar;
        ((f0) this.Y).f51411g.setAdapter(hVar);
        this.G5.j(new m1(this));
        g4();
    }
}
