package com.tplink.tpm5.component.smart.client.repository.bo.iotprofile;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.CategoryBean;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.ModuleBean;
import java.util.ArrayList;
import java.util.List;

public class IotProductProfileBean {
    private List<CategoryBean> category_list = new ArrayList();
    private List<ModuleBean> module_list = new ArrayList();

    public List<CategoryBean> getCategory_list() {
        return this.category_list;
    }

    public ModuleBean getModule(EnumIotModuleType enumIotModuleType) {
        for (ModuleBean next : this.module_list) {
            if (next.getModule() == enumIotModuleType) {
                return next;
            }
        }
        return null;
    }

    public List<ModuleBean> getModule_list() {
        return this.module_list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r2 = r2.getDetail();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isSupportUnEncryptPwdProtocol(com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r2) {
        /*
            r1 = this;
            com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.ModuleBean r2 = r1.getModule(r2)
            r0 = 0
            if (r2 != 0) goto L_0x0008
            return r0
        L_0x0008:
            com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.DetailBean r2 = r2.getDetail()
            if (r2 != 0) goto L_0x000f
            return r0
        L_0x000f:
            boolean r2 = r2.isSupportUnEncryptPwdProtocol()
            if (r2 == 0) goto L_0x0017
            r2 = 1
            return r2
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.IotProductProfileBean.isSupportUnEncryptPwdProtocol(com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType):boolean");
    }

    public void setCategory_list(List<CategoryBean> list) {
        this.category_list = list;
    }

    public void setModule_list(List<ModuleBean> list) {
        this.module_list = list;
    }
}
