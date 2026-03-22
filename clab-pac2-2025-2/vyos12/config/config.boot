interfaces {
    dummy dum0 {
        address "2001:db8::12/128"
    }
    ethernet eth0 {
        address "172.20.20.12/24"
        address "3fff:172:20:20::e/64"
        description "Management Interface"
    }
    ethernet eth1 {
        ipv6 {
            address {
                eui64 "2001:db8:1:12::/64"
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
                eui64 "2001:db8:0:12::/64"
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
        certificate "MIID2jCCAsKgAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVzELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGzAZBgNVBAMTEnBhYzItMjAyNS0yIGxhYiBDQTAeFw0yNjAyMTUxNTU5MjJaFw0yNzAyMTUxNTU5MjJaMFoxCzAJBgNVBAYTAlVTMQkwBwYDVQQHEwAxFTATBgNVBAoTDGNvbnRhaW5lcmxhYjEJMAcGA1UECxMAMR4wHAYDVQQDExV2eW9zMTIucGFjMi0yMDI1LTIuaW8wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCeIDwazqF9SFh/YJcOvh3Q5XcQkvHbnijphSysUVW9a1TdY6LUvPUl0oQFyXzaxo2nOPh6Ouw//83t1F4y0VCidOBf4UTV24ac499XaF9odYGoZAuVua5nLf1GCfUoNMx4GaQVw+OC0S4jmID2XrAb1AdTTjuq3znqpmADJsOxzvb+Foyab7bVum9kXF1zASBUpxAHf8ITKoecerzLhcWEyx+3oSiPj+Wnpq293Ialx75R2b6wMpJNiCWb7Y9nSFVjtUal9kfF7qnOy5jfTsBwVWr3whdzaYsrcNgv3zaEFDp2tLix6VTtsAa8hqVnjjoAKFFBwo/GLp0bU7lEN2E5AgMBAAGjgawwgakwDgYDVR0PAQH/BAQDAgWgMB0GA1UdJQQWMBQGCCsGAQUFBwMCBggrBgEFBQcDATAOBgNVHQ4EBwQFAQIDBAYwHwYDVR0jBBgwFoAUjE9q6Msb+fic6mSXmchL3NyMve8wRwYDVR0RBEAwPoIGdnlvczEyghdjbGFiLXBhYzItMjAyNS0yLXZ5b3MxMoIVdnlvczEyLnBhYzItMjAyNS0yLmlvhwSsFBQMMA0GCSqGSIb3DQEBCwUAA4IBAQCnSfOTH4BKbsMWoWHIyGUU1avgbCuow6BYjDiGVuzFkYncPffptdRhJFWP8n2SNm4uMpzk5bSrPVNWygd1PYpA3byOJ0Xe1uIq5EfoQ9up8uaA0PiTTMnBZnHuX45z4EMbFtkf89hm2WWoEq/7HqS3VD8CwL2xxPtqZE+N4Wky9fgVKNX5nTepvqf0CWtPeji4BXl3oDZfqVzE3G3YVIV+bMG1nVI12rvbX+2TRjjiNF+doXPnQN5ryTWubP4xqo4rNhCWxGb4iBVzw6GM4qZqocb2w9QZrHepQEqYUFIUn3rtn2xN/HXUp1qmu9Hff+GBY3MS9QbjzZnLH4B11qwW"
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCeIDwazqF9SFh/YJcOvh3Q5XcQkvHbnijphSysUVW9a1TdY6LUvPUl0oQFyXzaxo2nOPh6Ouw//83t1F4y0VCidOBf4UTV24ac499XaF9odYGoZAuVua5nLf1GCfUoNMx4GaQVw+OC0S4jmID2XrAb1AdTTjuq3znqpmADJsOxzvb+Foyab7bVum9kXF1zASBUpxAHf8ITKoecerzLhcWEyx+3oSiPj+Wnpq293Ialx75R2b6wMpJNiCWb7Y9nSFVjtUal9kfF7qnOy5jfTsBwVWr3whdzaYsrcNgv3zaEFDp2tLix6VTtsAa8hqVnjjoAKFFBwo/GLp0bU7lEN2E5AgMBAAECggEADJsrx4RVJgiEO6Vu7Yc1F9APYbQhUX2mq9VI5jT2xareoWa91sF4tsr1aQOy7zsYlG4Liy0S5BhH6c++McVzrPvt3l72bqk5bl0RU2XYA1so2sydCtL6hzHIqRKGp62r5mA+71hGVUnJaJ+SGnIajqFk8xx/z8PLmXwpl965h72E4Vk2Ccr8qRpPySaZ6C680BsdCJmJZgNemayfofVIGOa1bRLgTU7TWkdRr/dj+jvnRoxjJg/+ra7mhQlXCVJXjw4x4Y/gy26kPg6wf40zdyltNUKNFDDW8Zu/xIUxS86Nwvenf4BM/z4Mbagn6Li1w5WGLH7HxUmW+SQOIJembQKBgQDSSO++4x4JkWSGDvnSVpq1B85hCQyTW428Lb07uFBbbRGBJPu9AxypBNrfTl0g721Ip9XX/YErHsI88ZoNs9ApHXNbIy/V5pDsDcPc5XX2HXfklmfghqYn0NfUYOlw9puchQyrrohpeFlM5eNK0vwzJR9puf58aqSbvAHYTalbpQKBgQDAgHmHfXnn9ixww77HSmCQbGqtXdhAli7Zz6vDqKGDOC7nTuFG1ycl5Vz2nJ7eZkKrvDv+ZAt8SrwM5vFsFdBAfa+RPqfm4DCkhdUOStR9bcIOUJtmxXifnHcp5A4xl576jF7QPIHiCVVrTCq39qU8ClDIkBwpAtw/S0ECra6LBQKBgGOUjIvty5ymUF83mlBkGLEfuDi1a1Ig6fayBknQl6Uj+kUY+WlhnuHfXbKfznQ5TZw5dofpEZEU6NCpbNWOUEYYHzeKay21GO3f+t+RfhIFlHAYVaq6uNZkDMES/5kx/zDYxM5MQWcIyekjeEZHsYyayMxterj6W2cwWgNPi6LNAoGAHz26e261thuRosthzt4XRdkShwhP7EtzVw4JBjv72lvn4MpAbUrFo7TRnYRVlCpsb4qhAewioQ1P75gbXjs8DPtY3u2YOjPwMQM3TJaAXcrOT5xtXAR4Sw8Nl9LXKt08g9T8HjdzrMdvAXbfB/QTZOcXrTUWHOHF9M+1wUWGqjECgYEAiyw1hPn40UFy5OOhBNT1X0b/GaqsJs0O03uT22vvGYkJDwG8qi4HHKD5G1h2ZWLa/edSLxe4ASLywfWf2hB2xgyInAwl5p5kIwvpEUBipIvARTc8Y9MqneRq4szXYQFK4aI1hbEaK4bNAWrM/OAZpB91qkWNmfpiQQZjNvcnT8Y="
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
        net "49.0001.0000.0000.0012.00"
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
            prefix 2001:db8:0:12::/64 {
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
    host-name "vyos12"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$AycFVw8gvzotU85l$To89HRg039Pp0VO5AxCQuLeRB2LbifMzuaI0a5351TtZJtkE.zlQG.IgApibCpHsWGJZcGCsXPowKsWT1RfIm."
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
