package com.tplink.apps.data.smartaction.model.shortcut;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ShortcutHistoryListBean implements Serializable {
    private List<ShortcutHistoryBean> history_list = new ArrayList();

    public List<ShortcutHistoryBean> getHistory_list() {
        return this.history_list;
    }

    public void setHistory_list(List<ShortcutHistoryBean> list) {
        this.history_list = list;
    }
}
