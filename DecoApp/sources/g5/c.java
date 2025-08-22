package g5;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.a;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import java.util.ArrayList;
import java.util.List;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private int f33133a;
    @SerializedName("bridge_list")

    /* renamed from: b  reason: collision with root package name */
    private List<a> f33134b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private List<HueBridgeBean> f33135c = new ArrayList();

    public List<a> a() {
        return this.f33134b;
    }

    public int b() {
        return this.f33133a;
    }

    public List<HueBridgeBean> c() {
        return this.f33135c;
    }

    public void d(List<a> list) {
        this.f33134b = list;
    }

    public void e(int i10) {
        this.f33133a = i10;
    }

    public void f(List<HueBridgeBean> list) {
        this.f33135c = list;
    }
}
