package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.Base64TypeAdapter;
import java.io.Serializable;
import java.util.List;
import xd.a;

public class CameraSecurityContent implements Serializable {
    @SerializedName("camera_list")
    private List<CameraNotifyContent> cameraList;
    @SerializedName("camera_status")
    private String cameraStatus;

    public static class CameraNotifyContent implements Serializable {
        @JsonAdapter(Base64TypeAdapter.class)
        private String alias;
        @SerializedName("client_type")
        private String clientType;
        private String mac;

        public CameraNotifyContent() {
        }

        public CameraNotifyContent(i iVar) {
            if (iVar != null && iVar.K()) {
                k t10 = iVar.t();
                this.mac = t10.Z("mac").G();
                this.alias = a.a(t10.Z("alias").G());
                this.clientType = t10.Z(AddressReservationFragment.f32368u).G();
            }
        }

        public String getAlias() {
            return this.alias;
        }

        public String getClientType() {
            return this.clientType;
        }

        public String getMac() {
            return this.mac;
        }

        public void setAlias(String str) {
            this.alias = str;
        }

        public void setClientType(String str) {
            this.clientType = str;
        }

        public void setMac(String str) {
            this.mac = str;
        }
    }

    public List<CameraNotifyContent> getCameraList() {
        return this.cameraList;
    }

    public String getCameraStatus() {
        return this.cameraStatus;
    }

    public void setCameraList(List<CameraNotifyContent> list) {
        this.cameraList = list;
    }

    public void setCameraStatus(String str) {
        this.cameraStatus = str;
    }
}
