package com.tplink.libtpinappmessaging.model;

import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import java.util.List;
import java.util.Objects;

public class a extends f {

    /* renamed from: g  reason: collision with root package name */
    private List<String> f55596g;

    /* renamed from: h  reason: collision with root package name */
    private List<BannerMaterial> f55597h;

    public a() {
        this.f55618a = "Banner Message";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0020, code lost:
        r2 = r4.f55597h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r5 == 0) goto L_0x002f
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L_0x0012
            goto L_0x002f
        L_0x0012:
            com.tplink.libtpinappmessaging.model.a r5 = (com.tplink.libtpinappmessaging.model.a) r5
            java.util.List<java.lang.String> r2 = r4.f55596g
            if (r2 == 0) goto L_0x002d
            java.util.List<java.lang.String> r3 = r5.f55596g
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x002d
            java.util.List<com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial> r2 = r4.f55597h
            if (r2 == 0) goto L_0x002d
            java.util.List<com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial> r5 = r5.f55597h
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r0 = r1
        L_0x002e:
            return r0
        L_0x002f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.model.a.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f55596g, this.f55597h});
    }

    public List<BannerMaterial> k() {
        return this.f55597h;
    }

    public List<String> l() {
        return this.f55596g;
    }

    public void m(List<BannerMaterial> list) {
        this.f55597h = list;
    }

    public void n(List<String> list) {
        this.f55596g = list;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (CollectionUtils.isEmpty(this.f55597h)) {
            return "BannerMessage{}";
        }
        for (BannerMaterial bannerMaterial : this.f55597h) {
            sb2.append(bannerMaterial.toString());
        }
        return "BannerMessage{materialList=" + sb2.toString() + ", description='" + this.f55618a + '\'' + '}';
    }
}
