interfaces {
    dummy dum0 {
        address "2001:db8::2/128"
    }
    ethernet eth0 {
        address "172.20.20.32/24"
        address "3fff:172:20:20::6/64"
        description "Management Interface"
    }
    ethernet eth1 {
        ipv6 {
            address {
                eui64 "2001:db8:2:11::/64"
            }
        }
    }
    ethernet eth2 {
        ipv6 {
            address {
                eui64 "2001:db8:2:12::/64"
            }
        }
    }
    ethernet eth3 {
        ipv6 {
            address {
                eui64 "2001:db8:2:13::/64"
            }
        }
    }
    ethernet eth4 {
        ipv6 {
            address {
                eui64 "2001:db8:2:14::/64"
            }
        }
    }
    ethernet eth5 {
        ipv6 {
            address {
                eui64 "2001:db8:2:15::/64"
            }
        }
    }
    ethernet eth6 {
        ipv6 {
            address {
                eui64 "2001:db8:1:2::/64"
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
        certificate "MIID2jCCAsKgAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjJaFw0yNzAyMTUxNTU5MjJaMFoxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMR4wHAYDVQQDExV2eW9zMDIucGFjMi0yMDI1LTIuaW8wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQC+55i9ZmrGW2hC7PXvF8rUv0JQzE3x3kD0oAVQKv4S9lOSDfqpcupCny5TGktsTvFbFOvHk+XUs+9IRJyLrn0j30BM90OQg6cJ0neASlZ5PJ1Iqdbp9nVRvDEovLe+hsr5VvQGsuXYUDu5P3IttcrSSS0nWOR1CsivBf/b+nmH/j6/GiLaZlwSDG4n4ns6dGXXpXp415u5uv+d8aw0dfyAuy2iqDvlzlVd9/6+Ayl/EWCLa02bVs9Z8Xka9bHTL3QqtPO0WbAHS9/8WGnRW8Duz6JIZ1zGAAwq90TObaikf+SNj9kOJJpBTrr0DucygVHIdI4vchVIgZvg5/a3c/IlAgMBAAGjgawwgakwDgYDVR0PAQH/BAQDAgWgMB0GA1UdJQQWMBQGCCsGAQUFBwMCBggrBgEFBQcDATAOBgNVHQ4EBwQFAQIDBAYwHwYDVR0jBBgwFoAUjE9q6Msb+fic6mSXmchL3NyMve8wRwYDVR0RBEAwPoIGdnlvczAyghdjbGFiLXBhYzItMjAyNS0yLXZ5b3MwMoIVdnlvczAyLnBhYzItMjAyNS0yLmlvhwSsFBQgMA0GCSqGSIb3DQEBCwUAA4IBAQBKg4PfCZ246//gykZtZLwppiNSH08wDnzSvVjZb4XK8119BmoxmyR6N8JLOQjUZARB6d3ibrFsbnkh48TQFxECLGho/R5X6AYG6FqzLn/SieihOJ4V6/klQPBiSEGygC0/H0GNIxBCAasXtSDl9ChG9YVQii5KzF0JOXB5DidTmYGR6EGsslSbptKPJ9UxwLCPbK60+uuiOi7+4UjAW6MEE3VFNCAQq07QVOSBwWHrGQIYigOjRnuwgUfy2r43kUOsePpmST/xA9EZ6DXxPnJ70z+puC1fLvgunpI2lvGOl/RVtsLz5p8/VTBRHtNqsVkhAfuKHBwS1LpZ8I+ICb9t"
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC+55i9ZmrGW2hC7PXvF8rUv0JQzE3x3kD0oAVQKv4S9lOSDfqpcupCny5TGktsTvFbFOvHk+XUs+9IRJyLrn0j30BM90OQg6cJ0neASlZ5PJ1Iqdbp9nVRvDEovLe+hsr5VvQGsuXYUDu5P3IttcrSSS0nWOR1CsivBf/b+nmH/j6/GiLaZlwSDG4n4ns6dGXXpXp415u5uv+d8aw0dfyAuy2iqDvlzlVd9/6+Ayl/EWCLa02bVs9Z8Xka9bHTL3QqtPO0WbAHS9/8WGnRW8Duz6JIZ1zGAAwq90TObaikf+SNj9kOJJpBTrr0DucygVHIdI4vchVIgZvg5/a3c/IlAgMBAAECggEADwb4AccZr8eEnrZvnYR7IntAfLYevjB6khPOl0LrGqvQZEM8o5ee7RbOp+f+XxlpUkjq6AJ/KVq7z5QaQCLzr53+CvdW/P2ZnOJRjQQZznoamQLiUfeYJvjwMOUgdmglFH+A8gE/EOOWVlZLzJSIBKMrlL9TxgrO3uG5ndbkavOFFna6ZMBYF0UcXbOWz2PH4TSQGzYCgLCEKV93NAfDUQ6N+j/LSfUVbAGUlKeZl1ujxIzQwL+w9JGq/9XRBmOnB/eRvR7o5K55ysOtimLsCqTXwPz2fVSj2DcI7M8aPfwWxa1qemumJqNZKSMBkOwvhM20eumBGEHu7YUP063W+QKBgQDG95L/VoULrd1yIuEB3AxZ7LOrSf4sWLMZfRmED3S985q3P71JWUqumq4JZcaP+c4WHtJ9/gwmL+Xu8MfEHrEVeiOaLynXxyizzzoH3MvzHYLzfbxnLhnthk++s/IGgpN8GlZybX2+hhcr0ldoM+GsfaJsIRboN7COX04VLDHIFwKBgQD1oGTGuW/4iVJvG1a49Tvgt0EQKXHLd1nLtslmW7jOUh7SufgwsL247kDRfBN6oHSKjHxw2rQ8S9Z7vSosieH20N947YECStkH3o99gNr+JyolBi5UdbOaj7WKZhGascvvrVCJq5AQADga42un2T1E5LGOQ+QoWnJ9dxTScP6BIwKBgHedCKM2eV+PE6z1KP38MvSwp0bXgdVZMbqmCXvp6s3zMFTwHbSF2K7lULFXnSqbC/kiaHrUCqu+aeXenMnbhawatGKR7f7JvT9z2jg11ep/GGWXdnc1MOMptrE37s1ZHJ8kGkpKZqjuZemzV1bOseIH2WhV8DaEnEDLLN7vpbHbAoGAKfceYKl8DO2BTQRRu8YCVfFZR2adT5Lzn496N2fCWlXDeGNXmRIJSBhEsMXPGith3e4EsM9c7dRTL87w7q0cEyw6khGZ8gdRrzuCLoIeaD/Ovoag0cNOTUDyVlP7+/8WhbuJwAu00FcJPubOFN5Tznp4L4M/7vkNCIyY3R97DBsCgYEAoX1OAbFRNDwnC+v0elVbsWbOuK863MXxEl6JIWnK2HZL37jpsGRK08y9jzM45tKcfsgiG7DEd3YOD0lwAXnNVifUiF/+q7skNfEShXWMxOhEuC/QAYqABKbPtD2UHGPqY3jtuogG81spLyIP8vxMa4ZL2NYahAZCWToRsMDRwSM="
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
            circuit-type "level-2-only"
            network {
                point-to-point
            }
        }
        interface eth4 {
            circuit-type "level-2-only"
            network {
                point-to-point
            }
        }
        interface eth5 {
            circuit-type "level-2-only"
            network {
                point-to-point
            }
        }
        interface eth6 {
            circuit-type "level-2-only"
            network {
                point-to-point
            }
        }
        level "level-2"
        net "49.0001.0000.0000.0002.00"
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
    ssh {
        listen-address "0.0.0.0"
    }
}
system {
    config-management {
        commit-revisions "100"
    }
    host-name "vyos02"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$hdzg9ZbDhIyr7Iao$KUmHOigblWO3c/.VXMdLzIJTfE2aMDIc6eICKRQf05Al68ZoStALuvOMEWeC.Kbo3bYlfk.25oGhmWfj2shjO0"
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
