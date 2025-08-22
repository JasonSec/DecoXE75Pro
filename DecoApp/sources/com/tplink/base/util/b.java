package com.tplink.base.util;

import android.content.Context;
import android.text.TextUtils;
import bb.e;
import com.tplink.base.entity.cloud.AuthorizationData;
import com.tplink.base.entity.cloud.CloudRequest;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final String f45341a = "X-Authorization";

    /* renamed from: b  reason: collision with root package name */
    public static final String f45342b = "Content-MD5";

    private static String a(AuthorizationData authorizationData) {
        return authorizationData == null ? "" : authorizationData.getContentMd5();
    }

    public static HashMap<String, String> b(AuthorizationData authorizationData) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("X-Authorization", d(authorizationData));
        hashMap.put("Content-MD5", a(authorizationData));
        return hashMap;
    }

    public static AuthorizationData c(Context context, CloudRequest cloudRequest) {
        if (cloudRequest != null && !TextUtils.isEmpty(cloudRequest.getMethod()) && !TextUtils.isEmpty(cloudRequest.getParams())) {
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            String h10 = b0.h(new e(context));
            String str = "/api/v2/tool/" + cloudRequest.getMethod();
            try {
                String b10 = x.b(cloudRequest.getParams());
                return new AuthorizationData(currentTimeMillis, h10, cb.b.f35604i, b10, x.a(cb.b.f35603h, b10, currentTimeMillis, h10, str));
            } catch (InvalidKeyException | NoSuchAlgorithmException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    private static String d(AuthorizationData authorizationData) {
        if (authorizationData == null) {
            return "";
        }
        return "Timestamp=" + authorizationData.getTimestamp() + ", Nonce=" + authorizationData.getNonce() + ", AccessKey=" + authorizationData.getAccessKey() + ", Signature=" + authorizationData.getSignature();
    }
}
