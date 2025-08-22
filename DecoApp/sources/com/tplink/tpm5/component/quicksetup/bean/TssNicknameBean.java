package com.tplink.tpm5.component.quicksetup.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import rd.b;
import xd.a;

@Keep
public class TssNicknameBean {
    @SerializedName("custom_nickname")
    private String customNickname;
    private String nickname;

    public TssNicknameBean() {
    }

    public TssNicknameBean(@NonNull QsNickNameBean qsNickNameBean) {
        this.nickname = qsNickNameBean.getNickname();
        if ("custom".equals(qsNickNameBean.getNickname())) {
            this.customNickname = a.e(qsNickNameBean.getCustomNickname());
        }
    }

    public String getCustomNickname() {
        return this.customNickname;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setCustomNickname(String str) {
        this.customNickname = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
