package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPBlockStatus;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FilterCategoryTypeAdapter extends TypeAdapter<Map<String, EnumTMPBlockStatus>> {
    public Map<String, EnumTMPBlockStatus> read(a aVar) throws IOException {
        HashMap hashMap = new HashMap();
        aVar.a();
        while (aVar.q()) {
            aVar.c();
            hashMap.put(aVar.D(), EnumTMPBlockStatus.fromString(aVar.N()));
            aVar.l();
        }
        aVar.j();
        return hashMap;
    }

    public void write(c cVar, Map<String, EnumTMPBlockStatus> map) throws IOException {
        cVar.e();
        for (Map.Entry next : map.entrySet()) {
            cVar.g();
            cVar.y((String) next.getKey()).l0(((EnumTMPBlockStatus) next.getValue()).getName());
            cVar.l();
        }
        cVar.j();
    }
}
