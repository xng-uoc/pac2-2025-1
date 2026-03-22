interfaces {
    dummy dum0 {
        address "2001:db8::15/128"
    }
    ethernet eth0 {
        address "172.20.20.15/24"
        address "3fff:172:20:20::8/64"
        description "Management Interface"
    }
    ethernet eth1 {
        ipv6 {
            address {
                eui64 "2001:db8:1:15::/64"
            }
        }
    }
    ethernet eth2 {
        ipv6 {
            address {
                eui64 "2001:db8:2:15::/64"
            }
        }
    }
    ethernet eth3 {
        ipv6 {
            address {
                eui64 "2001:db8:0:15::/64"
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
        certificate "MIID2jCCAsKgAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjJaFw0yNzAyMTUxNTU5MjJaMFoxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMR4wHAYDVQQDExV2eW9zMTUucGFjMi0yMDI1LTIuaW8wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCzntc6VTKBsselpIAHvKwf56HfoTloYr0S7M5SUb2AI7Z7wRR+MaBASgts+huUUHZWfYMCK1+a4eoyQswh7wRDI/59l4Bt1UQgHZHJiu6S4jMk7wKuX3+/7/W1cbUXQ0HJ9LGbZF2sq8UNGd5zg5iOzsTaPwIRzsF6K2gETCXGVnkEMRWivqQd+6aJrAXDyHqgavHEwnw8p0SSTQ/h2/Dgk9TNjp7RyJtABsiHZLioE0WBEpuJyPz1qHp+26/abpVGLP4xgjd4zVyW6BX3LE2BKqpgdEoB92Up86IuCNwVnxkXVg6JRwwh2u20C41qMqmL3ox+ctSuXPDGXY0JWTHNAgMBAAGjgawwgakwDgYDVR0PAQH/BAQDAgWgMB0GA1UdJQQWMBQGCCsGAQUFBwMCBggrBgEFBQcDATAOBgNVHQ4EBwQFAQIDBAYwHwYDVR0jBBgwFoAUjE9q6Msb+fic6mSXmchL3NyMve8wRwYDVR0RBEAwPoIGdnlvczE1ghdjbGFiLXBhYzItMjAyNS0yLXZ5b3MxNYIVdnlvczE1LnBhYzItMjAyNS0yLmlvhwSsFBQPMA0GCSqGSIb3DQEBCwUAA4IBAQCr9c5F8e8eylsPd7JJ5HQzaT2YOlv4FJ6c4Hkud0RD3Bog/+subisOTB6IEbNP0G+sqQ+cPgeMPMtob6ypTG7YRw8n+7tRwguteQ8xxPrzkjg0G3R0R7XyanMgS9c5qUfuyccQpFcwFQZlyycFJUhYC8aPNluHTvhR2q1Ur5DAKqi4Of4V2vdDmLaGtbBSUGAtUQEcXAUqy8Sz2J+lSGadP/9n6YklUjEULLYQsj/9Kzim0RepN0hP1Kh99EUCLj8nGLetB6955wa6nwrF0wrRlzq89WC4e2+TuC2DFrfIlZXSVEXiXu/1K6BRjZonSjtGE/2gJ7zFy+e4sSNm0B+y"
        private {
            key "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCzntc6VTKBsselpIAHvKwf56HfoTloYr0S7M5SUb2AI7Z7wRR+MaBASgts+huUUHZWfYMCK1+a4eoyQswh7wRDI/59l4Bt1UQgHZHJiu6S4jMk7wKuX3+/7/W1cbUXQ0HJ9LGbZF2sq8UNGd5zg5iOzsTaPwIRzsF6K2gETCXGVnkEMRWivqQd+6aJrAXDyHqgavHEwnw8p0SSTQ/h2/Dgk9TNjp7RyJtABsiHZLioE0WBEpuJyPz1qHp+26/abpVGLP4xgjd4zVyW6BX3LE2BKqpgdEoB92Up86IuCNwVnxkXVg6JRwwh2u20C41qMqmL3ox+ctSuXPDGXY0JWTHNAgMBAAECggEAIAJbepK6OHDCsVsaUcamqdzedPrHPznxVdELh5H3gkFbALzMyRxQ4YQQezArAAhCvnEJirZuCCzgTmqm9BkjGk/sxzbbdTc/N7XtSAxRLa3PzXImeSqdmnfJwrbrvaSHsdTAXd/J7b6ClC4a/VzjL/fbDsWRuditk/buR23GgYyU/IunVCLJ/fBFonuqtiWRCc4tepF9CZu9piPb/tmySr34XjbAyQlPmq898cfw4D9owElqxHnWuoWJfhF63u9GmO7nVw6keHmaYD6kL/s0L9h/RYe3nK1O/YON5OqzD4GganTkEP3UQW6RaqZZLyL1MQdiFmv5BFmif431JP19oQKBgQDa5myn0n+eODD1/6l40fx1cVG2ZQJ9rMx6TIj7ofhVQ0WyhmabqkimF/w6rQt+crFBCSJSMomBQqdbI0olsFf31bM4KcFVPhE+fj1e7DYROCGyt9qTcFvl/8IXtYnG0nnWIekSgU4TUP0blo4Rb0O23wwBOSS/QXitsPFzlR+R9QKBgQDSECm+l5TKvgurPWp9TEZ7QdXM/feMKTWp2x2S/twyJjW2hEmjG1quHWRB8c4cU+7DhvMtvwvbnKP2qVcUzB2NR6wSwAK9pJVYS+SNNNeAGozgpG+aMjFY1MhRRZuZ3zLafNa8SpEcbf2bjWUzb/WgUrhNuXpfrqLsO9ZlAyZBeQKBgACbnzWgGgagdVJZkWjqfF7/H5D4GteqgS7dw4ufWYczFqB2SxanlGgRrPuku2FwhBmAIv5DcapQOxK/uFb+dGAV0deYFhdcgsO/qf/3e/b0RvOuGwdJypeK7EkQkf9hWkFD+te4UDUxhmJrOp3Fx1RcrjXaqMV3MxSYZzNA+MN5AoGBAKKJGRO8y8c312WPJtd+bkauwRRVKfaMaFZeEXsMsiongIYRw7xtzPNOEKYpyBYJJ4So5X5vBWjOwdt4WcXgzbjkTRNQ+I3uTBQ+3MAZs+kOIhUrhqLj1WTrd3fTCTu9BOcjky+r7q31uTZj6HstVPvRJYQWUMa6JJvvDMup7S7ZAoGBAJ3ivkNSuXL6iN4QcrtrjhTFwnAOvx+kO/djY1OK+pBftDtiXs2ZwgegR0NJLqhcSGLvGMccCT+NqJp1M3QoAEXJgf3JdglN0kQ4bjh2l1MMa0BnNs1QrNdapWZOP7t4vhoei64/OHKTWlpJ2jgBM42hJwrEyR0d6N/9UHzpdAr3"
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
        net "49.0001.0000.0000.0015.00"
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
            prefix 2001:db8:0:15::/64 {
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
    host-name "vyos15"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$JzHelnRVLKRAlFIM$tQO5pJiQd9pGR/w.eLdEms8TI9axdAp95.itQU7i9clSNDquKXy6c1m/9jp5KyIVSSOXZOXrIzRCjhJy.TfqX0"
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
