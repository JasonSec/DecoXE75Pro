package com.tplink.nbu.bean.homecare;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class DeviceComponentResult {
    private List<DeviceComponent> componentList;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ComponentId {
        public static final String ANTIVIRUS = "antivirus";
        public static final String AST_MOBILE_SDK = "ASTMobileSDK";
        public static final String INSIGHTS = "insights";
        public static final String MESSAGING = "messaging";
        public static final String MONTHLY_REPORT = "monthlyReport";
    }

    public static class DeviceComponent {

        /* renamed from: id  reason: collision with root package name */
        private String f57368id;
        private int version;

        public String getId() {
            return this.f57368id;
        }

        public int getVersion() {
            return this.version;
        }

        public void setId(String str) {
            this.f57368id = str;
        }

        public void setVersion(int i10) {
            this.version = i10;
        }
    }

    public List<DeviceComponent> getComponentList() {
        return this.componentList;
    }

    public void setComponentList(List<DeviceComponent> list) {
        this.componentList = list;
    }
}
