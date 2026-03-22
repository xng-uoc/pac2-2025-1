interfaces {
    dummy dum0 {
        address "2001:db8::1/128"
    }
    ethernet eth0 {
        address "172.20.20.31/24"
        address "3fff:172:20:20::d/64"
        description "Management Interface"
    }
    ethernet eth1 {
        ipv6 {
            address {
                eui64 "2001:db8:1:11::/64"
            }
        }
    }
    ethernet eth2 {
        ipv6 {
            address {
                eui64 "2001:db8:1:12::/64"
            }
        }
    }
    ethernet eth3 {
        ipv6 {
            address {
                eui64 "2001:db8:1:13::/64"
            }
        }
    }
    ethernet eth4 {
        ipv6 {
            address {
                eui64 "2001:db8:1:14::/64"
            }
        }
    }
    ethernet eth5 {
        ipv6 {
            address {
                eui64 "2001:db8:1:15::/64"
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
        certificate "MIID2jCCAsKgAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjJaFw0yNzAyMTUxNTU5MjJaMFoxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMR4wHAYDVQQDExV2eW9zMDEucGFjMi0yMDI1LTIuaW8wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCrdsPrmHuViWKC7WUw+PPu7oU1s3YY6FNiM0VClRoSSXXcKQAX/QRNJf6nV6ZfnQ2APJU/ubJh7FOhGDCxhTHO01WvVwnMNDbSOGQH9pLxGYzxufPgIXC0kR9mJWIFc6CLSk2yuuoyaK6U6uXrJIYXsdS1vXlAGOn4/YctxVOSA5sRXYoiGAgYJCJgnkcPnzoAktKhqvJJZoCaQ7G3y3heN6/KrtYIVJ8lxEOo7q+uyO/ci5SiTNrr0gDPD7ij8aaNXtq8/nS2dIe5bPozMf0mr4P+AywvgHa6t7PuBtrhptInkBtSlk/9Wvup7+MkwKlgSXfghvpq8kJnWgx5pvzxAgMBAAGjgawwgakwDgYDVR0PAQH/BAQDAgWgMB0GA1UdJQQWMBQGCCsGAQUFBwMCBggrBgEFBQcDATAOBgNVHQ4EBwQFAQIDBAYwHwYDVR0jBBgwFoAUjE9q6Msb+fic6mSXmchL3NyMve8wRwYDVR0RBEAwPoIGdnlvczAxghdjbGFiLXBhYzItMjAyNS0yLXZ5b3MwMYIVdnlvczAxLnBhYzItMjAyNS0yLmlvhwSsFBQfMA0GCSqGSIb3DQEBCwUAA4IBAQBlnWeWjUzbqbgBbzbK70Jy9Uvkal1uD5lAvNnX6A2urv6O6P9ElWK5Y4ToDzU4fteFvUBfSMLKnZ2vOtE9R7RL/0qSYpyeN8Pov57oR6eaONSuR1NKQ4c/GK6HH8Dw7sFsf9g+9DnVEqHhheBCGcrAoACPZ32jY69wK/DklaVw3a5iERAs6BFwIVVh9QmGgZ6g5BIhh50ksJzCE4W5hZPIuETaAmgPNvougsqAUEy4LDHcqwQhz8G38RWJQi65n24CcX16pL8aLwwVGBsUGJ4HztR7M/exYtMzGwyj5xzemQWIxRFmZeNYRPs/HIFzHRBSnS7yc32SIyP77Aqpe3cd"
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCrdsPrmHuViWKC7WUw+PPu7oU1s3YY6FNiM0VClRoSSXXcKQAX/QRNJf6nV6ZfnQ2APJU/ubJh7FOhGDCxhTHO01WvVwnMNDbSOGQH9pLxGYzxufPgIXC0kR9mJWIFc6CLSk2yuuoyaK6U6uXrJIYXsdS1vXlAGOn4/YctxVOSA5sRXYoiGAgYJCJgnkcPnzoAktKhqvJJZoCaQ7G3y3heN6/KrtYIVJ8lxEOo7q+uyO/ci5SiTNrr0gDPD7ij8aaNXtq8/nS2dIe5bPozMf0mr4P+AywvgHa6t7PuBtrhptInkBtSlk/9Wvup7+MkwKlgSXfghvpq8kJnWgx5pvzxAgMBAAECggEAPG0Gbqi2JOTdyrZOywtxK+rzFxG/tNdrS1g2OFjDb15kIspwNgP82BNjwyWohFmcwGyZTHPs4YWfk04rGuSNwQ3JTJmn4kckasFkv0muTzlp6mZWA87FIV1ja2QRP0qYcX4mE667ijhKDkEZ9dxRRVhuVf4IFQayrgTq9r5rzTDUKtc1qRSIs7ckpl7kl2Kn42ms9wtbGyGVtLqDllAyeryIlUFVDOxlC3+uTVTOz/F3tawWdKoyF14R8FJsDymO6OWE/ag9UFliziNTUBbNL8FtEZIRmB8EWBWwTsaybkxYjnAcAmL9NeOYuHNVOen6Ux2pDQDFdiloi97ULtWBYQKBgQDFFBSPN6QEchnvCt4voDFq66XwtJDu3vgj858vx69dvfbd5ZQV6wRlsZJ5OSGntWpC/OTRUVMFOn2HqHLPanIptzG071xWmoKOwqWsz9k8r0lyrLmEaLtSJcNRCk7/nMUw4+nXmlbEcYFiw3KP15zm6UiHW5mEYXdOTPiLXO8VCwKBgQDeujXo6XQVSrU/VVs8snlu5H4JYLpmTaYg0KvdLHRTQXjp0SG65vDKQjgRDchJGKsdlkbFynOCJSK2h9ba14pTwO8wO0OlxduXhGkdd3O9HODqW1E/B2f8gu5w2bWJoltNb+PdilOW+bUUSe+mr09XBmN/hRWxBELWbXmIw5U7cwKBgC4NHSjCJa9sQicbcQPL+QA1BFeUufE3ZOBxwxbVIGNVSmRbixj8C9D/h2yQLw8TUztIAOfwiufD3SVf9UQGaZrZ1eGjtP3/qNZXIYOaJfcKNq13Mvp/xpXRgSxkrkUIiwN7nl7lD7VjmIpNhW2bQmyqwmnuu5a1d71yOvnFw5A1AoGAE7AADet84FjvNn70BqR8CWpXHbsYHuzkL2himLVSPv29k2VyBtRdGnPKAu/l8Vgl4AKllNw1Y56mt93ABy4gQxD905SZgTDBHV6N8BXb/C5uTyjtQJYGAhMMwprr6hOY4HpweOe+Rc0izX1PmrtKVxXwe5gm97O5uLyKjqVDLrMCgYEAiA9DPKl8LlAfHfnjTnU0gYbDObK9DVi03mI1StpYtYNIVoq3oQoLCE1L2PD1dzlVQtFoELmdXdLmWp+vU64U0Q1OrXiQ3X9oPAV4IpjEW7DUOK2/otJF8ljPVMhwkDJlPhGOSgiFhpMmIVab8OiZI85xy7bY+gebPtWA6zecoRA="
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
        net "49.0001.0000.0000.0001.00"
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
    host-name "vyos01"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$Ro48OJiQxZdhWEHN$3eY4Oi3GPYbOt58d4ZZejaqQSk1TrVO7MKDBvhCHs2WC2Qh1YgBQgAlCaqWsUtj84FGYm5hRjyG/eEgy/IaPO0"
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
