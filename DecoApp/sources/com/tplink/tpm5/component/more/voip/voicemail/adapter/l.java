package com.tplink.tpm5.component.more.voip.voicemail.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import dj.b;
import gk.di;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.d1;
import sb.c;
import sb.d;

public class l extends RecyclerView.Adapter<a> {

    /* renamed from: i  reason: collision with root package name */
    public static final String f69164i = "yyyy.MM.dd HH:mm:ss";

    /* renamed from: a  reason: collision with root package name */
    private Context f69165a;

    /* renamed from: b  reason: collision with root package name */
    private List<b> f69166b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, String> f69167c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f69168d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnLongClickListener f69169e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f69170f;

    /* renamed from: g  reason: collision with root package name */
    private View.OnClickListener f69171g;

    /* renamed from: h  reason: collision with root package name */
    private c f69172h;

    static class a extends RecyclerView.a0 {
        di I;

        a(@NonNull View view) {
            super(view);
            this.I = di.a(view);
        }
    }

    public l(List<b> list) {
        this.f69166b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(a aVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f69172h == null) {
            this.f69172h = new c();
        }
        if (!this.f69172h.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/adapter/VoiceMailAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f69168d) != null) {
            onClickListener.onClick(aVar.I.f81339b.getEndIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        View.OnClickListener onClickListener;
        if (this.f69172h == null) {
            this.f69172h = new c();
        }
        if (!this.f69172h.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/adapter/VoiceMailAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f69168d) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean o(View view) {
        View.OnLongClickListener onLongClickListener = this.f69169e;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p(a aVar) {
        return g.s(aVar.I.f81339b.getTitle().getText().toString(), aVar.I.f81340c.getVisibility() == 0 ? this.f69165a.getString(R.string.dashboard_network_unread) : "", aVar.I.f81339b.getContent().getText().toString(), aVar.I.f81339b.getDetail().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q(b bVar) {
        Context context;
        int i10;
        if (bVar.h()) {
            context = this.f69165a;
            i10 = R.string.qos_custom_download;
        } else if (bVar.i()) {
            context = this.f69165a;
            i10 = R.string.voip_activate_to_pause;
        } else {
            context = this.f69165a;
            i10 = R.string.voip_activate_to_play;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 r(a aVar) {
        View.OnClickListener onClickListener = this.f69171g;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(aVar.f13134a);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 s(a aVar) {
        View.OnClickListener onClickListener = this.f69170f;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(aVar.f13134a);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 t(a aVar) {
        View.OnClickListener onClickListener = this.f69170f;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(aVar.f13134a);
        return null;
    }

    public void A(View.OnClickListener onClickListener) {
        this.f69171g = onClickListener;
    }

    public void B(List<VoiceMailBean> list) {
        if (list != null) {
            List<b> list2 = this.f69166b;
            if (list2 == null) {
                this.f69166b = new ArrayList();
            } else {
                list2.clear();
            }
            for (VoiceMailBean next : list) {
                this.f69166b.add(new b(next.getId(), next.getStatus(), next.getNumber(), next.getDate(), next.getDuration(), next.getMd5(), false, false));
            }
            notifyDataSetChanged();
        }
    }

    public void C(String str, boolean z10) {
        List<b> list = this.f69166b;
        if (list != null) {
            for (b next : list) {
                if (str != null && str.equals(next.c())) {
                    next.m(!z10);
                    next.p(z10);
                } else if (z10) {
                    next.p(false);
                    next.q(next.b());
                }
            }
            notifyDataSetChanged();
        }
    }

    public void D(String str) {
        List<b> list = this.f69166b;
        if (list != null) {
            Iterator<b> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                b next = it2.next();
                if (str != null && str.equals(next.c())) {
                    next.m(false);
                    next.p(false);
                    next.q(next.b());
                    break;
                }
            }
            notifyDataSetChanged();
        }
    }

    public void E(boolean z10) {
        List<b> list = this.f69166b;
        if (list != null) {
            for (b next : list) {
                next.p(false);
                if (z10) {
                    next.q(next.b());
                }
            }
            notifyDataSetChanged();
        }
    }

    public void F(Map<String, String> map) {
        this.f69167c = map;
        notifyDataSetChanged();
    }

    public void G(String str, int i10) {
        List<b> list = this.f69166b;
        if (list != null) {
            Iterator<b> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                b next = it2.next();
                if (str != null && str.equals(next.c())) {
                    next.q(i10);
                    break;
                }
            }
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        List<b> list = this.f69166b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void u(String str, String str2) {
        List<b> list = this.f69166b;
        if (list != null) {
            Iterator<b> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                b next = it2.next();
                if (str != null && str.equals(next.c())) {
                    next.r(str2);
                    break;
                }
            }
            notifyDataSetChanged();
        }
    }

    /* renamed from: v */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TextView textView;
        CharSequence charSequence;
        TextView textView2;
        int i11;
        Context context;
        View view;
        View.OnClickListener onClickListener;
        com.tplink.design.util.accessibility.d dVar;
        gm.a aVar2;
        int i12;
        String str;
        TPThreeLineItemView tPThreeLineItemView;
        int i13;
        b bVar = this.f69166b.get(i10);
        TPThreeLineItemView tPThreeLineItemView2 = aVar.I.f81339b;
        boolean z10 = true;
        if (i10 == this.f69166b.size() - 1) {
            z10 = false;
        }
        tPThreeLineItemView2.K(z10);
        Map<String, String> map = this.f69167c;
        if (map == null || map.get(bVar.e()) == null) {
            textView = aVar.I.f81339b.getTitle();
            charSequence = bVar.e();
        } else {
            textView = aVar.I.f81339b.getTitle();
            charSequence = this.f69167c.get(bVar.e());
        }
        textView.setText(charSequence);
        aVar.I.f81339b.setContentText(pd.a.j(f69164i, bVar.a() * 1000));
        aVar.I.f81340c.setVisibility(VoiceMailBean.MailStatus.UNREAD.equals(bVar.g()) ? 0 : 8);
        if (bVar.f() == 0) {
            textView2 = aVar.I.f81339b.getDetail();
            context = this.f69165a;
            i11 = bVar.b();
        } else {
            textView2 = aVar.I.f81339b.getDetail();
            context = this.f69165a;
            i11 = bVar.f();
        }
        textView2.setText(jk.a.E(context, (long) i11));
        if (bVar.h()) {
            aVar.I.f81339b.getActionLoading().setVisibility(0);
        } else {
            aVar.I.f81339b.getActionLoading().setVisibility(8);
            if (bVar.i()) {
                aVar.I.f81339b.getActionLoading().setVisibility(8);
                tPThreeLineItemView = aVar.I.f81339b;
                i13 = R.mipmap.ic_pause;
            } else {
                aVar.I.f81339b.getActionLoading().setVisibility(8);
                tPThreeLineItemView = aVar.I.f81339b;
                i13 = R.mipmap.ic_play;
            }
            tPThreeLineItemView.setEndIcon(i13);
        }
        aVar.I.f81339b.getEndIcon().setTag(bVar);
        if (g.q(this.f69165a)) {
            view = aVar.I.f81339b;
            onClickListener = new d(this, aVar);
        } else {
            view = aVar.I.f81339b.getEndIcon();
            onClickListener = new e(this);
        }
        view.setOnClickListener(onClickListener);
        aVar.f13134a.setTag(bVar);
        aVar.f13134a.setOnLongClickListener(new f(this));
        g.g(aVar.I.f81339b).r(new g(this, aVar)).h(new h(this, bVar)).q(R.string.common_delete, this.f69165a.getString(R.string.common_delete), new i(this, aVar));
        if (aVar.I.f81340c.getVisibility() == 8) {
            dVar = g.g(aVar.I.f81339b);
            Context context2 = this.f69165a;
            i12 = R.string.telephony_voice_mail_mark_as_unread;
            str = context2.getString(R.string.telephony_voice_mail_mark_as_unread);
            aVar2 = new j(this, aVar);
        } else {
            dVar = g.g(aVar.I.f81339b);
            Context context3 = this.f69165a;
            i12 = R.string.message_have_read;
            str = context3.getString(R.string.message_have_read);
            aVar2 = new k(this, aVar);
        }
        dVar.q(i12, str, aVar2);
    }

    @NonNull
    /* renamed from: w */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        Context context = viewGroup.getContext();
        this.f69165a = context;
        return new a(di.d(LayoutInflater.from(context), viewGroup, false).getRoot());
    }

    public void x(View.OnClickListener onClickListener) {
        this.f69168d = onClickListener;
    }

    public void y(View.OnLongClickListener onLongClickListener) {
        this.f69169e = onLongClickListener;
    }

    public void z(View.OnClickListener onClickListener) {
        this.f69170f = onClickListener;
    }
}
