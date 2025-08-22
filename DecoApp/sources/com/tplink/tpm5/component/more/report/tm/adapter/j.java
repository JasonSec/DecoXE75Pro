package com.tplink.tpm5.component.more.report.tm.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ClientInfoBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import java.util.Objects;

public class j extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientInfoBean> f64485a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f64486b;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f64487a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f64487a = r0
                com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r1 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.LOW_BATTERY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f64487a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r1 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.CO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f64487a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r1 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.SMOKE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f64487a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r1 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.WATER_LEAK     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.report.tm.adapter.j.a.<clinit>():void");
        }
    }

    public j(List<ClientInfoBean> list, boolean z10) {
        this.f64485a = list;
        this.f64486b = z10;
    }

    private int e(EnumIotAlertType enumIotAlertType) {
        int i10 = a.f64487a[enumIotAlertType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? R.string.common_offline : R.string.m6_monthly_smart_device_alert_leakage_alarm : R.string.m6_monthly_smart_device_alert_smoke_alarm : R.string.m6_monthly_smart_device_alert_co_alarm : R.string.m6_automation_add_new_task_trigger_complete_sensor_low_battery;
    }

    /* renamed from: f */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        ClientInfoBean clientInfoBean = this.f64485a.get(i10);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f64485a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().setTitleText(clientInfoBean.getName());
        TPTwoLineItemView T2 = eVar.T();
        if (this.f64486b) {
            Context context = eVar.T().getContext();
            EnumIotAlertType value = EnumIotAlertType.value(clientInfoBean.getBriefState());
            Objects.requireNonNull(value);
            str = context.getString(e(value));
        } else {
            str = clientInfoBean.getDate();
        }
        T2.setContentText(str);
        if (this.f64486b) {
            eVar.T().getContent().setTextColor(ContextCompat.getColor(eVar.T().getContext(), R.color.yellow));
        }
        eVar.T().setStartIcon(b.A(clientInfoBean.getCategory()));
    }

    @NonNull
    /* renamed from: g */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public int getItemCount() {
        List<ClientInfoBean> list = this.f64485a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
