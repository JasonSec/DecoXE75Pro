package qf;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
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

public class l extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final String f67946a;

    /* renamed from: b  reason: collision with root package name */
    private final List<TerminalInfo> f67947b;

    /* renamed from: c  reason: collision with root package name */
    private a f67948c;

    /* renamed from: d  reason: collision with root package name */
    private c f67949d;

    public interface a {
        void a(int i10);
    }

    public l(String str, List<TerminalInfo> list) {
        ArrayList arrayList = new ArrayList();
        this.f67947b = arrayList;
        this.f67946a = str;
        arrayList.addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(int i10, View view) {
        if (this.f67949d == null) {
            this.f67949d = new c();
        }
        if (!this.f67949d.b(d.b("com/tplink/tpm5/component/account/security/adapter/TrustedDevicesAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f67948c.a(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(int i10, View view) {
        if (this.f67949d == null) {
            this.f67949d = new c();
        }
        if (!this.f67949d.b(d.b("com/tplink/tpm5/component/account/security/adapter/TrustedDevicesAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f67948c.a(i10);
        }
    }

    public int getItemCount() {
        return this.f67947b.size();
    }

    public List<TerminalInfo> h() {
        return this.f67947b;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        ImageView startIcon;
        TerminalInfo terminalInfo = this.f67947b.get(i10);
        TPTwoLineItemView T = eVar.T();
        Context context = T.getContext();
        T.K(i10 + 1 < getItemCount());
        T.getStartIcon().setVisibility(0);
        String terminalMeta = terminalInfo.getTerminalMeta();
        int i11 = R.drawable.svg_fing_client_other;
        if (terminalMeta != null) {
            String terminalMeta2 = terminalInfo.getTerminalMeta();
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
        if (terminalInfo.getTerminalName() == null) {
            T.setTitleText((int) R.string.common_unknown);
            terminalInfo.setTerminalName(context.getString(R.string.common_unknown));
        } else {
            T.setTitleText(terminalInfo.getTerminalName());
        }
        if (TextUtils.equals(this.f67946a, terminalInfo.getTerminalUUID())) {
            T.setContentText((int) R.string.mfa_active_now);
            T.getContent().setTextColor(ContextCompat.getColor(T.getContext(), b.n(context)));
            T.setLabelText((int) R.string.mfa_this_device);
            T.getLabel().setTextColor(ContextCompat.getColor(T.getContext(), b.o(T.getContext())));
            T.getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
            T.setEndIcon((Drawable) null);
            T.getEndIcon().setOnClickListener((View.OnClickListener) null);
            return;
        }
        T.setContentText(terminalInfo.getLastLoginTimestamp() != null ? context.getString(R.string.mfa_last_login_timestamp, new Object[]{new SimpleDateFormat("yyyy/M/d", Locale.US).format(terminalInfo.getLastLoginTimestamp())}) : "");
        T.setEndIcon((int) R.drawable.mp_svg_cross_circle_surface);
        T.getEndIcon().setOnClickListener(new i(this, i10));
        if (g.q(context)) {
            T.getEndIcon().setFocusable(false);
            T.getEndIcon().setClickable(false);
            T.setOnClickListener(new j(this, i10));
        }
        g.g(T).h(new k(context));
    }

    @NonNull
    /* renamed from: m */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void n(int i10) {
        if (i10 >= this.f67947b.size()) {
            i10 = this.f67947b.size() - 1;
        }
        if (i10 <= 0) {
            i10 = 0;
        }
        if (!this.f67947b.isEmpty()) {
            this.f67947b.remove(i10);
            notifyItemRemoved(i10);
            notifyItemRangeChanged(0, this.f67947b.size());
        }
    }

    public void o(List<TerminalInfo> list) {
        this.f67947b.clear();
        this.f67947b.addAll(list);
        notifyDataSetChanged();
    }

    public void p(a aVar) {
        this.f67948c = aVar;
    }
}
