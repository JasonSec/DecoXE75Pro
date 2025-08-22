/*
 * Copyright 2017-2020, TP-LINK Technologies Co., Ltd.
 * File     :   algDataInterfaceStruct.h
 * Time     :   2020/05/14 14:12:28
 * Author   :   Hombing
 * Version  :   1.0.0
 * Contact  :   hebin@tp-link.com.cn
 *
 * Desc     :   all algorithm data interface struct is listed here.
 * History  :
 *    V0.1. 2020/05/14 14:12:28, Draft
 *    V0.2. 2020/05/14
 */

#ifndef _ALGDATAINTERFACESTRUCT_H_
#define _ALGDATAINTERFACESTRUCT_H_

#include "ai_macros.h"
#include <stdbool.h>
#include <stdint.h>

#define ALG_MAC_LENGTH (16)

#define ALG_MAX_AP_NUM (30)
#define ALG_STA_BAND_NUM (5)      // 0=2.4G, 1=5G1, 2=5G2, 3=6G1, 4=6G2
#define ALG_STA_BANDWIDTH_NUM (4) // 0=HT20, 1=HT40, 2=HT80, 3=HT160
#define ALG_STA_MCS_NUM (12)
#define ALG_TOTAL_MODEL_COUNT (ALG_STA_BAND_NUM * ALG_STA_BANDWIDTH_NUM * ALG_STA_MCS_NUM)

//follow nrd ai-roaming define
#define STA_BAND_NUM (3)    //0=2.4G, 1=5G1, 2=5G2
#define STA_BANDWIDTH_NUM (4)    //0=HT20, 1=HT40, 2=HT80, 3=HT160
#define STA_MCS_NUM (3)    //0=MCS7, 1=MCS9, 2=MCS11
#define TOTAL_MODEL_COUNT (STA_BAND_NUM * STA_BANDWIDTH_NUM * STA_MCS_NUM)

#define ALG_RSSI_INPUT_RANGE (100)
#define ALG_RSSI_OUTPUT_RANGE (60)
#define ALG_STA_TOTAL_MODE_NUM (30) // number of availableModeList

#define ALG_TimeDelayTestCnt (15)   // Send only ALG_TimeDelayTestCnt
#define ALG_TIME_DELAY_TEST_CNT (15)   // Send only ALG_TIME_DELAY_TEST_CNT
#define ALG_MAX_DELAY_TIME (1000)   // if delay time is larger than ALG_MAX_DELAY_TIME, then replace it with ALG_MAX_DELAY_TIME.
#define ALG_WIRELESS_RATE_COUNT (6) // how much typical rates, maybe 2.4g has one, 5G band1 has one...

#define EMPTY_ADDR "000000000000"

typedef struct _ALG_CTRL_VERSION
{
    uint8_t major_ver;
    uint8_t minor_ver;
} ALG_CTRL_VERSION;

typedef struct _StaConnection
{
    uint16_t id;                    // id number, auto increased
    char deviceMac[ALG_MAC_LENGTH]; // station's MAC
    char apMac[ALG_MAC_LENGTH];     // Father AP's MAC
    uint16_t connectBand;           // 0=2.4G, 1=5G1, 2=5G2, 3=6G, 99=others
    uint16_t rssi;
    uint16_t rxRate;
    uint16_t txRate;
    uint16_t rxPackageCount;
    uint16_t txPackageCount;
    uint16_t wifimode;    // 0=worse than 11n, 1=11n, 2=11ac, 3=11ax, 99=others
    uint16_t bandwidth;   // 0=HT20, 1=HT40, 2=HT80, 3=HT160, 4=HT320, 99=others
    uint16_t mcslevel;    // 0=mcs0~7, 1=mcs8/9, 2=mcs10/11, 3=mcs13, 99=others
    uint16_t mimo;        // 0=unknow, 1=mimo1, 2=mimo2, 3=mimo3,......, same as NSS in alg
    uint16_t kvrCapacity; // 0=11kvr, 1=11kv, 99=others
    uint16_t noiselevel;
} StaConnection;

