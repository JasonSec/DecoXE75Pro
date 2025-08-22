package com.tplink.tpm5.component.network.message.repository.bo.content;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class BackupAlertContent implements Serializable {
    @SerializedName("backup_online")
    private Boolean backupOnline;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("type")
    private EnumBackupType type;

    public enum EnumBackupType {
        LTE(0, "lte"),
        NR(1, "nr"),
        HOTSPOT(2, "hotspot");
        
        private static Map<String, EnumBackupType> dist;
        private String name;
        private int value;

        static {
            int i10;
            dist = new HashMap();
            for (EnumBackupType enumBackupType : values()) {
                dist.put(enumBackupType.getName(), enumBackupType);
            }
        }

        private EnumBackupType(int i10, String str) {
            this.value = i10;
            this.name = str;
        }

        public static EnumBackupType value(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            dist.get(str);
            return null;
        }

        public String getName() {
            return this.name;
        }

        public int getValue() {
            return this.value;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setValue(int i10) {
            this.value = i10;
        }
    }

    public Boolean getBackupOnline() {
        return this.backupOnline;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public EnumBackupType getType() {
        return this.type;
    }

    public boolean isBackupOnline() {
        Boolean bool = this.backupOnline;
        return bool != null && bool.booleanValue();
    }

    public void setBackupOnline(Boolean bool) {
        this.backupOnline = bool;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setType(EnumBackupType enumBackupType) {
        this.type = enumBackupType;
    }
}
