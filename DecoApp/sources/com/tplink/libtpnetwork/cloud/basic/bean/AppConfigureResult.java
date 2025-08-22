package com.tplink.libtpnetwork.cloud.basic.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class AppConfigureResult implements Serializable {
    private Configuration configuration;

    public static class Configuration {
        private WidgetParentalControlBean widgetParentalControl;

        public WidgetParentalControlBean getWidgetParentalControl() {
            return this.widgetParentalControl;
        }

        public void setWidgetParentalControl(WidgetParentalControlBean widgetParentalControlBean) {
            this.widgetParentalControl = widgetParentalControlBean;
        }
    }

    public static class WidgetParentalControlBean {
        @SerializedName("refresh.interval")
        private Integer refreshInterval;

        public Integer getRefreshInterval() {
            return this.refreshInterval;
        }

        public void setRefreshInterval(Integer num) {
            this.refreshInterval = num;
        }
    }

    public Configuration getConfiguration() {
        return this.configuration;
    }

    public void setConfiguration(Configuration configuration2) {
        this.configuration = configuration2;
    }
}
