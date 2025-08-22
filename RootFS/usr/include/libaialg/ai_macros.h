#ifndef _AI_MACROS_H_
#define _AI_MACROS_H_

#define AI_FLOAT float
#define SCANF_FORMAT_APINFO ("%12s %12s %hhu %hhu %hhu %hhu %hhu %hhu %hu %hu %hu %hu %hu %hu %hu %hu %hu %hu %hu\n")
#define SCANF_FORMAT_APRANK ("%12s %12s %hhu\n")
#define SCANF_FORMAT_APINFOALL                                                                                                                                 \
    ("%hhu %hhu %12s %12s %hhu %hhu %hhu %hhu %hhu %hhu %hu %hu %hu %hu %hu %hu %hu %hu %hu %hu %hu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu " \
     "%hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu\n")
#define SCANF_FORMAT_BRIDGINGAP ("%12s %12s %2hhu %2hhu %2hhu %2hhu %3hu %3hu %4hu %4hu %4hu %4hu %4hu %4hu %2hhu %2hhu %2hhu %2hhu %2hhu %2hhu %2hhu %2hhu\n")
#define SCANF_FORMAT_STAINFO ("%3hu %12s %12s %2hu %4hu %4hu %4hu %4hu %hu %hu %hu %hu %hu %hu %hu\n")
#define SCANF_FORMAT_CANDIDATEAP ("%12s %hhu %hhu %hhu %hu %hhu %hhu %hhu %hhu\n")
#define SCANF_FORMAT_FATHERINFO ("%hhu %12s %12s %hu\n")
#define SCANF_FORMAT_SCANNINGINFO ("%12s %12s %2hhu %3hhu %3hhu\n")
#define SCANF_FORMAT_TIMEDELAYINFO ("%12s %hu %hu %hu %hu %hu %hu %hu %hu %hu %hu\n")

#define SCANF_FORMAT_ALGWIFIMODE ("%hhu %hhu %hhu %hhu %hhu %hhu %hhu")

#define FPRINTF_FORMAT_APINFO SCANF_FORMAT_APINFO
#define FPRINTF_FORMAT_APRANK SCANF_FORMAT_APRANK
#define FPRINTF_FORMAT_APINFOALL                                                                                                                               \
    ("%hhu %hhu %12s %12s %2hhu %2hhu %2hhu %2hhu %2hhu %2hhu %3hu %3hu %4hu %4hu %4hu %4hu %4hu %4hu %3hu %4hu %2hu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu "  \
     "%hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu %hhu\n")
#define FPRINTF_FORMAT_BRIDGINGAP SCANF_FORMAT_BRIDGINGAP
#define FPRINTF_FORMAT_CANDIDATEAP SCANF_FORMAT_CANDIDATEAP
#define FPRINTF_FORMAT_STAINFO SCANF_FORMAT_STAINFO
#define FPRINTF_FORMAT_FATHERINFO SCANF_FORMAT_FATHERINFO
#define FPRINTF_FORMAT_SCANNINGINFO SCANF_FORMAT_SCANNINGINFO

#define PAT_FORMAT_INFO ("%f %f %f\n")

void libai_log(const char *format, ...);
// this is macro flag, it is only used for algorithm.
#define ALG_AI_DEBUG (1)
extern int g_awn_debug;
#include <syslog.h>
#define ALG_AR_DEBUG(fmt, args...) do { \
	if (g_awn_debug >= LOG_INFO) \
    libai_log("libai: [%s:%d]: " fmt "", __func__, __LINE__, ## args); \
} while (0)
#define ALG_AR_NOTICE(fmt, args...) do { \
	if (g_awn_debug >= LOG_NOTICE) \
	libai_log("libai: [%s:%d]: " fmt "", __func__, __LINE__, ## args); \
} while (0)
#define ALG_AR_WARNING(fmt, args...) do { \
	if (g_awn_debug >= LOG_WARNING) \
	libai_log("libai: [%s:%d]: " fmt "", __func__, __LINE__, ## args); \
} while (0)
#define ALG_AR_ERROR(fmt, args...) do { \
	if (g_awn_debug >= LOG_ERR) \
    libai_log("libai: [%s:%d]: " fmt "", __func__, __LINE__, ## args); \
} while (0)

#define PTF_C(x) printf("%s = '%c'\n", #x, x);
#define PTF_I(x) printf("%s = %d\n", #x, x);
#define PTF_F(x) printf("%s = %f\n", #x, x);
#define PTF_S(x) printf("%s = \"%s\"\n", #x, x);

// only used in ai roaming
#define AR_PAT_MAXTHR_FILE "/tmp/roamingData/maxThr.txt"
#define AR_PAT_STAINFO_FILE "/tmp/roamingData/staInfo.txt"
#define AR_PAT_CANDIDATE_FILE "/tmp/roamingData/candidateAP.txt"
#define AR_ROAMING_APINFO_FILE "/tmp/roamingData/apInfo.txt"
#define AR_PAT_STAINFOPOOL_FILE "/tmp/roamingData/staInfoPool.txt"
#define AR_ROAMING_PATINFORATE_FILE "/tmp/roamingData/patInfoRate.txt"
#define CUR_AR_PAT_PATINFORATE_FILE "/tmp/roamingData/curPatInfoRate.txt"

// only uesd in dynamic network
#define AR_AP_SCORE_INFO_FILE "/tmp/dynamicNetworking/scoreInfo.txt"
#define AR_BRIDGING_INFO_FILE "/tmp/dynamicNetworking/bridgingInfo.txt"
#define AR_SCANNING_INFO_FILE "/tmp/dynamicNetworking/scanningInfo.txt"
#define AR_NETWORK_APINFO_FILE "/tmp/dynamicNetworking/apInfo.txt"
#define AR_TIME_DELAY_INFO_FILE "/tmp/dynamicNetworking/timeDelayInfo.txt"
#define AR_AP_RANK_INFO_FILE "/tmp/dynamicNetworking/apRank.txt"
#define AR_AP_RANK_INDEX_INFO_FILE "/tmp/dynamicNetworking/apRankIndex.txt"
#define AR_NETWOKING_PATINFORATE_FILE "/tmp/dynamicNetworking/patInfoRate.txt"

#endif
