package com.tplink.tpm5.component.more.hybridmesh.adapter;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.shape.n;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean;
import gk.qi;
import java.util.Collections;
import java.util.List;

public class a extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private List<HybridMeshSettingItemBean> f63092a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f63093b;

    /* renamed from: c  reason: collision with root package name */
    private n f63094c;

    /* renamed from: d  reason: collision with root package name */
    private n f63095d;

    /* renamed from: e  reason: collision with root package name */
    private n f63096e;

    /* renamed from: f  reason: collision with root package name */
    private n f63097f;

    /* renamed from: com.tplink.tpm5.component.more.hybridmesh.adapter.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0479a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63098a;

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
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature[] r0 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f63098a = r0
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.OFFLINE_DETECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63098a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.BACKUP_DECO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f63098a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.INTERNET     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f63098a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.DATA_SETTING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f63098a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.SMS     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f63098a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.PIN_MANAGEMENT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f63098a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.EXTERNAL_ANTENNAS     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.hybridmesh.adapter.a.C0479a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        qi I;

        public b(qi qiVar) {
            super(qiVar.getRoot());
            this.I = qiVar;
        }
    }

    public a(List<HybridMeshSettingItemBean> list) {
        this.f63092a = list;
    }

    private int e(HybridMeshSettingItemBean.SettingFeature settingFeature) {
        switch (C0479a.f63098a[settingFeature.ordinal()]) {
            case 1:
                return R.string.advanced_offline_detection;
            case 2:
                return R.string.hybrid_mesh_back_up_deco;
            case 3:
                return R.string.common_internet;
            case 4:
                return R.string.advanced_data_setting_title;
            case 5:
                return R.string.m6_setting_sms_title;
            case 6:
                return R.string.advanced_pin_management_title;
            case 7:
                return R.string.advanced_notify_external_antennas_title;
            default:
                return -1;
        }
    }

    private n i(Resources resources) {
        if (this.f63096e == null) {
            this.f63096e = n.a().u(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).z(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).m();
        }
        return this.f63096e;
    }

    private n j() {
        if (this.f63097f == null) {
            this.f63097f = n.a().m();
        }
        return this.f63097f;
    }

    /* renamed from: f */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        TPConstraintCardView tPConstraintCardView;
        n nVar;
        HybridMeshSettingItemBean hybridMeshSettingItemBean = this.f63092a.get(i10);
        RecyclerView.m mVar = (RecyclerView.m) bVar.I.f84751b.getLayoutParams();
        if (i10 >= getItemCount() - 1 || hybridMeshSettingItemBean.c() != this.f63092a.get(i10 + 1).c()) {
            mVar.bottomMargin = bVar.f13134a.getResources().getDimensionPixelSize(R.dimen.tpds_card_view_spacing);
            bVar.I.f84752c.K(false);
            if (i10 == 0) {
                mVar.topMargin = bVar.f13134a.getResources().getDimensionPixelSize(R.dimen.tpds_card_view_spacing);
            } else {
                int i11 = i10 - 1;
                if (i11 < 0 || hybridMeshSettingItemBean.c() == this.f63092a.get(i11).c()) {
                    tPConstraintCardView = bVar.I.f84751b;
                    nVar = i(bVar.f13134a.getResources());
                }
            }
            tPConstraintCardView = bVar.I.f84751b;
            nVar = h(bVar.f13134a.getResources());
        } else {
            mVar.bottomMargin = 0;
            bVar.I.f84752c.K(true);
            if (i10 == 0) {
                mVar.topMargin = bVar.f13134a.getResources().getDimensionPixelSize(R.dimen.tpds_card_view_spacing);
            } else {
                int i12 = i10 - 1;
                if (i12 < 0 || hybridMeshSettingItemBean.c() == this.f63092a.get(i12).c()) {
                    tPConstraintCardView = bVar.I.f84751b;
                    nVar = j();
                }
            }
            tPConstraintCardView = bVar.I.f84751b;
            nVar = k(bVar.f13134a.getResources());
        }
        tPConstraintCardView.setShapeAppearanceModel(nVar);
        bVar.f13134a.setLayoutParams(mVar);
        bVar.I.f84751b.setTag(hybridMeshSettingItemBean.g());
        bVar.I.f84751b.setOnClickListener(this.f63093b);
        bVar.I.f84752c.setTitleText(e(hybridMeshSettingItemBean.g()));
        bVar.I.f84752c.setContentText(TextUtils.isEmpty(hybridMeshSettingItemBean.e()) ? null : hybridMeshSettingItemBean.e());
    }

    @NonNull
    /* renamed from: g */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(qi.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        List<HybridMeshSettingItemBean> list = this.f63092a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public n h(Resources resources) {
        if (this.f63094c == null) {
            this.f63094c = n.a().q(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).m();
        }
        return this.f63094c;
    }

    public n k(Resources resources) {
        if (this.f63095d == null) {
            this.f63095d = n.a().H(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).M(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).m();
        }
        return this.f63095d;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f63093b = onClickListener;
    }

    public void m(List<HybridMeshSettingItemBean> list) {
        this.f63092a.clear();
        if (list != null) {
            this.f63092a.addAll(list);
            Collections.sort(this.f63092a);
        }
        notifyDataSetChanged();
    }
}
