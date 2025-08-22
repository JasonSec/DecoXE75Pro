package com.tplink.tpm5.component.more.avs.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductBluetoothBean;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductSoundBean;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductAuthParams;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductDeviceListParams;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductDeviceParams;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductVoiceLangParams;
import com.tplink.tpm5.component.more.avs.repository.bo.params.SpotifyLangParams;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductActionResult;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductInfoResult;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductMetadataResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class c extends d {

    /* renamed from: a  reason: collision with root package name */
    private final List<ProductInfoBean> f61234a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final f0<List<ProductInfoBean>> f61235b = new f0<>();

    protected c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
    }

    private SpotifyLangParams g() {
        return new SpotifyLangParams(d.matchTMPLocale(Locale.getDefault()));
    }

    /* access modifiers changed from: private */
    public void o(ProductInfoResult productInfoResult) {
        this.f61234a.clear();
        this.f61234a.addAll(productInfoResult.getProductList());
        this.f61235b.n(this.f61234a);
    }

    /* access modifiers changed from: private */
    public void x(ProductActionResult productActionResult) {
        if (productActionResult.getResultList() != null) {
            for (ProductActionResult.ResultBean next : productActionResult.getResultList()) {
                if (next.getErrorCode() != 1) {
                    Iterator<ProductInfoBean> it2 = this.f61234a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ProductInfoBean next2 = it2.next();
                        if (next2.getDeviceId().equals(next.getDeviceId())) {
                            next2.setStatus(ProductInfoBean.AvsStatus.NOT_LOGIN);
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
            this.f61235b.n(this.f61234a);
        }
    }

    public void h() {
        this.f61234a.clear();
        this.f61235b.n(this.f61234a);
    }

    public z<ProductBluetoothBean> i(String str) {
        return postRequestForGet(r.f56304h4, new ProductDeviceParams(str), ProductBluetoothBean.class).N1();
    }

    public z<ProductInfoResult> j() {
        return postRequestForGet(r.f56328j4, null, ProductInfoResult.class).V(new b(this)).N1();
    }

    public z<ProductInfoResult> k(ProductDeviceListParams productDeviceListParams) {
        return postRequestForGet((short) r.f56328j4, productDeviceListParams, ProductInfoResult.class, 5).V(new b(this)).N1();
    }

    public LiveData<List<ProductInfoBean>> l() {
        return this.f61235b;
    }

    public z<ProductMetadataResult> m(ProductDeviceListParams productDeviceListParams) {
        return postRequestForGet((short) r.f56244c4, productDeviceListParams, ProductMetadataResult.class, 40).N1();
    }

    public z<ProductSoundBean> n(String str) {
        return postRequestForGet(r.f56280f4, new ProductDeviceParams(str), ProductSoundBean.class).N1();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        h();
    }

    public boolean p() {
        return this.mNetworkDataStoreDAO.j0(((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).B() + ((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).B0());
    }

    public z<ProductActionResult> q(ProductDeviceListParams productDeviceListParams) {
        return postRequestForSet(r.f56268e4, productDeviceListParams, ProductActionResult.class).V(new a(this)).N1();
    }

    public void r(boolean z10) {
        this.mNetworkDataStoreDAO.h1(((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).B() + ((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).B0(), z10);
    }

    public a s(ProductAuthParams productAuthParams) {
        return postRequestForSet(r.f56256d4, productAuthParams, Boolean.class).t0();
    }

    public a t(ProductBluetoothBean productBluetoothBean) {
        return postRequestForSet(r.f56316i4, productBluetoothBean, Boolean.class).t0();
    }

    public a u(ProductSoundBean productSoundBean) {
        return postRequestForSet(r.f56292g4, productSoundBean, Boolean.class).t0();
    }

    public z<ProductActionResult> v(ProductVoiceLangParams productVoiceLangParams) {
        return postRequestForSet(r.f56340k4, productVoiceLangParams, ProductActionResult.class).N1();
    }

    public a w() {
        return postRequestForSet(r.f56351l4, g(), Boolean.class).t0();
    }
}
