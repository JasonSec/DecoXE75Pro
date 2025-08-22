/*
 * Copyright 2017-2019, TP-LINK Technologies Co., Ltd.
 * File     :   dynamicNetwork.h
 * Time     :   2020/03/10 16:19:56
 * Author   :   Hombing
 * Version  :   0.1
 * Contact  :   hebin@tp-link.com.cn
 *
 * Desc     :   main function for dynamic networing.
 * History  :
 *    V0.1. 2020/03/10 16:19:56, Draft
 *    V0.2. 2020/03/10 16:19:56, Draft
 *
 */

#ifndef _DYNAMICNETWORK_H_
#define _DYNAMICNETWORK_H_

#include "ai_macros.h"
#include "dataInterface.h"
#include <stdbool.h>
#include <stdint.h>

#define ALG_5GFACTOR (2.0f) // it means 5G is importer than 2G, the factor is 2.
#define ALG_6GFACTOR (2.0f)

#define ALG_DEFAULT_TIMEOUT (240)

#define ALG_STRATEGY_CAREFUL_DELTA_LIMIT (1.5f)
#define ALG_STRATEGY_REDICAL_LIMIT (0.7f)

enum {
	BAND_2G =0,
	BAND_5G1,
	BAND_5G2,
	BAND_6G1,
	BAND_6G2,
};

void get_ap_rank(const char *apInfoPath, const char *scanningInfoPath, ApRank *pApRank);

int dn_network_judgement(FapAlgInterfaceInput *pFapAlgIn, ApAlgInterfaceOutput *pFapAlgOut, ApRank *pApRank, int apNum);

int dn_ap_get_parent_main_v2(char (*parentPool)[ALG_MAC_LENGTH], ApAlgInterfaceInput *apAlgInput, const char *apInfoPath, const char *bridgingInfoPath,
                          const char *scanningInfoPath, const char *apRankPath, const char *scoreInfoPath, const char *timeDelayInfoPath,
                          const char *patInfoPath);
void updateApPatParameters(const char *apInfoPath, const char *bridgingInfoPath, const char *patInfoPath);

#endif