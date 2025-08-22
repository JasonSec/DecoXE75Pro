package ih;

import androidx.annotation.Nullable;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.tpm5.component.network.client.view.q7;
import java.util.Objects;

public class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f67041a;

    /* renamed from: b  reason: collision with root package name */
    private String f67042b;

    /* renamed from: c  reason: collision with root package name */
    private String f67043c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f67044d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f67045e;

    /* renamed from: f  reason: collision with root package name */
    private String f67046f;

    /* renamed from: g  reason: collision with root package name */
    private ClientSampleModel f67047g;

    public a(String str, String str2, String str3, boolean z10, boolean z11, String str4, ClientSampleModel clientSampleModel) {
        this.f67041a = str;
        this.f67042b = str2;
        this.f67043c = str3;
        this.f67044d = z10;
        this.f67045e = z11;
        this.f67046f = str4;
        this.f67047g = clientSampleModel;
    }

    /* renamed from: a */
    public int compareTo(a aVar) {
        return q7.g(this.f67041a, this.f67045e, this.f67042b, aVar.f67041a, aVar.f67045e, aVar.f67042b);
    }

    public int c() {
        return this.f67044d ? b7.a.f(this.f67043c, this.f67045e) : b7.a.d(this.f67043c, this.f67045e);
    }

    public ClientSampleModel e() {
        return this.f67047g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f67041a, aVar.f67041a) && Objects.equals(this.f67042b, aVar.f67042b) && Objects.equals(this.f67043c, aVar.f67043c);
    }

    public String g() {
        return this.f67046f;
    }

    public String getName() {
        return this.f67041a;
    }

    public String h() {
        return this.f67042b;
    }

    public int hashCode() {
        String str = this.f67041a;
        int i10 = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f67042b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f67043c;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
    }

    public String j() {
        return this.f67043c;
    }

    public boolean k() {
        return this.f67044d;
    }

    public boolean l() {
        return this.f67045e;
    }

    public void m(ClientSampleModel clientSampleModel) {
        this.f67047g = clientSampleModel;
    }

    public void p(boolean z10) {
        this.f67044d = z10;
    }

    public void q(String str) {
        this.f67046f = str;
    }

    public void r(String str) {
        this.f67042b = str;
    }

    public void s(String str) {
        this.f67041a = str;
    }

    public void t(boolean z10) {
        this.f67045e = z10;
    }

    public void u(String str) {
        this.f67043c = str;
    }
}
