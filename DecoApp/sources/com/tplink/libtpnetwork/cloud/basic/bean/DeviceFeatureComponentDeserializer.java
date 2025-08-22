package com.tplink.libtpnetwork.cloud.basic.bean;

import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import java.lang.reflect.Type;

public class DeviceFeatureComponentDeserializer implements h<DeviceFeatureComponentBean> {
    public DeviceFeatureComponentBean deserialize(i iVar, Type type, g gVar) throws JsonParseException {
        return iVar.K() ? (DeviceFeatureComponentBean) gVar.b(iVar.t(), DeviceFeatureComponentBean.class) : new DeviceFeatureComponentBean();
    }
}
