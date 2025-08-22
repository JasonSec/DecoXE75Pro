package dk;

import com.tplink.tpm5.component.smart.smartaction.base.bean.EnableCategoryBean;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f80295a;

    /* renamed from: b  reason: collision with root package name */
    private List<EnableCategoryBean> f80296b;

    public a() {
    }

    public a(String str, List<EnableCategoryBean> list) {
        this.f80295a = str;
        this.f80296b = list;
    }

    public List<EnableCategoryBean> a() {
        return this.f80296b;
    }

    public String b() {
        return this.f80295a;
    }

    public void c(List<EnableCategoryBean> list) {
        this.f80296b = list;
    }

    public void d(String str) {
        this.f80295a = str;
    }
}
