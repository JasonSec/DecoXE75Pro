package com.tplink.tpm5.component.more.report.tm.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ClientInfoBean implements Serializable, Comparable<ClientInfoBean> {
    private static final String DATA_FORMAT = "yyyy-MM-dd";
    @SerializedName("brief_state")
    private String briefState;
    private EnumIotCategoryType category;
    private String date;

    /* renamed from: id  reason: collision with root package name */
    private String f64503id;
    private String mac;
    private EnumIotModuleType module;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;

    public int compareTo(@NonNull ClientInfoBean clientInfoBean) {
        Date date2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date date3 = null;
        try {
            date2 = simpleDateFormat.parse(this.date);
        } catch (ParseException unused) {
            date2 = null;
        }
        try {
            date3 = simpleDateFormat.parse(clientInfoBean.getDate());
        } catch (ParseException unused2) {
        }
        if (date2 == null && date3 == null) {
            return 0;
        }
        if (date2 == null) {
            return 1;
        }
        if (date3 == null) {
            return -1;
        }
        if (date2.getTime() == date3.getTime()) {
            return 0;
        }
        return date2.getTime() > date3.getTime() ? -1 : 1;
    }

    public String getBriefState() {
        return this.briefState;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public String getDate() {
        return this.date;
    }

    public String getId() {
        return this.f64503id;
    }

    public String getMac() {
        return this.mac;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public String getName() {
        return this.name;
    }

    public void setBriefState(String str) {
        this.briefState = str;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setId(String str) {
        this.f64503id = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setName(String str) {
        this.name = str;
    }
}
