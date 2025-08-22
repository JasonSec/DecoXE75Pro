package com.amazon.identity.auth.device.workflow;

import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.utils.JWTDecoder;
import com.amazon.identity.auth.device.utils.b;
import java.util.List;
import org.json.JSONObject;

public class g {

    /* renamed from: d  reason: collision with root package name */
    private static final String f18021d = "type";

    /* renamed from: e  reason: collision with root package name */
    private static final String f18022e = "iss";

    /* renamed from: f  reason: collision with root package name */
    private static final String f18023f = "clientId";

    /* renamed from: g  reason: collision with root package name */
    private static final String f18024g = "scopes";

    /* renamed from: h  reason: collision with root package name */
    private static final String f18025h = "workflowEndpoints";

    /* renamed from: i  reason: collision with root package name */
    private static final String f18026i = "WorkflowToken";

    /* renamed from: j  reason: collision with root package name */
    private static final String f18027j = "Amazon";

    /* renamed from: a  reason: collision with root package name */
    private final String f18028a;

    /* renamed from: b  reason: collision with root package name */
    private final String[] f18029b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f18030c;

    public g(String str) throws AuthError {
        JSONObject a10 = new JWTDecoder().a(str);
        if (a10 == null) {
            throw new AuthError("Workflow Token is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
        } else if (!a10.optString("type").equals(f18026i)) {
            throw new AuthError("Workflow Token has invalid type", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
        } else if (a10.optString(f18022e).equals(f18027j)) {
            String optString = a10.optString("clientId");
            this.f18028a = optString;
            if (optString != null) {
                String[] a11 = b.a(a10, f18024g);
                this.f18029b = a11;
                if (a11 != null) {
                    List<String> b10 = b.b(a10, f18025h);
                    this.f18030c = b10;
                    if (b10 == null) {
                        throw new AuthError("Workflow Token missing endpoints", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
                    }
                    return;
                }
                throw new AuthError("Workflow Token missing scopes", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
            }
            throw new AuthError("Workflow Token missing clientId", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
        } else {
            throw new AuthError("Workflow Token has invalid issuer", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
        }
    }

    private Uri d(String str) {
        return Uri.parse(str).buildUpon().query("").fragment("").build();
    }

    public void a(String str) throws AuthError {
        if (!this.f18030c.contains(d(str).toString())) {
            throw new AuthError(String.format("Workflow URL %s is not allowed", new Object[]{str}), AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
        }
    }

    public String b() {
        return this.f18028a;
    }

    public String[] c() {
        return this.f18029b;
    }
}
