package com.tplink.tpm5.component.more.voip.voicemail.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import dj.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nk.b;
import sb.d;

public class c extends RecyclerView.Adapter<com.tplink.design.list.c> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f69142g = "default";

    /* renamed from: h  reason: collision with root package name */
    private static final String f69143h = "custom";

    /* renamed from: a  reason: collision with root package name */
    private Context f69144a;

    /* renamed from: b  reason: collision with root package name */
    private List<a> f69145b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f69146c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f69147d;

    /* renamed from: e  reason: collision with root package name */
    private String f69148e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f69149f;

    public c(List<a> list) {
        this.f69145b = list;
    }

    private String g(String str) {
        Context context;
        int i10;
        if ("default".equals(str)) {
            context = this.f69144a;
            i10 = R.string.telephony_voice_mail_setting_default;
        } else if (!"custom".equals(str)) {
            return str;
        } else {
            context = this.f69144a;
            i10 = R.string.location_custom;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f69149f == null) {
            this.f69149f = new sb.c();
        }
        if (!this.f69149f.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/adapter/GreetingCheckAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f69146c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(a aVar, View view) {
        if (this.f69149f == null) {
            this.f69149f = new sb.c();
        }
        if (!this.f69149f.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/adapter/GreetingCheckAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            n(aVar.a());
            View.OnClickListener onClickListener = this.f69147d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int getItemCount() {
        List<a> list = this.f69145b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public a h() {
        for (a next : this.f69145b) {
            if (next.a().equals(this.f69148e)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull com.tplink.design.list.c cVar, int i10) {
        ImageView imageView;
        int i11;
        Context context;
        a aVar = this.f69145b.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f69145b.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText(g(aVar.c()));
        cVar.T().getEndIcon().setTag(aVar);
        cVar.T().setTag(aVar);
        if (aVar.d()) {
            cVar.T().getActionLoading().setVisibility(0);
            cVar.T().getEndIcon().setContentDescription(this.f69144a.getString(R.string.qos_custom_download));
            cVar.T().getEndIcon().setVisibility(8);
        } else {
            cVar.T().getActionLoading().setVisibility(8);
            cVar.T().getEndIcon().setVisibility(0);
            if (aVar.e()) {
                cVar.T().setEndIcon((int) R.mipmap.ic_pause);
                imageView = cVar.T().getEndIcon();
                context = this.f69144a;
                i11 = R.string.voip_activate_to_pause;
            } else {
                cVar.T().setEndIcon((int) R.mipmap.ic_play);
                imageView = cVar.T().getEndIcon();
                context = this.f69144a;
                i11 = R.string.voip_activate_to_play;
            }
            imageView.setContentDescription(context.getString(i11));
        }
        cVar.T().getEndIcon().setOnClickListener(new a(this));
        cVar.T().setOnClickListener(new b(this, aVar));
        cVar.T().getActionRadio().setChecked(aVar.a().equals(this.f69148e));
        cVar.T().getActionRadio().setClickable(false);
    }

    @NonNull
    /* renamed from: l */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f69144a = viewGroup.getContext();
        com.tplink.design.list.c S = com.tplink.design.list.c.S(viewGroup);
        ExtensionsKt.n0(S.T(), (Integer) null, Integer.valueOf(b.i(viewGroup.getContext())));
        S.T().setActionMode(1);
        S.T().setEndIcon(e.a.b(this.f69144a, R.mipmap.ic_play));
        return S;
    }

    public void m(List<VoiceMailSettingBean.Greeting> list) {
        if (list != null) {
            List<a> list2 = this.f69145b;
            if (list2 == null) {
                this.f69145b = new ArrayList();
            } else {
                list2.clear();
            }
            for (VoiceMailSettingBean.Greeting next : list) {
                this.f69145b.add(new a(next.getGreetingId(), next.getName(), next.getMd5(), false, false));
            }
            notifyDataSetChanged();
        }
    }

    public void n(String str) {
        this.f69148e = str;
        notifyDataSetChanged();
    }

    public void o(View.OnClickListener onClickListener) {
        this.f69146c = onClickListener;
    }

    public void p(View.OnClickListener onClickListener) {
        this.f69147d = onClickListener;
    }

    public void q(String str, boolean z10) {
        List<a> list = this.f69145b;
        if (list != null) {
            for (a next : list) {
                if (str != null && str.equals(next.a())) {
                    next.g(!z10);
                    next.j(z10);
                } else if (z10) {
                    next.j(false);
                }
            }
            notifyDataSetChanged();
        }
    }

    public void r(String str) {
        List<a> list = this.f69145b;
        if (list != null) {
            Iterator<a> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                a next = it2.next();
                if (str != null && str.equals(next.a())) {
                    next.g(false);
                    next.j(false);
                    break;
                }
            }
            notifyDataSetChanged();
        }
    }

    public void s() {
        for (a j10 : this.f69145b) {
            j10.j(false);
        }
        notifyDataSetChanged();
    }
}
