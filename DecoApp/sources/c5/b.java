package c5;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.EnumIotScanStatus;
import com.tplink.apps.data.iot.client.model.a;
import java.util.ArrayList;
import java.util.List;

public class b {
    @SerializedName("scan_status")

    /* renamed from: a  reason: collision with root package name */
    private EnumIotScanStatus f22450a;
    @SerializedName("scan_wait_time")

    /* renamed from: b  reason: collision with root package name */
    private int f22451b;
    @SerializedName("iot_count_per_cate_max")

    /* renamed from: c  reason: collision with root package name */
    private int f22452c;
    @SerializedName("iot_client_list")

    /* renamed from: d  reason: collision with root package name */
    private List<a> f22453d = new ArrayList();

    public List<a> a() {
        return this.f22453d;
    }

    public int b() {
        return this.f22452c;
    }

    public EnumIotScanStatus c() {
        return this.f22450a;
    }

    public int d() {
        return this.f22451b;
    }

    public void e(List<a> list) {
        this.f22453d = list;
    }

    public void f(int i10) {
        this.f22452c = i10;
    }

    public void g(EnumIotScanStatus enumIotScanStatus) {
        this.f22450a = enumIotScanStatus;
    }

    public void h(int i10) {
        this.f22451b = i10;
    }
}
