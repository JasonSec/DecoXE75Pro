package k5;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.cloud.context.TCAccountBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u0002H&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H&J\b\u0010\u000f\u001a\u00020\u000bH&J\b\u0010\u0010\u001a\u00020\u000bH&J\b\u0010\u0011\u001a\u00020\u000bH&J\b\u0010\u0012\u001a\u00020\u000bH&J\b\u0010\u0013\u001a\u00020\u000bH&J\b\u0010\u0014\u001a\u00020\u000bH&J\b\u0010\u0015\u001a\u00020\u000bH&J\b\u0010\u0016\u001a\u00020\u000bH&J\b\u0010\u0017\u001a\u00020\u000bH&J\b\u0010\u0018\u001a\u00020\u000bH&J\b\u0010\u0019\u001a\u00020\u000bH&J\b\u0010\u001a\u001a\u00020\u000bH&J\b\u0010\u001b\u001a\u00020\u000bH&J\b\u0010\u001c\u001a\u00020\u000bH&J\b\u0010\u001d\u001a\u00020\u000bH&J\b\u0010\u001e\u001a\u00020\u000bH&J\b\u0010\u001f\u001a\u00020\u000bH&J\b\u0010 \u001a\u00020\u000bH&J\b\u0010!\u001a\u00020\u000bH&J\b\u0010\"\u001a\u00020\u000bH&J\b\u0010#\u001a\u00020\u000bH&J\b\u0010$\u001a\u00020\u000bH&J\b\u0010%\u001a\u00020\u000bH&J\b\u0010&\u001a\u00020\u000bH&J\b\u0010'\u001a\u00020\u000bH&J\b\u0010(\u001a\u00020\u000bH&J\b\u0010)\u001a\u00020\u000bH&J\b\u0010*\u001a\u00020\u000bH&J\b\u0010+\u001a\u00020\u000bH&J\b\u0010,\u001a\u00020\u000bH&J\b\u0010-\u001a\u00020\u000bH&J\b\u0010.\u001a\u00020\u000bH&J\b\u0010/\u001a\u00020\u000bH&J\b\u00101\u001a\u000200H&J\b\u00102\u001a\u00020\u000bH&J\b\u00103\u001a\u00020\u000bH&J\b\u00105\u001a\u000204H&J\u0014\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u000406H&J\u0016\u0010:\u001a\u00020\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u0002070\u0004H&J\u0016\u0010<\u001a\u00020\u00022\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H&J\u0016\u0010=\u001a\u00020\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u0002070\u0004H&J\u0016\u0010?\u001a\u00020\u00022\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H&J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u0002070\u0004H&J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u0002070\u0004H&J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u0002070\u0004H&J\b\u0010C\u001a\u00020\u000bH&J\b\u0010D\u001a\u00020\u0007H&J\b\u0010E\u001a\u00020\u0007H&J\b\u0010F\u001a\u00020\u000bH&J\u000e\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000b0GH&J\b\u0010I\u001a\u00020\u000bH&J\u000e\u0010J\u001a\b\u0012\u0004\u0012\u0002040\u0004H&J\b\u0010K\u001a\u00020\u000bH&J\b\u0010L\u001a\u00020\u000bH&J\b\u0010M\u001a\u00020\u000bH&¨\u0006NÀ\u0006\u0003"}, d2 = {"Lk5/b;", "", "Lio/reactivex/a;", "C", "", "Li5/b;", "N", "", "K", "", "P", "", "H", "D", "e0", "f", "b0", "I", "z", "g0", "c0", "U", "M", "v", "c", "J", "p", "X", "R", "q", "m", "o", "E", "l", "Y", "a0", "u", "t", "s", "L", "F", "j0", "W", "A", "B", "r", "G", "h", "Lcom/tplink/cloud/context/TCAccountBean;", "d", "Q", "y", "Li5/a;", "d0", "Lio/reactivex/z;", "Lcom/tplink/apps/data/iot/client/model/network/SimpleClientBean;", "a", "blockBeanList", "i0", "allowList", "T", "i", "unblockLis", "w", "V", "j", "b", "h0", "Z", "n", "f0", "Landroidx/lifecycle/LiveData;", "k", "x", "S", "g", "e", "O", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public interface b {
    boolean A();

    boolean B();

    @NotNull
    a C();

    @NotNull
    a D();

    boolean E();

    boolean F();

    boolean G();

    boolean H();

    boolean I();

    boolean J();

    int K();

    boolean L();

    boolean M();

    @NotNull
    List<i5.b> N();

    boolean O();

    @NotNull
    String P();

    boolean Q();

    boolean R();

    @NotNull
    List<i5.a> S();

    @NotNull
    a T(@NotNull List<String> list);

    boolean U();

    @NotNull
    List<SimpleClientBean> V();

    boolean W();

    boolean X();

    boolean Y();

    int Z();

    @NotNull
    z<List<SimpleClientBean>> a();

    boolean a0();

    @NotNull
    List<SimpleClientBean> b();

    boolean b0();

    boolean c();

    boolean c0();

    @NotNull
    TCAccountBean d();

    @NotNull
    i5.a d0();

    boolean e();

    @NotNull
    List<String> e0();

    boolean f();

    boolean f0();

    boolean g();

    boolean g0();

    boolean h();

    boolean h0();

    @NotNull
    a i(@NotNull List<? extends SimpleClientBean> list);

    @NotNull
    a i0(@NotNull List<? extends SimpleClientBean> list);

    @NotNull
    List<SimpleClientBean> j();

    boolean j0();

    @NotNull
    LiveData<Boolean> k();

    boolean l();

    boolean m();

    int n();

    boolean o();

    boolean p();

    boolean q();

    boolean r();

    boolean s();

    boolean t();

    boolean u();

    boolean v();

    @NotNull
    a w(@NotNull List<String> list);

    boolean x();

    boolean y();

    boolean z();
}
