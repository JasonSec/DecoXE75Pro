package com.tplink.tdp.codec;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.d;
import java.lang.reflect.Type;
import pe.g;
import pe.i;
import pe.j;
import rd.a;

public class b<T extends i> implements c<T> {
    private static final Gson UNIFIED_GSON = new d().e().d();
    protected byte[] dataEncode = null;
    protected final Class<T> payloadClazz;
    protected final String requestData;

    public b(Class<T> cls, String str) {
        this.payloadClazz = cls;
        this.requestData = str;
    }

    public T decode(g<T> gVar, byte[] bArr) {
        try {
            TDPResult tDPResult = (TDPResult) UNIFIED_GSON.o(new String(bArr), new a(TDPResult.class, new Class[]{this.payloadClazz}, (Type) null));
            if (tDPResult.getResult() != null) {
                ((i) tDPResult.getResult()).setTtl(System.currentTimeMillis());
            }
            if (tDPResult.getErrorCode() == 0) {
                return (i) tDPResult.getResult();
            }
        } catch (JsonSyntaxException unused) {
        }
        return null;
    }

    public byte[] encode(g<T> gVar) {
        if (this.dataEncode == null) {
            this.dataEncode = new d(this.requestData, (j) null).a();
        }
        return this.dataEncode;
    }
}
