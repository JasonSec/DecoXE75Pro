package com.tplink.tpm5.component.onboarding.content;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import com.tplink.tpm5.component.smart.client.repository.bo.IotExposeUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import rd.b;

public class OnboardingDeviceListAdapter extends TypeAdapter<List<IotClientBean>> {
    public List<IotClientBean> read(a aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.q()) {
            aVar.c();
            aVar.D();
            arrayList.add(IotExposeUtil.toIotDeviceBean((BaseIotDeviceBean) b.a().n(aVar.N(), BaseIotDeviceBean.class)));
            aVar.l();
        }
        aVar.j();
        return arrayList;
    }

    public void write(c cVar, List<IotClientBean> list) throws IOException {
        cVar.e();
        for (IotClientBean parseIotDeviceBean : list) {
            cVar.g();
            cVar.y("baseIoTDeviceBeanStr").l0(b.a().z(IotExposeUtil.parseIotDeviceBean(parseIotDeviceBean)));
            cVar.l();
        }
        cVar.j();
    }
}
