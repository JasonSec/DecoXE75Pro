package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.nbu.bean.provider.IspLogoResult;
import gm.l;
import io.reactivex.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import okhttp3.u;
import org.jetbrains.annotations.NotNull;
import retrofit2.s;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lretrofit2/s;", "Lcom/tplink/nbu/bean/provider/IspLogoResult;", "response", "Lio/reactivex/a;", "kotlin.jvm.PlatformType", "a", "(Lretrofit2/s;)Lio/reactivex/a;"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$downloadIspLogo$3 extends Lambda implements l<s<IspLogoResult>, a> {
    final /* synthetic */ String $networkId;
    final /* synthetic */ NbuProviderIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuProviderIntegratedRepository$downloadIspLogo$3(NbuProviderIntegratedRepository nbuProviderIntegratedRepository, String str) {
        super(1);
        this.this$0 = nbuProviderIntegratedRepository;
        this.$networkId = str;
    }

    /* renamed from: a */
    public final a invoke(@NotNull s<IspLogoResult> sVar) {
        f0.p(sVar, "response");
        if (sVar.b() == 200) {
            if (sVar.a() != null) {
                NbuProviderIntegratedRepository nbuProviderIntegratedRepository = this.this$0;
                String str = this.$networkId;
                IspLogoResult a10 = sVar.a();
                f0.m(a10);
                String ispLogo = a10.getIspLogo();
                f0.o(ispLogo, "response.body()!!.ispLogo");
                u f10 = sVar.f();
                f0.o(f10, "response.headers()");
                nbuProviderIntegratedRepository.N3(str, ispLogo, f10);
            }
        } else if (sVar.b() == 204) {
            NbuProviderIntegratedRepository nbuProviderIntegratedRepository2 = this.this$0;
            String str2 = this.$networkId;
            u f11 = sVar.f();
            f0.o(f11, "response.headers()");
            nbuProviderIntegratedRepository2.N3(str2, "", f11);
        }
        return a.w();
    }
}
