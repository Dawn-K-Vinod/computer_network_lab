# Exp 11
# Familiarization with Router Commands Using Cisco Packet Tracer

## 1. Aim

To familiarize ourselves with basic Cisco router commands and learn how to configure and verify router interfaces, serial connections, IP addresses, routing tables, routing protocols, router information, clock, hosts, command history, and configuration saving using Cisco Packet Tracer.

## 2. Software/Equipment Required

- Cisco Packet Tracer
- 2 × Cisco 1941 Routers
- 2 × PCs
- 2 × HWIC-2T Serial Modules
- 2 × Copper Straight-Through Cables
- 1 × Serial DCE Cable

## 3. Network Topology

The following topology was created using Cisco Packet Tracer:

```text
 PC0                  Router0                 Router1                  PC1
   |                      |                       |                      |
   | FastEthernet0        | GigabitEthernet0/0    | GigabitEthernet0/0   |
   └──────────────────────┘                       └──────────────────────┘
                          |                       |
                          └──── Serial0/1/0 ──────┘
                                Serial Connection
```

### Connections

| From | To | Cable |
|---|---|---|
| PC0 FastEthernet0 | Router0 GigabitEthernet0/0 | Copper Straight-Through |
| Router0 Serial0/1/0 | Router1 Serial0/1/0 | Serial DCE |
| Router1 GigabitEthernet0/0 | PC1 FastEthernet0 | Copper Straight-Through |

The HWIC-2T module was installed in both routers to provide serial interfaces.

## 4. IP Addressing Scheme

The following IPv4 addresses and subnet masks were assigned to the devices and interfaces in the network topology.

| Device | Interface | IP Address | Subnet Mask |
|---|---|---|---|
| PC0 | FastEthernet0 | 192.168.1.10 | 255.255.255.0 |
| Router0 | GigabitEthernet0/0 | 192.168.1.1 | 255.255.255.0 |
| Router0 | Serial0/1/0 | 10.0.0.1 | 255.255.255.252 |
| Router1 | Serial0/1/0 | 10.0.0.2 | 255.255.255.252 |
| Router1 | GigabitEthernet0/0 | 192.168.2.1 | 255.255.255.0 |
| PC1 | FastEthernet0 | 192.168.2.10 | 255.255.255.0 |

### Default Gateways

- PC0 → `192.168.1.1`
- PC1 → `192.168.2.1`

## 5. Procedure

### 5.1 Start the Router

Open Router0 → CLI.

Initially, the router displays:

```text
Router>
```

If the initial configuration dialog appears:

```text
Would you like to enter the initial configuration dialog? [yes/no]:
```

Enter:

```text
no
```

Then press Enter.

### 5.2 Enter Privileged EXEC Mode

At the `Router>` prompt, enter:

```text
enable
```

The prompt changes to:

```text
Router#
```

The `#` indicates Privileged EXEC Mode.

### 5.3 Enter Global Configuration Mode

Enter:

```text
configure terminal
```

The prompt changes to:

```text
Router(config)#
```

This is Global Configuration Mode.

### 5.4 Configure Router0

#### Step 4: Configure Router0 Ethernet Interface

Enter the GigabitEthernet interface:

```text
interface gigabitEthernet 0/0
```

Assign the IP address:

```text
ip address 192.168.1.1 255.255.255.0
```

Enable the interface:

```text
no shutdown
```

The router displays messages indicating that the interface and line protocol have changed to the up state.

#### Step 5: Configure Router0 Serial Interface

Exit the current interface configuration mode:

```text
exit
```

Enter the serial interface:

```text
interface serial 0/1/0
```

Assign the IP address:

```text
ip address 10.0.0.1 255.255.255.252
```

#### Step 6: Determine DCE/DTE and Configure Clock Rate

- DCE provides the clock/timing signal.
- DTE receives and uses that timing.
- This ensures both routers know when to send and receive bits.

The serial interface was checked using:

```text
do show controllers serial 0/1/0
```

The initial output showed:

```text
DCE V.35, clock rate 2000000
```

Therefore:

- Router0 = DCE
- Router1 = DTE

Since Router0 is the DCE side, a clock rate was configured on Router0:

```text
clock rate 64000
```

Then the serial interface was enabled:

```text
no shutdown
```

### 5.5 Configure Router1

#### Step 7: Configure Router1 Serial Interface

Open Router1 → CLI.

Enter Privileged EXEC Mode:

```text
enable
```

Enter Global Configuration Mode:

```text
configure terminal
```

Enter the serial interface:

```text
interface serial 0/1/0
```

Assign the IP address:

```text
ip address 10.0.0.2 255.255.255.252
```

Enable the interface:

```text
no shutdown
```

The serial interface changed to up/up, indicating that the serial connection between Router0 and Router1 was working.

#### Step 8: Configure Router1 Ethernet Interface

Exit the serial interface:

```text
exit
```

Enter:

```text
interface gigabitEthernet 0/0
```

