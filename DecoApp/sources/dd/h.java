package dd;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.DiscoverEntranceResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import io.reactivex.z;
import java.util.List;
import retrofit2.s;

public interface h {
    void a(String str);

    void b(String str);

    z<s<ShowedTaskResult>> c(String str, String str2);

    void clear();

    void d(String str, String str2, e eVar);

    void e(Event event);

    z<CanaryUserStatus> f(String str, String str2, String str3, String str4);

    void g(String str);

    z<s<CanaryUserStatus>> h(String str, String str2);

    void i(String str, String str2, e eVar, boolean z10);

    z<TokenInfo> j(String str);

    z<s<DiscoverEntranceResult>> k(String str, long j10, int i10, String str2);

    void l(Event event, int i10);

    void m(String str);

    z<s<MaterialsResult>> n(String str, String str2);

    z<s<CanaryUserStatus>> o(List<String> list, String str);
}
