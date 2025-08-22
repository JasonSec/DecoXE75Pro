package o9;

import com.tplink.apps.feature.smart.smartaction.base.bean.EnableCategoryBean;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f49487a;

    /* renamed from: b  reason: collision with root package name */
    private List<EnableCategoryBean> f49488b;

    public a() {
    }

    public a(String str, List<EnableCategoryBean> list) {
        this.f49487a = str;
        this.f49488b = list;
    }

    public List<EnableCategoryBean> a() {
        return this.f49488b;
    }

    public String b() {
        return this.f49487a;
    }

    public void c(List<EnableCategoryBean> list) {
        this.f49488b = list;
    }

    public void d(String str) {
        this.f49487a = str;
    }
}
