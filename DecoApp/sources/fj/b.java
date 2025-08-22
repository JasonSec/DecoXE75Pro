package fj;

import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private IPv6InfoBean f80311a;

    /* renamed from: b  reason: collision with root package name */
    private InternetStatusBean f80312b;

    public IPv6InfoBean a() {
        return this.f80311a;
    }

    public InternetStatusBean b() {
        return this.f80312b;
    }

    public void c(InternetStatusBean internetStatusBean) {
        this.f80312b = internetStatusBean;
    }

    public void d(IPv6InfoBean iPv6InfoBean) {
        this.f80311a = iPv6InfoBean;
    }
}
