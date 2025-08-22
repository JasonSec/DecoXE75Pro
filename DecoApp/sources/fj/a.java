package fj;

import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private IPv4WanBean f80309a;

    /* renamed from: b  reason: collision with root package name */
    private InternetStatusBean f80310b;

    public IPv4WanBean a() {
        return this.f80309a;
    }

    public InternetStatusBean b() {
        return this.f80310b;
    }

    public void c(IPv4WanBean iPv4WanBean) {
        this.f80309a = iPv4WanBean;
    }

    public void d(InternetStatusBean internetStatusBean) {
        this.f80310b = internetStatusBean;
    }
}
