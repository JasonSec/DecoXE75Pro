package uh;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.spannable.d;
import java.util.List;

public class b extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<BandChannelBean> f68143a;

    public b(List<BandChannelBean> list) {
        this.f68143a = list;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String f(e eVar) {
        String s10 = q7.s(eVar.T().getContext(), eVar.T().getTitle().getText().toString());
        String charSequence = eVar.T().getContent().getText().toString();
        String str = (String) eVar.T().getContent().getTag();
        if (TextUtils.isEmpty(str)) {
            return s10 + ", " + charSequence;
        }
        return s10 + ", " + str;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        TextView content;
        String string;
        int i11;
        Context context = eVar.T().getContext();
        BandChannelBean bandChannelBean = this.f68143a.get(i10);
        eVar.T().setTitleText(bandChannelBean.getBand());
        eVar.T().K(i10 < this.f68143a.size() - 1);
        eVar.T().setStartIcon((int) R.drawable.mp_svg_arrow_down_primary);
        eVar.T().getStartIcon().setVisibility(4);
        eVar.T().getContent().setTag("");
        if ("waiting".equals(bandChannelBean.getChannelStatus())) {
            eVar.T().getContent().setVisibility(0);
            content = eVar.T().getContent();
            i11 = R.string.common_waiting;
        } else if (BandChannelBean.BandChannelStatus.DETECTING.equals(bandChannelBean.getChannelStatus())) {
            eVar.T().getContent().setVisibility(0);
            content = eVar.T().getContent();
            i11 = R.string.homecare_scan_detecting;
        } else if (BandChannelBean.BandChannelStatus.TO_BE_OPTIMIZED.equals(bandChannelBean.getChannelStatus())) {
            eVar.T().getContent().setVisibility(0);
            content = eVar.T().getContent();
            i11 = R.string.network_channel_analyze_to_be_optimized;
        } else if ("optimizing".equals(bandChannelBean.getChannelStatus())) {
            eVar.T().getContent().setVisibility(0);
            content = eVar.T().getContent();
            i11 = R.string.homecare_scan_quality_optimizing;
        } else {
            if (BandChannelBean.BandChannelStatus.OPTIMIZED.equals(bandChannelBean.getChannelStatus())) {
                d.x xVar = new d.x(context, R.drawable.svg_network_optimize_success_arrow);
                String content2 = bandChannelBean.getContent();
                SpannableString spannableString = new SpannableString(content2);
                spannableString.setSpan(xVar, content2.indexOf("%s"), content2.indexOf("%s") + 2, 33);
                eVar.T().getContent().setText(spannableString);
                eVar.T().getContent().setVisibility(0);
                eVar.T().getContent().setTag(bandChannelBean.getContentDescription());
            } else if (BandChannelBean.BandChannelStatus.PERFECT.equals(bandChannelBean.getChannelStatus())) {
                eVar.T().getContent().setVisibility(0);
                content = eVar.T().getContent();
                string = context.getString(R.string.network_optimization_channel_perfect, new Object[]{Integer.valueOf(bandChannelBean.getChannel())});
                content.setText(string);
            } else {
                eVar.T().getContent().setVisibility(8);
            }
            g.g(eVar.T()).r(new a(eVar));
        }
        string = context.getString(i11);
        content.setText(string);
        g.g(eVar.T()).r(new a(eVar));
    }

    public int getItemCount() {
        return this.f68143a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void i(List<BandChannelBean> list) {
        this.f68143a.clear();
        this.f68143a.addAll(list);
        notifyDataSetChanged();
    }
}
