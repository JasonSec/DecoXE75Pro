package com.tplink.apps.network.cloud.basic.repo.account;

import gm.l;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import okhttp3.e0;
import org.jetbrains.annotations.NotNull;
import retrofit2.s;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lretrofit2/s;", "Lokhttp3/e0;", "kotlin.jvm.PlatformType", "responseBodyResponse", "", "a", "(Lretrofit2/s;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$downloadString$1 extends Lambda implements l<s<e0>, String> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcMFAIntegratedRepository$downloadString$1 f43653a = new TcMFAIntegratedRepository$downloadString$1();

    TcMFAIntegratedRepository$downloadString$1() {
        super(1);
    }

    /* renamed from: a */
    public final String invoke(@NotNull s<e0> sVar) {
        f0.p(sVar, "responseBodyResponse");
        if (!sVar.g()) {
            return "";
        }
        e0 a10 = sVar.a();
        f0.m(a10);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a10.a(), StandardCharsets.UTF_8), 8);
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int read = bufferedReader.read();
            if (read == -1) {
                return sb2.toString();
            }
            sb2.append((char) read);
        }
    }
}
