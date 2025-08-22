package com.tplink.tpm5.component.more.wireless.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wireless.view.WirelessBandsActivity;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class l extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<EnumConnectionType> f70942a;

    /* renamed from: b  reason: collision with root package name */
    private final List<EnumConnectionType> f70943b;

    /* renamed from: c  reason: collision with root package name */
    private final String f70944c;

    /* renamed from: d  reason: collision with root package name */
    public a f70945d;

    /* renamed from: e  reason: collision with root package name */
    private c f70946e;

    public interface a {
        void a();

        void b();
    }

    public l(String str, List<EnumConnectionType> list, List<EnumConnectionType> list2) {
        ArrayList arrayList = new ArrayList();
        this.f70942a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f70943b = arrayList2;
        this.f70944c = str;
        if (list != null) {
            arrayList.clear();
            arrayList.addAll(list);
        }
        if (list2 != null) {
            arrayList2.clear();
            arrayList2.addAll(list2);
        }
    }

    private String g(Context context, EnumConnectionType enumConnectionType) {
        int i10;
        if (enumConnectionType == EnumConnectionType.BAND2_4) {
            i10 = R.string.wireless_band_2_4;
        } else if (enumConnectionType == EnumConnectionType.BAND5_1) {
            return context.getString(this.f70942a.contains(EnumConnectionType.BAND5_2) ? R.string.wireless_band_5_1 : R.string.wireless_band_5);
        } else if (enumConnectionType == EnumConnectionType.BAND5_2) {
            i10 = R.string.wireless_band_5_2;
        } else if (enumConnectionType == EnumConnectionType.BAND6) {
            return context.getString(this.f70942a.contains(EnumConnectionType.BAND6_2) ? R.string.wireless_band_6_1 : R.string.wireless_band_6);
        } else if (enumConnectionType != EnumConnectionType.BAND6_2) {
            return null;
        } else {
            i10 = R.string.wireless_band_6_2;
        }
        return context.getString(i10);
    }

    private void i(EnumConnectionType enumConnectionType) {
        if (!this.f70943b.contains(enumConnectionType)) {
            this.f70943b.add(enumConnectionType);
        } else if (this.f70943b.size() == 1) {
            a aVar = this.f70945d;
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        } else {
            if (this.f70943b.size() == 2 && WirelessBandsActivity.W.equals(this.f70944c)) {
                EnumConnectionType enumConnectionType2 = EnumConnectionType.BAND5_2;
                if (!enumConnectionType2.equals(enumConnectionType) && this.f70943b.contains(enumConnectionType2)) {
                    a aVar2 = this.f70945d;
                    if (aVar2 != null) {
                        aVar2.b();
                        return;
                    }
                    return;
                }
            }
            this.f70943b.remove(enumConnectionType);
        }
        notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f70946e == null) {
            this.f70946e = new c();
        }
        if (!this.f70946e.b(d.b("com/tplink/tpm5/component/more/wireless/adapter/WirelessBandsSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            i((EnumConnectionType) view.getTag());
        }
    }

    public int getItemCount() {
        return this.f70942a.size();
    }

    public List<EnumConnectionType> h() {
        return this.f70943b;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        EnumConnectionType enumConnectionType = this.f70942a.get(i10);
        eVar.T().setTag(enumConnectionType);
        eVar.T().setTitleText(g(eVar.T().getContext(), enumConnectionType));
        eVar.T().setActionChecked(this.f70943b.contains(enumConnectionType));
        eVar.T().K(i10 != getItemCount() - 1);
        if ((enumConnectionType != EnumConnectionType.BAND2_4 || !WirelessBandsActivity.P.equals(this.f70944c)) && ((enumConnectionType != EnumConnectionType.BAND6 || !WirelessBandsActivity.Q.equals(this.f70944c)) && (enumConnectionType != EnumConnectionType.BAND6_2 || !WirelessBandsActivity.S.equals(this.f70944c)))) {
            eVar.T().setEnabled(true);
            eVar.T().getActionCheckbox().setEnabled(true);
            eVar.T().getTitle().setEnabled(true);
        } else {
            eVar.T().setEnabled(false);
            eVar.T().getActionCheckbox().setEnabled(false);
            eVar.T().getTitle().setEnabled(false);
        }
        eVar.T().setOnClickListener(new j(this));
        g.g(eVar.T()).r(new k(eVar));
    }

    @NonNull
    /* renamed from: m */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(2);
        S.T().getActionCheckbox().setClickable(false);
        return S;
    }

    public void n(a aVar) {
        this.f70945d = aVar;
    }
}
