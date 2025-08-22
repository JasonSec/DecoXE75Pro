package com.tplink.apps.network.kasa.base.protocol;

import android.util.Log;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.d;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.k;
import java.lang.reflect.Type;

@JsonAdapter(ResponseDeserializer.class)
public abstract class Response {
    private String uri = getClass().getName();

    public static final class ResponseDeserializer implements h<Response> {
        public Response deserialize(i iVar, Type type, g gVar) throws JsonParseException {
            k t10 = iVar.t();
            if (!t10.d0("data")) {
                return null;
            }
            k b02 = t10.b0("data");
            String O = com.tplink.apps.network.kasa.util.g.O(b02, "uri");
            if (com.tplink.apps.network.kasa.util.g.Z(O)) {
                return null;
            }
            try {
                return (Response) new d().d().i(b02, Class.forName(O));
            } catch (ClassNotFoundException e10) {
                Log.e(com.tplink.apps.network.kasa.util.g.v(e10), e10.toString());
                return null;
            }
        }
    }

    public String getUri() {
        return this.uri;
    }
}
