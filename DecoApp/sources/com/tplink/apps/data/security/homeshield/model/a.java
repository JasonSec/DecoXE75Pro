package com.tplink.apps.data.security.homeshield.model;

import com.tplink.nbu.bean.homecare.AntivirusDetailStateResult;
import com.tplink.nbu.bean.homecare.AntivirusModelBean;
import com.tplink.nbu.bean.homecare.AntivirusModelDetailBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AntivirusDetailStateResult;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "a", "Lcom/tplink/nbu/bean/homecare/AntivirusModelBean;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "b", "Lcom/tplink/nbu/bean/homecare/AntivirusModelDetailBean;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModelDetail;", "c", "homeshield_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull
    public static final AntivirusDetail a(@NotNull AntivirusDetailStateResult antivirusDetailStateResult) {
        f0.p(antivirusDetailStateResult, "<this>");
        int state = antivirusDetailStateResult.getState();
        AntivirusModelBean modulesStatus = antivirusDetailStateResult.getModulesStatus();
        return new AntivirusDetail(state, modulesStatus != null ? b(modulesStatus) : null);
    }

    @NotNull
    public static final AntivirusModel b(@NotNull AntivirusModelBean antivirusModelBean) {
        f0.p(antivirusModelBean, "<this>");
        AntivirusModelDetailBean webProtection = antivirusModelBean.getWebProtection();
        AntivirusModelDetail antivirusModelDetail = null;
        AntivirusModelDetail c10 = webProtection != null ? c(webProtection) : null;
        AntivirusModelDetailBean intrusionPrevention = antivirusModelBean.getIntrusionPrevention();
        AntivirusModelDetail c11 = intrusionPrevention != null ? c(intrusionPrevention) : null;
        AntivirusModelDetailBean iotPrevention = antivirusModelBean.getIotPrevention();
        if (iotPrevention != null) {
            antivirusModelDetail = c(iotPrevention);
        }
        return new AntivirusModel(c10, c11, antivirusModelDetail);
    }

    @NotNull
    public static final AntivirusModelDetail c(@NotNull AntivirusModelDetailBean antivirusModelDetailBean) {
        f0.p(antivirusModelDetailBean, "<this>");
        boolean isEnable = antivirusModelDetailBean.isEnable();
        int total = antivirusModelDetailBean.getTotal();
        int countInRecent7days = antivirusModelDetailBean.getCountInRecent7days();
        List<Integer> securityEvents = antivirusModelDetailBean.getSecurityEvents();
        f0.o(securityEvents, "securityEvents");
        return new AntivirusModelDetail(isEnable, total, countInRecent7days, securityEvents);
    }
}
