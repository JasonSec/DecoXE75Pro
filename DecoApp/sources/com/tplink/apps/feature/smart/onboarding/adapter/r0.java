package com.tplink.apps.feature.smart.onboarding.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.wan.b;
import java.util.List;
import java.util.Objects;

public class r0 extends RecyclerView.Adapter<c> {

    /* renamed from: e  reason: collision with root package name */
    private static final String f40884e = "%s %s";

    /* renamed from: a  reason: collision with root package name */
    private final Context f40885a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IoTOnboardingDeviceModel> f40886b;

    /* renamed from: c  reason: collision with root package name */
    private final List<IoTOnboardingDeviceModel> f40887c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f40888d = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40889a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotModuleType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40889a = r0
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40889a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.adapter.r0.a.<clinit>():void");
        }
    }

    public r0(Context context, List<IoTOnboardingDeviceModel> list) {
        this.f40885a = context;
        this.f40886b = list;
        this.f40887c = list;
    }

    public r0(Context context, List<IoTOnboardingDeviceModel> list, List<IoTOnboardingDeviceModel> list2) {
        this.f40885a = context;
        this.f40886b = list;
        this.f40887c = list2;
    }

    private String e(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        int i10 = a.f40889a[ioTOnboardingDeviceModel.getModule().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return ioTOnboardingDeviceModel.getDeviceNameId() == -1 ? f(ioTOnboardingDeviceModel) : this.f40885a.getString(ioTOnboardingDeviceModel.getDeviceNameId());
            }
            if (ioTOnboardingDeviceModel.getDeviceNameId() != -1) {
                return String.format("%s %s", new Object[]{"Kasa", this.f40885a.getString(ioTOnboardingDeviceModel.getDeviceNameId())});
            } else if (ioTOnboardingDeviceModel.equals(IoTOnboardingDeviceModel.EP25_BLE)) {
                return String.format("%s %s", new Object[]{"Kasa", f(ioTOnboardingDeviceModel) + "(" + this.f40885a.getString(c.i.mp_iot_sub_page_iot_detail_connect_type_bluetooth) + ")"});
            } else {
                return String.format("%s %s", new Object[]{"Kasa", f(ioTOnboardingDeviceModel)});
            }
        } else if (ioTOnboardingDeviceModel.getDeviceNameId() == -1) {
            return String.format("%s %s", new Object[]{"Tapo", f(ioTOnboardingDeviceModel)});
        } else {
            return String.format("%s %s", new Object[]{"Tapo", this.f40885a.getString(ioTOnboardingDeviceModel.getDeviceNameId())});
        }
    }

    private String f(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        IoTOnboardingDeviceModel fromDeviceModel;
        if (ioTOnboardingDeviceModel.getDeviceSeriesName() == null || Objects.equals(ioTOnboardingDeviceModel.getDeviceSeriesName(), ioTOnboardingDeviceModel.getDeviceName())) {
            return ioTOnboardingDeviceModel.getDeviceName();
        }
        String[] split = ioTOnboardingDeviceModel.getDeviceSeriesName().split(b.K);
        StringBuilder sb2 = new StringBuilder();
        for (String str : split) {
            if (!(str == null || (fromDeviceModel = IoTOnboardingDeviceModel.fromDeviceModel(str)) == null || !this.f40886b.contains(fromDeviceModel))) {
                if (sb2.length() > 0) {
                    sb2.append(b.K);
                }
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull com.tplink.design.list.c cVar, int i10) {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f40887c.get(i10);
        cVar.f13134a.setTag(ioTOnboardingDeviceModel);
        cVar.T().K(i10 + 1 != getItemCount());
        cVar.T().setTitleText(e(ioTOnboardingDeviceModel));
        cVar.T().setStartIcon(ioTOnboardingDeviceModel.getDeviceImageRes());
        cVar.T().getStartIcon().setAdjustViewBounds(true);
        cVar.T().getStartIcon().setMaxHeight(com.tplink.libtputility.platform.a.b(this.f40885a, 40.0f));
        cVar.T().getStartIcon().setMaxWidth(com.tplink.libtputility.platform.a.b(this.f40885a, 40.0f));
        cVar.f13134a.setOnClickListener(this.f40888d);
    }

    public int getItemCount() {
        List<IoTOnboardingDeviceModel> list = this.f40887c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f40888d = onClickListener;
    }
}
