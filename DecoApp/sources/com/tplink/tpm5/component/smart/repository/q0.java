package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.space.IoTClientSpaceBean;
import com.tplink.tpm5.component.smart.space.repository.bo.DeviceInfoBean;
import com.tplink.tpm5.component.smart.space.repository.bo.IotInfoBean;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import com.tplink.tpm5.component.smart.space.repository.bo.result.ObtainSpaceResult;
import j5.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0000*\u00020\u0001\u001a\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004*\b\u0012\u0004\u0012\u00020\u00010\u0004\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006\u001a\n\u0010\t\u001a\u00020\u0006*\u00020\u0007\u001a\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004\u001a\u001a\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u001a\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004*\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0004\u001a\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0004*\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u001a\n\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/data/iot/client/model/space/SpaceBean;", "Lcom/tplink/tpm5/component/smart/space/repository/bo/SpaceBean;", "d", "g", "", "j", "Lcom/tplink/apps/data/iot/client/model/space/IotInfoBean;", "Lcom/tplink/tpm5/component/smart/space/repository/bo/IotInfoBean;", "b", "f", "c", "i", "Lcom/tplink/apps/data/iot/client/model/space/IoTClientSpaceBean;", "Lcom/tplink/tpm5/component/smart/space/repository/bo/DeviceInfoBean;", "a", "h", "Lcom/tplink/tpm5/component/smart/space/repository/bo/result/ObtainSpaceResult;", "Lj5/a;", "e", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class q0 {
    @NotNull
    public static final List<DeviceInfoBean> a(@Nullable List<? extends IoTClientSpaceBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (IoTClientSpaceBean ioTClientSpaceBean : list) {
                DeviceInfoBean deviceInfoBean = new DeviceInfoBean();
                f0.m(ioTClientSpaceBean);
                deviceInfoBean.setMac(ioTClientSpaceBean.getMac());
                deviceInfoBean.setSpaceId(ioTClientSpaceBean.getSpaceId());
                arrayList.add(deviceInfoBean);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final IotInfoBean b(@NotNull com.tplink.apps.data.iot.client.model.space.IotInfoBean iotInfoBean) {
        f0.p(iotInfoBean, "<this>");
        IotInfoBean iotInfoBean2 = new IotInfoBean();
        iotInfoBean2.setIotDeviceId(iotInfoBean.getIotDeviceId());
        iotInfoBean2.setSpaceId(iotInfoBean.getSpaceId());
        EnumIotModuleType module = iotInfoBean.getModule();
        f0.o(module, "this.module");
        iotInfoBean2.setModule(x.h(module));
        EnumIotCategoryType category = iotInfoBean.getCategory();
        f0.o(category, "this.category");
        iotInfoBean2.setCategory(x.g(category));
        return iotInfoBean2;
    }

    @Nullable
    public static final List<IotInfoBean> c(@Nullable List<? extends com.tplink.apps.data.iot.client.model.space.IotInfoBean> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (com.tplink.apps.data.iot.client.model.space.IotInfoBean iotInfoBean : list) {
            f0.m(iotInfoBean);
            arrayList.add(b(iotInfoBean));
        }
        return arrayList;
    }

    @NotNull
    public static final SpaceBean d(@NotNull com.tplink.apps.data.iot.client.model.space.SpaceBean spaceBean) {
        f0.p(spaceBean, "<this>");
        SpaceBean spaceBean2 = new SpaceBean();
        spaceBean2.setSpaceId(spaceBean.getSpaceId());
        spaceBean2.setName(spaceBean.getName());
        List<com.tplink.apps.data.iot.client.model.space.IotInfoBean> iotInfoList = spaceBean.getIotInfoList();
        spaceBean2.setIotInfoList(iotInfoList != null ? c(iotInfoList) : null);
        spaceBean2.setAvatar(spaceBean.getAvatar());
        spaceBean2.setDefaultAvatar(spaceBean.isDefaultAvatar());
        return spaceBean2;
    }

    @NotNull
    public static final a e(@NotNull ObtainSpaceResult obtainSpaceResult) {
        f0.p(obtainSpaceResult, "<this>");
        a aVar = new a();
        aVar.c(obtainSpaceResult.getMaxSpaceCount());
        List<SpaceBean> spaceBeanList = obtainSpaceResult.getSpaceBeanList();
        f0.o(spaceBeanList, "this.spaceBeanList");
        aVar.d(j(spaceBeanList));
        return aVar;
    }

    @NotNull
    public static final com.tplink.apps.data.iot.client.model.space.IotInfoBean f(@NotNull IotInfoBean iotInfoBean) {
        f0.p(iotInfoBean, "<this>");
        com.tplink.apps.data.iot.client.model.space.IotInfoBean iotInfoBean2 = new com.tplink.apps.data.iot.client.model.space.IotInfoBean();
        iotInfoBean2.setIotDeviceId(iotInfoBean.getIotDeviceId());
        iotInfoBean2.setSpaceId(iotInfoBean.getSpaceId());
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType module = iotInfoBean.getModule();
        f0.o(module, "this.module");
        iotInfoBean2.setModule(x.w(module));
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType category = iotInfoBean.getCategory();
        f0.o(category, "this.category");
        iotInfoBean2.setCategory(x.v(category));
        return iotInfoBean2;
    }

    @NotNull
    public static final com.tplink.apps.data.iot.client.model.space.SpaceBean g(@NotNull SpaceBean spaceBean) {
        f0.p(spaceBean, "<this>");
        com.tplink.apps.data.iot.client.model.space.SpaceBean spaceBean2 = new com.tplink.apps.data.iot.client.model.space.SpaceBean();
        spaceBean2.setSpaceId(spaceBean.getSpaceId());
        spaceBean2.setName(spaceBean.getName());
        List<IotInfoBean> iotInfoList = spaceBean.getIotInfoList();
        spaceBean2.setIotInfoList(iotInfoList != null ? i(iotInfoList) : null);
        spaceBean2.setAvatar(spaceBean.getAvatar());
        spaceBean2.setDefaultAvatar(spaceBean.isDefaultAvatar());
        return spaceBean2;
    }

    @NotNull
    public static final List<IoTClientSpaceBean> h(@Nullable List<? extends DeviceInfoBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (DeviceInfoBean deviceInfoBean : list) {
                IoTClientSpaceBean ioTClientSpaceBean = new IoTClientSpaceBean();
                ioTClientSpaceBean.setMac(deviceInfoBean.getMac());
                ioTClientSpaceBean.setSpaceId(deviceInfoBean.getSpaceId());
                arrayList.add(ioTClientSpaceBean);
            }
        }
        return arrayList;
    }

    @Nullable
    public static final List<com.tplink.apps.data.iot.client.model.space.IotInfoBean> i(@Nullable List<? extends IotInfoBean> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (IotInfoBean f10 : list) {
            arrayList.add(f(f10));
        }
        return arrayList;
    }

    @NotNull
    public static final List<com.tplink.apps.data.iot.client.model.space.SpaceBean> j(@NotNull List<? extends SpaceBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (SpaceBean g10 : list) {
            arrayList.add(g(g10));
        }
        return arrayList;
    }
}
