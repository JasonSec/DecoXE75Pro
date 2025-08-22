package com.tplink.tpm5.component.more.systemtime.repository.bo;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;

public class SystemRegionAdapter extends TypeAdapter<String> {
    private static final String EUROPE_KIEV_REGION = "Europe/Kiev";
    private static final String EUROPE_KYIV_REGION = "Europe/Kyiv";

    public String read(a aVar) throws IOException {
        String N = aVar.N();
        return EUROPE_KIEV_REGION.equals(N) ? EUROPE_KYIV_REGION : N;
    }

    public void write(c cVar, String str) throws IOException {
        if (str != null) {
            if (EUROPE_KYIV_REGION.equals(str)) {
                str = EUROPE_KIEV_REGION;
            }
            cVar.l0(str);
        }
    }
}
