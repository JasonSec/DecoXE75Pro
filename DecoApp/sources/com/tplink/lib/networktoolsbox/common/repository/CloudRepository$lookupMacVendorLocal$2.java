package com.tplink.lib.networktoolsbox.common.repository;

import android.app.Application;
import com.tplink.base.util.wireless.d;
import com.tplink.cloud.bean.tool.MacVendorBean;
import gm.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/ArrayList;", "Lcom/tplink/cloud/bean/tool/MacVendorBean;", "Lkotlin/collections/ArrayList;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.repository.CloudRepository$lookupMacVendorLocal$2", f = "CloudRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CloudRepository$lookupMacVendorLocal$2 extends SuspendLambda implements p<CoroutineScope, c<? super ArrayList<MacVendorBean>>, Object> {
    final /* synthetic */ List<String> $ouis;
    int label;
    final /* synthetic */ CloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CloudRepository$lookupMacVendorLocal$2(CloudRepository cloudRepository, List<String> list, c<? super CloudRepository$lookupMacVendorLocal$2> cVar) {
        super(2, cVar);
        this.this$0 = cloudRepository;
        this.$ouis = list;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new CloudRepository$lookupMacVendorLocal$2(this.this$0, this.$ouis, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super ArrayList<MacVendorBean>> cVar) {
        return ((CloudRepository$lookupMacVendorLocal$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = (HashMap) d.a().o(this.this$0.readFromAssets("mac_oui.json", (Application) this.this$0.getKoin().y().t(n0.d(Application.class), (a) null, (gm.a<tp.a>) null)), new CloudRepository$lookupMacVendorLocal$2$type$1().getType());
            for (String next : this.$ouis) {
                for (Map.Entry entry : hashMap.entrySet()) {
                    String upperCase = u.k2(next, "-", "", false, 4, (Object) null).toUpperCase();
                    f0.o(upperCase, "this as java.lang.String).toUpperCase()");
                    if (f0.g(upperCase, entry.getKey())) {
                        MacVendorBean macVendorBean = new MacVendorBean();
                        macVendorBean.setOui(next);
                        macVendorBean.setVendor((String) entry.getValue());
                        arrayList.add(macVendorBean);
                    }
                }
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
