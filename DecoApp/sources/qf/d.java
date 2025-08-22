package qf;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.libtputility.platform.PlatformUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import sb.c;

public class d extends RecyclerView.Adapter<com.tplink.design.list.d> {

    /* renamed from: a  reason: collision with root package name */
    private final String f67926a;

    /* renamed from: b  reason: collision with root package name */
    private final List<TerminalInfo> f67927b;

    /* renamed from: c  reason: collision with root package name */
    private a f67928c;

    /* renamed from: d  reason: collision with root package name */
    private c f67929d;

    public interface a {
        void a(int i10);
    }

    public d(String str, List<TerminalInfo> list) {
        ArrayList arrayList = new ArrayList();
        this.f67927b = arrayList;
        this.f67926a = str;
        arrayList.addAll(list);
    }

    private String i(Context context, Long l10) {
        return new SimpleDateFormat(PlatformUtils.h(context) ? "yyyy/M/d, H:mm" : "yyyy/M/d, h:mm a", Locale.US).format(l10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(int i10, View view) {
        if (this.f67929d == null) {
            this.f67929d = new c();
        }
        if (!this.f67929d.b(sb.d.b("com/tplink/tpm5/component/account/security/adapter/LoginHistoryAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f67928c.a(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(int i10, View view) {
        if (this.f67929d == null) {
            this.f67929d = new c();
        }
        if (!this.f67929d.b(sb.d.b("com/tplink/tpm5/component/account/security/adapter/LoginHistoryAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f67928c.a(i10);
        }
    }

    public int getItemCount() {
        return this.f67927b.size();
    }

    public List<TerminalInfo> h() {
        return this.f67927b;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        if (r2.equals("2") == false) goto L_0x0048;
     */
    /* renamed from: m */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.d r9, int r10) {
        /*
            r8 = this;
            java.util.List<com.tplink.cloud.bean.mfa.result.TerminalInfo> r0 = r8.f67927b
            java.lang.Object r0 = r0.get(r10)
            com.tplink.cloud.bean.mfa.result.TerminalInfo r0 = (com.tplink.cloud.bean.mfa.result.TerminalInfo) r0
            com.tplink.design.list.TPThreeLineItemView r9 = r9.T()
            android.content.Context r1 = r9.getContext()
            int r2 = r10 + 1
            int r3 = r8.getItemCount()
            r4 = 0
            r5 = 1
            if (r2 >= r3) goto L_0x001c
            r2 = r5
            goto L_0x001d
        L_0x001c:
            r2 = r4
        L_0x001d:
            r9.K(r2)
            android.widget.ImageView r2 = r9.getStartIcon()
            r2.setVisibility(r4)
            java.lang.String r2 = r0.getTerminalMeta()
            r3 = 2131233572(0x7f080b24, float:1.8083285E38)
            if (r2 != 0) goto L_0x0039
        L_0x0030:
            android.widget.ImageView r2 = r9.getStartIcon()
        L_0x0034:
            r2.setImageResource(r3)
            goto L_0x0097
        L_0x0039:
            java.lang.String r2 = r0.getTerminalMeta()
            r2.hashCode()
            int r6 = r2.hashCode()
            r7 = -1
            switch(r6) {
                case 49: goto L_0x0069;
                case 50: goto L_0x0060;
                case 51: goto L_0x0055;
                case 52: goto L_0x004a;
                default: goto L_0x0048;
            }
        L_0x0048:
            r5 = r7
            goto L_0x0073
        L_0x004a:
            java.lang.String r5 = "4"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x0053
            goto L_0x0048
        L_0x0053:
            r5 = 3
            goto L_0x0073
        L_0x0055:
            java.lang.String r5 = "3"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x005e
            goto L_0x0048
        L_0x005e:
            r5 = 2
            goto L_0x0073
        L_0x0060:
            java.lang.String r6 = "2"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L_0x0073
            goto L_0x0048
        L_0x0069:
            java.lang.String r5 = "1"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x0072
            goto L_0x0048
        L_0x0072:
            r5 = r4
        L_0x0073:
            switch(r5) {
                case 0: goto L_0x008f;
                case 1: goto L_0x0087;
                case 2: goto L_0x007f;
                case 3: goto L_0x0077;
                default: goto L_0x0076;
            }
        L_0x0076:
            goto L_0x0030
        L_0x0077:
            android.widget.ImageView r2 = r9.getStartIcon()
            r3 = 2131233632(0x7f080b60, float:1.8083407E38)
            goto L_0x0034
        L_0x007f:
            android.widget.ImageView r2 = r9.getStartIcon()
            r3 = 2131233806(0x7f080c0e, float:1.808376E38)
            goto L_0x0034
        L_0x0087:
            android.widget.ImageView r2 = r9.getStartIcon()
            r3 = 2131233560(0x7f080b18, float:1.808326E38)
            goto L_0x0034
        L_0x008f:
            android.widget.ImageView r2 = r9.getStartIcon()
            r3 = 2131233805(0x7f080c0d, float:1.8083758E38)
            goto L_0x0034
        L_0x0097:
            java.lang.String r2 = r0.getTerminalName()
            if (r2 != 0) goto L_0x00ab
            r2 = 2131953343(0x7f1306bf, float:1.9543154E38)
            r9.setTitleText((int) r2)
            java.lang.String r2 = r1.getString(r2)
            r0.setTerminalName(r2)
            goto L_0x00b2
        L_0x00ab:
            java.lang.String r2 = r0.getTerminalName()
            r9.setTitleText((java.lang.String) r2)
        L_0x00b2:
            java.lang.String r2 = r0.getLastLoginRegion()
            if (r2 == 0) goto L_0x00bd
            java.lang.String r2 = r0.getLastLoginRegion()
            goto L_0x00c1
        L_0x00bd:
            java.lang.String r2 = r0.getLastLoginIp()
        L_0x00c1:
            r9.setContentText((java.lang.String) r2)
            java.lang.String r2 = r8.f67926a
            java.lang.String r3 = r0.getTerminalUUID()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L_0x00f9
            android.widget.TextView r10 = r9.getDetail()
            r0 = 2131955077(0x7f130d85, float:1.9546671E38)
            r10.setText(r0)
            android.widget.TextView r10 = r9.getDetail()
            android.content.Context r0 = r9.getContext()
            int r1 = nk.b.n(r1)
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r1)
            r10.setTextColor(r0)
            r10 = 0
            r9.setEndIcon((android.graphics.drawable.Drawable) r10)
            android.widget.ImageView r9 = r9.getEndIcon()
            r9.setOnClickListener(r10)
            goto L_0x0156
        L_0x00f9:
            java.lang.Long r2 = r0.getLastLoginTimestamp()
            if (r2 == 0) goto L_0x0113
            android.widget.TextView r2 = r9.getDetail()
            android.content.Context r3 = r9.getContext()
            java.lang.Long r0 = r0.getLastLoginTimestamp()
            java.lang.String r0 = r8.i(r3, r0)
            r2.setText(r0)
            goto L_0x011c
        L_0x0113:
            android.widget.TextView r0 = r9.getDetail()
            java.lang.String r2 = ""
            r0.setText(r2)
        L_0x011c:
            r0 = 2131232936(0x7f0808a8, float:1.8081995E38)
            r9.setEndIcon((int) r0)
            android.widget.ImageView r0 = r9.getEndIcon()
            qf.a r2 = new qf.a
            r2.<init>(r8, r10)
            r0.setOnClickListener(r2)
            boolean r0 = com.tplink.design.util.accessibility.g.q(r1)
            if (r0 == 0) goto L_0x014a
            android.widget.ImageView r0 = r9.getEndIcon()
            r0.setFocusable(r4)
            android.widget.ImageView r0 = r9.getEndIcon()
            r0.setClickable(r4)
            qf.b r0 = new qf.b
            r0.<init>(r8, r10)
            r9.setOnClickListener(r0)
        L_0x014a:
            com.tplink.design.util.accessibility.d r9 = com.tplink.design.util.accessibility.g.g(r9)
            qf.c r10 = new qf.c
            r10.<init>(r1)
            r9.h(r10)
        L_0x0156:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.d.onBindViewHolder(com.tplink.design.list.d, int):void");
    }

    @NonNull
    /* renamed from: n */
    public com.tplink.design.list.d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.d.S(viewGroup);
    }

    public void o(List<TerminalInfo> list) {
        this.f67927b.clear();
        this.f67927b.addAll(list);
        notifyDataSetChanged();
    }

    public void p(a aVar) {
        this.f67928c = aVar;
    }

    public void q(int i10) {
        this.f67927b.get(i10).setTerminalBound(false);
        notifyItemChanged(i10);
    }
}
