package c5;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.EnumIotScanStatus;

public class d {
    @SerializedName("scan_status")

    /* renamed from: a  reason: collision with root package name */
    private EnumIotScanStatus f22458a;
    @SerializedName("scan_wait_time")

    /* renamed from: b  reason: collision with root package name */
    private int f22459b;
    @SerializedName("iot_count_per_cate_max")

    /* renamed from: c  reason: collision with root package name */
    private int f22460c;

    public int a() {
        return this.f22460c;
    }

    public EnumIotScanStatus b() {
        return this.f22458a;
    }

    public int c() {
        return this.f22459b;
    }

    public void d(int i10) {
        this.f22460c = i10;
    }

    public void e(EnumIotScanStatus enumIotScanStatus) {
        this.f22458a = enumIotScanStatus;
    }

    public void f(int i10) {
        this.f22459b = i10;
    }
}
