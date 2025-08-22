package eg;

import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f66069a;

    /* renamed from: b  reason: collision with root package name */
    private GenericDevice f66070b;

    /* renamed from: c  reason: collision with root package name */
    private ProductInfoBean f66071c;

    public a() {
    }

    public a(String str, GenericDevice genericDevice, ProductInfoBean productInfoBean) {
        this.f66069a = str;
        this.f66070b = genericDevice;
        this.f66071c = productInfoBean;
    }

    public GenericDevice a() {
        return this.f66070b;
    }

    public String b() {
        return this.f66069a;
    }

    public ProductInfoBean c() {
        return this.f66071c;
    }

    public void d(GenericDevice genericDevice) {
        this.f66070b = genericDevice;
    }

    public void e(String str) {
        this.f66069a = str;
    }

    public void f(ProductInfoBean productInfoBean) {
        this.f66071c = productInfoBean;
    }
}
