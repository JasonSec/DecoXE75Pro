package com.tplink.cloud.bean.push;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import com.tplink.cloud.bean.push.params.SubscribeItemParams;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SubscribeMessageAdapter extends TypeAdapter<List<SubscribeItemParams>> {
    private static final String SUBSCRIBE_MESSAGE_SEPARATOR = ":";

    public List<SubscribeItemParams> read(a aVar) throws IOException {
        HashMap hashMap = new HashMap();
        aVar.a();
        while (aVar.q()) {
            String N = aVar.N();
            if (N.contains(SUBSCRIBE_MESSAGE_SEPARATOR)) {
                String[] split = N.split(SUBSCRIBE_MESSAGE_SEPARATOR);
                SubscribeItemParams subscribeItemParams = (SubscribeItemParams) hashMap.get(split[0]);
                if (subscribeItemParams == null) {
                    subscribeItemParams = new SubscribeItemParams();
                    subscribeItemParams.setDeviceId(split[0]);
                    hashMap.put(split[0], subscribeItemParams);
                }
                subscribeItemParams.addMessageType(split[1]);
            }
        }
        aVar.N();
        aVar.j();
        return new ArrayList(hashMap.values());
    }

    public void write(c cVar, List<SubscribeItemParams> list) throws IOException {
        cVar.e();
        for (SubscribeItemParams next : list) {
            for (String str : next.getMessageTypeList()) {
                cVar.l0(next.getDeviceId() + SUBSCRIBE_MESSAGE_SEPARATOR + str);
            }
        }
        cVar.j();
    }
}
