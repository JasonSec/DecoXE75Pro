package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import gk.ih;
import gk.jh;
import java.util.ArrayList;
import java.util.List;
import sb.d;

public class ClientSpeedLimitAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<NetworkDeviceBean> f72182a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final NetworkDeviceBean f72183b;

    /* renamed from: c  reason: collision with root package name */
    private final NetworkDeviceBean f72184c;

    /* renamed from: d  reason: collision with root package name */
    private int f72185d;

    /* renamed from: e  reason: collision with root package name */
    private int f72186e;

    /* renamed from: f  reason: collision with root package name */
    private c f72187f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f72188g;

    private @interface ItemViewType {
        public static final int OFFLINE_CLIENT = 2;
        public static final int OFFLINE_TITLE = 1;
        public static final int ONLINE_CLIENT = 4;
        public static final int ONLINE_TITLE = 3;
        public static final int SPEED_LIMIT_TIP = 0;
    }

    static class a extends RecyclerView.a0 {
        ih I;

        public a(@NonNull ih ihVar) {
            super(ihVar.getRoot());
            this.I = ihVar;
        }
    }

    static class b extends RecyclerView.a0 {
        jh I;

        public b(@NonNull jh jhVar) {
            super(jhVar.getRoot());
            this.I = jhVar;
        }
    }

    public interface c {
        void a(NetworkDeviceBean networkDeviceBean);

        void b();
    }

    public ClientSpeedLimitAdapter() {
        NetworkDeviceBean networkDeviceBean = new NetworkDeviceBean();
        this.f72183b = networkDeviceBean;
        NetworkDeviceBean networkDeviceBean2 = new NetworkDeviceBean();
        this.f72184c = networkDeviceBean2;
        networkDeviceBean.setOnline(false);
        networkDeviceBean2.setOnline(true);
    }

    private String f(Context context, NetworkDeviceBean networkDeviceBean) {
        Long accessTime = networkDeviceBean.isIotDevice() ? networkDeviceBean.getIotClient().getAccessTime() : networkDeviceBean.getClientBean().getAccessTime();
        if (accessTime == null || accessTime.longValue() == 0) {
            return null;
        }
        return jk.a.h(context, accessTime.longValue() * 1000);
    }

    private int h(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean.isIotDevice()) {
            boolean isOnline = networkDeviceBean.isOnline();
            IotClientBean iotClient = networkDeviceBean.getIotClient();
            return isOnline ? com.tplink.tpm5.util.extensions.b.y(iotClient) : com.tplink.tpm5.util.extensions.b.B(iotClient);
        }
        boolean isOnline2 = networkDeviceBean.isOnline();
        String clientType = networkDeviceBean.getClientType();
        return isOnline2 ? com.tplink.tpm5.util.extensions.b.q(clientType) : com.tplink.tpm5.util.extensions.b.r(clientType);
    }

    private void i(e eVar, int i10) {
        l(eVar, i10);
        TPTwoLineItemView T = eVar.T();
        NetworkDeviceBean networkDeviceBean = this.f72182a.get(i10 - 1);
        T.setTitleText(networkDeviceBean.getName());
        T.setContentText(networkDeviceBean.isOnline() ? null : f(T.getContext(), networkDeviceBean));
        T.getStartIcon().setVisibility(0);
        T.setStartIcon(h(networkDeviceBean));
        T.setEndIcon((int) R.drawable.svg_remove);
        T.getEndIcon().setContentDescription(T.getContext().getString(R.string.common_remove));
        T.getEndIcon().setOnClickListener(new j1(this, networkDeviceBean));
    }

    private void j(b bVar, int i10) {
        String str;
        int itemViewType = getItemViewType(i10);
        TextView textView = bVar.I.f82969b;
        if (itemViewType == 1) {
            str = textView.getContext().getString(R.string.client_speed_limit_offline_devices, new Object[]{Integer.valueOf(this.f72185d)});
        } else {
            str = textView.getContext().getString(R.string.client_speed_limit_online_devices, new Object[]{Integer.valueOf(this.f72186e)});
        }
        textView.setText(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(NetworkDeviceBean networkDeviceBean, View view) {
        c cVar;
        NetworkDeviceBean networkDeviceBean2;
        List<NetworkDeviceBean> list;
        if (this.f72188g == null) {
            this.f72188g = new sb.c();
        }
        if (!this.f72188g.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientSpeedLimitAdapter", "lambda$handleClientView$0", new Object[]{view}))) {
            this.f72182a.remove(networkDeviceBean);
            c cVar2 = this.f72187f;
            if (cVar2 != null) {
                cVar2.a(networkDeviceBean);
            }
            if (networkDeviceBean.isOnline()) {
                int i10 = this.f72186e - 1;
                this.f72186e = i10;
                if (i10 == 0) {
                    list = this.f72182a;
                    networkDeviceBean2 = this.f72184c;
                }
                cVar = this.f72187f;
                if (cVar != null && this.f72185d == 0 && this.f72186e == 0) {
                    cVar.b();
                }
                notifyDataSetChanged();
            }
            int i11 = this.f72185d - 1;
            this.f72185d = i11;
            if (i11 == 0) {
                list = this.f72182a;
                networkDeviceBean2 = this.f72183b;
            }
            cVar = this.f72187f;
            cVar.b();
            notifyDataSetChanged();
            list.remove(networkDeviceBean2);
            cVar = this.f72187f;
            cVar.b();
            notifyDataSetChanged();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        if ((r6 + 1) < r4.f72186e) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0016, code lost:
        if ((r6 + 1) < r4.f72185d) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void l(com.tplink.design.list.e r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.getItemViewType(r6)
            r1 = 1
            r2 = 0
            r3 = 2
            if (r0 != r3) goto L_0x001e
            int r6 = r6 - r3
            int r0 = r4.f72185d
            com.tplink.tpm5.util.extensions.ExtensionsKt.U(r5, r6, r0, r2)
            com.tplink.design.list.TPTwoLineItemView r5 = r5.T()
            int r6 = r6 + r1
            int r0 = r4.f72185d
            if (r6 >= r0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r1 = r2
        L_0x001a:
            r5.K(r1)
            goto L_0x0036
        L_0x001e:
            int r0 = r4.f72185d
            if (r0 != 0) goto L_0x0024
            int r6 = r6 - r3
            goto L_0x0027
        L_0x0024:
            int r6 = r6 - r0
            int r6 = r6 + -3
        L_0x0027:
            int r0 = r4.f72186e
            com.tplink.tpm5.util.extensions.ExtensionsKt.U(r5, r6, r0, r2)
            com.tplink.design.list.TPTwoLineItemView r5 = r5.T()
            int r6 = r6 + r1
            int r0 = r4.f72186e
            if (r6 >= r0) goto L_0x0019
            goto L_0x001a
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.ClientSpeedLimitAdapter.l(com.tplink.design.list.e, int):void");
    }

    public List<NetworkDeviceBean> g() {
        this.f72182a.remove(this.f72183b);
        this.f72182a.remove(this.f72184c);
        return this.f72182a;
    }

    public int getItemCount() {
        return this.f72182a.size() + 1;
    }

    public int getItemViewType(int i10) {
        if (i10 == 0) {
            return 0;
        }
        NetworkDeviceBean networkDeviceBean = this.f72182a.get(i10 - 1);
        return (networkDeviceBean.getClientBean() == null && networkDeviceBean.getIotClient() == null) ? networkDeviceBean.isOnline() ? 3 : 1 : networkDeviceBean.isOnline() ? 4 : 2;
    }

    public void m(c cVar) {
        this.f72187f = cVar;
    }

    public void n(List<NetworkDeviceBean> list, int i10) {
        this.f72182a.clear();
        this.f72182a.addAll(list);
        this.f72185d = i10;
        int size = this.f72182a.size() - i10;
        this.f72186e = size;
        if (i10 != 0) {
            this.f72182a.add(0, this.f72183b);
            if (this.f72186e != 0) {
                this.f72182a.add(i10 + 1, this.f72184c);
            }
        } else if (size == 0) {
            c cVar = this.f72187f;
            if (cVar != null) {
                cVar.b();
            }
        } else {
            this.f72182a.add(0, this.f72184c);
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType != 1) {
            if (itemViewType != 2) {
                if (itemViewType != 3) {
                    if (itemViewType != 4) {
                        return;
                    }
                }
            }
            i((e) a0Var, i10);
            return;
        }
        j((b) a0Var, i10);
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new a(ih.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : (i10 == 1 || i10 == 3) ? new b(jh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : e.S(viewGroup);
    }
}
