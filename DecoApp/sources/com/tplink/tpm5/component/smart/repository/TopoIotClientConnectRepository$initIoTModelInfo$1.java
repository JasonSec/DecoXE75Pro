package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.model.g;
import com.tplink.tpm5.component.smart.client.repository.bo.compatible.BrandDetailBean;
import com.tplink.tpm5.component.smart.client.repository.bo.compatible.BrandInfoBean;
import com.tplink.tpm5.component.smart.client.repository.bo.compatible.CompatibleBean;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a,\u0012\u0004\u0012\u00020\u0003 \u0005*\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00040\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/compatible/CompatibleBean;", "compatibleBean", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/iot/onboarding/model/g;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/smart/client/repository/bo/compatible/CompatibleBean;)Ljava/util/ArrayList;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$initIoTModelInfo$1 extends Lambda implements l<CompatibleBean, ArrayList<g>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIotClientConnectRepository$initIoTModelInfo$1 f79225a = new TopoIotClientConnectRepository$initIoTModelInfo$1();

    TopoIotClientConnectRepository$initIoTModelInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final ArrayList<g> invoke(@NotNull CompatibleBean compatibleBean) {
        f0.p(compatibleBean, "compatibleBean");
        ArrayList<g> arrayList = new ArrayList<>();
        List<BrandInfoBean> data = compatibleBean.getData();
        f0.o(data, "compatibleBean.data");
        for (BrandInfoBean brandInfoBean : data) {
            String brand = brandInfoBean.getBrand();
            List<String> model_list = brandInfoBean.getModel_list();
            f0.o(model_list, "brandInfoBean.model_list");
            for (String str : model_list) {
                List<BrandDetailBean> brand_detail_List = brandInfoBean.getBrand_detail_List();
                f0.o(brand_detail_List, "brandInfoBean.brand_detail_List");
                for (BrandDetailBean brandDetailBean : brand_detail_List) {
                    if (f0.g(str, brandDetailBean.getModel())) {
                        String category = brandDetailBean.getCategory();
                        g gVar = new g();
                        gVar.f(str);
                        gVar.e(category);
                        gVar.d(brand);
                        arrayList.add(gVar);
                    }
                }
            }
        }
        return arrayList;
    }
}
