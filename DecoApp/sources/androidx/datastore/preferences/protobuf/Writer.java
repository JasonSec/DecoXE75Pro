package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.s1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

interface Writer {

    public enum FieldOrder {
        ASCENDING,
        DESCENDING
    }

    @Deprecated
    void A(int i10) throws IOException;

    void B(int i10, List<Long> list, boolean z10) throws IOException;

    void C(int i10, List<Integer> list, boolean z10) throws IOException;

    void D(int i10, List<Boolean> list, boolean z10) throws IOException;

    @Deprecated
    void E(int i10, Object obj) throws IOException;

    void F(int i10, float f10) throws IOException;

    @Deprecated
    void G(int i10) throws IOException;

    void H(int i10, List<Integer> list, boolean z10) throws IOException;

    void I(int i10, int i11) throws IOException;

    void J(int i10, List<Long> list, boolean z10) throws IOException;

    void K(int i10, List<Double> list, boolean z10) throws IOException;

    void L(int i10, int i11) throws IOException;

    void M(int i10, List<ByteString> list) throws IOException;

    @Deprecated
    void N(int i10, List<?> list, w2 w2Var) throws IOException;

    void O(int i10, ByteString byteString) throws IOException;

    void P(int i10, Object obj, w2 w2Var) throws IOException;

    <K, V> void Q(int i10, s1.b<K, V> bVar, Map<K, V> map) throws IOException;

    @Deprecated
    void R(int i10, Object obj, w2 w2Var) throws IOException;

    void S(int i10, List<?> list, w2 w2Var) throws IOException;

    void a(int i10, List<Float> list, boolean z10) throws IOException;

    void b(int i10, Object obj) throws IOException;

    void c(int i10, int i11) throws IOException;

    @Deprecated
    void d(int i10, List<?> list) throws IOException;

    void e(int i10, List<String> list) throws IOException;

    void f(int i10, String str) throws IOException;

    void g(int i10, long j10) throws IOException;

    void h(int i10, List<Integer> list, boolean z10) throws IOException;

    void i(int i10, int i11) throws IOException;

    void j(int i10, long j10) throws IOException;

    void k(int i10, List<Integer> list, boolean z10) throws IOException;

    void l(int i10, List<Integer> list, boolean z10) throws IOException;

    void m(int i10, List<Long> list, boolean z10) throws IOException;

    void n(int i10, long j10) throws IOException;

    void o(int i10, List<Integer> list, boolean z10) throws IOException;

    void p(int i10, int i11) throws IOException;

    void q(int i10, double d10) throws IOException;

    void r(int i10, List<Long> list, boolean z10) throws IOException;

    void s(int i10, List<Long> list, boolean z10) throws IOException;

    void t(int i10, long j10) throws IOException;

    FieldOrder u();

    void v(int i10, List<?> list) throws IOException;

    void w(int i10, Object obj) throws IOException;

    void x(int i10, long j10) throws IOException;

    void y(int i10, boolean z10) throws IOException;

    void z(int i10, int i11) throws IOException;
}
