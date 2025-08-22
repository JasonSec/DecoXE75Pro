package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureComponentDeserializer;", "Lcom/google/gson/h;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureComponentBean;", "Lcom/google/gson/i;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/g;", "context", "deserialize", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class DeviceFeatureComponentDeserializer implements h<DeviceFeatureComponentBean> {
    @NotNull
    public DeviceFeatureComponentBean deserialize(@NotNull i iVar, @NotNull Type type, @NotNull g gVar) throws JsonParseException {
        f0.p(iVar, "json");
        f0.p(type, "typeOfT");
        f0.p(gVar, "context");
        if (!iVar.K()) {
            return new DeviceFeatureComponentBean((List) null, (List) null, 3, (u) null);
        }
        Object b10 = gVar.b(iVar.t(), DeviceFeatureComponentBean.class);
        f0.o(b10, "{\n            context.de…a\n            )\n        }");
        return (DeviceFeatureComponentBean) b10;
    }
}
