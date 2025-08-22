--[[
Copyright(c) 2008-2022 Shenzhen TP-LINK Technologies Co.Ltd.

File    :  vpn.lua
Details :  VPN API interface provided to c or shell
Author  :  Xie Wenhao<xiewenhao@tp-link.com.hk>
Version :  1.0.0
Date    :  02Sep22
History :  arg 1.0.0, 02Sep22, Xie Wenhao, Create the file.
]]--

local dbg      = require "luci.tools.debug"
local uci      = require "luci.model.uci"
local util     = require "luci.util"
local ctypes   = require "luci.model.checktypes"
local json     = require "luci.json"

local uci_r    = uci.cursor()

local WORK_MODE_FILE = "/tmp/work_mode"
local OVPN_CERTS_PATH = "/etc/openvpn/"
local OVPN_CERTS_VER_FILE = "/tmp/cur_certs_ver"
local OPCODE_OPENVPN_CERT_SYNC  = 0xc490

local function file_exists(path)
    if not path then
        return false
    end

    local file = io.open(path, "rb")
    if file then
        file:close()
    end

    return file ~= nil
end

local function get_mode_info()
    local f = io.open(WORK_MODE_FILE, "r")
    if not f then
        return false, "open file failed"
    end

    local data = json.decode(f:read("*a"))
    f:close()

    if not data then
        return false, "falied to get work_mode info"
    end

    if data.cap_mac then
        data.cap_mac = (data.cap_mac):gsub(":", "-"):upper()
    end

    return data.cap_mac, data.work_mode
end

local function get_pptpvpn_localip()
    local res = {}

    local enabled = uci_r:get("pptpd", "pptpd", "enabled")
    if enabled ~= "on" then
        return res
    end

    local localip = uci_r:get("pptpd", "pptpd", "localip")
    res.ip = localip
    res.mask = "255.255.255.240"

    return res
end

local function get_l2tpvpn_localip()
    local res = {}

    local enabled = uci_r:get("l2tpoveripsec", "l2tpoveripsec", "enabled")
    if enabled ~= "on" then
        return res
    end

    local localip = uci_r:get("l2tpoveripsec", "l2tpoveripsec", "localip")
    res.ip = localip
    res.mask = "255.255.255.240"

    return res
end

local function get_openvpn_localip()
    local res = {}

    local enabled = uci_r:get("openvpn", "server", "enabled")
    if enabled ~= "on" then
        return res
    end

    local server = uci_r:get("openvpn", "server", "server")
    local parts = util.split(server, " ")
    res.ip = parts[1]
    res.mask = parts[2]

    return res
end

local VPNSERVER_IP_TABLE = {
    {
        ["vpntype"] = "pptpvpn",
        cb = get_pptpvpn_localip
    },
    {
        ["vpntype"] = "l2tpvpn",
        cb = get_l2tpvpn_localip
    },
    {
        ["vpntype"] = "openvpn",
        cb = get_openvpn_localip
    },
}

local function check_wan_conflict_with_vpnserver_pool(vpntype, iplist)

    if iplist == nil or vpntype == nil then
        return false
    end

    -- find this vpnserver's ipaddr
    local vpnip
    for i, vpntbl in pairs(VPNSERVER_IP_TABLE) do
        if vpntype == vpntbl["vpntype"] then
            vpnip = vpntbl.cb()
            break
        end
    end

    if vpnip then
        for _, ipaddr in pairs(iplist) do
            if ctypes.check_same_network(vpnip.ip, ipaddr, vpnip.mask) then
                return true
            end
        end
    end

    return false
end

local function api_check_conflict_with_vpnserver_pool()
    local iplist = {}
    local vpntype = arg[2]
    local ipstr = string.split(arg[3], ",")

    for i, ip in pairs(ipstr) do
        if ip ~= nil then
            table.insert(iplist, ip)
        end
    end

    local res = check_wan_conflict_with_vpnserver_pool(vpntype, iplist)
    return res
end

local function get_cert_md5_value(filepath)
    if not filepath or not file_exists(filepath) then
        return false
    end

    local ctime = os.time()
    local md5sum_content = "/tmp/certmd5_" .. ctime
    local cmd = "md5sum " .. filepath .. " > " .. md5sum_content
    os.execute(cmd)

    local fp
    local cert_md5
    if not file_exists(md5sum_content) then
        dbg.print("error! file " .. md5sum_content .. " not find")
        return false
    else
        local file_str
        fp = io.open(md5sum_content, "r")
        if fp then
            file_str = fp:read("*all")
            fp:close()
        end
        cert_md5 = file_str:match("%x+")
        os.remove(md5sum_content)
    end

    return cert_md5
end

local function get_certs_md5_value(dirpath)
    if not dirpath or not file_exists(dirpath) then
        return false
    end

    local md5sum_content = "/tmp/ovpn-certs.md5"
    local cmd = "find " .. dirpath .. " -type f -print0 | xargs -0 md5sum | sort > " .. md5sum_content
    os.execute(cmd)

    local cert_md5
    if not file_exists(md5sum_content) then
        dbg.print("error! file " .. md5sum_content .. " not find")
        return false
    else
        cert_md5 = get_cert_md5_value(md5sum_content)
        os.remove(md5sum_content)
    end

    return cert_md5
end

local function api_check_certificates_need_sync()
    local _, work_mode = get_mode_info()

    -- only RE response this API
    if work_mode and (work_mode == "FAP" or work_mode == "HAP") then
        return true
    end

    dbg.print("vpn_api: checkcertsync")
    local new_ver = uci_r:get("vpn", "config", "cert_ver")
    if not new_ver then
        dbg.print("failed to get new certs version")
        return false
    end

    local cur_ver
    if not file_exists(OVPN_CERTS_VER_FILE) then
        cur_ver = get_certs_md5_value(OVPN_CERTS_PATH)
    else
        local fp
        local file_str
        fp = io.open(OVPN_CERTS_VER_FILE, "r")
        if fp then
            file_str = fp:read("*all")
            fp:close()
            cur_ver = file_str:match("%x+")
        end
    end

    -- If the certificate fails to read, or the certificate is empty, etc., 
    -- we continue to send the sync request
    if not cur_ver then
        dbg.print("failed to get cur certs version")
        cur_ver = "none"
    end

    dbg.print("certs new version: " .. new_ver)
    dbg.print("certs cur version: " .. cur_ver)

    if new_ver ~= cur_ver then
        local cmd = "echo '{}' | tmpcli -o " .. OPCODE_OPENVPN_CERT_SYNC
        os.execute(cmd)
    end

    return true
end

-- shell or c api
local vpn_api = {
    api = {
        checkconflict = api_check_conflict_with_vpnserver_pool,
        checkcertsync = api_check_certificates_need_sync,
    }
}

local func = vpn_api.api[arg[1]]

if not func then
    print(false)
end

local res = func(arg)
print(tostring(res))
