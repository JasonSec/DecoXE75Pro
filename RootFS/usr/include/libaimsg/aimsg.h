/*
 * Copyright (c) 2006-2020 TP-Link Technologies CO.,LTD. All rights reserved.
 * 
 * File name       : aimsg.h
 * Description     :
 * 
 * Author          : Wu Kan
 * Date Created    : 2020-05-07
 */

#ifndef __AIMSG_H__
#define __AIMSG_H__

#include <stdint.h>

/* -------------------------------------------------------------------------- */
/*                                   DEFINES                                  */
/* -------------------------------------------------------------------------- */
/* 'A''I''M'(sg)'M'(agic) */
#define AI_MSG_MAGIC_NUMBER             0x41494D4D

#define AI_MSG_OP_NULL                  0
#define AI_MSG_OP_TEST                  1
#define AI_MSG_OP_SYNC                  5 /* sync to all devices */
#define AI_MSG_OP_GET                   6
#define AI_MSG_OP_UPDATE                7 /* request update data */
#define AI_MSG_OP_REPORT                8 /* report to FAP */
#define AI_MSG_OP_REQUEST               9 /* request to RE */


#define AI_MSG_SUBOP_NULL               0
/* test sub op */
#define AI_MSG_SUBOP_TEST_PING          1
#define AI_MSG_SUBOP_TEST_PONG          2
/* get sub op */
#define AI_MSG_SUBOP_GET_SYNC           1
#define AI_MSG_SUBOP_GET_ASYNC          2
/* report sub op */
#define AI_MSG_SUBOP_REPORT_AP          1
#define AI_MSG_SUBOP_REPORT_RE          2

#define AI_MSG_MODULE_NULL              0
#define AI_MSG_MODULE_TEST              1
#define AI_MSG_MODULE_CENTER            5
#define AI_MSG_MODULE_ROAMING           6
#define AI_MSG_MODULE_NETWORKING        7

/**
 * AIMSG
 * |---------------|---------------|---------------|---------------|
 * |--------------------------- magic -----------------------------|
 * |----- op ------|--- sub op ----|---- type -----|--- version ---|
 * |----- src -----|-- reserved ---|-- reserved ---|-- reserved ---|
 * |----------------------- payload length ------------------------|
 * |-------------------------- timestamp --------------------------|
 * |*************************** payload ***************************|
 */
struct aimsg_hdr_t {
    uint32_t magic;
    uint8_t op;
    uint8_t sub_op;
    uint8_t type;
    uint8_t version;
    uint8_t src_module;
    uint8_t reserved[3];
    uint32_t payload_len;
    uint32_t timestamp_s;
    uint8_t payload[0];
} __attribute__ ((packed));

#include <sys/un.h>
#define aimsg_addr              sockaddr_un

typedef int (*aimsg_recv_cb)(void *, int, struct aimsg_addr *);


/* -------------------------------------------------------------------------- */
/*                                 PROTOTYPES                                 */
/* -------------------------------------------------------------------------- */
int aimsg_server_init(int module, aimsg_recv_cb cb);
int aimsg_server_fini(void);
int aimsg_send(int module, void *buf, int len);
int aimsg_sendto(struct aimsg_addr *addr, void *buf, int len);
int aimsg_send_and_wait_for_reply(int module, void *buf, int len, int time_msec,
    aimsg_recv_cb cb);
int aimsg_hdr_hton(struct aimsg_hdr_t *src, struct aimsg_hdr_t *dst);
int aimsg_hdr_ntoh(struct aimsg_hdr_t *src, struct aimsg_hdr_t *dst);
/* return 0 while false, 1 while true */
int aimsg_hdr_check(struct aimsg_hdr_t *src, int len);


#endif /* __AIMSG_H__ */