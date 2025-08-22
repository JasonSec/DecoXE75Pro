/*
 * Copyright (c) 2006-2020 TP-Link Technologies CO.,LTD. All rights reserved.
 * 
 * File name       : aidata.h
 * Description     :
 * 
 * Author          : Wu Kan
 * Date Created    : 2020-05-02
 */

#ifndef __AIDATA_H__
#define __AIDATA_H__

#include <stdint.h>
#include "algDataInterfaceStruct.h"


/* -------------------------------------------------------------------------- */
/*                                   DEFINES                                  */
/* -------------------------------------------------------------------------- */
#define AI_DATA_TYPE_NULL               0
#define AI_DATA_TYPE_STRING             1
#define AI_DATA_TYPE_DEVINFO            5
#define AI_DATA_TYPE_TOPOINFO           6
#define AI_DATA_TYPE_PATINFO            7
#define AI_DATA_TYPE_BRIDGEINFO         8
#define AI_DATA_TYPE_SCANINFO           9
#define AI_DATA_TYPE_TIMEDELAY          10
#define AI_DATA_TYPE_APMODE             11
#define AI_DATA_TYPE_BSSIDSET           12
#define AI_DATA_TYPE_APRANK             13
#define AI_DATA_TYPE_NWKOUT             14
#define AI_DATA_TYPE_APRANK_INDEX       15
#define AI_DATA_TYPE_FIRST_ROAMING       16
#define AI_DATA_TYPE_SYNC_DEVINFO       17
#define AI_DATA_TYPE_ALL_APINFO         18



#define AI_DATA_VERSION_V1              1

#define AI_DATA_WL_BAND_MAX             4   /* 2.4g, 5g1, 5g2, 6g1 */
#define AI_DATA_USER_WL_BAND_MAX        2   /* 2.4g, 5g1 */

#define AI_DATA_DELAY_CNT_MAX           10

enum {
    AI_DATA_BAND_24G = 0,
    AI_DATA_BAND_5G1 = 1,
    AI_DATA_BAND_5G2 = 2,
    AI_DATA_BAND_6G1 = 3,
    AI_DATA_BAND_6G2 = 4,
    AI_DATA_BAND_ETH = 5,
    AI_DATA_BAND_PLC = 6,
    AI_DATA_BAND_MAX = 7,
};

enum aidata_wifimode_e {
    aidata_wifimdoe_basic = 0, /* worse than 11n */
    aidata_wifimode_11n,
    aidata_wifimode_11ac,
    aidata_wifimode_11ax,
    aidata_wifimode_other,
};

enum aidata_bandwidth_e {
    aidata_bandwidth_20 = 0,
    aidata_bandwidth_40,
    aidata_bandwidth_80,
    aidata_bandwidth_160,
    aidata_bandwidth_other,
};

struct aidata_ethaddr_t {
    uint8_t octet[6];
} __attribute__ ((packed));

struct aidata_backhaul_link_t {
    uint16_t rxrate;
    uint16_t txrate;
    uint8_t rssi;
    uint8_t util;
	uint8_t rx_mcs;
	uint8_t tx_mcs;
    uint8_t padded[2];
} __attribute__ ((packed));

/* dev_info_v1 */
struct aidata_dev_info_t {
    struct aidata_ethaddr_t device_mac;
    struct aidata_ethaddr_t parent_mac;
    struct aidata_backhaul_link_t link[AI_DATA_BAND_MAX];
    struct aidata_ethaddr_t host_bssid[AI_DATA_USER_WL_BAND_MAX];
    struct aidata_ethaddr_t guest_bssid[AI_DATA_USER_WL_BAND_MAX];
    uint8_t tipc_node;
    struct {
        uint8_t backhaul_available;
        uint8_t num_streams;
        uint8_t wifi_mode;
        uint8_t band_width;
        uint8_t mcs_level;
        uint8_t channel;
        uint8_t reserved;
        uint8_t padded;
    } mode[AI_DATA_WL_BAND_MAX];
} __attribute__ ((packed));

struct aidata_topo_info_t {
    struct aidata_ethaddr_t device_mac;
    struct aidata_ethaddr_t parent_mac;
    struct aidata_backhaul_link_t link[AI_DATA_BAND_MAX];
} __attribute__ ((packed));

struct aidata_pat_info_t {
    struct aidata_ethaddr_t device_mac;
//#define TOTAL_MODEL_NUM     36
    struct {
        uint16_t b;
        uint16_t c;
    } __attribute__ ((packed)) pars[ALG_TOTAL_MODEL_COUNT];
} __attribute__ ((packed));

struct aidata_pat_info_v2_t {
    struct aidata_ethaddr_t device_mac;
	uint8_t commonPatNum;
    struct {
        uint8_t isChanged;
        uint8_t bandOrder;
        uint8_t channelWidthOrder;
        uint8_t mcsOrder;
        uint8_t b;
        uint16_t c;
    } __attribute__ ((packed)) pars[ALG_TOTAL_MODEL_COUNT];
} __attribute__ ((packed));