typedef struct _ApNodeV2
{
    char deviceMAC[ALG_MAC_LENGTH];
    char fatherDeviceMAC[ALG_MAC_LENGTH];
    uint8_t wirelessChannelUtilization[ALG_STA_BAND_NUM]; // 0=2.4G, 1=5G1, 2=5G2, 3=6G
    uint8_t plcUtilization;
    uint8_t ethernetUtilization;
    uint16_t wirelessRxRate[ALG_STA_BAND_NUM]; // 0=2.4G, 1=5G1, 2=5G2, 3=6G
    uint16_t wirelessTxRate[ALG_STA_BAND_NUM]; // 0=2.4G, 1=5G1, 2=5G2, 3=6G
    uint16_t plcRate;
    uint16_t ethernetRate;
    uint16_t offset[ALG_STA_BAND_NUM]; // 0=2.4G, 1=5G1, 2=5G2, 3=6G
    uint8_t tipc_node;
}ApNodeV2;

typedef struct _AlgWifiMode
{
    uint8_t available; // 0=not available, 1=available for bridging and been bridged
    uint8_t NSS;
    uint8_t wifiMode;  // wifiMode: 0=worse than 11n, 1=11n, 2=11ac, 3=11ax, 4=others
    uint8_t bandWidth; // bandWidth: 0=HT20, 1=HT40, 2=HT80, 3=HT160, 4=HT320, 99=others
    uint8_t mcsLevel;  // mcsLevel: 0=mcs0~7, 1=mcs8/9, 2=mcs10/11, 3=mcs13, 99=others
    uint8_t channel;
    uint8_t reserved;
} AlgWifiMode;

typedef struct _ApModeV2
{
    char apMac[ALG_MAC_LENGTH];
    AlgWifiMode algWifiMode[ALG_STA_BAND_NUM];
} ApModeV2;

typedef struct _ApInfoAllV2
{
    ALG_CTRL_VERSION alg_version;
    ApNodeV2 apNodeV2;
    AlgWifiMode algWifiMode[ALG_STA_BAND_NUM];
} ApInfoAllV2;

typedef struct _CandidateAp
{
    char apMac[ALG_MAC_LENGTH];
    uint8_t connectBand; // 0=2.4G, 1=5G1, 2=5G2, 3=others
    uint8_t roamingAvailable;
    uint8_t rssi;
    uint16_t throughput;
    uint8_t wifimode;  // 0=worse than 11n, 1=11n, 2=11ac, 3=11ax, 99=others
    uint8_t bandwidth; // 0=HT20, 1=HT40, 2=HT80, 3=HT160, 4=HT320, 99=others
    uint8_t mcslevel;  // 0=mcs0~7, 1=mcs8/9, 2=mcs10/11, 3=mcs13, 99=others,
    uint8_t mimo;      // 0=unknow, 1=mimo1, 2=mimo2, 3=mimo3,......, same as NSS in alg
} CandidateAp;

typedef struct _PatParameter
{
    char deviceMac[ALG_MAC_LENGTH];
    uint16_t bParameter[TOTAL_MODEL_COUNT];
    uint16_t cParameter[TOTAL_MODEL_COUNT];
} PatParameter;

// used by algorithm.
typedef struct _AlgPatParameter
{
    char deviceMac[ALG_MAC_LENGTH];

    AI_FLOAT allParameter[STA_BAND_NUM][STA_BANDWIDTH_NUM][STA_MCS_NUM][3]; // allParameter[][][][0/1/2] means a/b/c
} AlgPatParameter;

// used when write and read file.
#define PARAB_CHANGED 0x01
#define PARAC_CHANGED 0x02
typedef struct _PatParameterV2
{
    char deviceMac[ALG_MAC_LENGTH];
    uint8_t commonPatNum;
    struct _SinglePat
    {
        uint8_t isChanged;
        uint8_t bandOrder;
        uint8_t channelWidthOrder;
        uint8_t mcsOrder;
        uint8_t paraB;
        uint16_t paraC;
    } singlePat[ALG_TOTAL_MODEL_COUNT];
}PatParameterV2;

// used by algorithm.
typedef struct _AlgPatParameterV2
{
    char deviceMac[ALG_MAC_LENGTH];
    uint8_t commonPatNum;
    struct _AlgSinglePat
    {
        uint8_t bandOrder;
        uint8_t channelWidthOrder;
        uint8_t mcsOrder;
        AI_FLOAT paraA;
        AI_FLOAT paraB;
        AI_FLOAT paraC;
    } algSinglePat[ALG_TOTAL_MODEL_COUNT];
} AlgPatParameterV2;

