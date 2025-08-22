package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import g8.o0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import pb.b;
import sb.c;
import sb.d;

public class v3 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private List<ProfileUpdateBean> f36063a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<com.tplink.apps.data.parentalcontrols.athome.model.a, List<ClientSampleModel>> f36064b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, List<ClientSampleModel>> f36065c;

    /* renamed from: d  reason: collision with root package name */
    private String f36066d = null;

    /* renamed from: e  reason: collision with root package name */
    private a f36067e;

    /* renamed from: f  reason: collision with root package name */
    private final int f36068f;

    /* renamed from: g  reason: collision with root package name */
    private c f36069g;

    public interface a {
        void a(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, List<ClientSampleModel> list);

        void b(com.tplink.apps.data.parentalcontrols.athome.model.a aVar);
    }

    static class b extends RecyclerView.a0 {
        o0 I;

        public b(o0 o0Var) {
            super(o0Var.getRoot());
            this.I = o0Var;
        }
    }

    public v3(List<ProfileUpdateBean> list, Map<com.tplink.apps.data.parentalcontrols.athome.model.a, List<ClientSampleModel>> map, int i10) {
        this.f36063a = list;
        this.f36064b = map;
        this.f36065c = l();
        this.f36068f = i10;
    }

    private void A(b bVar, ProfileUpdateBean profileUpdateBean) {
        bVar.I.f47474g.setTag(profileUpdateBean);
        bVar.I.f47469b.setVisibility(8);
        bVar.I.f47471d.setVisibility(8);
        boolean z10 = false;
        bVar.I.f47475h.setVisibility(0);
        bVar.I.f47474g.setOnClickListener(new r3(this, bVar));
        if (TextUtils.isEmpty(this.f36066d)) {
            List list = this.f36065c.get(profileUpdateBean.getOwnerId());
            if (list != null && !list.isEmpty()) {
                z10 = true;
            }
        } else if (this.f36066d.equals(profileUpdateBean.getOwnerId())) {
            bVar.I.f47474g.setInProgress(true);
            bVar.I.f47474g.setEnabled(z10);
            bVar.I.f47474g.setClickable(z10);
        }
        bVar.I.f47474g.O();
        bVar.I.f47474g.setEnabled(z10);
        bVar.I.f47474g.setClickable(z10);
    }

    private void B(b bVar, ProfileUpdateBean profileUpdateBean) {
        bVar.I.f47469b.setTag(profileUpdateBean);
        bVar.I.f47469b.setVisibility(0);
        bVar.I.f47471d.setVisibility(8);
        bVar.I.f47475h.setVisibility(8);
        t(bVar.I.f47472e.getContext(), bVar.I.f47472e, profileUpdateBean.getAvatar());
        bVar.I.f47473f.setText(profileUpdateBean.getProfileName());
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0087 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void C(com.tplink.apps.data.parentalcontrols.athome.model.a r8, com.tplink.apps.data.client.model.ClientSampleModel r9) {
        /*
            r7 = this;
            java.lang.String r0 = r8.g0()
            java.util.Map<java.lang.String, java.util.List<com.tplink.apps.data.client.model.ClientSampleModel>> r1 = r7.f36065c
            java.lang.Object r1 = r1.get(r0)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L_0x0013
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0013:
            java.util.List r2 = r8.P()
            r3 = 0
            if (r2 != 0) goto L_0x001c
            r2 = r3
            goto L_0x0024
        L_0x001c:
            java.util.List r2 = r8.P()
            int r2 = r2.size()
        L_0x0024:
            int r4 = r1.size()
            boolean r5 = r7.i(r1, r9)
            r6 = 1
            if (r5 == 0) goto L_0x003a
            r1.remove(r9)
            int r8 = r1.size()
            if (r8 != 0) goto L_0x0048
            r8 = r6
            goto L_0x0056
        L_0x003a:
            int r2 = r2 + r4
            int r2 = r2 + r6
            int r4 = r7.f36068f
            if (r2 <= r4) goto L_0x0042
            r2 = r6
            goto L_0x0043
        L_0x0042:
            r2 = r3
        L_0x0043:
            if (r2 == 0) goto L_0x004a
            r7.k(r8, r9)
        L_0x0048:
            r8 = r3
            goto L_0x0056
        L_0x004a:
            int r8 = r1.size()
            if (r8 != 0) goto L_0x0052
            r8 = r6
            goto L_0x0053
        L_0x0052:
            r8 = r3
        L_0x0053:
            r1.add(r9)
        L_0x0056:
            r9 = r3
        L_0x0057:
            java.util.List<com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean> r2 = r7.f36063a
            int r2 = r2.size()
            r4 = -1
            if (r3 >= r2) goto L_0x0087
            java.util.List<com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean> r2 = r7.f36063a
            java.lang.Object r2 = r2.get(r3)
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean r2 = (com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean) r2
            java.lang.String r5 = r2.getOwnerId()
            boolean r5 = java.util.Objects.equals(r5, r0)
            if (r5 == 0) goto L_0x007a
            int r5 = r2.getDataType()
            if (r5 != r6) goto L_0x007a
            r9 = r6
            goto L_0x0084
        L_0x007a:
            if (r9 == 0) goto L_0x0084
            int r2 = r2.getDataType()
            r5 = 2
            if (r2 != r5) goto L_0x0084
            goto L_0x0088
        L_0x0084:
            int r3 = r3 + 1
            goto L_0x0057
        L_0x0087:
            r3 = r4
        L_0x0088:
            java.util.Map<java.lang.String, java.util.List<com.tplink.apps.data.client.model.ClientSampleModel>> r9 = r7.f36065c
            r9.put(r0, r1)
            if (r3 == r4) goto L_0x0094
            if (r8 == 0) goto L_0x0094
            r7.notifyItemChanged(r3)
        L_0x0094:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.adapter.v3.C(com.tplink.apps.data.parentalcontrols.athome.model.a, com.tplink.apps.data.client.model.ClientSampleModel):void");
    }

    private List<ClientSampleModel> D(List<ClientSampleModel> list, List<ClientSampleModel> list2) {
        ArrayList arrayList = new ArrayList();
        for (ClientSampleModel next : list) {
            if (i(list2, next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private boolean i(List<ClientSampleModel> list, ClientSampleModel clientSampleModel) {
        for (ClientSampleModel T : list) {
            if (Objects.equals(T.T(), clientSampleModel.T())) {
                return true;
            }
        }
        return false;
    }

    private List<ClientSampleModel> j(String str) {
        for (Map.Entry next : this.f36064b.entrySet()) {
            if (Objects.equals(str, ((com.tplink.apps.data.parentalcontrols.athome.model.a) next.getKey()).g0())) {
                return new ArrayList((Collection) next.getValue());
            }
        }
        return new ArrayList();
    }

    private void k(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, ClientSampleModel clientSampleModel) {
        a aVar2 = this.f36067e;
        if (aVar2 != null) {
            aVar2.b(aVar);
        }
        int i10 = 0;
        while (i10 < this.f36063a.size()) {
            ProfileUpdateBean profileUpdateBean = this.f36063a.get(i10);
            if (profileUpdateBean.getDataType() != 1 || profileUpdateBean.getClient() == null || !Objects.equals(profileUpdateBean.getOwnerId(), aVar.g0()) || !Objects.equals(profileUpdateBean.getClient().T(), clientSampleModel.T())) {
                i10++;
            } else {
                notifyItemChanged(i10);
                return;
            }
        }
    }

    private Map<String, List<ClientSampleModel>> l() {
        if (this.f36065c == null) {
            this.f36065c = new HashMap();
        }
        this.f36065c.clear();
        for (Map.Entry next : this.f36064b.entrySet()) {
            this.f36065c.put(((com.tplink.apps.data.parentalcontrols.athome.model.a) next.getKey()).g0(), new ArrayList((Collection) next.getValue()));
        }
        return this.f36065c;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m(b bVar, CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            compoundButton.toggle();
            bVar.I.f47470c.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar, View view) {
        if (this.f36069g == null) {
            this.f36069g = new c();
        }
        if (!this.f36069g.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ProfileUpdateAdapter", "lambda$updateClientClickEvent$2", new Object[]{view}))) {
            bVar.I.f47470c.getActionCheckbox().toggle();
            ProfileUpdateBean profileUpdateBean = (ProfileUpdateBean) view.getTag();
            ClientSampleModel client = profileUpdateBean.getClient();
            com.tplink.apps.data.parentalcontrols.athome.model.a ownerBean = profileUpdateBean.getOwnerBean();
            if (client != null && ownerBean != null) {
                C(ownerBean, client);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(b bVar, View view) {
        if (this.f36069g == null) {
            this.f36069g = new c();
        }
        int i10 = 0;
        if (!this.f36069g.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ProfileUpdateAdapter", "lambda$updateProfileActionView$3", new Object[]{view})) && this.f36067e != null) {
            bVar.I.f47474g.setInProgress(true);
            com.tplink.apps.data.parentalcontrols.athome.model.a ownerBean = ((ProfileUpdateBean) view.getTag()).getOwnerBean();
            if (ownerBean == null) {
                bVar.I.f47474g.O();
                return;
            }
            List list = this.f36065c.get(ownerBean.g0());
            if (list == null || list.isEmpty()) {
                bVar.I.f47474g.O();
                return;
            }
            if (ownerBean.P() != null) {
                i10 = ownerBean.P().size();
            }
            if (i10 + list.size() > this.f36068f) {
                bVar.I.f47474g.O();
                this.f36067e.b(ownerBean);
                return;
            }
            this.f36066d = ownerBean.g0();
            notifyDataSetChanged();
            this.f36067e.a(ownerBean, list);
        }
    }

    private void t(Context context, ImageView imageView, g.a aVar) {
        k<Drawable> K;
        if (aVar != null) {
            if (!TextUtils.isEmpty(aVar.b())) {
                K = com.bumptech.glide.c.E(context).l(f7.a.e(aVar.b()));
            } else if (!TextUtils.isEmpty(aVar.c())) {
                K = com.bumptech.glide.c.E(context).f(new File(aVar.c()));
            } else if (!TextUtils.isEmpty(aVar.a())) {
                K = com.bumptech.glide.c.E(context).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(aVar.a())));
            }
            int i10 = c.g.ic_avatar_default;
            ((k) ((k) ((k) ((k) K.B0(i10)).z(i10)).z0(com.tplink.libtputility.platform.a.b(context, 48.0f))).k()).u1(imageView);
        }
        K = com.bumptech.glide.c.E(context).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default")));
        int i102 = c.g.ic_avatar_default;
        ((k) ((k) ((k) ((k) K.B0(i102)).z(i102)).z0(com.tplink.libtputility.platform.a.b(context, 48.0f))).k()).u1(imageView);
    }

    private void v(b bVar, ClientSampleModel clientSampleModel, List<ClientSampleModel> list) {
        boolean isEmpty = TextUtils.isEmpty(this.f36066d);
        bVar.I.f47471d.setEnabled(isEmpty);
        bVar.I.f47471d.setClickable(isEmpty);
        bVar.I.f47470c.setEnabled(isEmpty);
        bVar.I.f47470c.getActionCheckbox().setEnabled(isEmpty);
        int indexOf = list.indexOf(clientSampleModel);
        boolean z10 = true;
        int i10 = (indexOf == 0 && indexOf == list.size() - 1) ? c.f.mp_shape_card_background_both_corner : indexOf == 0 ? c.f.mp_shape_card_background_top_corner : indexOf == list.size() - 1 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner;
        Context context = bVar.f13134a.getContext();
        Drawable b10 = e.a.b(context, i10);
        if (b10 != null) {
            b10.setColorFilter(context.getResources().getColor(b.e.tpds_color_card_sheet_background), PorterDuff.Mode.SRC_IN);
            bVar.I.f47470c.setBackground(b10);
        }
        TPTwoLineItemView tPTwoLineItemView = bVar.I.f47470c;
        if (indexOf == list.size() - 1) {
            z10 = false;
        }
        tPTwoLineItemView.K(z10);
    }

    private void w(b bVar) {
        bVar.I.f47470c.getActionCheckbox().setOnUserCheckedChangeListener(new t3(bVar));
        bVar.I.f47470c.setOnClickListener(new u3(this, bVar));
    }

    private void x(b bVar, ClientSampleModel clientSampleModel, com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        List list;
        Map<String, List<ClientSampleModel>> map = this.f36065c;
        if (map == null || map.isEmpty() || this.f36065c.get(aVar.g0()) == null || (list = this.f36065c.get(aVar.g0())) == null || list.isEmpty()) {
            bVar.I.f47470c.getActionCheckbox().setChecked(false);
        } else {
            bVar.I.f47470c.getActionCheckbox().setChecked(i(list, clientSampleModel));
        }
    }

    private void y(b bVar, ProfileUpdateBean profileUpdateBean) {
        bVar.I.f47470c.setTag(profileUpdateBean);
        bVar.I.f47469b.setVisibility(8);
        bVar.I.f47471d.setVisibility(0);
        bVar.I.f47475h.setVisibility(8);
        if (profileUpdateBean.getClient() != null && profileUpdateBean.getClients() != null && !profileUpdateBean.getClients().isEmpty()) {
            bVar.I.f47470c.setTitleText(profileUpdateBean.getClient().V());
            bVar.I.f47470c.setContentText(profileUpdateBean.getClient().T());
            ClientSampleModel client = profileUpdateBean.getClient();
            com.tplink.apps.data.parentalcontrols.athome.model.a ownerBean = profileUpdateBean.getOwnerBean();
            List<ClientSampleModel> clients = profileUpdateBean.getClients();
            x(bVar, client, ownerBean);
            v(bVar, client, clients);
            w(bVar);
            com.tplink.design.util.accessibility.g.g(bVar.I.f47470c).r(new s3(bVar));
        }
    }

    public int getItemCount() {
        List<ProfileUpdateBean> list = this.f36063a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: q */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        ProfileUpdateBean profileUpdateBean = this.f36063a.get(i10);
        if (profileUpdateBean.getDataType() == 0) {
            B(bVar, profileUpdateBean);
        } else if (profileUpdateBean.getDataType() == 1) {
            y(bVar, profileUpdateBean);
        } else {
            A(bVar, profileUpdateBean);
        }
    }

    @NonNull
    /* renamed from: r */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(o0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void s() {
        this.f36066d = null;
        notifyDataSetChanged();
    }

    public void u(a aVar) {
        this.f36067e = aVar;
    }

    public void z(List<ProfileUpdateBean> list) {
        if (this.f36063a == null) {
            this.f36063a = new ArrayList();
        }
        this.f36063a.clear();
        this.f36063a.addAll(list);
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f36065c.entrySet()) {
            String str = (String) next.getKey();
            List list2 = (List) next.getValue();
            List<ClientSampleModel> j10 = j(str);
            if (!j10.isEmpty()) {
                hashMap.put(str, D(list2, j10));
            }
        }
        this.f36065c.clear();
        this.f36065c.putAll(hashMap);
        notifyDataSetChanged();
    }
}
