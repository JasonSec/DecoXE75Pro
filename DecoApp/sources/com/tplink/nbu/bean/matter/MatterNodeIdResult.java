package com.tplink.nbu.bean.matter;

import java.util.List;

public class MatterNodeIdResult {
    private List<String> availableNodeIds;

    public List<String> getAvailableNodeIds() {
        return this.availableNodeIds;
    }

    public void setAvailableNodeIds(List<String> list) {
        this.availableNodeIds = list;
    }
}
