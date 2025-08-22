package cf;

import com.tplink.tmp.transport.tls.scp.bo.ScpControlParams;
import com.tplink.tmp.transport.tls.scp.bo.ScpControlRequest;
import com.tplink.tmp.transport.tls.scp.bo.ScpControlResponse;
import com.tplink.tmp.transport.tls.scp.bo.ScpControlResult;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ScpControlRequest<ScpControlParams> f53714a;

    /* renamed from: b  reason: collision with root package name */
    private final ScpControlResponse<ScpControlResult> f53715b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f53716c;

    /* renamed from: d  reason: collision with root package name */
    private final int f53717d;

    public b(ScpControlRequest<ScpControlParams> scpControlRequest, ScpControlResponse<ScpControlResult> scpControlResponse, byte[] bArr, int i10) {
        this.f53714a = scpControlRequest;
        this.f53715b = scpControlResponse;
        this.f53716c = bArr;
        this.f53717d = i10;
    }

    public byte[] a() {
        return this.f53716c;
    }

    public ScpControlRequest<ScpControlParams> b() {
        return this.f53714a;
    }

    public ScpControlResponse<ScpControlResult> c() {
        return this.f53715b;
    }

    public int d() {
        return this.f53717d;
    }

    public int e() {
        ScpControlRequest<ScpControlParams> scpControlRequest = this.f53714a;
        if (scpControlRequest != null) {
            return scpControlRequest.getId();
        }
        ScpControlResponse<ScpControlResult> scpControlResponse = this.f53715b;
        if (scpControlResponse != null) {
            return scpControlResponse.getId();
        }
        return 0;
    }
}
