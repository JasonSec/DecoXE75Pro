package og;

import com.google.gson.annotations.SerializedName;

public class a {
    @SerializedName("device_id")

    /* renamed from: a  reason: collision with root package name */
    private String f67490a;
    @SerializedName("efficient_port")

    /* renamed from: b  reason: collision with root package name */
    private Integer f67491b;
    @SerializedName("port_status")

    /* renamed from: c  reason: collision with root package name */
    private String f67492c;

    public a() {
    }

    public a(String str, Integer num) {
        this.f67490a = str;
        this.f67491b = num;
    }

    public String a() {
        return this.f67490a;
    }

    public Integer b() {
        return this.f67491b;
    }

    public String c() {
        return this.f67492c;
    }

    public void d(String str) {
        this.f67490a = str;
    }

    public void e(Integer num) {
        this.f67491b = num;
    }

    public void f(String str) {
        this.f67492c = str;
    }
}
