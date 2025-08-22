package uf;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class c {
    @SerializedName("white_list")

    /* renamed from: a  reason: collision with root package name */
    private a f68132a;

    public static class a {
        @SerializedName("web_protection")

        /* renamed from: a  reason: collision with root package name */
        private List<String> f68133a;
        @SerializedName("intrusion_prevention")

        /* renamed from: b  reason: collision with root package name */
        private List<String> f68134b;
        @SerializedName("iot_protection")

        /* renamed from: c  reason: collision with root package name */
        private List<String> f68135c;

        public List<String> a() {
            return this.f68134b;
        }

        public List<String> b() {
            return this.f68135c;
        }

        public List<String> c() {
            return this.f68133a;
        }

        public void d(List<String> list) {
            this.f68134b = list;
        }

        public void e(List<String> list) {
            this.f68135c = list;
        }

        public void f(List<String> list) {
            this.f68133a = list;
        }
    }

    public c() {
    }

    public c(a aVar) {
        this.f68132a = aVar;
    }

    public a a() {
        return this.f68132a;
    }

    public void b(a aVar) {
        this.f68132a = aVar;
    }
}
