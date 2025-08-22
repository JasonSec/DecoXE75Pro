package com.tplink.tpm5.component.smart.space.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.smart.space.repository.bo.DeviceInfoBean;
import com.tplink.tpm5.component.smart.space.repository.bo.IotInfoBean;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import com.tplink.tpm5.component.smart.space.repository.bo.params.AddSpaceParams;
import com.tplink.tpm5.component.smart.space.repository.bo.params.ModifySpaceParams;
import com.tplink.tpm5.component.smart.space.repository.bo.params.RemoveSpaceParams;
import com.tplink.tpm5.component.smart.space.repository.bo.params.SetupSpaceParams;
import com.tplink.tpm5.component.smart.space.repository.bo.result.ObtainSpaceResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ld.c;
import ol.g;
import xd.b;

public class h extends d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f79372e = "IotSpaceModel";

    /* renamed from: f  reason: collision with root package name */
    private static final String f79373f = "spaceInfo";

    /* renamed from: g  reason: collision with root package name */
    private static final String f79374g = "mLocalSpaceList";

    /* renamed from: h  reason: collision with root package name */
    private static final String f79375h = "1";

    /* renamed from: a  reason: collision with root package name */
    private final List<SpaceBean> f79376a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private int f79377b = 16;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<ObtainSpaceResult>> f79378c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<c<Boolean>> f79379d = new SingleLiveEvent<>();

    protected h(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
        I();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ObtainSpaceResult A(SpaceBean spaceBean, Throwable th2) throws Exception {
        J(spaceBean);
        if (th2 instanceof TMPException) {
            this.f79379d.n(new c(((TMPException) th2).getErrCode(), Boolean.FALSE));
        } else {
            this.f79379d.n(new c(1, Boolean.FALSE));
        }
        return new ObtainSpaceResult(this.f79377b, n());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ObtainSpaceResult B() throws Exception {
        return new ObtainSpaceResult(this.f79377b, n());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ObtainSpaceResult C(Boolean bool) throws Exception {
        return new ObtainSpaceResult(this.f79377b, this.f79376a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ObtainSpaceResult D(List list, Throwable th2) throws Exception {
        this.f79376a.addAll(list);
        return new ObtainSpaceResult(this.f79377b, n());
    }

    private void F(SpaceBean spaceBean) {
        for (SpaceBean next : this.f79376a) {
            if (spaceBean.getSpaceId().equals(next.getSpaceId())) {
                if (!TextUtils.isEmpty(spaceBean.getName())) {
                    next.setName(spaceBean.getName());
                }
                if (!TextUtils.isEmpty(spaceBean.getAvatar())) {
                    next.setAvatar(spaceBean.getAvatar());
                }
                if (spaceBean.getMonitorType() != null) {
                    next.setMonitorType(spaceBean.getMonitorType());
                }
                if (spaceBean.getIotInfoBean() != null) {
                    next.setIotInfoBean(spaceBean.getIotInfoBean());
                    return;
                }
                return;
            }
        }
    }

    private List<SpaceBean> H(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<SpaceBean> it2 = this.f79376a.iterator();
        while (it2.hasNext()) {
            SpaceBean next = it2.next();
            if (list.contains(next.getSpaceId())) {
                it2.remove();
                arrayList.add(next.clone());
            }
        }
        return arrayList;
    }

    private void J(SpaceBean spaceBean) {
        if (spaceBean != null && !b.i(spaceBean.getSpaceId())) {
            int i10 = 0;
            while (true) {
                if (i10 >= this.f79376a.size()) {
                    i10 = -1;
                    break;
                } else if (this.f79376a.get(i10).getSpaceId().equals(spaceBean.getSpaceId())) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 != -1) {
                this.f79376a.remove(i10);
                this.f79376a.add(i10, spaceBean);
            }
        }
    }

    private SpaceBean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (SpaceBean next : this.f79376a) {
            if (next.getSpaceId().equals(str)) {
                return next.clone();
            }
        }
        return null;
    }

    private List<SpaceBean> n() {
        ArrayList arrayList = new ArrayList();
        for (SpaceBean clone : this.f79376a) {
            arrayList.add(clone.clone());
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ObtainSpaceResult x(ObtainSpaceResult obtainSpaceResult) throws Exception {
        this.f79377b = obtainSpaceResult.getMaxSpaceCount();
        this.f79376a.clear();
        this.f79376a.addAll(obtainSpaceResult.getSpaceBeanList());
        deleteFromDatabase(f79374g);
        return obtainSpaceResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ObtainSpaceResult y(SpaceBean spaceBean) throws Exception {
        F(spaceBean);
        return new ObtainSpaceResult(this.f79377b, n());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ObtainSpaceResult z(Boolean bool) throws Exception {
        this.f79379d.n(new c(0, Boolean.TRUE));
        return new ObtainSpaceResult(this.f79377b, this.f79376a);
    }

    public a E(SpaceBean spaceBean) {
        return postRequestForSet(r.I0, new ModifySpaceParams(spaceBean), Boolean.class, ObtainSpaceResult.class, Boolean.TRUE, new e(this, spaceBean), new f(this), new g(this, m(spaceBean.getSpaceId())), f79373f, this.f79378c).t0();
    }

    public a G(String str) {
        List singletonList = Collections.singletonList(str);
        return postRequestForSet(r.J0, new RemoveSpaceParams(singletonList), Boolean.class, ObtainSpaceResult.class, Boolean.TRUE, new a(this), new b(this), new c(this, H(singletonList)), f79373f, this.f79378c).t0();
    }

    public void I() {
        SingleLiveEvent<c<Boolean>> singleLiveEvent = this.f79379d;
        if (singleLiveEvent != null && singleLiveEvent.f() != null) {
            this.f79379d.n(null);
        }
    }

    public a K(List<IotInfoBean> list, List<IotInfoBean> list2, List<DeviceInfoBean> list3) {
        for (IotInfoBean next : list) {
            if (TextUtils.isEmpty(next.getSpaceId())) {
                next.setSpaceId("1");
            }
        }
        return postRequestForSet(r.K0, new SetupSpaceParams(list, list2, list3), Boolean.class).t0();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f79372e;
    }

    public a l(SpaceBean spaceBean) {
        return postRequestForSet(r.H0, new AddSpaceParams(spaceBean), Boolean.class).t0();
    }

    public LiveData<k<ObtainSpaceResult>> o() {
        return this.f79378c;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        I();
    }

    public int p() {
        int i10 = 0;
        for (SpaceBean isDefaultAvatar : this.f79376a) {
            if (!isDefaultAvatar.isDefaultAvatar()) {
                i10++;
            }
        }
        return i10;
    }

    public z<ObtainSpaceResult> q() {
        return postRequestForGet(r.G0, null, ObtainSpaceResult.class, new d(this), (g<Throwable>) null, f79373f, this.f79378c).N1();
    }

    public LiveData<c<Boolean>> r() {
        return this.f79379d;
    }

    public List<SpaceBean> s() {
        return this.f79376a;
    }

    public int t() {
        return this.f79377b;
    }

    public List<SpaceBean> u() {
        return this.f79376a;
    }

    public boolean v(String str) {
        if (str != null && !str.isEmpty()) {
            for (SpaceBean spaceId : this.f79376a) {
                if (str.equals(spaceId.getSpaceId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean w() {
        return p() < t();
    }
}
