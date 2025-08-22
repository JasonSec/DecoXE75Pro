package d2;

import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import java.util.Date;

public class b extends AuthorizationToken {
    public b() {
        this.f17656i = AuthorizationToken.AUTHZ_TOKEN_TYPE.REFRESH;
    }

    private b(long j10, String str, String str2, String str3, Date date, byte[] bArr) {
        super(str, str2, str3, date, date, bArr, AuthorizationToken.AUTHZ_TOKEN_TYPE.REFRESH);
        T(j10);
    }

    public b(b bVar) {
        this(bVar.v(), bVar.p(), bVar.getDirectedId(), bVar.E(), new Date(bVar.s().getTime()), bVar.w());
    }

    public b(String str, String str2, String str3, Date date, byte[] bArr) {
        super(str, str2, str3, date, date, bArr, AuthorizationToken.AUTHZ_TOKEN_TYPE.REFRESH);
    }

    public b(String str, String str2, String str3, byte[] bArr) {
        this(str, str2, str3, new Date(), bArr);
    }
}
