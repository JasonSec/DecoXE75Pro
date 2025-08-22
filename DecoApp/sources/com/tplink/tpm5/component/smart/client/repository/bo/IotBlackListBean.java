package com.tplink.tpm5.component.smart.client.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class IotBlackListBean implements Serializable {
    private List<IotBlackInfoBean> data = new ArrayList();
    private long timestamp;
    private int version;

    public static class IotBlackInfoBean implements Serializable {
        @SerializedName("detail")
        private List<IotBlackDetailBean> detailList;
        @SerializedName("model_list")
        private List<String> modelList;
        private String module;

        public static class IotBlackDetailBean implements Serializable {
            private String category;
            @SerializedName("invalid_condition")
            private IoTBlackDetailInvalidConditionBean invalidCondition;
            private String model;

            public static class IoTBlackDetailInvalidConditionBean implements Serializable {
                @SerializedName("target_component_support")
                private EnumComponent targetComponentSupport;

                public EnumComponent getTargetComponentSupport() {
                    return this.targetComponentSupport;
                }
            }

            public String getCategory() {
                return this.category;
            }

            public IoTBlackDetailInvalidConditionBean getInvalidCondition() {
                return this.invalidCondition;
            }

            public String getModel() {
                return this.model;
            }

            public void setCategory(String str) {
                this.category = str;
            }

            public void setInvalidCondition(IoTBlackDetailInvalidConditionBean ioTBlackDetailInvalidConditionBean) {
                this.invalidCondition = ioTBlackDetailInvalidConditionBean;
            }

            public void setModel(String str) {
                this.model = str;
            }
        }

        public List<IotBlackDetailBean> getDetailList() {
            return this.detailList;
        }

        public List<String> getModelList() {
            return this.modelList;
        }

        public String getModule() {
            return this.module;
        }

        public void setDetailList(List<IotBlackDetailBean> list) {
            this.detailList = list;
        }

        public void setModelList(List<String> list) {
            this.modelList = list;
        }

        public void setModule(String str) {
            this.module = str;
        }
    }

    public List<IotBlackInfoBean> getData() {
        return this.data;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getVersion() {
        return this.version;
    }

    public void setData(List<IotBlackInfoBean> list) {
        this.data = list;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
