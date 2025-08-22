package com.tplink.base.entity.wireless.acceptance;

import com.tplink.base.entity.storage.database.DrawEntity;
import java.io.Serializable;
import java.util.List;

public class GroupOfDraws implements Serializable {
    private List<DrawEntity> drawInfos;
    private Long groupId;

    public GroupOfDraws(Long l10, List<DrawEntity> list) {
        this.groupId = l10;
        this.drawInfos = list;
    }

    public List<DrawEntity> getDrawInfos() {
        return this.drawInfos;
    }

    public Long getGroupId() {
        return this.groupId;
    }

    public void setDrawInfos(List<DrawEntity> list) {
        this.drawInfos = list;
    }

    public void setGroupId(Long l10) {
        this.groupId = l10;
    }
}
