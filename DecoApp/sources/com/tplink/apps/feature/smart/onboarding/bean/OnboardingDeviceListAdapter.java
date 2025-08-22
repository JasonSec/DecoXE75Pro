package com.tplink.apps.feature.smart.onboarding.bean;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.c;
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
            arrayList.add(c.c((com.tplink.apps.data.iot.client.model.a) b.a().n(aVar.N(), com.tplink.apps.data.iot.client.model.a.class)));
            aVar.l();
        }
        aVar.j();
        return arrayList;
    }

    public void write(com.google.gson.stream.c cVar, List<IotClientBean> list) throws IOException {
        cVar.e();
        for (IotClientBean b10 : list) {
            cVar.g();
            cVar.y("baseIoTDeviceBeanStr").l0(b.a().z(c.b(b10)));
            cVar.l();
        }
        cVar.j();
    }
}