typedef struct _BridgingNodeV2
{
    char deviceMAC[ALG_MAC_LENGTH];
    char fatherDeviceMAC[ALG_MAC_LENGTH];
    uint8_t bridgingRssi[ALG_STA_BAND_NUM];
    uint16_t bridgingRxRate[ALG_STA_BAND_NUM];
    uint16_t bridgingTxRate[ALG_STA_BAND_NUM];
	uint8_t bridgingRxMcs[ALG_STA_BAND_NUM];
	uint8_t bridgingTxMcs[ALG_STA_BAND_NUM];
} BridgingNodeV2;

// scanning info
typedef struct _ScanningInfo
{
    char deviceMAC[ALG_MAC_LENGTH];
    char neighbourMAC[ALG_MAC_LENGTH];
    uint8_t band; // 0=2.4G, 1=5G1, 2=5G2, 3=6G, 99=others 
    uint8_t channel;
    uint8_t rssi;
} ScanningInfo;

// time delay info format, get data from DUT.
typedef struct _TimeDelayInfo
{
    char fatherMAC[ALG_MAC_LENGTH];
    uint16_t delayTime[ALG_TimeDelayTestCnt];
} TimeDelayInfo;

typedef struct _ScoreInfo
{
    char fatherMAC[ALG_MAC_LENGTH];
    uint8_t apRank;            // ap rank based on the distance from FAP.
    AI_FLOAT hopsFactor;           // ap's wireless hops from FAP.
    uint8_t timeDelayTestCnt;  // 0 stand for no test data
    uint16_t timeDelayAverage; // default is 65535, when no test data.
    AI_FLOAT timeNormalization;
    uint16_t thrputPredict;
    uint8_t rssi[ALG_STA_BAND_NUM];
    uint16_t negoRate[ALG_STA_BAND_NUM]; // ( Rx and Tx )/2
    uint16_t patRate[ALG_STA_BAND_NUM]; // infer from pat parameters
} ScoreInfo;

typedef enum
{
    ALG_STRATEGY_UNKNOW = 0,     /* judged by algorithm. */
    ALG_STRATEGY_CAREFUL = 1,    /* must be careful. */
    ALG_STRATEGY_REDICAL = 2,    /* algorithm can do more try. */
    ALG_STRATEGY_GET_BEST = 3,   /* just get the best one. */
} ALG_STRATEGY;

typedef struct _ApAlgInterfaceInput
{
    char deviceMAC[ALG_MAC_LENGTH]; // which ap is called.
    char fatherMAC[ALG_MAC_LENGTH]; // fatherMac.
    ALG_STRATEGY algStrategy;
    uint8_t staCnt;       // station count
    uint8_t fowardStatus; // 0: no foward flow exixt, 1, few foward flow, 2, large foward flow
    uint8_t backApCnt;    // ap's count bridging at the ap
} ApAlgInterfaceInput;

typedef struct _FapAlgInterfaceInput
{
    ALG_STRATEGY algStrategy;
    char lastApMac[ALG_MAC_LENGTH]; // last optimization ap's mac
    uint8_t staCnt; // station count under not only the FAP but also the whole network.
} FapAlgInterfaceInput;

typedef struct _ApAlgInterfaceOutput
{
    char srcMAC[ALG_MAC_LENGTH]; // when send from fap, it is fap's mac, dst is ap's mac
    char dstMAC[ALG_MAC_LENGTH]; // when return from ap, it is ap's mac, dst is fap's mac
    ALG_STRATEGY algStrategy;
    uint8_t timeout; // n: n seconds later
} ApAlgInterfaceOutput;

typedef struct _ApRank
{
    char deviceMAC[ALG_MAC_LENGTH];
    char ethFatherMAC[ALG_MAC_LENGTH]; // if not bridging father ap with ethernet, fill with 000000000000
    uint8_t apRank;
} ApRank;

typedef struct _ApThrRank
{
    char deviceMAC[ALG_MAC_LENGTH];
    char fatherMAC[ALG_MAC_LENGTH];
    uint8_t apRank;
    uint16_t throughput;
} ApThrRank;

typedef struct _ApRankIndex
{
	ApThrRank apRank[ALG_MAX_AP_NUM];
    uint8_t cnt;
	uint8_t process_re;
    ALG_STRATEGY alg_strategy;
    uint32_t starttime;
} ApRankIndex;

#endif
