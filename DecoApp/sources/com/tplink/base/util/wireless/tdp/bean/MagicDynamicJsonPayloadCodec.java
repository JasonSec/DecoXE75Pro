package com.tplink.base.util.wireless.tdp.bean;

import com.tplink.tdp.codec.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.i;
import pe.j;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001f\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0005\u001a\u00020\u0004H\u0014¨\u0006\f"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/MagicDynamicJsonPayloadCodec;", "Lpe/i;", "T", "Lcom/tplink/tdp/codec/a;", "Lpe/j;", "buildMagicConfig", "Ljava/lang/Class;", "payloadClazz", "", "requestData", "<init>", "(Ljava/lang/Class;Ljava/lang/String;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class MagicDynamicJsonPayloadCodec<T extends i> extends a<T> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MagicDynamicJsonPayloadCodec(@NotNull Class<T> cls, @Nullable String str) {
        super(cls, str);
        f0.p(cls, "payloadClazz");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public j buildMagicConfig() {
        return new j((String) null, (byte) 2, true, (List<String>) null, new ArrayList());
    }
}
