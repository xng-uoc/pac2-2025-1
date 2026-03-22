interfaces {
    dummy dum0 {
        address "2001:db8::14/128"
    }
    ethernet eth0 {
        address "172.20.20.14/24"
        address "3fff:172:20:20::b/64"
        description "Management Interface"
    }
    ethernet eth1 {
        ipv6 {
            address {
                eui64 "2001:db8:1:14::/64"
            }
        }
    }
    ethernet eth2 {
        ipv6 {
            address {
                eui64 "2001:db8:2:14::/64"
            }
        }
    }
    ethernet eth3 {
        ipv6 {
            address {
                eui64 "2001:db8:0:14::/64"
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
        certificate "MIID2jCCAsKgAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjJaFw0yNzAyMTUxNTU5MjJaMFoxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMR4wHAYDVQQDExV2eW9zMTQucGFjMi0yMDI1LTIuaW8wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQC2k0voZDE5Eaobu6HOFVPC37a7pJrrj7JUCmuBSjcIcWqPEdWdVStI1KEVmQTkqHZ+di289GF/Ht6lrPfPyU4QSgjDdRLsgfGbGQqCA9EkFqeBgFPIffYZ+w5Ft5W2mSPRjccdRacYnrpFkSv1/7viwQL1IdzlFYfkb7vlhNsMk3Q8p81+ImqihqSfHUxHrSudjSlm14xNnX8WFdVHP6N+a7yNa7dXeo1NLXqjbyVOldh8O9Ibm5ldZtfOF89jX1yDnFUj0hvRDykZ0ZuMgEI/ydaMj1R39gh5z3TSXEIp65vCUGslpcHZJUW1KrnU43Avn0QfsVlq5+lyW0e5v9tvAgMBAAGjgawwgakwDgYDVR0PAQH/BAQDAgWgMB0GA1UdJQQWMBQGCCsGAQUFBwMCBggrBgEFBQcDATAOBgNVHQ4EBwQFAQIDBAYwHwYDVR0jBBgwFoAUjE9q6Msb+fic6mSXmchL3NyMve8wRwYDVR0RBEAwPoIGdnlvczE0ghdjbGFiLXBhYzItMjAyNS0yLXZ5b3MxNIIVdnlvczE0LnBhYzItMjAyNS0yLmlvhwSsFBQOMA0GCSqGSIb3DQEBCwUAA4IBAQCgU6w758YYbr1WVOutiPbaBw+sqD5ps+dnPm/hLeGPbaWu8ankGbrUdPr+aj6ZN3sqkJN18bwd27I9+j9K1A4Szjqh4qt2CmcOCMUQcuQffSYWbAPttDTbnP5xDQKv9fsuUZnBIPaE9LHud34xVwjLrSogoroyT53MGRPsN2+dW09jOOnnh5vqSqnpeJvTM72PH91hhGp5Zv65+7RAca1tzkj9nMB5p8Alxjogv8W4x7o4+kuWFhRCexppieUS8dY/7NBaUoykE3CmVh4AlAVB7XrlIyLi1dOvNaFp40+T6T9E0y+zmFV2+HLKwZwmr3kLT8Lii0pboD7s1OH6y9Mb"
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC2k0voZDE5Eaobu6HOFVPC37a7pJrrj7JUCmuBSjcIcWqPEdWdVStI1KEVmQTkqHZ+di289GF/Ht6lrPfPyU4QSgjDdRLsgfGbGQqCA9EkFqeBgFPIffYZ+w5Ft5W2mSPRjccdRacYnrpFkSv1/7viwQL1IdzlFYfkb7vlhNsMk3Q8p81+ImqihqSfHUxHrSudjSlm14xNnX8WFdVHP6N+a7yNa7dXeo1NLXqjbyVOldh8O9Ibm5ldZtfOF89jX1yDnFUj0hvRDykZ0ZuMgEI/ydaMj1R39gh5z3TSXEIp65vCUGslpcHZJUW1KrnU43Avn0QfsVlq5+lyW0e5v9tvAgMBAAECggEACxRLMfIKjqUExqQPQJtItvWueBqYEB1rO/BZ78GaL1f6mG4DoYWOl9/XWqEri9ixQCFZyzKlS/qKllE1xJU5uIFVoM7U9Cc6iyfs3FDw+xio15H7A5qpOZBjoFVwr2EBrHDHGX6lkjfno9sYaNg5BZyi2k9QwVIaKgGhzF7QkCW0VVLoSJ5dukKadXQGktMCMxCtPe0CvEqHuV5BFiKvoqqbuz6tZAWoFueZoxZE3zdb0FPfx12AlGe159e0+VWpi8Te9+JUrcP8Nzm1EbrhUAhzQDUGvLmHmZYw3DW4T1aI3RfcLdxKMIf1XRLoLbUDrPtFHfjXA4Ny1dB7ebdXsQKBgQDVbnJE3Qx2j9UU+oCu8OZFWXDNgoQFTL3og9Fb2akcb6ycL/b2oMZMzQ13Wt9SX1nCAnD++TcvHkcVKKj2qRV9+X4//qVcuntpg8PN0VmxiN1tthzMhGR3tGVJVnwdiVeyvmRb+HVqBN47KHopSx2uXERQpONVeQc8ffZChPEVdwKBgQDa/WB+bMZ/lk8oQs1nyu10peWf5HBSljHqpTGVqVaO89L9vk6KVxyGPdgDHEf9UrxwnTdIFFdqchYmMPKwPHfm0MTh7B+koDjb5TvwJBPEN1tuAmTz2g+U0aiUgpjaFTn439QIHSFn7urOO5Dg1SMyqq1GLgOSgH35R9y66Q5HyQKBgQCmNBLiE20wKsOZSZXKJah8GrFgKCHc6qz8kyIGr9IkZcZ5/lQILJ0fk5LH/kjoIX6JOVN7CuFxXNen33jsVDF7Xz10Yj2tnz6ZpVVmQn/hY55jYCy/Ct4d5an2WVXfvmM/u0n14N62R8IzOUsgOvGLJSjB0BWEKvJ6pfCOTm5a8wKBgEimcpK+p4PAa/ZhYx+h9PET8IABGzpq1ZiQwUhza2H1hfPkZM4EZFQsxDMT+NYT0qxRm/tvtCh+PNbiukC5btXGQOrqmPzWosZg4GeksGISM2TlqnQzzaODgrfyM592F0t3hjJC58hBPOi6XjAYxZqTgPSdY1YBBsnii1n+41vxAoGAGYnl4IuqDX1Y50pPD5RCart9FtnUiYVgbMJmfzk557uP3Xupb3+tf5S1S14FGpM+eEyXJTRGKj9935VjnZXKVz28UZGNot64kJOoWw8UDOYvyjkVkinP6/EeZLuGm3wZB55P3cy6dv/pPD454ymOaDZ0fwrA0J6sM0XMBQgV70s="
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
        net "49.0001.0000.0000.0014.00"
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
            prefix 2001:db8:0:14::/64 {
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
    host-name "vyos14"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$sVAE5rnqMjhlMBAX$94/isVnehY4J708FJE5m7H12kAKpo8ayisI57IHhNFh5WLWwnAEEfj6IbAQpVp.zVqifuEbaOGpCn4Vg15WDt0"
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
