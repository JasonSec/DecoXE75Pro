package j5;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import java.util.ArrayList;
import java.util.List;

public class a {
    @SerializedName("space_count_max")

    /* renamed from: a  reason: collision with root package name */
    private int f33227a;
    @SerializedName("space_list")

    /* renamed from: b  reason: collision with root package name */
    private List<SpaceBean> f33228b;

    public a() {
        this.f33228b = new ArrayList();
    }

    public a(int i10, List<SpaceBean> list) {
        new ArrayList();
        this.f33227a = i10;
        this.f33228b = list;
    }

    public int a() {
        return this.f33227a;
    }

    public List<SpaceBean> b() {
        return this.f33228b;
    }

    public void c(int i10) {
        this.f33227a = i10;
    }

    public void d(List<SpaceBean> list) {
        this.f33228b = list;
    }
}
