package gf;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.Chart;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.about.view.LicenseItemActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f66151a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f66152b;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f66153c;

    public b(Context context) {
        this.f66151a = context;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f66152b = linkedHashMap;
        linkedHashMap.put("Firebase", Integer.valueOf(R.string.about_license_firebase));
        linkedHashMap.put("Glide", Integer.valueOf(R.string.about_license_glide));
        linkedHashMap.put("Gson", Integer.valueOf(R.string.about_license_gson));
        linkedHashMap.put("Logger", Integer.valueOf(R.string.about_license_logger));
        linkedHashMap.put("lottie-android", Integer.valueOf(R.string.about_license_lottie));
        linkedHashMap.put(Chart.G, Integer.valueOf(R.string.about_license_chart));
        linkedHashMap.put("OkHttp", Integer.valueOf(R.string.about_license_ok_http));
        linkedHashMap.put("PAG", Integer.valueOf(R.string.about_license_pag));
        Integer valueOf = Integer.valueOf(R.string.about_license_zyyoona7);
        linkedHashMap.put("PickerView", valueOf);
        linkedHashMap.put("Refresh-Header", Integer.valueOf(R.string.about_license_refresh));
        linkedHashMap.put("Room", Integer.valueOf(R.string.about_license_room));
        linkedHashMap.put("RxJava", Integer.valueOf(R.string.about_license_rxjava));
        linkedHashMap.put("RxAndroid", Integer.valueOf(R.string.about_license_rxandroid));
        linkedHashMap.put("Skin-Support", Integer.valueOf(R.string.about_license_skin));
        linkedHashMap.put("WheelView", valueOf);
        linkedHashMap.put("AndroidSVG", Integer.valueOf(R.string.about_license_androidsvg));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(String str, View view) {
        if (this.f66153c == null) {
            this.f66153c = new sb.c();
        }
        if (!this.f66153c.b(d.b("com/tplink/tpm5/component/account/about/adapter/LicenseListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            Intent intent = new Intent(this.f66151a, LicenseItemActivity.class);
            intent.putExtra("toolbar_title", str);
            intent.putExtra("content", this.f66152b.get(str));
            this.f66151a.startActivity(intent);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = (String) this.f66152b.keySet().toArray()[i10];
        cVar.T().getTitle().setText(str);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 >= getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.f13134a.setOnClickListener(new a(this, str));
    }

    public int getItemCount() {
        return this.f66152b.size();
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }
}
