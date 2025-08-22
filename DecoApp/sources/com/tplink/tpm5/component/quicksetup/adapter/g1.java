package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.li;
import java.util.ArrayList;
import java.util.List;

public class g1 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<WorkingModeItem> f76359a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f76360b = null;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final li I;

        public a(View view) {
            super(view);
            this.I = li.a(view);
        }
    }

    public g1(Context context, @NonNull OnboardingDeviceModel onboardingDeviceModel) {
        for (EnumOperationMode next : onboardingDeviceModel.getSupportedOperationMode()) {
            WorkingModeItem workingModeItem = new WorkingModeItem();
            workingModeItem.p(next.getName());
            workingModeItem.u(f(context, next));
            workingModeItem.t(e(context, next));
            workingModeItem.s(onboardingDeviceModel.getDeviceWorkingModeImageResource(next));
            this.f76359a.add(workingModeItem);
        }
    }

    @NonNull
    private String e(Context context, EnumOperationMode enumOperationMode) {
        return context.getString(enumOperationMode == EnumOperationMode.MODE_AP ? R.string.working_mode_ap_wifi_router_tip : R.string.working_mode_wifi_router_tip);
    }

    @NonNull
    private String f(Context context, EnumOperationMode enumOperationMode) {
        return context.getString(enumOperationMode == EnumOperationMode.MODE_AP ? R.string.working_mode_ap : R.string.working_mode_wifi_router);
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        WorkingModeItem workingModeItem = this.f76359a.get(i10);
        aVar.I.f83514b.setActionMode(0);
        aVar.I.f83514b.setTitleText(workingModeItem.k());
        aVar.I.f83516d.setText(workingModeItem.i());
        aVar.I.f83515c.setImageResource(workingModeItem.f());
        aVar.f13134a.setTag(workingModeItem.d());
        aVar.f13134a.setOnClickListener(this.f76360b);
        aVar.I.f83514b.setTag(workingModeItem.d());
        aVar.I.f83514b.setOnClickListener(this.f76360b);
    }

    public int getItemCount() {
        return this.f76359a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_working_mode, viewGroup, false));
    }

    public void i(View.OnClickListener onClickListener) {
        this.f76360b = onClickListener;
    }
}
