/*
 * Copyright 2017-2019, TP-LINK Technologies Co., Ltd.
 * File     :   dataInterface.h
 * Time     :   2019/09/06 14:12:28
 * Author   :   Tanjiajie
 * Version  :   1.0.0
 * Contact  :   tanjiajie@tp-link.com.cn
 *
 * Desc     :   PAT data analyzing script.
 * History  :
 *    V0.1. 2019/09/06 14:12:28, Draft
 *    V0.2. 2019/09/
 */
#ifndef _DATAINTERFACE_H_
#define _DATAINTERFACE_H_

#include "ai_macros.h"
#include <stdbool.h>
#include <stdint.h>

#include "algDataInterfaceStruct.h"

#define ALG_SCALE_RANGE (100)     // it can be 100 or 255 standing for 100% in the ChannelUtilization.
#define ALG_SCALE_ACCURACY (0.01) // it must be change togather with ALG_SCALE_RANGE. 100 -> 0.01, 255 -> 0.00392
#define ALG_MAX_CHANNEL_LOAD ((uint8_t)(0.95 * ALG_SCALE_RANGE))

#define ALG_STA_PACKAGE_FILTER (0)

int dataLineCounter(const char *path);

bool touchFile(const char *path);

bool stationInfoOnlyReader(const char *path, StaConnection *pNodeSta);

bool stationNodeInfoReader(const char *path, const char *path2, StaConnection *pNodeSta);

bool stationNodeInfoWriter(const char *path, StaConnection *pNodeSta, int staNum);

bool stationInfoAppendWriter(const char *path, StaConnection *pIncomeStaInfo, int staNum);

bool candidateApNodeInfoReader(const char *path, CandidateAp *pCandidateAp);

bool candidateApNodeInfoWriter(const char *path, CandidateAp *pCandidateAp, int canApNum);

void mimoSync(StaConnection *pNodeSta, int cnt);

bool patParameterReader(const char *path, int cnt, PatParameter *pPatParameter);

bool patParameterReaderV2(const char *path, int cnt, PatParameterV2 *pPatParameterV2);

bool patParameterWriterV2(const char *path, int apNum, PatParameterV2 *pPatParameterV2, char (*macPool)[ALG_MAC_LENGTH]);

void patInitV2(const char *path, char mac[ALG_MAC_LENGTH]);

uint16_t getPeekThr(uint8_t bandOrder, uint8_t channelWidthOrder, uint8_t mcsOrder);

bool patInt2Alg(int cnt, PatParameter *pPatParameter, AlgPatParameter *pAlgPatParameter);

void patInt2AlgV2(int cnt, PatParameterV2 *pPatParameterV2, AlgPatParameterV2 *pAlgPatParameterV2);

bool patAlg2IntV2(int cnt, PatParameterV2 *pPatParameterV2, AlgPatParameterV2 *pAlgPatParameterV2);

bool bridgingApNodeInfoReader(const char *path, BridgingNodeV2 *pBridgingNode);

bool bridgingApNodeInfoWriter(const char *path, BridgingNodeV2 *pBridgingNode, int cnt);

bool updateSingleBridgingInfo(const char *path, BridgingNodeV2 *pIncomeBridgingInfo, bool isFap);

bool scanningInfoReader(const char *path, ScanningInfo *pScanningInfo);

bool scanningInfoWriter(const char *path, ScanningInfo *pScanningInfo, int cnt);

bool scanningInfoDeleter(const char *path, char *curApMac);

bool appendScanningInfo(const char *path, ScanningInfo *pIncomeScanningInfo, int cnt);

bool appendSingleScanningInfo(const char *path, ScanningInfo *pIncomeScanningInfo);

bool timeDelayInfoReader(const char *path, TimeDelayInfo *pTimeDelayInfo, int cnt);

bool timeDelayInfoWriter(const char *path, TimeDelayInfo *pTimeDelayInfo, int cnt);

bool emptyTimeDelayFile(const char *path);

bool updateSingleTimeDelayInfo(const char *path, TimeDelayInfo *pIncomeTimeDelayInfo);

bool appendSingleTimeDelayInfo(const char *path, TimeDelayInfo *pIncomeTimeDelayInfo);

bool scoreInfoReader(const char *path, ScoreInfo *pScoreInfo, int cnt);

int scoreInfoCntReader(const char *path);

bool scoreInfoWriter(const char *path, ScoreInfo *pScoreInfo, int cnt);

bool apAllInfoOnlyReader(const char *path, ApInfoAllV2 *pApInfoAllV2, int cnt, char (*macPool)[ALG_MAC_LENGTH]);

bool apAllInfoReader(const char *path, ApInfoAllV2 *pApInfoAllV2, int cnt, char (*macPool)[ALG_MAC_LENGTH]);

bool apAllDetailInfoReader(const char *path, ApInfoAllV2 *pApInfoAllV2, uint8_t cnt, char (*macPool)[ALG_MAC_LENGTH]);

bool apAllInfoWriter(const char *path, ApInfoAllV2 *pApInfoAllV2, int cnt, bool replaceVersion);

bool apAllDetailInfoWriter(const char *path, ApInfoAllV2 *pApInfoAllV2, int cnt, bool replaceVersion);

bool updataSingleApAllInfo(const char *path, ApInfoAllV2 *pApInfoAllV2);

bool deleteSingleApAllInfo(const char *path, char mac[ALG_MAC_LENGTH]);

bool apRankInfoReader(const char *path, ApRank *pApRank);

bool apRankInfoWriter(const char *path, ApRank *pApRank, int cnt);

bool apRankIndexInfoReader(const char *path, ApRankIndex *pApRankIndex);

bool apRankIndexInfoWriter(const char *path, ApRankIndex *pApRankIndex);

bool updataSingleApRankInfo(const char *path, ApRank *pIncomeApRank);

bool apAlgOutputInfoReader(const char *path, ApAlgInterfaceOutput *pApAlgOutput);

bool apAlgOutputInfoWriter(const char *path, ApAlgInterfaceOutput *pApAlgOutput);

#endif
