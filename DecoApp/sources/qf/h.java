package qf;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.tpm5.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import nk.b;
import sb.c;
import sb.d;

public class h extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<CandidateTerminalInfo> f67936a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f67937b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private a f67938c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f67939d;

    /* renamed from: e  reason: collision with root package name */
    private c f67940e;

    public interface a {
        void a();
    }

    public h(List<CandidateTerminalInfo> list) {
        ArrayList arrayList = new ArrayList();
        this.f67936a = arrayList;
        arrayList.addAll(list);
        for (int i10 = 1; i10 < list.size(); i10++) {
            this.f67937b.add(list.get(i10).getTerminalUUID());
        }
        this.f67939d = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(CandidateTerminalInfo candidateTerminalInfo, int i10, View view) {
        a aVar;
        if (this.f67940e == null) {
            this.f67940e = new c();
        }
        if (!this.f67940e.b(d.b("com/tplink/tpm5/component/account/security/adapter/ManageTrustedDeviceAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            if (this.f67939d && (aVar = this.f67938c) != null) {
                this.f67939d = false;
                aVar.a();
            }
            if (this.f67937b.contains(candidateTerminalInfo.getTerminalUUID())) {
                this.f67937b.remove(candidateTerminalInfo.getTerminalUUID());
            } else {
                this.f67937b.add(candidateTerminalInfo.getTerminalUUID());
            }
            notifyItemChanged(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean j(CandidateTerminalInfo candidateTerminalInfo) {
        return Boolean.valueOf(this.f67937b.contains(candidateTerminalInfo.getTerminalUUID()));
    }

    public int getItemCount() {
        return this.f67936a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public List<String> h() {
        return this.f67937b;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        ImageView startIcon;
        CandidateTerminalInfo candidateTerminalInfo = this.f67936a.get(i10);
        TPTwoLineItemView T = eVar.T();
        Context context = T.getContext();
        T.K(i10 + 1 < getItemCount());
        T.getStartIcon().setVisibility(0);
        String terminalMeta = candidateTerminalInfo.getTerminalMeta();
        int i11 = R.drawable.svg_fing_client_other;
        if (terminalMeta != null) {
            String terminalMeta2 = candidateTerminalInfo.getTerminalMeta();
            terminalMeta2.hashCode();
            char c10 = 65535;
            switch (terminalMeta2.hashCode()) {
                case 49:
                    if (terminalMeta2.equals(TerminalMeta.ANDROID)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 50:
                    if (terminalMeta2.equals("2")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 51:
                    if (terminalMeta2.equals("3")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 52:
                    if (terminalMeta2.equals(TerminalMeta.IPAD)) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    startIcon = T.getStartIcon();
                    i11 = R.drawable.svg_network_list_mobile_android;
                    break;
                case 1:
                    startIcon = T.getStartIcon();
                    i11 = R.drawable.svg_fing_client_mobile;
                    break;
                case 2:
                    startIcon = T.getStartIcon();
                    i11 = R.drawable.svg_network_list_mobile_iphone_no_notch;
                    break;
                case 3:
                    startIcon = T.getStartIcon();
                    i11 = R.drawable.svg_fing_client_tablet;
                    break;
            }
        }
        startIcon = T.getStartIcon();
        startIcon.setImageResource(i11);
        if (candidateTerminalInfo.getTerminalName() == null) {
            T.setTitleText((int) R.string.common_unknown);
            candidateTerminalInfo.setTerminalName(context.getString(R.string.common_unknown));
        } else {
            T.setTitleText(candidateTerminalInfo.getTerminalName());
        }
        if (i10 == 0) {
            T.setContentText((int) R.string.mfa_active_now);
            T.getContent().setTextColor(ContextCompat.getColor(T.getContext(), b.n(context)));
            T.setLabelText((int) R.string.mfa_this_device);
            T.getLabel().setTextColor(ContextCompat.getColor(T.getContext(), b.o(T.getContext())));
            T.getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
            T.setOnClickListener((View.OnClickListener) null);
            T.setClickable(false);
            T.setEndIcon((Drawable) null);
            return;
        }
        T.getContent().setTextColor(ContextCompat.getColor(T.getContext(), b.q(context)));
        T.setLabelText((String) null);
        T.setContentText(candidateTerminalInfo.getLastLoginTimestamp() != null ? context.getString(R.string.mfa_last_login_timestamp, new Object[]{new SimpleDateFormat("yyyy/M/d", Locale.US).format(candidateTerminalInfo.getLastLoginTimestamp())}) : "");
        if (this.f67937b.contains(candidateTerminalInfo.getTerminalUUID())) {
            T.setEndIcon((int) R.drawable.svg_hook);
        } else {
            T.setEndIcon((Drawable) null);
        }
        T.setOnClickListener(new e(this, candidateTerminalInfo, i10));
        g.g(T).f(new f(this, candidateTerminalInfo)).r(new g(T));
    }

    @NonNull
    /* renamed from: m */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void n(a aVar) {
        this.f67938c = aVar;
    }
}
