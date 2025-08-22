package com.tplink.tpm5.component.more.wps.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPCountdownButton;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean;
import com.tplink.tpm5.component.network.device.view.x4;
import gk.mi;
import java.util.ArrayList;
import java.util.List;
import ld.b;
import sb.c;
import sb.d;

public class f extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<WPSInfoBean> f72115a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f72116b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f72117c;

    /* renamed from: d  reason: collision with root package name */
    private TPCountdownButton.a f72118d;

    /* renamed from: e  reason: collision with root package name */
    private c f72119e;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final mi I;

        public a(View view) {
            super(view);
            this.I = mi.a(view);
        }
    }

    public f(Context context, List<WPSInfoBean> list) {
        this.f72115a = new ArrayList(list);
        this.f72116b = context;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view, boolean z10) {
        TPCountdownButton.a aVar = this.f72118d;
        if (aVar != null) {
            aVar.a(view, z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(a aVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f72119e == null) {
            this.f72119e = new c();
        }
        if (!this.f72119e.b(d.b("com/tplink/tpm5/component/more/wps/adapter/WPSAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f72117c) != null) {
            onClickListener.onClick(aVar.I.f83744b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        View.OnClickListener onClickListener;
        if (this.f72119e == null) {
            this.f72119e = new c();
        }
        if (!this.f72119e.b(d.b("com/tplink/tpm5/component/more/wps/adapter/WPSAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (onClickListener = this.f72117c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: q */
    public String m(@NonNull a aVar) {
        String charSequence = aVar.I.getRoot().getTitle().getText().toString();
        if (aVar.I.getRoot().getLabel().getVisibility() == 0) {
            charSequence = g.s(charSequence, aVar.I.getRoot().getLabel().getText().toString());
        }
        if (aVar.I.getRoot().getContent().getVisibility() != 0) {
            return charSequence;
        }
        return g.s(charSequence, aVar.I.getRoot().getContent().getText().toString());
    }

    /* access modifiers changed from: private */
    @NonNull
    /* renamed from: r */
    public String n(@NonNull a aVar, WPSInfoBean wPSInfoBean) {
        if (wPSInfoBean != null) {
            if (wPSInfoBean.getStatus() == 1) {
                return this.f72116b.getString(R.string.ada_wps_countdown_hint, new Object[]{Integer.valueOf(aVar.I.f83744b.getCurrentProgress())});
            } else if (wPSInfoBean.getStatus() == 5 || wPSInfoBean.getStatus() == 4) {
                return this.f72116b.getString(R.string.common_disabled);
            }
        }
        return this.f72116b.getString(R.string.ada_wps_activate);
    }

    private void s(@NonNull a aVar, WPSInfoBean wPSInfoBean) {
        String str;
        String str2;
        Context context;
        int i10;
        if (wPSInfoBean != null && wPSInfoBean.isWanIPErrorWithISP()) {
            aVar.I.getRoot().setStartIcon(e.a.b(this.f72116b, x4.g(wPSInfoBean.getDeviceModel(), wPSInfoBean.getDeviceColor())));
        } else if (wPSInfoBean == null || !wPSInfoBean.isInetAvailable()) {
            if (wPSInfoBean != null) {
                str2 = wPSInfoBean.getDeviceModel();
                str = wPSInfoBean.getDeviceColor();
            } else {
                str2 = null;
                str = null;
            }
            aVar.I.getRoot().setStartIcon(e.a.b(this.f72116b, x4.g(str2, str)));
            if (wPSInfoBean == null || !wPSInfoBean.isGroupConnected()) {
                aVar.I.getRoot().setContentText((int) R.string.common_offline);
                return;
            }
        } else {
            aVar.I.getRoot().setStartIcon(e.a.b(this.f72116b, x4.f(wPSInfoBean.getDeviceModel(), wPSInfoBean.getDeviceColor())));
            if (wPSInfoBean.isInetBackupOnline()) {
                if (EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE == wPSInfoBean.getInternetErrorType()) {
                    context = this.f72116b;
                    i10 = R.string.common_3g_4g;
                } else {
                    context = this.f72116b;
                    i10 = R.string.common_4g_5g;
                }
                String string = context.getString(i10);
                TPTwoLineItemView b10 = aVar.I.getRoot();
                Context context2 = this.f72116b;
                b10.setContentText(context2.getString(R.string.common_brackets_placeholder_format, new Object[]{context2.getString(R.string.common_online), string}));
                return;
            }
            aVar.I.getRoot().setContentText((int) R.string.common_online);
            return;
        }
        aVar.I.getRoot().setContentText((int) R.string.deco_device_status_no_internet);
    }

    private void v(@NonNull a aVar, WPSInfoBean wPSInfoBean, int i10) {
        if (wPSInfoBean != null) {
            int status = wPSInfoBean.getStatus();
            if (status == 0) {
                td.a.d("STATUS_IDLE", Integer.valueOf(i10));
                aVar.I.f83744b.setEnabled(true);
            } else if (status != 1) {
                if (status == 2) {
                    aVar.I.f83744b.R();
                } else if (status == 3) {
                    aVar.I.f83744b.Z();
                } else if (status == 4 || status == 5) {
                    td.a.d("STATUS_DISABLE", Integer.valueOf(i10));
                    aVar.I.f83744b.setEnabled(false);
                }
            } else if (wPSInfoBean.getRemaingTime() > 0) {
                aVar.I.f83744b.setEnabled(true);
                aVar.I.f83744b.setCurrentProgress(wPSInfoBean.getRemaingTime());
            }
        }
    }

    public int getItemCount() {
        return this.f72115a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: o */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        if (i10 == getItemCount() - 1) {
            aVar.I.getRoot().getDivider().setVisibility(8);
        }
        aVar.I.getRoot().getEndIcon().setVisibility(4);
        WPSInfoBean wPSInfoBean = this.f72115a.get(i10);
        if (wPSInfoBean != null) {
            aVar.I.getRoot().getTitle().setText(wPSInfoBean.getDisplayName());
            aVar.I.f83744b.setMaxProgressNumber(wPSInfoBean.getMaxScanningTime());
        }
        if (wPSInfoBean == null || wPSInfoBean.getMeshDevice() == null || !b.l0(wPSInfoBean.getMeshDevice())) {
            aVar.I.getRoot().getLabel().setVisibility(8);
        } else {
            aVar.I.getRoot().setLabelText(this.f72116b.getString(R.string.common_main_deco));
        }
        s(aVar, wPSInfoBean);
        v(aVar, wPSInfoBean, i10);
        aVar.I.f83744b.setImportantForAccessibility(2);
        aVar.I.f83744b.setOnProgressCompleteListener(new a(this));
        aVar.I.f83744b.setTag(Integer.valueOf(i10));
        if (g.q(aVar.I.f83744b.getContext())) {
            aVar.I.getRoot().setOnClickListener(new b(this, aVar));
        } else {
            aVar.I.f83744b.setOnClickListener(new c(this));
        }
        g.g(aVar.I.getRoot()).r(new d(this, aVar)).h(new e(this, aVar, wPSInfoBean)).g();
    }

    @NonNull
    /* renamed from: p */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(mi.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void t(TPCountdownButton.a aVar) {
        this.f72118d = aVar;
    }

    public void u(View.OnClickListener onClickListener) {
        this.f72117c = onClickListener;
    }

    public void w(List<WPSInfoBean> list) {
        this.f72115a.clear();
        this.f72115a.addAll(list);
        notifyDataSetChanged();
    }
}
