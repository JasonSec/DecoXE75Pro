package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.d;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import jk.a;
import sb.c;

public class b extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ConfigBackupBean> f76318a;

    /* renamed from: b  reason: collision with root package name */
    private ConfigBackupBean f76319b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76320c;

    /* renamed from: d  reason: collision with root package name */
    private c f76321d;

    public b(List<ConfigBackupBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f76318a = arrayList;
        if (list != null) {
            arrayList.clear();
            arrayList.addAll(list);
        }
    }

    private String f(Context context, long j10) {
        return String.format("%s: %s", new Object[]{context.getString(R.string.onboarding_config_backup_restore_backup_time), a.n(context, j10)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        if (this.f76321d == null) {
            this.f76321d = new c();
        }
        if (!this.f76321d.b(sb.d.b("com/tplink/tpm5/component/quicksetup/adapter/ConfigBackupFilesAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            ConfigBackupBean configBackupBean = (ConfigBackupBean) view.getTag();
            if (configBackupBean != null) {
                this.f76319b = configBackupBean;
                notifyDataSetChanged();
            }
            View.OnClickListener onClickListener = this.f76320c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public ConfigBackupBean g() {
        return this.f76319b;
    }

    public int getItemCount() {
        return this.f76318a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        ConfigBackupBean configBackupBean = this.f76318a.get(i10);
        Context context = dVar.T().getContext();
        dVar.T().setTag(configBackupBean);
        boolean z10 = true;
        dVar.T().K(i10 + 1 != getItemCount());
        dVar.T().getActionRadio().setClickable(false);
        TPThreeLineItemView T = dVar.T();
        if (this.f76319b == null || !Objects.equals(configBackupBean.getGroupId(), this.f76319b.getGroupId())) {
            z10 = false;
        }
        T.setActionChecked(z10);
        dVar.T().setOnClickListener(new a(this));
        dVar.T().getStartIcon().setImageResource(OnboardingDeviceModel.fromCloudModelOrDefault(configBackupBean.getDeviceModel()).getDeviceLargeImageResource(configBackupBean.getDeviceColor()));
        dVar.T().setTitleText(configBackupBean.getNetworkName());
        dVar.T().setContentText(configBackupBean.getDeviceMac());
        dVar.T().getDetail().setText(f(context, configBackupBean.getBackupTime()));
    }

    @NonNull
    /* renamed from: j */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        d S = d.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f76320c = onClickListener;
    }
}
