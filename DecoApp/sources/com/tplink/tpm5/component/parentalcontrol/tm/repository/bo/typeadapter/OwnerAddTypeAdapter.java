package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OwnerAddTypeAdapter extends TypeAdapter<List<String>> {
    public List<String> read(a aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.q()) {
            aVar.c();
            aVar.D();
            arrayList.add(aVar.N());
            aVar.l();
        }
        aVar.j();
        return arrayList;
    }

    public void write(c cVar, List<String> list) throws IOException {
        cVar.e();
        for (String l02 : list) {
            cVar.g();
            cVar.y(AtHomeBaseActivity.S).l0(l02);
            cVar.l();
        }
        cVar.j();
    }
}
