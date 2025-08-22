package com.tplink.tpm5.component.dashboard.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.util.spannable.d;
import gk.pf;
import java.util.List;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f60682a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeviceStatusMessage> f60683b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f60684c;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final pf I;

        public a(pf pfVar) {
            super(pfVar.getRoot());
            this.I = pfVar;
        }
    }

    public b(Context context, List<DeviceStatusMessage> list) {
        this.f60682a = context;
        this.f60683b = list;
    }

    private void f(TextView textView) {
        DeviceStatusMessage deviceStatusMessage;
        if (this.f60684c != null && (deviceStatusMessage = (DeviceStatusMessage) textView.getTag()) != null && 1 == deviceStatusMessage.getClickEvent()) {
            this.f60684c.onClick(textView);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(TextView textView, View view) {
        f(textView);
    }

    private void k(DeviceStatusMessage deviceStatusMessage, TextView textView) {
        String str;
        if (deviceStatusMessage != null) {
            if (!deviceStatusMessage.isClickable()) {
                str = this.f60682a.getString(deviceStatusMessage.getMainMessageResId());
            } else if (deviceStatusMessage.getClickEvent() != 0) {
                textView.setTag(deviceStatusMessage);
                textView.setText(d.H().o(this.f60682a, deviceStatusMessage.getMainMessageResId(), deviceStatusMessage.getCommentConcat() == null ? this.f60682a.getString(deviceStatusMessage.getPlaceHolder()) : deviceStatusMessage.getCommentConcat(), "sans-serif-medium", true, nk.b.s(this.f60682a), nk.b.v(this.f60682a), new a(this, textView)));
                textView.setClickable(true);
                textView.setMovementMethod(d.H().I());
                return;
            } else {
                Context context = this.f60682a;
                int mainMessageResId = deviceStatusMessage.getMainMessageResId();
                Object[] objArr = new Object[1];
                objArr[0] = deviceStatusMessage.getCommentConcat() == null ? this.f60682a.getString(deviceStatusMessage.getPlaceHolder()) : deviceStatusMessage.getCommentConcat();
                str = context.getString(mainMessageResId, objArr);
            }
            textView.setText(str);
        }
    }

    public int getItemCount() {
        List<DeviceStatusMessage> list = this.f60683b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        if (i10 >= 0 && i10 < this.f60683b.size()) {
            k(this.f60683b.get(i10), aVar.I.f84445b);
        }
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(pf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void j(View.OnClickListener onClickListener) {
        this.f60684c = onClickListener;
    }
}
