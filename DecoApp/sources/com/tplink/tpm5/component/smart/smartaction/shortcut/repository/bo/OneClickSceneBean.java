package com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.libtpnetwork.utils.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import xd.a;

public class OneClickSceneBean implements Serializable, Cloneable {
    private List<OneClickActionBean> action_list = new ArrayList();
    private EnumSceneAvatar avatar;
    private String scene_id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String scene_name;
    private EnumSceneType scene_type;

    public OneClickSceneBean clone() {
        OneClickSceneBean oneClickSceneBean;
        CloneNotSupportedException e10;
        try {
            oneClickSceneBean = (OneClickSceneBean) super.clone();
            try {
                List<OneClickActionBean> list = this.action_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (OneClickActionBean clone : this.action_list) {
                        arrayList.add(clone.clone());
                    }
                    oneClickSceneBean.setAction_list(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return oneClickSceneBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            oneClickSceneBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return oneClickSceneBean;
        }
        return oneClickSceneBean;
    }

    public List<OneClickActionBean> getAction_list() {
        return this.action_list;
    }

    public EnumSceneAvatar getAvatar() {
        return this.avatar;
    }

    public String getScene_id() {
        return this.scene_id;
    }

    public String getScene_name() {
        return this.scene_name;
    }

    public EnumSceneType getScene_type() {
        return this.scene_type;
    }

    public void merge(OneClickSceneBean oneClickSceneBean) {
        if (oneClickSceneBean != null) {
            if (oneClickSceneBean.getScene_id() != null) {
                this.scene_id = oneClickSceneBean.scene_id;
            }
            EnumSceneAvatar enumSceneAvatar = oneClickSceneBean.avatar;
            if (enumSceneAvatar != null) {
                this.avatar = enumSceneAvatar;
            }
            String str = oneClickSceneBean.scene_name;
            if (str != null) {
                this.scene_name = str;
            }
            EnumSceneType enumSceneType = oneClickSceneBean.scene_type;
            if (enumSceneType != null) {
                this.scene_type = enumSceneType;
            }
            if (oneClickSceneBean.getAction_list() != null && !oneClickSceneBean.getAction_list().isEmpty()) {
                if (this.action_list == null) {
                    this.action_list = new ArrayList();
                }
                this.action_list.clear();
                for (OneClickActionBean clone : oneClickSceneBean.getAction_list()) {
                    this.action_list.add(clone.clone());
                }
            }
        }
    }

    public void setAction_list(List<OneClickActionBean> list) {
        this.action_list = list;
    }

    public void setAvatar(EnumSceneAvatar enumSceneAvatar) {
        this.avatar = enumSceneAvatar;
    }

    public void setScene_id(String str) {
        this.scene_id = str;
    }

    public void setScene_name(String str) {
        this.scene_name = str;
    }

    public void setScene_type(EnumSceneType enumSceneType) {
        this.scene_type = enumSceneType;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.scene_id != null) {
            arrayList.add("scene_id");
            arrayList2.add(this.scene_id);
        }
        if (this.avatar != null) {
            arrayList.add("avatar");
            arrayList2.add(this.avatar.toString());
        }
        if (this.scene_name != null) {
            arrayList.add("scene_name");
            arrayList2.add(a.e(this.scene_name));
        }
        if (this.scene_type != null) {
            arrayList.add("scene_type");
            arrayList2.add(this.scene_type.toString());
        }
        if (this.action_list != null) {
            arrayList.add("action_list");
            arrayList2.add(this.action_list);
        }
        return b.c(arrayList, arrayList2);
    }
}
