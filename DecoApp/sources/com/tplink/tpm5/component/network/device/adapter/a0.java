package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.util.spannable.d;
import gk.lf;
import gk.rf;
import java.util.List;

public class a0 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f73172a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeviceStatusMessage> f73173b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f73174c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f73175d;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final lf I;

        public a(lf lfVar) {
            super(lfVar.getRoot());
            this.I = lfVar;
        }
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final rf I;

        public b(rf rfVar) {
            super(rfVar.getRoot());
            this.I = rfVar;
        }
    }

    public a0(Context context, List<DeviceStatusMessage> list) {
        this.f73172a = context;
        this.f73173b = list;
        this.f73174c = true;
    }

    public a0(Context context, List<DeviceStatusMessage> list, boolean z10) {
        this.f73172a = context;
        this.f73173b = list;
        this.f73174c = z10;
    }

    private void h(TextView textView) {
        View.OnClickListener onClickListener = this.f73175d;
        if (onClickListener != null) {
            onClickListener.onClick(textView);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i(int i10, a aVar) {
        return g.s(this.f73172a.getString(R.string.tpds_steptext_index_content_point, new Object[]{Integer.valueOf(i10 + 1), Integer.valueOf(this.f73173b.size())}), aVar.I.f83494b.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j(int i10, b bVar) {
        return g.s(this.f73172a.getString(R.string.tpds_steptext_index_content_point, new Object[]{Integer.valueOf(i10 + 1), Integer.valueOf(this.f73173b.size())}), bVar.I.f85024b.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(TextView textView, View view) {
        h(textView);
    }

    private void m(DeviceStatusMessage deviceStatusMessage, TextView textView) {
        if (deviceStatusMessage == null) {
            return;
        }
        if (!deviceStatusMessage.isClickable()) {
            n(deviceStatusMessage, textView);
        } else if (deviceStatusMessage.getClickEvent() != 0) {
            textView.setTag(deviceStatusMessage);
            textView.setText(d.H().o(this.f73172a, deviceStatusMessage.getMainMessageResId(), deviceStatusMessage.getCommentConcat() == null ? this.f73172a.getString(deviceStatusMessage.getPlaceHolder()) : deviceStatusMessage.getCommentConcat(), "sans-serif-medium", true, R.color.trouble_shooting_click_text, R.color.trouble_shooting_click_text, new x(this, textView)));
            textView.setClickable(true);
            textView.setMovementMethod(d.H().I());
        } else {
            Context context = this.f73172a;
            int mainMessageResId = deviceStatusMessage.getMainMessageResId();
            Object[] objArr = new Object[1];
            objArr[0] = deviceStatusMessage.getCommentConcat() == null ? this.f73172a.getString(deviceStatusMessage.getPlaceHolder()) : deviceStatusMessage.getCommentConcat();
            textView.setText(context.getString(mainMessageResId, objArr));
        }
    }

    private void n(DeviceStatusMessage deviceStatusMessage, TextView textView) {
        textView.setText(deviceStatusMessage.getMainMessageResId() != -1 ? deviceStatusMessage.isMainMessageAsHtml() ? Html.fromHtml(this.f73172a.getString(deviceStatusMessage.getMainMessageResId())) : this.f73172a.getString(deviceStatusMessage.getMainMessageResId()) : deviceStatusMessage.getMainMessageStr());
    }

    public int getItemCount() {
        List<DeviceStatusMessage> list = this.f73173b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f73175d = onClickListener;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar;
        TPTextViewDrawable tPTextViewDrawable;
        if (i10 >= 0 && i10 < this.f73173b.size()) {
            DeviceStatusMessage deviceStatusMessage = this.f73173b.get(i10);
            if (this.f73174c) {
                a aVar2 = (a) a0Var;
                m(deviceStatusMessage, aVar2.I.f83494b);
                if (getItemCount() == 1) {
                    tPTextViewDrawable = aVar2.I.f83494b;
                } else {
                    aVar2.I.f83494b.setCompoundDrawablesRelativeWithIntrinsicBounds((int) R.drawable.shape_circle_surface, 0, 0, 0);
                    dVar = g.g(aVar2.I.f83494b);
                    aVar = new y(this, i10, aVar2);
                    dVar.r(aVar);
                    return;
                }
            } else {
                b bVar = (b) a0Var;
                m(deviceStatusMessage, bVar.I.f85024b);
                if (getItemCount() == 1) {
                    tPTextViewDrawable = bVar.I.f85024b;
                } else {
                    bVar.I.f85024b.setCompoundDrawablesRelativeWithIntrinsicBounds((int) R.drawable.shape_circle_text_color_primary, 0, 0, 0);
                    dVar = g.g(bVar.I.f85024b);
                    aVar = new z(this, i10, bVar);
                    dVar.r(aVar);
                    return;
                }
            }
            tPTextViewDrawable.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return this.f73174c ? new a(lf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new b(rf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }
}