Assign the IP address:

```text
ip address 192.168.2.1 255.255.255.0
```

Enable the interface:

```text
no shutdown
```

### 5.6 Configure the PCs

#### Step 9: Configure PC0

Go to:

PC0 → Desktop → IP Configuration

Enter:

```text
IP Address:       192.168.1.10
Subnet Mask:      255.255.255.0
Default Gateway:  192.168.1.1
```

#### Step 10: Configure PC1

Go to:

PC1 → Desktop → IP Configuration

Enter:

```text
IP Address:       192.168.2.10
Subnet Mask:      255.255.255.0
Default Gateway:  192.168.2.1
```

### 5.7 Test the Connections

#### Step 11: Test PC0 to Router0

From PC0 → Desktop → Command Prompt:

```text
ping 192.168.1.1
```

The ping was successful with:

```text
Sent = 4, Received = 4, Lost = 0
```

Therefore, the connection between PC0 and Router0 was working.

#### Step 12: Test PC1 to Router1

From PC1 → Desktop → Command Prompt:

```text
ping 192.168.2.1
```

The ping was successful with:

```text
Sent = 4, Received = 4, Lost = 0
```

#### Step 13: Test Router0 to Router1

From Router0:

```text
ping 10.0.0.2
```

The result was:

```text
!!!!!
Success rate is 100 percent (5/5)
```

Therefore, the serial connection between the two routers was working.

### 5.8 Configure Static Routes

Initially, Router0 knew about its own network but did not know how to reach PC1's network.

#### Step 14: Configure Route on Router0

On Router0:

```text
configure terminal
```

Then:

```text
ip route 192.168.2.0 255.255.255.0 10.0.0.2
```

Exit configuration mode:

```text
end
```

This tells Router0 to send traffic for the `192.168.2.0/24` network through Router1 at `10.0.0.2`.

#### Step 15: Configure Route on Router1

On Router1:

```text
configure terminal
```

Enter:

```text
ip route 192.168.1.0 255.255.255.0 10.0.0.1
```

Then:

```text
end
```

This provides the return path from Router1 to PC0's network.

### 5.9 Final Connectivity Test

From PC0:

```text
ping 192.168.2.10
```

The ping was successful.

This verified the complete path:

```text
PC0
  |
Router0
  |
Serial Connection
  |
Router1
  |
PC1
```

Thus, end-to-end communication was established successfully.

### 5.10 Save Router Configuration

On Router0 and Router1, enter Privileged EXEC Mode and execute:

```text
copy running-config startup-config
```

When prompted:

```text
Destination filename [startup-config]?
```

Press Enter.

This saves the current configuration so it can be restored after a restart.

## 6. Router Verification Commands

### a) Display Router Information

```text
show version
```

This displays information such as:

- Router model
- IOS version
- Memory
- Flash
- Interfaces
- Uptime

### b) Display Interface Status — Brief View

```text
show ip interface brief
```

The important interfaces on Router0 showed:

```text
GigabitEthernet0/0    192.168.1.1    up    up
Serial0/1/0           10.0.0.1      up    up
```

This confirms that the required Router0 interfaces were operational.

### c) Display Detailed Interface Statistics

```text
show interfaces
```

This displays detailed information about interfaces, including packets, errors, bandwidth, hardware information, and interface statistics.

### d) Display Routing Protocol Information

```text
show ip protocols
```

No dynamic routing protocol such as RIP, OSPF, or EIGRP was configured. Static routing was used in this experiment.

### e) Display Routing Table

```text
show ip route
```

The Router0 routing table showed:

```text
C    10.0.0.0/30 is directly connected, Serial0/1/0
C    192.168.1.0/24 is directly connected, GigabitEthernet0/0
S    192.168.2.0/24 [1/0] via 10.0.0.2
```

Here:

- C = Connected route
- S = Static route

### f) Display Command History

```text
show history
```

This displays previously executed commands.

### g) Display Router Clock

```text
show clock
```

The router displayed its current configured clock. In Packet Tracer, the default router clock may show an initial date such as:

```text
Mon Mar 1 1993
```

### h) Display Host List

```text
show hosts
```

This displays configured host names and their associated addresses.

In this experiment, no additional host names were configured.

### i) Determine DCE/DTE

```text
show controllers serial 0/1/0
```

The output showed:

```text
DCE V.35
```

Therefore, Router0 was the DCE side, and the clock rate was configured using:

```text
clock rate 64000
```

## 7. Conclusion

The experiment was successfully completed. The Cisco routers were configured with Ethernet and serial interfaces, IP addresses, DCE clock rate, and static routes. The routing table, interface statistics, router information, clock, hosts, and command history were successfully displayed. Connectivity between PC0 and PC1 was verified using the ping command with successful communication.

## 8. Result

Thus, the basic Cisco IOS router commands and router configuration procedures were successfully studied and implemented using Cisco Packet Tracer, achieving the intended Course Outcome (CO4).
