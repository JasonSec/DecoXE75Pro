package com.tplink.tpm5.component.more.dslstatus.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class DslStatusResult {
    @SerializedName("dsl_status")
    private DslStatusBean dslStatus;
    @SerializedName("line_quality")
    private LineQualityBean lineQuality;

    public static class DslStatusBean {
        @SerializedName("annex_type")
        private String annexType;
        private Integer cuts;
        @SerializedName("line_coding")
        private String lineCoding;
        @SerializedName("line_status")
        private String lineStatus;
        @SerializedName("link_state")
        private String linkState;
        @SerializedName("modulation_type")
        private String modulationType;
        @SerializedName("uptime")
        private Integer uptime;

        public String getAnnexType() {
            return this.annexType;
        }

        public Integer getCuts() {
            return this.cuts;
        }

        public String getLineCoding() {
            return this.lineCoding;
        }

        public String getLineStatus() {
            return this.lineStatus;
        }

        public String getLinkState() {
            return this.linkState;
        }

        public String getModulationType() {
            return this.modulationType;
        }

        public Integer getUptime() {
            return this.uptime;
        }

        public void setAnnexType(String str) {
            this.annexType = str;
        }

        public void setCuts(Integer num) {
            this.cuts = num;
        }

        public void setLineCoding(String str) {
            this.lineCoding = str;
        }

        public void setLineStatus(String str) {
            this.lineStatus = str;
        }

        public void setLinkState(String str) {
            this.linkState = str;
        }

        public void setModulationType(String str) {
            this.modulationType = str;
        }

        public void setUptime(Integer num) {
            this.uptime = num;
        }
    }

    public static class LineQualityBean {
        @SerializedName("attenuation")
        private QualityBean attenuation;
        @SerializedName("crc_errors")
        private Integer crcErrors;
        @SerializedName("cur_rate")
        private QualityBean curRate;
        private Integer delay;
        @SerializedName("dmt_frame_bytes")
        private Integer dmtFrameBytes;
        @SerializedName("dmt_rs_size")
        private Integer dmtRsSize;
        @SerializedName("errors")
        private QualityBean errors;
        @SerializedName("interleave_depth")
        private Integer interleaveDepth;
        @SerializedName("max_rate")
        private QualityBean maxRate;
        @SerializedName("power")
        private QualityBean power;
        @SerializedName("rs_code_bytes")
        private Integer rsCodeBytes;
        @SerializedName("snr_margin")
        private QualityBean snrMargin;

        public static class QualityBean {
            private Integer downstream;
            private Integer upstream;

            public Integer getDownstream() {
                return this.downstream;
            }

            public Integer getUpstream() {
                return this.upstream;
            }

            public void setDownstream(Integer num) {
                this.downstream = num;
            }

            public void setUpstream(Integer num) {
                this.upstream = num;
            }
        }

        public QualityBean getAttenuation() {
            return this.attenuation;
        }

        public Integer getCrcErrors() {
            return this.crcErrors;
        }

        public QualityBean getCurRate() {
            return this.curRate;
        }

        public Integer getDelay() {
            return this.delay;
        }

        public Integer getDmtFrameBytes() {
            return this.dmtFrameBytes;
        }

        public Integer getDmtRsSize() {
            return this.dmtRsSize;
        }

        public QualityBean getErrors() {
            return this.errors;
        }

        public Integer getInterleaveDepth() {
            return this.interleaveDepth;
        }

        public QualityBean getMaxRate() {
            return this.maxRate;
        }

        public QualityBean getPower() {
            return this.power;
        }

        public Integer getRsCodeBytes() {
            return this.rsCodeBytes;
        }

        public QualityBean getSnrMargin() {
            return this.snrMargin;
        }

        public void setAttenuation(QualityBean qualityBean) {
            this.attenuation = qualityBean;
        }

        public void setCrcErrors(Integer num) {
            this.crcErrors = num;
        }

        public void setCurRate(QualityBean qualityBean) {
            this.curRate = qualityBean;
        }

        public void setDelay(Integer num) {
            this.delay = num;
        }

        public void setDmtFrameBytes(Integer num) {
            this.dmtFrameBytes = num;
        }

        public void setDmtRsSize(Integer num) {
            this.dmtRsSize = num;
        }

        public void setErrors(QualityBean qualityBean) {
            this.errors = qualityBean;
        }

        public void setInterleaveDepth(Integer num) {
            this.interleaveDepth = num;
        }

        public void setMaxRate(QualityBean qualityBean) {
            this.maxRate = qualityBean;
        }

        public void setPower(QualityBean qualityBean) {
            this.power = qualityBean;
        }

        public void setRsCodeBytes(Integer num) {
            this.rsCodeBytes = num;
        }

        public void setSnrMargin(QualityBean qualityBean) {
            this.snrMargin = qualityBean;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LineStatus {
        public static final String CONNECTED = "connected";
        public static final String UNCONNECTED = "unconnected";
    }

    public DslStatusBean getDslStatus() {
        return this.dslStatus;
    }

    public LineQualityBean getLineQuality() {
        return this.lineQuality;
    }

    public void setDslStatus(DslStatusBean dslStatusBean) {
        this.dslStatus = dslStatusBean;
    }

    public void setLineQuality(LineQualityBean lineQualityBean) {
        this.lineQuality = lineQualityBean;
    }
}
