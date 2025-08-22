package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class h extends a {

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<List<DiscoveredDeviceAliasBean>> f78586g = new SingleLiveEvent<>();

    public h(@NonNull Application application, m0 m0Var, c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    @NonNull
    private DiscoveredDeviceAliasBean d(@NonNull TssDeviceBean tssDeviceBean) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = new DiscoveredDeviceAliasBean(tssDeviceBean.getDeviceId(), tssDeviceBean.getDeviceDisplayMacAddress(), tssDeviceBean.getDeviceModel(), tssDeviceBean.getLocalDevice());
        QsNickNameBean qsNickNameBean = new QsNickNameBean();
        qsNickNameBean.setNickname("custom");
        qsNickNameBean.setCustomNickname(d.c(discoveredDeviceAliasBean.getMac()));
        discoveredDeviceAliasBean.setNickname(qsNickNameBean);
        return discoveredDeviceAliasBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean g(TssDeviceBean tssDeviceBean, List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(d(tssDeviceBean));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TssDeviceBean tssDeviceBean2 = (TssDeviceBean) it2.next();
            if (!Objects.equals(tssDeviceBean.getDeviceMac(), tssDeviceBean2.getDeviceMac())) {
                arrayList.add(d(tssDeviceBean2));
            }
        }
        this.f78586g.n(arrayList);
        return Boolean.TRUE;
    }

    public LiveData<List<DiscoveredDeviceAliasBean>> e() {
        return this.f78586g;
    }

    public void f(@NonNull TssDeviceBean tssDeviceBean, @NonNull List<TssDeviceBean> list) {
        z.fromCallable(new g(this, tssDeviceBean, list)).subscribeOn(b.d()).subscribe();
    }
}
