package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.s1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

interface v2 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f10801a = Integer.MAX_VALUE;

    /* renamed from: b  reason: collision with root package name */
    public static final int f10802b = 0;

    void A(List<String> list) throws IOException;

    void B(List<Float> list) throws IOException;

    boolean C();

    boolean D() throws IOException;

    int E() throws IOException;

    void F(List<ByteString> list) throws IOException;

    void G(List<Double> list) throws IOException;

    long H() throws IOException;

    String I() throws IOException;

    <T> T J(w2<T> w2Var, o0 o0Var) throws IOException;

    <T> void K(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException;

    @Deprecated
    <T> T L(w2<T> w2Var, o0 o0Var) throws IOException;

    <T> T M(Class<T> cls, o0 o0Var) throws IOException;

    @Deprecated
    <T> void N(List<T> list, Class<T> cls, o0 o0Var) throws IOException;

    @Deprecated
    <T> T O(Class<T> cls, o0 o0Var) throws IOException;

    <T> void P(List<T> list, Class<T> cls, o0 o0Var) throws IOException;

    <K, V> void Q(Map<K, V> map, s1.b<K, V> bVar, o0 o0Var) throws IOException;

    @Deprecated
    <T> void R(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException;

    long a() throws IOException;

    void b(List<Integer> list) throws IOException;

    void c(List<Long> list) throws IOException;

    boolean d() throws IOException;

    long e() throws IOException;

    void f(List<Long> list) throws IOException;

    int g() throws IOException;

    int getTag();

    void h(List<Long> list) throws IOException;

    void i(List<Integer> list) throws IOException;

    int j() throws IOException;

    int k() throws IOException;

    void l(List<Boolean> list) throws IOException;

    void m(List<String> list) throws IOException;

    ByteString n() throws IOException;

    int o() throws IOException;

    void p(List<Long> list) throws IOException;

    void q(List<Integer> list) throws IOException;

    long r() throws IOException;

    double readDouble() throws IOException;

    float readFloat() throws IOException;

    void s(List<Integer> list) throws IOException;

    int t() throws IOException;

    void u(List<Long> list) throws IOException;

    void v(List<Integer> list) throws IOException;

    void w(List<Integer> list) throws IOException;

    long x() throws IOException;

    String y() throws IOException;

    int z() throws IOException;
}
