interfaces {
    dummy dum0 {
        address "2001:db8::11/128"
    }
    ethernet eth0 {
        address "172.20.20.11/24"
        address "3fff:172:20:20::7/64"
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
                eui64 "2001:db8:2:11::/64"
            }
        }
    }
    ethernet eth3 {
        ipv6 {
            address {
                eui64 "2001:db8:0:11::/64"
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
        certificate "MIID2jCCAsKgAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjJaFw0yNzAyMTUxNTU5MjJaMFoxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMR4wHAYDVQQDExV2eW9zMTEucGFjMi0yMDI1LTIuaW8wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQDxoQq58uhE7K+FadEgwzf34QGjPBfL7tb+nNf6zTYWRoPY7qYewcS/I21CRPCAwxCJC91ibHjEsFayH3Qg9Yn+EGSH7iO/f9F868J+A//X/KapU4FKoeE5pMz3C0VaXHlHPXccOZY/7vse6VBtiLS4SpGijjNO67iuT/wp+1HB6i3pPc5ALqL6FaEQR9aYAT0jGzDnqNX2iBkmhhlXIPKXMBlYr8S7McdvFOsr3QXkg5DTj2q5Sc0WpfzvZ9VerBGpZ/2CvzNIfZC5REZt6VMvUt1AO1CGg1zvc3l7/ISfMTFU8v267z14CKvP01bgvP26YvTqb3+Y0kssoRp40T2FAgMBAAGjgawwgakwDgYDVR0PAQH/BAQDAgWgMB0GA1UdJQQWMBQGCCsGAQUFBwMCBggrBgEFBQcDATAOBgNVHQ4EBwQFAQIDBAYwHwYDVR0jBBgwFoAUjE9q6Msb+fic6mSXmchL3NyMve8wRwYDVR0RBEAwPoIGdnlvczExghdjbGFiLXBhYzItMjAyNS0yLXZ5b3MxMYIVdnlvczExLnBhYzItMjAyNS0yLmlvhwSsFBQLMA0GCSqGSIb3DQEBCwUAA4IBAQCH7JctP4cv4hZkEUJrhbda0nPmUPjK2zYkvQx9pc8aih63SBa4NLsKFQoGeHmef+DC4xpoo6nSaCLSbqDFSfOuQkq+DY9eUZpjzB48tujWALGPj0gAogyeS7nqBGyya9QISsg/R+AvZz31lYrC9ha5ouXW6pAgOlzasZ9yHwYLwM4sGKfjG76UUnVPtn2f99R2zWyls9kBmkD23EWbDwOLmNUmCSOLpJSKUhX/uHrjFcHgbYaDyCn6sSV1CQU1hGuf/te8ucb7LjLnh+7C0y+rFrO+QFM+0eaFP2CfWxtp0mcce6zAgD8ePxPo/SJa3lxe8tGMfjluYld9daPhAhvp"
        private {
            key "MIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQDxoQq58uhE7K+FadEgwzf34QGjPBfL7tb+nNf6zTYWRoPY7qYewcS/I21CRPCAwxCJC91ibHjEsFayH3Qg9Yn+EGSH7iO/f9F868J+A//X/KapU4FKoeE5pMz3C0VaXHlHPXccOZY/7vse6VBtiLS4SpGijjNO67iuT/wp+1HB6i3pPc5ALqL6FaEQR9aYAT0jGzDnqNX2iBkmhhlXIPKXMBlYr8S7McdvFOsr3QXkg5DTj2q5Sc0WpfzvZ9VerBGpZ/2CvzNIfZC5REZt6VMvUt1AO1CGg1zvc3l7/ISfMTFU8v267z14CKvP01bgvP26YvTqb3+Y0kssoRp40T2FAgMBAAECggEAJU1k0Acph3Z4tGJ9KA8rRUfFznL5A4E4TK9fAneKyY6STTuuhqIIYy+vbuMgs+gpVdbwkwDG9ip4/9+uOGZfqsrSElAX0bkEWMI20OiCJ1B4VDyxgZmTISiJgfwJ9WTATli1WjSjtvQIbaG8SmSn7amJaSyFzEHEzZhIiByl5wcYyD3V+n3ktXl122wP5veIyM2hwMsydFPGjYfolP1uClcOWEXZHJ4GGvzVtjUUCTCGMxxEr7wcOpQbWKxVfAjVCsJ/O4PLI7E5xEZydRdHzYRhpSZEUEvNSRvRkfpiek7wU4xX1lPPElVuuL1Pvu5tSZMpeuoGQG9sSyW4amcvEQKBgQD0MgnxplAJmqI6H1mV641+oy3x5hmU+M58zqGjhKreKhqKUGBu2HPjbMbUFHu0LzjlgoPEiB7LPWuhplAyyVTTJTVTmIcS2iC5/r1y/DSFOCuoNdHeSwY41HqVqgraJdQnHaYGt2brsa5eZx734AdrHbkhDFiOEraqKvUwJI70PQKBgQD9Tz5U20FDCxzVTUMijNAN/gMebkYcM0w0dJLx28W4ILFksVb0W3uXi0Hjpl749wBR7nEUhj2kwVIxkSMeV5geTcIXnUxj5q4s4l98riX8dtnnQmizYp3UfiF/CC507b7LH8PNSQxGiWx7IGn4Cjs6iILVszbO2PhGeMIhKC3a6QKBgQCrEFqy88Th1XeLq+aABZELg5ht+rk1CM7t03qcKBXiqDALcJ79R5h3Wv42F1tJMEN1U+amyIx55778cJuB2FQZzdj7hMAqzq9aXD+uy0qngF/k6D7qsDfdm8t8CLCtfQ6PkE98KQJqXgA+lZK2JjRML3g+1H08mZNoxcsZPKMAKQKBgQC02YzA/MD9YsO1LjJOSoaIVuBXK5f2rlEr6ka3Upc5PG4qW8qfL2lv6saiB7gqu/6IgFpPsv/zzuol5V9TXGqIyC9YuL8/XATimsRdud/4/cnZKDqkSDYy7dJwZaD1boAXeZhLymlvOtIunhfKNVPQGIKAnDD3QUUQ20qObac/cQKBgQCesEkdw4c65QnpYkGbyRdpeQ7I78wmGPt4qdRyPnM+tXHL9TRME45YfhcUAV6EHvQqIYc8eEtJq3AV+ISIUpoiLJ99PmLDMncqzLcGKlYf2fT3E/1jrPDH7ilaY3/Kh+PF5qrPiqNcRUANabylqhsA7oaIgrKdby9JpQlgvVdnMA=="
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
        net "49.0001.0000.0000.0011.00"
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
            prefix 2001:db8:0:11::/64 {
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
    host-name "vyos11"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$m3GUoqoGq1MIupw3$SDA6Lb9MbO.ELUKJ5B91S6KMjhJ2/0HWUVIozpeP4ef4e0H1gEN1lexw.ZCkQGw9QoehRLgJ5VzuZNvhd/Wwy1"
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
