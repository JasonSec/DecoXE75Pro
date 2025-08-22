package com.tplink.tpm5.component.analysis.bean;

import com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.OwnerInfoBean;
import java.util.ArrayList;
import java.util.List;

public class MonthlyReportAnalysisBean {
    private int month;
    private List<OwnerInfoBean> owners = new ArrayList();
    private int year;

    public MonthlyReportAnalysisBean() {
    }

    public MonthlyReportAnalysisBean(NewMonthlyReportBean newMonthlyReportBean) {
        this.year = newMonthlyReportBean.getYear();
        this.month = newMonthlyReportBean.getMonth();
        if (newMonthlyReportBean.getParentalControl() != null) {
            for (OwnerInfoBean next : newMonthlyReportBean.getParentalControl().getOwners()) {
                OwnerInfoBean ownerInfoBean = new OwnerInfoBean();
                ownerInfoBean.setOwnerId(next.getOwnerId());
                ownerInfoBean.setAppWebList(next.getAppWebList());
                ownerInfoBean.setForbiddenAppWebList(next.getForbiddenAppWebList());
                this.owners.add(ownerInfoBean);
            }
        }
    }

    public int getMonth() {
        return this.month;
    }

    public List<OwnerInfoBean> getOwners() {
        return this.owners;
    }

    public int getYear() {
        return this.year;
    }

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setOwners(List<OwnerInfoBean> list) {
        this.owners = list;
    }

    public void setYear(int i10) {
        this.year = i10;
    }
}