struct aidata_bridge_info_t {
    struct aidata_ethaddr_t device_mac;
    struct aidata_ethaddr_t parent_mac;
    struct aidata_backhaul_link_t link[AI_DATA_WL_BAND_MAX];
} __attribute__ ((packed));

struct aidata_ap_mode_t {
    struct aidata_ethaddr_t device_mac;
    struct aidata_ethaddr_t parent_mac;
    struct {
        uint8_t backhaul_available;
        uint8_t num_streams;
        uint8_t wifi_mode;
        uint8_t band_width;
        uint8_t mcs_level;
        uint8_t channel;
        uint8_t reserved;
        uint8_t padded;
    } mode[AI_DATA_WL_BAND_MAX];
} __attribute__ ((packed));

struct aidata_scan_entry_t {
    struct aidata_ethaddr_t neighbor_mac;
    struct aidata_ethaddr_t bssid;
    uint8_t band;
    uint8_t channel;
    uint8_t rssi;
    uint8_t padded;
    uint32_t ip;
} __attribute__ ((packed));

struct aidata_scan_info_t {
    struct aidata_ethaddr_t device_mac;
    uint8_t num_scan;
    uint8_t padded;
    struct aidata_scan_entry_t scan_list[0];
} __attribute__ ((packed));

struct aidata_dev_and_scan_info_t
{
    struct aidata_dev_info_t dev_info;
    struct aidata_scan_info_t scan_info;
} __attribute__ ((packed));

struct aidata_time_delay_t {
    struct aidata_ethaddr_t parent_mac;
    uint16_t delay_ms[AI_DATA_DELAY_CNT_MAX];
} __attribute__ ((packed));

struct aidata_bssid_set_t {
    struct aidata_ethaddr_t device_mac;
    struct aidata_ethaddr_t host_bssid[AI_DATA_USER_WL_BAND_MAX];
    struct aidata_ethaddr_t guest_bssid[AI_DATA_USER_WL_BAND_MAX];
} __attribute__ ((packed));

struct aidata_rank_entry_t {
    struct aidata_ethaddr_t device_mac;
    struct aidata_ethaddr_t eth_father_mac;
    uint8_t rank;
    uint8_t padded;
} __attribute__ ((packed));

struct aidata_ap_rank_t {
    uint8_t num;
    uint8_t padded[3];
    struct aidata_rank_entry_t rank_list[0];
} __attribute__ ((packed));

struct aidata_thr_rank_entry_t {
    struct aidata_ethaddr_t device_mac;
    struct aidata_ethaddr_t father_mac;
    uint8_t rank;
    uint16_t throughput;
	uint8_t padded;
} __attribute__ ((packed));

struct aidata_ap_rank_index_t {
    uint8_t num;
	uint8_t process_re;
    uint8_t alg_strategy;
    uint32_t starttime;
    uint8_t padded[2];
    struct aidata_thr_rank_entry_t rank_list[0];
} __attribute__ ((packed));

struct aidata_network_out_t {
    struct aidata_ethaddr_t src_mac;
    struct aidata_ethaddr_t dst_mac;
    uint8_t alg_strategy;
    uint8_t timeout_sec;
} __attribute__ ((packed));

struct aidata_ap_info_t {
    uint8_t num;
    struct aidata_dev_info_t info_list[0];
}__attribute__((packed));


/* -------------------------------------------------------------------------- */
/*                                 PROTOTYPES                                 */
/* -------------------------------------------------------------------------- */
int aidata_host_to_network(void *src, int srclen,
    void *dst, int dstlen, int type);
int aidata_network_to_host(void *src, int srclen,
    void *dst, int dstlen, int type);
int aidata_devinfo_to_topoinfo(struct aidata_dev_info_t *devinfo,
    struct aidata_topo_info_t *topoinfo);
int aidata_devinfo_to_bridgeinfo(struct aidata_dev_info_t *devinfo,
    struct aidata_bridge_info_t *bridgeinfo);
int aidata_devinfo_to_bssidset(struct aidata_dev_info_t *devinfo,
    struct aidata_bssid_set_t *bssidset);

int aidata_devinfo_to_alg_topoinfo(struct aidata_dev_info_t *devinfo,
    ApNodeV2 *nodeV2);
int aidata_devinfo_to_alg_bridgeinfo(struct aidata_dev_info_t *devinfo,
    BridgingNodeV2 *nodeV2);
int aidata_devinfo_to_alg_apinfoall(struct aidata_dev_info_t *devinfo,
    ApInfoAllV2 *infoV2);
int aidata_patinfo_to_alg_patinfo(struct aidata_pat_info_v2_t *patinfo,
    PatParameterV2 *info);
int aidata_rankentry_to_alg_aprank(struct aidata_rank_entry_t *entry,
    ApRank *rank);
int aidata_thrrankentry_to_alg_aprankindex(struct aidata_thr_rank_entry_t *entry,
    ApThrRank *thrrank);
int aidata_nwkout_to_alg_out(struct aidata_network_out_t *nwkout,
    ApAlgInterfaceOutput *out);


#endif /* __AIDATA_H__ */
