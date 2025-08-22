package d2;

import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import java.util.Date;

public class a extends AuthorizationToken {
    public a() {
        this.f17656i = AuthorizationToken.AUTHZ_TOKEN_TYPE.ACCESS;
    }

    private a(long j10, String str, String str2, String str3, Date date, Date date2, byte[] bArr) {
        super(str, str2, str3, date, date2, bArr, AuthorizationToken.AUTHZ_TOKEN_TYPE.ACCESS);
        T(j10);
    }

    public a(a aVar) {
        this(aVar.v(), aVar.p(), aVar.getDirectedId(), aVar.E(), new Date(aVar.s().getTime()), new Date(aVar.u().getTime()), aVar.w());
    }

    public a(String str, String str2, String str3, long j10, byte[] bArr) {
        this(str, str2, str3, new Date(), j10, bArr);
    }

    public a(String str, String str2, String str3, Date date, long j10, byte[] bArr) {
        this(str, str2, str3, date, new Date(date.getTime() + j10), bArr);
    }

    public a(String str, String str2, String str3, Date date, Date date2, byte[] bArr) {
        super(str, str2, str3, date, date2, bArr, AuthorizationToken.AUTHZ_TOKEN_TYPE.ACCESS);
    }
}
