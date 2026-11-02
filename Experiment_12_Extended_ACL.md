# Experiment 12
# Blocking Hackathon Website Access from CCF Using Extended ACL

## 1. Aim

To design and configure a network in Cisco Packet Tracer and use an Extended Access Control List (ACL) to block students in the Central Computing Facility (CCF) from accessing the hackathon website hosted on a server, while allowing other services and network traffic.

## 2. Given Information

- College network: `140.80.0.0`
- Number of subnets required: 20
- CCF: 4th subnet
- Hackathon server: 7th host address of the 16th subnet
- Website access must be blocked from CCF.
- Other services on the server must remain accessible.

## 3. Address Calculation

The network address `140.80.0.0` belongs to Class B, whose default classful subnet mask is `/16` (`255.255.0.0`). The following calculation assumes that this is the starting network mask.

Since 20 subnets are required, 5 bits must be borrowed from the host portion:

```text
2^5 = 32 subnets
```

Therefore, the new subnet mask is:

```text
255.255.248.0
```

or:

```text
/21
```

The block size in the third octet is:

```text
256 - 248 = 8
```

The subnet numbering below includes subnet zero (the first subnet is `140.80.0.0/21`).

### CCF — 4th Subnet

```text
140.80.24.0/21
```

Usable range:

```text
140.80.24.1 – 140.80.31.254
```

Router gateway:

```text
140.80.31.254
```

### Hackathon Server — 16th Subnet

```text
140.80.120.0/21
```

The 7th host address is:

```text
140.80.120.7
```

Server gateway:

```text
140.80.127.254
```

## 4. Software/Equipment Required

- Cisco Packet Tracer
- 1 router with at least two Ethernet/Gigabit Ethernet interfaces
- 2 × Cisco 2960 switches
- 1 PC
- 1 server
- 4 × Copper Straight-Through cables

## 5. Procedure

### 5.1 Open Cisco Packet Tracer

Open Cisco Packet Tracer.

Start with a new/empty workspace.

You will see the blank topology area.

### 5.2 Add and Arrange the Devices

You need 5 devices.

**A. Add the PC**

At the bottom-left:

- Click End Devices.
- Select PC.
- Drag one PC into the workspace.
- Rename it PC0 if necessary.

This represents the computer in the CCF.

**B. Add the Server**

Stay in End Devices.

- Select Server.
- Drag one server into the workspace.
- Rename it Server0.

This represents the hackathon server.

**C. Add Switch0**

- Click Network Devices.
- Select Switches.
- Choose 2960.
- Drag it into the workspace.
- Rename it Switch0.

This is the switch for the CCF.

**D. Add Switch1**

Drag another 2960 switch into the workspace.

Rename it:

```text
Switch1
```

This is the switch for the server network.

**E. Add Router0**

- Click Network Devices.
- Select Routers.
- Choose a router with at least two Ethernet/Gigabit Ethernet interfaces.
- Drag it into the workspace.
- Rename it Router0.

**Arrange the topology approximately as follows:**

```text
                    Router0
                   /       \\
                  /         \\
              Switch0      Switch1
                |             |
               PC0          Server0
              CCF         Hackathon Server
```

Alternatively, the devices can be arranged horizontally:

```text
PC0 ─── Switch0 ─── Router0 ─── Switch1 ─── Server0
```

### 5.3 Connect the Devices

Use Copper Straight-Through cables for all four connections.

**PC0 → Switch0**

1. Click the Connections icon (⚡).
2. Select Copper Straight-Through.
3. Click PC0 and select FastEthernet0.
4. Click Switch0 and select FastEthernet0/1.

Connection:

```text
PC0 FastEthernet0
       |
Switch0 FastEthernet0/1
```

**Switch0 → Router0**

1. Select Copper Straight-Through.
2. Click Switch0 and select FastEthernet0/2.
3. Click Router0 and select GigabitEthernet0/0.

**Router0 → Switch1**

1. Select Copper Straight-Through.
2. Click Router0 and select GigabitEthernet0/1.
3. Click Switch1 and select FastEthernet0/1.

**Switch1 → Server0**

1. Select Copper Straight-Through.
2. Click Switch1 and select FastEthernet0/2.
3. Click Server0 and select FastEthernet0.

The final physical topology should look like:

```text
PC0
 |
 | Copper Straight-Through
 |
Switch0
 |
 | Copper Straight-Through
 |
GigabitEthernet0/0
      Router0
GigabitEthernet0/1
 |
 | Copper Straight-Through
 |
Switch1
 |
 | Copper Straight-Through
 |
Server0
```

### 5.4 Configure Router0

Click Router0 → CLI.

When you see:

```text
Router>
```

type only the commands, not `Router>`.

**Configure CCF interface**

```text
enable
configure terminal
interface GigabitEthernet0/0
ip address 140.80.31.254 255.255.248.0
no shutdown
exit
```

**Configure Server interface**

```text
interface GigabitEthernet0/1
ip address 140.80.127.254 255.255.248.0
no shutdown
exit
```

Then check the interfaces:

```text
end
show ip interface brief
```

You want:

```text
GigabitEthernet0/0     140.80.31.254     up     up
GigabitEthernet0/1     140.80.127.254    up     up
```

If an interface is down, check the cable connection.

### 5.5 Configure PC0 and Server0

**Configure PC0**

Click:

PC0 → Desktop → IP Configuration

Enter:

```text
IP Address:      140.80.24.1
Subnet Mask:     255.255.248.0
Default Gateway: 140.80.31.254
```

Do not enter anything for DNS unless required.

**Configure Server0**

Click:

