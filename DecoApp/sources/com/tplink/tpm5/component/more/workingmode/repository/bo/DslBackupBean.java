package com.tplink.tpm5.component.more.workingmode.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class DslBackupBean {
    @SerializedName("connection_type")
    private String connectionType;
    @SerializedName("dial_config")
    private DialConfig dialConfig;
    private String status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionType {
        public static final String AUTO = "auto";
        public static final String MANUAL = "manual";
    }

    public static class DialConfig {
        @JsonAdapter(Base64TypeAdapter.class)
        private String apn;
        @SerializedName("dial_number")
        private String number;
        @JsonAdapter(Base64TypeAdapter.class)
        private String password;
        @JsonAdapter(Base64TypeAdapter.class)
        private String username;

        public DialConfig(String str, String str2, String str3, String str4) {
            this.number = str;
            this.apn = str2;
            this.username = str3;
            this.password = str4;
        }

        public String getApn() {
            return this.apn;
        }

        public String getNumber() {
            return this.number;
        }

        public String getPassword() {
            return this.password;
        }

        public String getUsername() {
            return this.username;
        }

        public void setApn(String str) {
            this.apn = str;
        }

        public void setNumber(String str) {
            this.number = str;
        }

        public void setPassword(String str) {
            this.password = str;
        }

        public void setUsername(String str) {
            this.username = str;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ModemStatus {
        public static final String CONNECTED = "connected";
        public static final String CONNECTING = "connecting";
        public static final String DISCONNECTED = "disconnected";
        public static final String IDENTIFYING = "identifying";
        public static final String UNPLUGGED = "unplugged";
    }

    public DslBackupBean(String str, DialConfig dialConfig2) {
        this.connectionType = str;
        this.dialConfig = dialConfig2;
    }

    public String getConnectionType() {
        return this.connectionType;
    }

    public DialConfig getDialConfig() {
        return this.dialConfig;
    }

    public String getStatus() {
        return this.status;
    }

    public void setConnectionType(String str) {
        this.connectionType = str;
    }

    public void setDialConfig(DialConfig dialConfig2) {
        this.dialConfig = dialConfig2;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
