package com.tplink.apps.network.cloud.basic.repo.account;

import gm.l;
import io.reactivex.j;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import okhttp3.e0;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.o;
import retrofit2.HttpException;
import retrofit2.s;
import xd.b;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000 \u0002* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lretrofit2/s;", "Lokhttp3/e0;", "kotlin.jvm.PlatformType", "response", "Lorg/reactivestreams/o;", "a", "(Lretrofit2/s;)Lorg/reactivestreams/o;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$downloadFile$1 extends Lambda implements l<s<e0>, o<? extends s<e0>>> {
    final /* synthetic */ String $etag;
    final /* synthetic */ String $fileCachePath;
    final /* synthetic */ Map<String, String> $fileDownloadHeader;
    final /* synthetic */ String $fileUrl;
    final /* synthetic */ String $lastModify;
    final /* synthetic */ String $referer;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$downloadFile$1(String str, String str2, String str3, TcAccountIntegratedRepository tcAccountIntegratedRepository, String str4, Map<String, String> map, String str5) {
        super(1);
        this.$etag = str;
        this.$lastModify = str2;
        this.$fileCachePath = str3;
        this.this$0 = tcAccountIntegratedRepository;
        this.$fileUrl = str4;
        this.$fileDownloadHeader = map;
        this.$referer = str5;
    }

    /* renamed from: a */
    public final o<? extends s<e0>> invoke(@NotNull s<e0> sVar) {
        j<e0> jVar;
        String str;
        f0.p(sVar, "response");
        if (!b.i(this.$etag) && !b.i(this.$lastModify) && sVar.b() == 304 && !new File(this.$fileCachePath).exists()) {
            return this.this$0.j(this.$fileUrl, this.$fileDownloadHeader, this.$fileCachePath, this.$referer, (String) null, (String) null);
        }
        if (sVar.b() == 200) {
            jVar = j.w3(sVar);
            str = "{\n                Flowab…>(response)\n            }";
        } else {
            jVar = j.m2(new HttpException(sVar));
            str = "{\n                Flowab…(response))\n            }";
        }
        f0.o(jVar, str);
        return jVar;
    }
}
