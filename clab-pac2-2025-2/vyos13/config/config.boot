interfaces {
    dummy dum0 {
        address "2001:db8::13/128"
    }
    ethernet eth0 {
        address "172.20.20.13/24"
        address "3fff:172:20:20::2/64"
        description "Management Interface"
    }
    ethernet eth1 {
        ipv6 {
            address {
                eui64 "2001:db8:1:13::/64"
            }
        }
    }
    ethernet eth2 {
        ipv6 {
            address {
                eui64 "2001:db8:2:13::/64"
            }
        }
    }
    ethernet eth3 {
        ipv6 {
            address {
                eui64 "2001:db8:0:13::/64"
            }
        }
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDizCCAnOgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjFaFw0yNzAyMTUxNTU5MjFaMFcxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMRswGQYDVQQDExJwYWMyLTIwMjUtMiBsYWIgQ0EwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCwIcZpCY3KTRnuIdjlLYNKq9ELB8SwktUzbRfvuahJBoStzuhtVyG/4gqGBlFgdO56LqdX//1OjxWJVVTiiA/+Hrml1GlkdPFn1KXgYxoW17pZ7crV7ci2JbRTUZ/6TlIZAGQ1/VzurwwOiTaVPY5TpS2EEszutvIkyivMgdaROJ9ZSC29mzMUCOH2oqKcfQKe6pIC3k0YvLjaYRlXKV/rHPzRyuUIiCIGnT70rd1a1cgLSBdR1K1y7JNbfZIK42ZVku0sMd+taxbSVpIprXqk+TZTmrefP8HR7j+q3HgNZv36xyQ867hsZqXIXRuANlHCT6Im+1BOH9zEa9QHKfj/AgMBAAGjYTBfMA4GA1UdDwEB/wQEAwIChDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUjE9q6Msb+fic6mSXmchL3NyMve8wDQYJKoZIhvcNAQELBQADggEBAHQT9pSkNm4tdZW3K3X+3RlfuhjDj8tU4rqNCUuI1eZ7RsVW7qBPg67NRb5mEXJb+CXOOCEpdCbxRvRXUd+CW6pQr4RayfLn7iVXfdDqCwJY5IoPo8ckmhmyJfy3OJt6YyhNAZI7HMW88Wafm09PnKg9jZ73o79evE5o9SF61/OtQbMicAj8zZhJcXPNuGuZKOLeQG3RKGp3XeIJKuNBHTAr49RfCSSQQavWR5bIaO/4JWW1wPJqYslyp0aniPSw8ElcT4f5i4cuD0zqLx6mJCR31jmNgOgb8WfIXgPrOMLnNZK/KhAgrAWqStbCXij1XY3G8U6m6m+572pTcOrkZJU="
    }
    certificate self {
        certificate "MIID2jCCAsKgAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjJaFw0yNzAyMTUxNTU5MjJaMFoxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMR4wHAYDVQQDExV2eW9zMTMucGFjMi0yMDI1LTIuaW8wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQDTPhnVWXgz334jk5KoxQtJliNYhDj+XJ0f6mWnR4JfBMDftGfr7GS7nkp8s/UHlZyGdQGcG9YHWVCdqOpdYjysp7SZuAjyTy2kWWEk7CoxZLD8q6DID8CQchgQtwJHHAi2R2lMrhw6u95aTvxu8voMyrDDY1HaFADccIX480VzbcQmm0712bLcUL19ccfnSGjy0wsKCH+ToSNOObpvu9/KHMWZ3fbxbBHSlDlAlPx/0+ER+UwQrZmmvHlNvRAGvCHZ3+a8MA+Ycr2dPHariDw15Iicz0a6KpMLe1iXeJ4VwgpBB+y2Ec+JFv2ucDbYOYhJ5G76jjb67Mh7x/b9XJrlAgMBAAGjgawwgakwDgYDVR0PAQH/BAQDAgWgMB0GA1UdJQQWMBQGCCsGAQUFBwMCBggrBgEFBQcDATAOBgNVHQ4EBwQFAQIDBAYwHwYDVR0jBBgwFoAUjE9q6Msb+fic6mSXmchL3NyMve8wRwYDVR0RBEAwPoIGdnlvczEzghdjbGFiLXBhYzItMjAyNS0yLXZ5b3MxM4IVdnlvczEzLnBhYzItMjAyNS0yLmlvhwSsFBQNMA0GCSqGSIb3DQEBCwUAA4IBAQCpFu04r4K/VjI28wXnCu+FuvuPUxpPC0NuTw50vFOkVEGMsPC/TPabNmxIrFsNie99yNJTQryuy1VM1DnK9KmNF64L8DIM2xGO7jB1NZfmEW3CdSbsSHYXS4MEC1yJ5F/FPUxaPemzFoKuTMxnN2a9BLtvyYTIqsY9sMVZ0FIEzA9r8aKRxyfPTU2QsKzUQY1ToLY9DYO6r/1d4g8PpiAt4Uh2LxE4Vd+ydC9ehaxJ0ldpdKtNzUrhZBq/eql1Fhd/Ta+/kZWSo1eA6Q0mYD3HDaNd++l9Gc5BGLLjgBHHU9Wj4gT/pOgf8xMBK6R0y8/SlsEq2oYZoJXZgt+P+zwM"
        private {
            key "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDTPhnVWXgz334jk5KoxQtJliNYhDj+XJ0f6mWnR4JfBMDftGfr7GS7nkp8s/UHlZyGdQGcG9YHWVCdqOpdYjysp7SZuAjyTy2kWWEk7CoxZLD8q6DID8CQchgQtwJHHAi2R2lMrhw6u95aTvxu8voMyrDDY1HaFADccIX480VzbcQmm0712bLcUL19ccfnSGjy0wsKCH+ToSNOObpvu9/KHMWZ3fbxbBHSlDlAlPx/0+ER+UwQrZmmvHlNvRAGvCHZ3+a8MA+Ycr2dPHariDw15Iicz0a6KpMLe1iXeJ4VwgpBB+y2Ec+JFv2ucDbYOYhJ5G76jjb67Mh7x/b9XJrlAgMBAAECggEACusSHsA0bEny6m0oOWeQgR8szdhtBwihE73jvypSXLg8LSkqmJEWq8kvWb6wvXxII32iCwA3/G1As3AVnPoE33pTkAETxU0Ts4OYd8tqat8kyV/S5u7u1F3GofveNvAGAJXe+sL3sTl18VOqdyRBNFli8Cu5VqeOBoFyYJRXqfLnEJ/5DkD6iSXS1YDCsDJawxnlZxoF9sJJ11yGxNmEHiB77vMEXt17tY9Va3I+B2k0XEUHWZ1VSr4++3vfcc1yhbh4GVihJoDHAyPaBvHZoWdyQ/DKg+FZLoFi1YFY5gZdiWy4YrgdID6nOIe9zaq/rN++4ZZwsiUolPsFtN+kwQKBgQDgb7kMEKHn7CYXpXW95jvFB3T7jN9o3pwAjDXSK4rU+NRibU1q6y//spGqDNU1Yn5kJLipjcyGnuPQNO80i/CZlXpH2pbflybJcFUaFDNWhRey93UUTPMyVjR5AtuWo/0qe5hQSng1BNUQkXT6px1HjwuRcPNX0KHM6pxnyJ/rrQKBgQDw813geo2JYRmRsNEMGSefunIGWCv7FotDLlzs8uanL3R3+ZrtUwfUbUUxh7bMe0HBPI1l5r0VCky3Etg3dGEY4ZHfCKQiNw/IJW6atFypylBPkhOGQ8+odzYlPotQWMivnsWuTGzS+EH3dAWwkpyUZT0L/cp2hjQ0Y7QZEFvTGQKBgCqTBvdS8GOeWFuD96HeWtg1YeuV/YtXLyCreEo2GE/uI9vIADeYBbLrnNY1OPy3gmJc1OrVC0c+PNjyMa42HZ4EzP10acpgUetEc+BOlK6E8MnyRzNipX+W+r053Y3l7dBxQaN5fPQRxpkt/pLNwLAiYn9kfcTavtawapsFY9DBAoGBAKrhDXy7rVD2ifmm2jqoRE+lHGSfd2F01YLpiIGKqkV7BDBp1pPkxLLEY8QCqYNPDo0KcoUIJKSdT1auiKSbZpkMsDTqneyd/BVHZq9UpjrL/jTQNgSMZuLk2IOFXau3q2vRQASisrLT2YSyxa45683aFndAn6t69d8Jrpnv3g9RAoGBAJLvhhwZDqaKlyI/qmTDOop4z0ybNO1jIBktJQBUt7LoDvzehNFzlYHgfjwyQZZbAg9umzYL9y8InSqFdm6djUpX0hCbVtbHkQ6J4emD5nC+Cjq4hsUCcJCxq7P6oqdTTVG0eiunhtRRJ4Yljg2Cpb0qoFDzMMxPdLBkpThuBnlp"
        }
    }
}
protocols {
    isis {
        interface dum0 {
            passive
        }
        interface eth1 {
            circuit-type "level-2-only"
            network {
                point-to-point
            }
        }
        interface eth2 {
            circuit-type "level-2-only"
            network {
                point-to-point
            }
        }
        interface eth3 {
            passive
        }
        level "level-2"
        net "49.0001.0000.0000.0013.00"
    }
}
service {
    https {
        api {
            keys {
                id admin {
                    key "admin"
                }
            }
            rest {
            }
        }
        certificates {
            ca-certificate "clab"
            certificate "self"
        }
        listen-address "0.0.0.0"
    }
    ntp {
        allow-client {
            address "127.0.0.0/8"
            address "169.254.0.0/16"
            address "10.0.0.0/8"
            address "172.16.0.0/12"
            address "192.168.0.0/16"
            address "::1/128"
            address "fe80::/10"
            address "fc00::/7"
        }
        server time1.vyos.net {
        }
        server time2.vyos.net {
        }
        server time3.vyos.net {
        }
    }
    router-advert {
        interface eth3 {
            prefix 2001:db8:0:13::/64 {
            }
        }
    }
    ssh {
        listen-address "0.0.0.0"
    }
}
system {
    config-management {
        commit-revisions "100"
    }
    host-name "vyos13"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$Xz1ump154GS.2hHt$FXJiz9RMC7ECQ/c1YBAZ6PQLRpMaXFPkEYdTJ2ipsPPKRoVWcFZh15TC11VYMRGMzM805hLQjLWs4j.fA6is/1"
                public-keys clab {
                    key "AAAAB3NzaC1yc2EAAAADAQABAAABgQCrNNRvXqLqgzLt/RnlXU5HGKIjhQWlW5hr0OCJz8zMR9TeraWe+pOehLlzhJQ4Nd9SF/7mekT2jQitbv47Nrb9p2FRAnoxRVWuGXc+tPsa8tlZnV9cVZ7EBaxRU27xBmU0bfLI8u08/atsCsri30nPoZj0MvGMLHDnp++FA+3NM/3WNOdv+eJ06H0KNmW8swq/tzkWbX+OmxCG3FDs9l0Q1mcMVePHwCy1AwClkcd3bOpIcvQ6h49wBlTwoKK8tmcbuT62wkN2AWEcYwTHgul1P0JTtUbYylX+q5lBqMcZm0YWJMY2idyGHLyOCPNaV+YdiegvnIqyKLfiUEQ3nyUQK9KpiNQs2xFZ5TUg26wzZpvAyzRpLYlycw3L6Rc82fKxO60ZgZsmvtzYEga8Cp+KMMdOhbzBxn5rRy1pTp7CgVFLldEL9i2HBzaJEqwbsC5DdjzxoU0wYUq/jvBfGY8wutQHp2txCaMGUOA/GEYPUuzKQRFj5JgKwYkMxZ0oock="
                    type "ssh-rsa"
                }
            }
        }
    }
    syslog {
        local {
            facility all {
                level "info"
            }
            facility local7 {
                level "debug"
            }
        }
    }
}


// Warning: Do not remove the following line.
// vyos-config-version: "bgp@6:broadcast-relay@1:cluster@2:config-management@1:conntrack@6:conntrack-sync@2:container@3:dhcp-relay@2:dhcp-server@11:dhcpv6-server@6:dns-dynamic@4:dns-forwarding@4:firewall@19:flow-accounting@1:https@7:ids@1:interfaces@33:ipoe-server@4:ipsec@13:isis@3:l2tp@9:lldp@3:mdns@1:monitoring@2:nat@8:nat66@3:ntp@3:openconnect@3:openvpn@4:ospf@2:pim@1:policy@8:pppoe-server@11:pptp@5:qos@2:quagga@11:reverse-proxy@3:rip@1:rpki@2:salt@1:snmp@3:ssh@2:sstp@6:system@29:vrf@3:vrrp@4:vyos-accel-ppp@2:wanloadbalance@4:webproxy@2"
// Release version: 1.5-stream-2025-Q2