Server0 → Desktop → IP Configuration

Enter:

```text
IP Address:      140.80.120.7
Subnet Mask:     255.255.248.0
Default Gateway: 140.80.127.254
```

### 5.6 Enable the Website Service

Click:

Server0 → Services → HTTP

Make sure:

```text
HTTP: On
```

If HTTPS is available, also make sure:

```text
HTTPS: On
```

This allows you to test whether the ACL is actually blocking web traffic.

### 5.7 Create the Extended ACL

Go back to:

Router0 → CLI

Enter:

```text
enable
configure terminal
```

Now create ACL 100.

**Block HTTP**

```text
access-list 100 deny tcp 140.80.24.0 0.0.7.255 host 140.80.120.7 eq 80
```

**Block HTTPS**

```text
access-list 100 deny tcp 140.80.24.0 0.0.7.255 host 140.80.120.7 eq 443
```

**Allow all other IP traffic**

```text
access-list 100 permit ip any any
```

Important: Do not type `Router(config)#` before the commands.

For example, type:

```text
access-list 100 permit ip any any
```

NOT:

```text
Router(config)# access-list 100 permit ip any any
```

The `Router(config)#` is just the prompt displayed by the router.

### 5.8 Apply the ACL

The CCF is connected to GigabitEthernet0/0, so apply the ACL inbound there.

Enter:

```text
interface GigabitEthernet0/0
ip access-group 100 in
end
```

The ACL is now applied to traffic coming from the CCF.

### 5.9 Verify the ACL and Test Connectivity

**A. Test PC0 to Router**

On PC0 → Desktop → Command Prompt, type:

```text
ping 140.80.31.254
```

Expected:

```text
Reply from 140.80.31.254
```

**B. Test PC0 to Server**

Type:

```text
ping 140.80.120.7
```

The recorded test produced:

```text
Packets: Sent = 4, Received = 4, Lost = 0 (0% loss)
```

This confirms that ICMP ping traffic is allowed.

**C. Test the Website Using HTTP**

Go to:

PC0 → Desktop → Web Browser

In the address bar, enter:

```text
http://140.80.120.7
```

Click Go.

The webpage should not load. This is the desired result because HTTP traffic has been denied by ACL 100.

**D. Test the Website Using HTTPS**

Provided HTTPS is enabled on Server0, enter the following address in the browser:

```text
https://140.80.120.7
```

The webpage should not load because HTTPS traffic is also denied by ACL 100. Record the actual Packet Tracer result.

**E. Why Ping Works but Website Access Does Not**

This is an important part of the experiment.

**Ping**

Ping uses:

```text
ICMP
```

The ACL does not specifically deny ICMP, so the ping can work.

**Website**

The website uses:

- TCP port 80 (HTTP)
- TCP port 443 (HTTPS)

The ACL specifically denies these connections from the CCF network to the server.

Therefore:

```text
CCF → Server
       |
       ├── Ping/ICMP ──────────→ ALLOWED
       |
       ├── HTTP/80 ────────────→ BLOCKED
       |
       └── HTTPS/443 ──────────→ BLOCKED
```

This satisfies the requirement to block web access without denying other IP traffic.

**F. Verify the ACL and Interface Status**

After generating traffic through the ACL, go to Router0 CLI and run:

```text
show ip interface brief
```

Expected:

```text
GigabitEthernet0/0     140.80.31.254     up     up
GigabitEthernet0/1     140.80.127.254    up     up
```

Then run:

```text
show access-lists 100
```

The output should show the ACL rules and their match counters. The recorded output included:

```text
Extended IP access list 100
    deny tcp ... eq www (62 match(es))
    permit ip any any (24 match(es))
```

The counters may differ when the experiment is repeated because they depend on the traffic generated. The HTTP and HTTPS deny rules should receive matches when their respective tests reach the ACL. The supplied output is only an excerpt: it does not show the HTTPS deny entry. For complete verification, confirm that `show access-lists 100` also lists the `deny tcp ... eq 443` rule and that its match counter increases after the HTTPS test. If the rule is absent, re-enter the HTTPS deny command.

### 5.10 Save the Configuration

Finally, go to Router0 CLI and enter:

```text
enable
copy running-config startup-config
```

When the router asks:

```text
Destination filename [startup-config]?
```

just press Enter.

You should see:

```text
Building configuration...
[OK]
```

This saves the current configuration so it can be restored after a restart.

## 6. Conclusion

The experiment successfully demonstrated how an Extended Access Control List (ACL) can be used to selectively control network access.

By specifying the source subnet, destination server, protocol, and port number, the ACL was configured to block HTTP and HTTPS access from the CCF to the hackathon server. The recorded HTTP browser test demonstrated that HTTP access was blocked. HTTPS blocking should also be verified using the HTTPS browser test when the server's HTTPS service is enabled. The `permit ip any any` rule allows other IP traffic, and ICMP connectivity was verified using the ping command.

Thus, CO3 was attained by configuring and applying an Extended ACL in Cisco Packet Tracer to restrict access to specific web services while permitting other network traffic.

## 7. Result

The network was successfully configured in Cisco Packet Tracer using an Extended ACL.

The CCF subnet `140.80.24.0/21` was configured to be denied access to the hackathon server's web services at `140.80.120.7` on TCP ports 80 and 443. The recorded HTTP test confirmed that HTTP access was blocked. The HTTPS test must also be completed to confirm the HTTPS deny rule. The final `permit ip any any` rule allows other IP traffic, including ICMP ping.

The ACL counters confirmed that the HTTP deny rule was being matched, while the successful ping confirmed that ICMP traffic was not being blocked.
