package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.l;
import java.io.IOException;

interface w2<T> {
    void a(T t10, T t11);

    void b(T t10);

    boolean c(T t10);

    int d(T t10);

    T e();

    boolean equals(T t10, T t11);

    void f(T t10, v2 v2Var, o0 o0Var) throws IOException;

    void g(T t10, Writer writer) throws IOException;

    void h(T t10, byte[] bArr, int i10, int i11, l.b bVar) throws IOException;

    int hashCode(T t10);
}
