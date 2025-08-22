package com.tplink.tpm5.component.more.ipreservation.adapter;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.me;
import java.util.List;
import kotlin.d1;
import sb.c;

public class i extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: j  reason: collision with root package name */
    public static final int f63419j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static final int f63420k = 1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f63421l = 2;

    /* renamed from: m  reason: collision with root package name */
    public static final int f63422m = 3;

    /* renamed from: a  reason: collision with root package name */
    private final Context f63423a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IpReservationItem> f63424b;

    /* renamed from: c  reason: collision with root package name */
    private final SparseBooleanArray f63425c = new SparseBooleanArray();

    /* renamed from: d  reason: collision with root package name */
    private final int f63426d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f63427e = true;

    /* renamed from: f  reason: collision with root package name */
    private b f63428f;

    /* renamed from: g  reason: collision with root package name */
    private View.OnLongClickListener f63429g;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f63430h;

    /* renamed from: i  reason: collision with root package name */
    private c f63431i;

    static class a extends RecyclerView.a0 {
        me I;

        public a(@NonNull me meVar) {
            super(meVar.getRoot());
            this.I = meVar;
        }
    }

    public interface b {
        void a(View view);

        void b(View view);
    }

    public i(Context context, List<IpReservationItem> list, int i10) {
        this.f63423a = context;
        this.f63424b = list;
        this.f63426d = i10;
    }

    private void m(d dVar, int i10) {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar2;
        IpReservationItem ipReservationItem = this.f63424b.get(i10);
        dVar.T().K(i10 < this.f63424b.size() - 1 && getItemViewType(i10 + 1) != 3);
        dVar.T().setActionMode(0);
        dVar.T().getStartIcon().setVisibility(0);
        ClientSampleModel k10 = ipReservationItem.k();
        ExtensionsKt.h0(k10, ipReservationItem.v() ? com.tplink.tpm5.util.extensions.b.q(ipReservationItem.p()) : com.tplink.tpm5.util.extensions.b.r(ipReservationItem.p()), dVar.T());
        if (k10 == null || !k10.X() || !ExtensionsKt.C(this.f63423a, ipReservationItem.u(), ipReservationItem.t())) {
            dVar.T().setLabelText((String) null);
        } else {
            dVar.T().setLabelText((int) R.string.common_me);
        }
        if (getItemViewType(i10) != 2) {
            if (ipReservationItem.m() == null) {
                dVar.T().getTitle().setText(R.string.client_type_other);
            } else {
                dVar.T().getTitle().setText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(ipReservationItem.m(), ipReservationItem.p()), dVar.T().getContext()));
            }
            dVar.T().getContent().setText(dVar.T().getContext().getString(R.string.device_detail_ip_format, new Object[]{ipReservationItem.t()}));
            dVar.T().getDetail().setText(dVar.T().getContext().getString(R.string.message_new_device_content_mac, new Object[]{ipReservationItem.s()}));
            dVar.T().getDetail().setVisibility(0);
            dVar2 = g.g(dVar.T());
            aVar = new d(this, dVar, ipReservationItem);
        } else {
            dVar.T().getTitle().setText(ipReservationItem.s());
            dVar.T().getContent().setText(ipReservationItem.t());
            dVar.T().getDetail().setVisibility(8);
            dVar2 = g.g(dVar.T());
            aVar = new e(this, dVar, ipReservationItem);
        }
        dVar2.r(aVar);
        x(dVar, i10);
        dVar.T().setTag(ipReservationItem);
        dVar.T().setOnClickListener(new f(this, i10));
        g.g(dVar.T()).q(R.string.common_delete, this.f63423a.getString(R.string.common_delete), new g(this, dVar));
        dVar.T().setOnLongClickListener(new h(this));
    }

    private void n(a aVar, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aVar.I.f83708b.getLayoutParams();
        marginLayoutParams.setMargins(0, this.f63423a.getResources().getDimensionPixelOffset(i10 == 0 ? R.dimen.tpds_card_view_tip_spacing : R.dimen.tpds_card_view_tip_spacing_width), 0, this.f63423a.getResources().getDimensionPixelOffset(R.dimen.tpds_card_view_spacing));
        aVar.I.f83708b.setLayoutParams(marginLayoutParams);
        g.g(aVar.I.getRoot()).t();
    }

    private void o(@NonNull d dVar, int i10) {
        IpReservationItem ipReservationItem = this.f63424b.get(i10);
        ClientSampleModel k10 = ipReservationItem.k();
        boolean z10 = true;
        dVar.T().K(i10 != this.f63424b.size() - 1);
        dVar.T().setActionMode(2);
        dVar.T().getStartIcon().setVisibility(0);
        ExtensionsKt.h0(k10, (k10 == null || !k10.X()) ? com.tplink.tpm5.util.extensions.b.r(ipReservationItem.p()) : com.tplink.tpm5.util.extensions.b.q(ipReservationItem.p()), dVar.T());
        if (k10 == null || !k10.X() || !ExtensionsKt.C(this.f63423a, ipReservationItem.u(), ipReservationItem.t())) {
            dVar.T().setLabelText((String) null);
        } else {
            dVar.T().setLabelText((int) R.string.common_me);
        }
        if (ipReservationItem.m() == null) {
            dVar.T().getTitle().setText(R.string.client_type_other);
        } else {
            dVar.T().getTitle().setText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(ipReservationItem.m(), ipReservationItem.p()), dVar.T().getContext()));
        }
        dVar.T().getContent().setText(dVar.T().getContext().getString(R.string.device_detail_ip_format, new Object[]{ipReservationItem.t()}));
        dVar.T().getDetail().setText(dVar.T().getContext().getString(R.string.message_new_device_content_mac, new Object[]{ipReservationItem.s()}));
        dVar.T().getDetail().setVisibility(0);
        dVar.T().setTag(ipReservationItem);
        dVar.T().setOnClickListener(new a(this));
        dVar.T().setOnLongClickListener((View.OnLongClickListener) null);
        dVar.T().getActionCheckbox().setTag(Integer.valueOf(i10));
        dVar.T().getActionCheckbox().setOnUserCheckedChangeListener((com.tplink.design.extentions.b) null);
        dVar.T().getActionCheckbox().setClickable(false);
        dVar.T().getActionCheckbox().setOnUserCheckedChangeListener(new b(this));
        boolean z11 = this.f63425c.get(i10, false);
        dVar.T().getActionCheckbox().setChecked(z11);
        TPThreeLineItemView T = dVar.T();
        if (!this.f63427e && !z11) {
            z10 = false;
        }
        T.setEnabled(z10);
        g.g(dVar.T()).r(new c(this, dVar, ipReservationItem));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p(d dVar, IpReservationItem ipReservationItem) {
        return g.s(dVar.T().getTitle().getText().toString(), dVar.T().getLabel().getText().toString(), this.f63423a.getString(R.string.advanced_ip) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ipReservationItem.t(), this.f63423a.getString(R.string.mp_qos_dpi_mac_address, new Object[]{ipReservationItem.s().replace("-", "")}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q(d dVar, IpReservationItem ipReservationItem) {
        Context context = this.f63423a;
        Object[] objArr = {ipReservationItem.s().replace("-", "")};
        return g.s(dVar.T().getLabel().getText().toString(), context.getString(R.string.mp_qos_dpi_mac_address, objArr), this.f63423a.getString(R.string.advanced_ip) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ipReservationItem.t());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(int i10, View view) {
        b bVar;
        b bVar2;
        if (this.f63431i == null) {
            this.f63431i = new c();
        }
        if (this.f63431i.b(sb.d.b("com/tplink/tpm5/component/more/ipreservation/adapter/IpReservationRecyclerAdapter", "lambda$handleItemViewHolder$5", new Object[]{view})) || !this.f63427e) {
            return;
        }
        if (getItemViewType(i10) == 0 && (bVar2 = this.f63428f) != null) {
            bVar2.b(view);
        } else if (getItemViewType(i10) == 2 && (bVar = this.f63428f) != null) {
            bVar.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 s(d dVar) {
        View.OnClickListener onClickListener = this.f63430h;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(dVar.T());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean t(View view) {
        View.OnLongClickListener onLongClickListener = this.f63429g;
        if (onLongClickListener != null) {
            return onLongClickListener.onLongClick(view);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(View view) {
        if (this.f63431i == null) {
            this.f63431i = new c();
        }
        if (!this.f63431i.b(sb.d.b("com/tplink/tpm5/component/more/ipreservation/adapter/IpReservationRecyclerAdapter", "lambda$handleUncheckedViewHolder$0", new Object[]{view}))) {
            if (this.f63427e || ((TPThreeLineItemView) view).getActionCheckbox().isChecked()) {
                ((TPThreeLineItemView) view).getActionCheckbox().toggle();
                b bVar = this.f63428f;
                if (bVar != null) {
                    bVar.b(view);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(CompoundButton compoundButton, boolean z10, boolean z11) {
        int intValue = ((Integer) compoundButton.getTag()).intValue();
        if (z10) {
            this.f63425c.put(intValue, true);
        } else {
            this.f63425c.delete(intValue);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w(d dVar, IpReservationItem ipReservationItem) {
        return g.s(dVar.T().getTitle().getText().toString(), dVar.T().getLabel().getText().toString(), this.f63423a.getString(R.string.advanced_ip) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ipReservationItem.t(), this.f63423a.getString(R.string.mp_qos_dpi_mac_address, new Object[]{ipReservationItem.s().replace("-", "")}));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r7 == (getItemCount() - 1)) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        if (getItemViewType(r7 + 1) != 3) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void x(com.tplink.design.list.d r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.getItemViewType(r7)
            r1 = 3
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x001e
            if (r7 != 0) goto L_0x000d
            r0 = r3
            goto L_0x000e
        L_0x000d:
            r0 = r2
        L_0x000e:
            int r4 = r5.getItemCount()
            int r4 = r4 - r3
            if (r7 == r4) goto L_0x001c
            int r7 = r7 + r3
            int r7 = r5.getItemViewType(r7)
            if (r7 != r1) goto L_0x0031
        L_0x001c:
            r2 = r3
            goto L_0x0031
        L_0x001e:
            int r0 = r7 + -1
            int r0 = r5.getItemViewType(r0)
            if (r0 != r1) goto L_0x0028
            r0 = r3
            goto L_0x0029
        L_0x0028:
            r0 = r2
        L_0x0029:
            int r1 = r5.getItemCount()
            int r1 = r1 - r3
            if (r7 != r1) goto L_0x0031
            goto L_0x001c
        L_0x0031:
            if (r0 == 0) goto L_0x003d
            if (r2 == 0) goto L_0x003d
            com.tplink.design.list.TPThreeLineItemView r6 = r6.T()
            r7 = 2131232861(0x7f08085d, float:1.8081843E38)
            goto L_0x0046
        L_0x003d:
            com.tplink.design.list.TPThreeLineItemView r6 = r6.T()
            if (r0 == 0) goto L_0x004a
            r7 = 2131232864(0x7f080860, float:1.808185E38)
        L_0x0046:
            r6.setBackgroundResource(r7)
            goto L_0x0054
        L_0x004a:
            if (r2 == 0) goto L_0x0050
            r7 = 2131232862(0x7f08085e, float:1.8081845E38)
            goto L_0x0046
        L_0x0050:
            r7 = 2131232863(0x7f08085f, float:1.8081847E38)
            goto L_0x0046
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ipreservation.adapter.i.x(com.tplink.design.list.d, int):void");
    }

    public void A(View.OnLongClickListener onLongClickListener) {
        this.f63429g = onLongClickListener;
    }

    public void B(boolean z10) {
        if (this.f63427e != z10) {
            this.f63427e = z10;
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        List<IpReservationItem> list = this.f63424b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        if (this.f63426d == 1) {
            return 1;
        }
        IpReservationItem ipReservationItem = this.f63424b.get(i10);
        if (ipReservationItem.m() != null) {
            return 0;
        }
        return ipReservationItem.t() != null ? 2 : 3;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (this.f63426d == 1) {
            o((d) a0Var, i10);
        } else if (getItemViewType(i10) == 3) {
            n((a) a0Var, i10);
        } else {
            m((d) a0Var, i10);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 3 ? d.S(viewGroup) : new a(me.d(LayoutInflater.from(this.f63423a), viewGroup, false));
    }

    public void y(b bVar) {
        this.f63428f = bVar;
    }

    public void z(View.OnClickListener onClickListener) {
        this.f63430h = onClickListener;
    }
}
