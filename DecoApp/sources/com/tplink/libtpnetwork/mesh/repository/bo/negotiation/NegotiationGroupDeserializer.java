package com.tplink.libtpnetwork.mesh.repository.bo.negotiation;

import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import java.lang.reflect.Type;

public class NegotiationGroupDeserializer implements h<NegotiationGroupBean> {
    public NegotiationGroupBean deserialize(i iVar, Type type, g gVar) throws JsonParseException {
        return iVar.K() ? (NegotiationGroupBean) gVar.b(iVar.t(), NegotiationGroupBean.class) : new NegotiationGroupBean();
    }
}
