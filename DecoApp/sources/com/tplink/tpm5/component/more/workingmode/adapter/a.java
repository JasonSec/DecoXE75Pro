package com.tplink.tpm5.component.more.workingmode.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean;
import java.util.Collections;
import java.util.List;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<BackupSettingItemBean> f71928a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f71929b;

    /* renamed from: com.tplink.tpm5.component.more.workingmode.adapter.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0508a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f71930a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature[] r0 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f71930a = r0
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.OFFLINE_DETECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f71930a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.INTERNET     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f71930a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.DATA_SETTING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f71930a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.SMS     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f71930a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.PIN_MANAGEMENT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f71930a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.EXTERNAL_ANTENNAS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f71930a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.FIXED_WAN_PORT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.workingmode.adapter.a.C0508a.<clinit>():void");
        }
    }

    public a(List<BackupSettingItemBean> list) {
        this.f71928a = list;
    }

    private int e(BackupSettingItemBean.SettingFeature settingFeature) {
        switch (C0508a.f71930a[settingFeature.ordinal()]) {
            case 1:
                return R.string.advanced_offline_detection;
            case 2:
                return R.string.common_internet;
            case 3:
                return R.string.advanced_data_setting_title;
            case 4:
                return R.string.m6_setting_sms_title;
            case 5:
                return R.string.advanced_pin_management_title;
            case 6:
                return R.string.advanced_notify_external_antennas_title;
            case 7:
                return R.string.advanced_fixed_wan_port;
            default:
                return -1;
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        BackupSettingItemBean backupSettingItemBean = this.f71928a.get(i10);
        eVar.T().setTitleText(e(backupSettingItemBean.g()));
        if (BackupSettingItemBean.SettingFeature.FIXED_WAN_PORT.equals(backupSettingItemBean.g())) {
            tPTwoLineItemView = eVar.T();
            str = backupSettingItemBean.e();
        } else {
            tPTwoLineItemView = eVar.T();
            str = null;
        }
        tPTwoLineItemView.setContentText(str);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().setTag(backupSettingItemBean.g());
        eVar.T().setOnClickListener(this.f71929b);
    }

    @NonNull
    /* renamed from: g */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public int getItemCount() {
        List<BackupSettingItemBean> list = this.f71928a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(View.OnClickListener onClickListener) {
        this.f71929b = onClickListener;
    }

    public void i(List<BackupSettingItemBean> list) {
        Collections.sort(list);
        this.f71928a.clear();
        this.f71928a.addAll(list);
        notifyDataSetChanged();
    }
}
