package com.tplink.tpm5.component.more.led.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.led.bean.LedScheduleDeviceBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.c;
import sb.d;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f63657a;

    /* renamed from: b  reason: collision with root package name */
    private final List<LedScheduleDeviceBean> f63658b;

    /* renamed from: c  reason: collision with root package name */
    private LedScheduleDeviceBean f63659c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f63660d = null;

    /* renamed from: e  reason: collision with root package name */
    private c f63661e;

    public static class a extends RecyclerView.a0 {
        vf I;

        public a(vf vfVar) {
            super(vfVar.getRoot());
            this.I = vfVar;
        }
    }

    public b(Context context, List<LedScheduleDeviceBean> list) {
        this.f63657a = context;
        this.f63658b = list == null ? new ArrayList<>() : list;
        this.f63659c = g();
    }

    private int f(LEDBean.LEDSchedule lEDSchedule) {
        Boolean bool = Boolean.TRUE;
        return bool.equals(lEDSchedule.getEnable()) ? bool.equals(lEDSchedule.getEnableNightMode()) ? R.string.led_schedule_off : R.string.led_always_on : R.string.led_always_off;
    }

    private LedScheduleDeviceBean g() {
        for (LedScheduleDeviceBean next : this.f63658b) {
            if (next.isGatewayDevice()) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        View.OnClickListener onClickListener;
        if (this.f63661e == null) {
            this.f63661e = new c();
        }
        if (!this.f63661e.b(d.b("com/tplink/tpm5/component/more/led/adapter/LedScheduleDeviceAdapter", "lambda$updateDeviceInfo$0", new Object[]{view})) && (onClickListener = this.f63660d) != null) {
            onClickListener.onClick(view);
        }
    }

    private void n(a aVar, LedScheduleDeviceBean ledScheduleDeviceBean) {
        aVar.I.f85964b.setTag(ledScheduleDeviceBean);
        aVar.I.f85964b.setOnClickListener(new a(this));
        if (ledScheduleDeviceBean.isGatewayDevice()) {
            aVar.I.f85964b.getLabel().setVisibility(0);
            aVar.I.f85964b.getLabel().setText(R.string.common_main_deco);
            TextView label = aVar.I.f85964b.getLabel();
            Context context = this.f63657a;
            label.setTextColor(ContextCompat.getColor(context, nk.b.o(context)));
            aVar.I.f85964b.getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
        } else {
            aVar.I.f85964b.getLabel().setVisibility(8);
        }
        if (ledScheduleDeviceBean.getMeshDevice() != null) {
            OnboardingDeviceModel fromCloudModelOrDefault = OnboardingDeviceModel.fromCloudModelOrDefault(ledScheduleDeviceBean.getDeviceModelWithCloudData());
            aVar.I.f85964b.getStartIcon().setVisibility(0);
            aVar.I.f85964b.getStartIcon().setImageResource(fromCloudModelOrDefault.getDeviceLargeImageResource(ledScheduleDeviceBean.getDeviceColor()));
        }
        aVar.I.f85964b.getTitle().setText(ledScheduleDeviceBean.getDisplayNickname());
        if (ledScheduleDeviceBean.isSupportSchedule()) {
            LEDBean.LEDSchedule ledSchedule = ledScheduleDeviceBean.getLedSchedule();
            if (ledSchedule != null) {
                aVar.I.f85964b.getContent().setText(f(ledSchedule));
            }
            aVar.I.f85964b.setEndIcon((int) R.drawable.mp_svg_arrow_end);
            aVar.I.f85964b.setEnabled(true);
            aVar.I.f85964b.setClickable(true);
            return;
        }
        LedScheduleDeviceBean ledScheduleDeviceBean2 = this.f63659c;
        if (!(ledScheduleDeviceBean2 == null || ledScheduleDeviceBean2.getLedSchedule() == null)) {
            aVar.I.f85964b.getContent().setText(f(this.f63659c.getLedSchedule()));
        }
        aVar.I.f85964b.setEndIcon((Drawable) null);
        aVar.I.f85964b.setEnabled(false);
        aVar.I.f85964b.setClickable(false);
    }

    private void o(a aVar, int i10) {
        if (i10 == this.f63658b.size() - 1) {
            p(aVar, i10);
        } else {
            q(aVar, i10);
        }
    }

    private void p(a aVar, int i10) {
        int i11 = R.drawable.mp_shape_card_background_both_corner;
        if (i10 != 0 && !this.f63658b.get(i10 - 1).isNotSupportTip()) {
            i11 = R.drawable.mp_shape_card_background_bottom_corner;
        }
        aVar.I.f85964b.setBackgroundResource(i11);
        aVar.I.f85964b.K(false);
    }

    private void q(a aVar, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        TPTwoLineItemView tPTwoLineItemView2;
        int i12 = R.drawable.mp_shape_card_background_top_corner;
        boolean z10 = true;
        List<LedScheduleDeviceBean> list = this.f63658b;
        if (i10 != 0) {
            LedScheduleDeviceBean ledScheduleDeviceBean = this.f63658b.get(i10 + 1);
            if (!list.get(i10 - 1).isNotSupportTip()) {
                if (ledScheduleDeviceBean.isNotSupportTip()) {
                    tPTwoLineItemView = aVar.I.f85964b;
                    i11 = R.drawable.mp_shape_card_background_bottom_corner;
                    tPTwoLineItemView.setBackgroundResource(i11);
                    z10 = false;
                    aVar.I.f85964b.K(z10);
                }
                tPTwoLineItemView2 = aVar.I.f85964b;
                i12 = R.drawable.mp_shape_card_background_no_corner;
                tPTwoLineItemView2.setBackgroundResource(i12);
                aVar.I.f85964b.K(z10);
            }
        } else if (list.get(i10 + 1).isNotSupportTip()) {
            tPTwoLineItemView = aVar.I.f85964b;
            i11 = R.drawable.mp_shape_card_background_both_corner;
            tPTwoLineItemView.setBackgroundResource(i11);
            z10 = false;
            aVar.I.f85964b.K(z10);
        }
        tPTwoLineItemView2 = aVar.I.f85964b;
        tPTwoLineItemView2.setBackgroundResource(i12);
        aVar.I.f85964b.K(z10);
    }

    public int getItemCount() {
        return this.f63658b.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        LedScheduleDeviceBean ledScheduleDeviceBean = this.f63658b.get(i10);
        if (ledScheduleDeviceBean != null) {
            if (ledScheduleDeviceBean.isNotSupportTip()) {
                aVar.I.f85965c.setVisibility(0);
                aVar.I.f85964b.setVisibility(8);
                aVar.I.f85965c.setText(this.f63657a.getString(R.string.led_schedule_not_support_tip, new Object[]{ledScheduleDeviceBean.getGatewayDeviceName()}));
                return;
            }
            aVar.I.f85965c.setVisibility(8);
            aVar.I.f85964b.setVisibility(0);
            aVar.I.f85964b.getContent().setVisibility(0);
            n(aVar, ledScheduleDeviceBean);
            o(aVar, i10);
        }
    }

    @NonNull
    /* renamed from: j */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(vf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void k(View.OnClickListener onClickListener) {
        this.f63660d = onClickListener;
    }

    public void l(LEDBean.LEDSchedule lEDSchedule) {
        if (lEDSchedule != null) {
            for (LedScheduleDeviceBean next : this.f63658b) {
                if (next.getLedSchedule() != null && Objects.equals(next.getLedSchedule().getDeviceId(), lEDSchedule.getDeviceId())) {
                    int indexOf = this.f63658b.indexOf(next);
                    next.getLedSchedule().updateSchedule(lEDSchedule);
                    if (next.isGatewayDevice()) {
                        this.f63659c = next;
                        notifyDataSetChanged();
                        return;
                    }
                    notifyItemChanged(indexOf);
                    return;
                }
            }
        }
    }

    public void m(List<LedScheduleDeviceBean> list) {
        if (list != null && !list.isEmpty()) {
            this.f63658b.clear();
            this.f63658b.addAll(list);
            notifyDataSetChanged();
        }
    }
}
