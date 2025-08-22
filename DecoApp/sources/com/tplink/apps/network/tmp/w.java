package com.tplink.apps.network.tmp;

import com.google.gson.Gson;
import com.google.gson.d;
import com.google.gson.internal.bind.TypeAdapters;
import com.tplink.apps.extensions.json.IntegerCompatTypeAdapter;
import com.tplink.apps.extensions.json.JsonObjectCompatTypeAdapterFactory;
import com.tplink.apps.extensions.json.LongCompatTypeAdapter;
import com.tplink.libtputility.tlv.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\"\"\u0010\u0005\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00008\u0000X\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004\"\"\u0010\n\u001a\n \u0001*\u0004\u0018\u00010\u00060\u00068\u0000X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "a", "Lcom/google/gson/Gson;", "()Lcom/google/gson/Gson;", "UNIFIED_GSON", "Lcom/tplink/libtputility/tlv/a;", "b", "Lcom/tplink/libtputility/tlv/a;", "()Lcom/tplink/libtputility/tlv/a;", "UNIFIED_TLV", "tmp_release"}, k = 2, mv = {1, 7, 1})
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private static final Gson f45000a;

    /* renamed from: b  reason: collision with root package name */
    private static final a f45001b = new a.C0455a().a();

    static {
        d e10 = new d().e();
        Class cls = Integer.TYPE;
        d l10 = e10.l(TypeAdapters.c(cls, cls, new IntegerCompatTypeAdapter()));
        Class cls2 = Long.TYPE;
        f45000a = l10.l(TypeAdapters.c(cls2, cls2, new LongCompatTypeAdapter())).l(new JsonObjectCompatTypeAdapterFactory()).d();
    }

    public static final Gson a() {
        return f45000a;
    }

    public static final a b() {
        return f45001b;
    }
}
