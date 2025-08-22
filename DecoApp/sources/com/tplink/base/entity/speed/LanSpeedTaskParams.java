package com.tplink.base.entity.speed;

import com.tplink.base.util.speed.o;
import java.io.Serializable;

public class LanSpeedTaskParams implements Serializable {
    private String downloadCommand;
    private int duration;
    private o listener;
    private int threadNum;

    public LanSpeedTaskParams() {
    }

    public LanSpeedTaskParams(String str, int i10, int i11, o oVar) {
        this.downloadCommand = str;
        this.duration = i10;
        this.threadNum = i11;
        this.listener = oVar;
    }

    public String getDownloadCommand() {
        return this.downloadCommand;
    }

    public int getDuration() {
        return this.duration;
    }

    public o getListener() {
        return this.listener;
    }

    public int getThreadNum() {
        return this.threadNum;
    }

    public void setDownloadCommand(String str) {
        this.downloadCommand = str;
    }

    public void setDuration(int i10) {
        this.duration = i10;
    }

    public void setListener(o oVar) {
        this.listener = oVar;
    }

    public void setThreadNum(int i10) {
        this.threadNum = i10;
    }
}
