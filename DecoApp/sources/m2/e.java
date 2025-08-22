package m2;

import android.graphics.DashPathEffect;
import android.graphics.Typeface;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.g;
import java.util.List;
import o2.a;

public interface e<T extends Entry> {
    void A(boolean z10);

    float A0();

    Typeface B();

    boolean D(T t10);

    int E(int i10);

    int E0(int i10);

    boolean F(T t10);

    void H(float f10);

    List<Integer> I();

    boolean J0();

    boolean K0(T t10);

    void L(float f10, float f11);

    int L0(float f10, float f11, DataSet.Rounding rounding);

    List<T> N(float f10);

    void N0(l lVar);

    void O();

    T O0(float f10, float f11, DataSet.Rounding rounding);

    List<a> P();

    boolean S();

    void T0(List<Integer> list);

    YAxis.AxisDependency U();

    void U0(g gVar);

    boolean V(int i10);

    void W(boolean z10);

    float Z0();

    void b(boolean z10);

    void clear();

    void d(YAxis.AxisDependency axisDependency);

    float f();

    int f1();

    int g(T t10);

    g g1();

    int getColor();

    float i0();

    boolean i1();

    boolean isVisible();

    boolean k0(float f10);

    void k1(T t10);

    a l1(int i10);

    Legend.LegendForm m();

    DashPathEffect m0();

    T n0(float f10, float f11);

    void n1(String str);

    String o();

    float p();

    boolean p0();

    void q0(Typeface typeface);

    boolean removeFirst();

    boolean removeLast();

    int s(int i10);

    int s0();

    void setVisible(boolean z10);

    l u();

    a u0();

    T w(int i10);

    void w0(int i10);

    float x();

    float y0();
}
