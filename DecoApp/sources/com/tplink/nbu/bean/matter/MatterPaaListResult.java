package com.tplink.nbu.bean.matter;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class MatterPaaListResult {
    private List<ApprovedCertificates> approvedCertificates;
    private Pagination pagination;

    public static class ApprovalInfo {
        private String address;
        private String info;
        private String time;

        public String getAddress() {
            return this.address;
        }

        public String getInfo() {
            return this.info;
        }

        public String getTime() {
            return this.time;
        }

        public void setAddress(String str) {
            this.address = str;
        }

        public void setInfo(String str) {
            this.info = str;
        }

        public void setTime(String str) {
            this.time = str;
        }
    }

    public static class ApprovedCertificates {
        private List<CertInfo> certs;
        private String subject;
        private String subjectKeyId;

        public List<CertInfo> getCerts() {
            return this.certs;
        }

        public String getSubject() {
            return this.subject;
        }

        public String getSubjectKeyId() {
            return this.subjectKeyId;
        }

        public void setCerts(List<CertInfo> list) {
            this.certs = list;
        }

        public void setSubject(String str) {
            this.subject = str;
        }

        public void setSubjectKeyId(String str) {
            this.subjectKeyId = str;
        }
    }

    public static class CertInfo {
        private List<ApprovalInfo> approvals;
        private String authorityKeyId;
        private boolean isRoot;
        private String issuer;
        private String owner;
        private String pemCert;
        private List<ApprovalInfo> rejects;
        private String rootSubject;
        private String rootSubjectKeyId;
        private String serialNumber;
        private String subject;
        private String subjectAsText;
        private String subjectKeyId;

        public List<ApprovalInfo> getApprovals() {
            return this.approvals;
        }

        public String getAuthorityKeyId() {
            return this.authorityKeyId;
        }

        public String getIssuer() {
            return this.issuer;
        }

        public String getOwner() {
            return this.owner;
        }

        public String getPemCert() {
            return this.pemCert;
        }

        public List<ApprovalInfo> getRejects() {
            return this.rejects;
        }

        public String getRootSubject() {
            return this.rootSubject;
        }

        public String getRootSubjectKeyId() {
            return this.rootSubjectKeyId;
        }

        public String getSerialNumber() {
            return this.serialNumber;
        }

        public String getSubject() {
            return this.subject;
        }

        public String getSubjectAsText() {
            return this.subjectAsText;
        }

        public String getSubjectKeyId() {
            return this.subjectKeyId;
        }

        public boolean isRoot() {
            return this.isRoot;
        }

        public void setApprovals(List<ApprovalInfo> list) {
            this.approvals = list;
        }

        public void setAuthorityKeyId(String str) {
            this.authorityKeyId = str;
        }

        public void setIssuer(String str) {
            this.issuer = str;
        }

        public void setOwner(String str) {
            this.owner = str;
        }

        public void setPemCert(String str) {
            this.pemCert = str;
        }

        public void setRejects(List<ApprovalInfo> list) {
            this.rejects = list;
        }

        public void setRoot(boolean z10) {
            this.isRoot = z10;
        }

        public void setRootSubject(String str) {
            this.rootSubject = str;
        }

        public void setRootSubjectKeyId(String str) {
            this.rootSubjectKeyId = str;
        }

        public void setSerialNumber(String str) {
            this.serialNumber = str;
        }

        public void setSubject(String str) {
            this.subject = str;
        }

        public void setSubjectAsText(String str) {
            this.subjectAsText = str;
        }

        public void setSubjectKeyId(String str) {
            this.subjectKeyId = str;
        }
    }

    public static class Pagination {
        @SerializedName("next_key")
        private String nextKey;
        private String total;

        public String getNextKey() {
            return this.nextKey;
        }

        public String getTotal() {
            return this.total;
        }

        public void setNextKey(String str) {
            this.nextKey = str;
        }

        public void setTotal(String str) {
            this.total = str;
        }
    }

    public List<ApprovedCertificates> getApprovedCertificates() {
        return this.approvedCertificates;
    }

    public Pagination getPagination() {
        return this.pagination;
    }

    public void setApprovedCertificates(List<ApprovedCertificates> list) {
        this.approvedCertificates = list;
    }

    public void setPagination(Pagination pagination2) {
        this.pagination = pagination2;
    }
}
