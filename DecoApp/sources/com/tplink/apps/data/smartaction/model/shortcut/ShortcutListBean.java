package com.tplink.apps.data.smartaction.model.shortcut;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ShortcutListBean implements Serializable {
    @SerializedName("action_count_max")
    private int actionCountMax;
    @SerializedName("alexa_scene_count_max")
    private int alexaSceneCountMax;
    @SerializedName("is_ipv6_client_support")
    private boolean isIpv6ClientSupport;
    @SerializedName("scene_count_max")
    private int sceneCountMax;
    @SerializedName("scene_list")
    private List<ShortcutSceneBean> sceneList;

    public ShortcutListBean() {
        this.sceneList = new ArrayList();
    }

    public ShortcutListBean(int i10, int i11, int i12, List<ShortcutSceneBean> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        this.sceneList = arrayList;
        this.sceneCountMax = i10;
        this.alexaSceneCountMax = i11;
        this.actionCountMax = i12;
        this.isIpv6ClientSupport = z10;
        arrayList.clear();
        for (ShortcutSceneBean clone : list) {
            this.sceneList.add(clone.clone());
        }
    }

    public int getActionCountMax() {
        return this.actionCountMax;
    }

    public int getAlexaSceneCountMax() {
        return this.alexaSceneCountMax;
    }

    public int getSceneCountMax() {
        return this.sceneCountMax;
    }

    public List<ShortcutSceneBean> getSceneList() {
        return this.sceneList;
    }

    public boolean isIpv6ClientSupport() {
        return this.isIpv6ClientSupport;
    }
}
