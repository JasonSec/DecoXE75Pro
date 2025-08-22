package com.tplink.tpm5.component.more.managers.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerConfigBean;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermission;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionV2Bean;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerRoleBean;
import com.tplink.tpm5.component.more.managers.repository.bo.params.ModifyManagerPermissionParams;
import com.tplink.tpm5.component.more.managers.repository.bo.params.ModifyManagerPermissionV2Params;
import com.tplink.tpm5.component.more.managers.repository.bo.params.RemoveManagerPermissionParams;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ol.g;
import org.jetbrains.annotations.NotNull;

public class l extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<ManagerPermission>> f63850a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<ManagerPermissionV2Bean>> f63851b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    private ManagerPermission f63852c = null;

    /* renamed from: d  reason: collision with root package name */
    private ManagerPermission f63853d = null;

    /* renamed from: e  reason: collision with root package name */
    private ManagerPermissionV2Bean f63854e = new ManagerPermissionV2Bean();

    /* renamed from: f  reason: collision with root package name */
    private ManagerPermissionV2Bean f63855f = new ManagerPermissionV2Bean();

    protected l(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermission A(ManagerPermission managerPermission, Throwable th2) throws Exception {
        this.f63852c = managerPermission;
        ManagerPermission clone = managerPermission.clone();
        this.f63853d = clone;
        return clone;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermissionV2Bean B(ManagerConfigBean managerConfigBean) throws Exception {
        L(managerConfigBean);
        return this.f63854e.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermissionV2Bean C(Boolean bool) throws Exception {
        return this.f63854e.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermissionV2Bean D(Throwable th2) throws Exception {
        K();
        return this.f63854e.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermissionV2Bean E(Throwable th2) throws Exception {
        K();
        return this.f63854e.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermissionV2Bean F(List list) throws Exception {
        M(list);
        return this.f63854e.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermissionV2Bean G(Boolean bool) throws Exception {
        return this.f63854e.clone();
    }

    private void K() {
        ManagerPermissionV2Bean managerPermissionV2Bean = this.f63855f;
        if (managerPermissionV2Bean != null) {
            this.f63854e = managerPermissionV2Bean.clone();
        }
    }

    private void L(ManagerConfigBean managerConfigBean) {
        boolean z10;
        if (this.f63854e.getManagerConfigList() == null) {
            this.f63854e.setManagerConfigList(new ArrayList());
        }
        Iterator<ManagerConfigBean> it2 = this.f63854e.getManagerConfigList().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            }
            ManagerConfigBean next = it2.next();
            if (managerConfigBean.getUsername().equals(next.getUsername())) {
                next.setDeviceSettings(managerConfigBean.getDeviceSettings());
                next.setHomeshieldFeatures(managerConfigBean.getHomeshieldFeatures());
                z10 = true;
                break;
            }
        }
        if (!z10) {
            this.f63854e.getManagerConfigList().add(managerConfigBean);
        }
    }

    private void M(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (this.f63854e.getManagerConfigList() != null) {
            for (ManagerConfigBean next : this.f63854e.getManagerConfigList()) {
                if (!list.contains(next.getUsername())) {
                    arrayList.add(next);
                }
            }
            this.f63854e.getManagerConfigList().clear();
            this.f63854e.getManagerConfigList().addAll(arrayList);
        }
    }

    private void p() {
        ManagerPermissionV2Bean managerPermissionV2Bean = this.f63854e;
        if (managerPermissionV2Bean != null) {
            this.f63855f = managerPermissionV2Bean.clone();
        }
    }

    private ModifyManagerPermissionParams q(List<ManagerRoleBean> list) {
        for (ManagerRoleBean next : list) {
            Iterator<ManagerRoleBean> it2 = this.f63852c.getManagerRoleList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ManagerRoleBean next2 = it2.next();
                if (next.getRole() == next2.getRole()) {
                    next2.setEnable(next.isEnable());
                    break;
                }
            }
        }
        this.f63853d = this.f63852c.clone();
        return new ModifyManagerPermissionParams(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermission w(ManagerPermission managerPermission) throws Exception {
        this.f63852c = managerPermission;
        ManagerPermission clone = managerPermission.clone();
        this.f63853d = clone;
        return clone;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermissionV2Bean x(ManagerPermissionV2Bean managerPermissionV2Bean) throws Exception {
        this.f63854e = managerPermissionV2Bean;
        p();
        return this.f63854e.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermission y() throws Exception {
        return this.f63853d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerPermission z(Boolean bool) throws Exception {
        return this.f63853d;
    }

    public a H(@NotNull List<ManagerRoleBean> list) {
        return postRequestForSet(r.f56393p2, q(list), Boolean.class, ManagerPermission.class, Boolean.TRUE, new j(this), new k(this), new b(this, this.f63852c.clone()), (String) null, this.f63850a).t0();
    }

    public a I(@NotNull ManagerConfigBean managerConfigBean) {
        p();
        return postRequestForSet(r.f56415r2, new ModifyManagerPermissionV2Params(Collections.singletonList(managerConfigBean)), Boolean.class, ManagerPermissionV2Bean.class, Boolean.TRUE, new c(this, managerConfigBean), new d(this), new e(this), (String) null, this.f63851b).t0();
    }

    public a J(@NotNull List<String> list) {
        p();
        return postRequestForSet(r.f56426s2, new RemoveManagerPermissionParams(list), Boolean.class, ManagerPermissionV2Bean.class, Boolean.TRUE, new f(this, list), new g(this), new h(this), (String) null, this.f63851b).t0();
    }

    public ManagerPermission r() {
        ManagerPermission managerPermission = this.f63852c;
        if (managerPermission == null) {
            return null;
        }
        if (this.f63853d == null) {
            this.f63853d = managerPermission.clone();
        }
        return this.f63853d;
    }

    public LiveData<k<ManagerPermission>> s() {
        return this.f63850a;
    }

    public z<ManagerPermission> t() {
        return postRequestForGet(r.f56382o2, null, ManagerPermission.class, new a(this), (g<Throwable>) null, (String) null, this.f63850a).N1();
    }

    public LiveData<k<ManagerPermissionV2Bean>> u() {
        return this.f63851b;
    }

    public z<ManagerPermissionV2Bean> v() {
        return postRequestForGet(r.f56404q2, null, ManagerPermissionV2Bean.class, new i(this), (g<Throwable>) null, (String) null, this.f63851b).N1();
    }
}
