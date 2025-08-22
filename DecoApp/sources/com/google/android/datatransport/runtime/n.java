package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.a;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;
import java.io.IOException;
import java.io.OutputStream;

@Encodable
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    private static final ProtobufEncoder f21214a = ProtobufEncoder.builder().configureWith(a.f21058b).build();

    private n() {
    }

    public static void a(Object obj, OutputStream outputStream) throws IOException {
        f21214a.encode(obj, outputStream);
    }

    public static byte[] b(Object obj) {
        return f21214a.encode(obj);
    }

    public abstract a c();
}
