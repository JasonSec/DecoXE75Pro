package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.d;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;
import java.util.Map;

public class l1 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f72310a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, Integer> f72311b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f72312c = true;

    /* renamed from: d  reason: collision with root package name */
    private int f72313d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f72314e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f72315f;

    public l1(List<Integer> list, Map<Integer, Integer> map) {
        this.f72310a = list;
        this.f72311b = map;
    }

    @Nullable
    private String i(Context context, int i10) {
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        Object[] objArr = new Object[1];
        if (i10 >= 1000) {
            objArr[0] = String.valueOf(i10 / 1000);
            return context.getString(R.string.common_unit_mbps, objArr);
        }
        objArr[0] = String.valueOf(i10);
        return context.getString(R.string.common_unit_kbps, objArr);
    }

    @Nullable
    private String j(Context context, Integer num) {
        Integer num2;
        Map<Integer, Integer> map = this.f72311b;
        if (map == null || (num2 = map.get(num)) == null) {
            return null;
        }
        return context.getString(num2.intValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l(TPTwoLineItemView tPTwoLineItemView, Context context, int i10, int i11) {
        String t10 = q7.t(context, tPTwoLineItemView.getTitle().getText().toString());
        String string = context.getString(R.string.client_speed_limit_content_hd);
        String charSequence = tPTwoLineItemView.getContent().getText().toString();
        if (i10 == getItemCount() - 1 && i11 != Integer.MIN_VALUE) {
            charSequence = q7.t(context, charSequence);
        }
        if (!TextUtils.isEmpty(charSequence) && charSequence.contains(string)) {
            charSequence = charSequence.replace(string, context.getString(R.string.client_speed_limit_content_hd_full_name));
        }
        return g.s(t10, charSequence);
    }

    public int f() {
        List<Integer> list = this.f72310a;
        return list.get(list.size() - 1).intValue();
    }

    public int g() {
        return this.f72313d;
    }

    public int getItemCount() {
        return this.f72310a.size();
    }

    public int h() {
        return this.f72310a.get(this.f72313d).intValue();
    }

    public boolean k() {
        return this.f72313d == getItemCount() - 1;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        View.OnClickListener onClickListener;
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        TPTwoLineItemView T = eVar.T();
        Context context = T.getContext();
        int intValue = this.f72310a.get(i10).intValue();
        T.setTag(Integer.valueOf(i10));
        T.getContent().setSingleLine(false);
        T.K(i10 + 1 < getItemCount());
        T.setActionMode(1);
        T.setActionChecked(this.f72313d == i10);
        T.getActionRadio().setClickable(false);
        if (i10 == getItemCount() - 1) {
            T.setTitleText((int) R.string.location_custom);
            T.setContentText(i(context, intValue));
            if (intValue != Integer.MIN_VALUE) {
                T.setEndIcon((int) R.drawable.mp_svg_edit_highlight);
                T.getEndIcon().setContentDescription(context.getString(R.string.common_edit));
                T.getEndIcon().setOnClickListener(this.f72314e);
            } else {
                T.setEndIcon((Drawable) null);
                onClickListener = this.f72314e;
                T.setOnClickListener(onClickListener);
                T.setEnabled(this.f72312c);
                T.getEndIcon().setEnabled(this.f72312c);
                g.g(T).r(new k1(this, T, context, i10, intValue)).f(new d(T));
            }
        } else if (i10 == 0) {
            T.setTitleText((int) R.string.client_speed_limit_unlimited);
        } else {
            T.setTitleText(i(context, intValue));
            T.setContentText(j(context, Integer.valueOf(intValue)));
        }
        onClickListener = this.f72315f;
        T.setOnClickListener(onClickListener);
        T.setEnabled(this.f72312c);
        T.getEndIcon().setEnabled(this.f72312c);
        g.g(T).r(new k1(this, T, context, i10, intValue)).f(new d(T));
    }

    @NonNull
    /* renamed from: n */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void o(View.OnClickListener onClickListener) {
        this.f72315f = onClickListener;
    }

    public void p(View.OnClickListener onClickListener) {
        this.f72314e = onClickListener;
    }

    public void q(boolean z10) {
        this.f72312c = z10;
        notifyDataSetChanged();
    }

    public void r(Integer num) {
        this.f72313d = num.intValue();
        notifyDataSetChanged();
    }

    public void s(int i10) {
        List<Integer> list = this.f72310a;
        list.set(list.size() - 1, Integer.valueOf(i10));
        this.f72313d = this.f72310a.size() - 1;
        notifyDataSetChanged();
    }
}
