NETCONF Simulator
Overview

This is a simulated NETCONF server built using Spring Boot.
It allows users to connect, view, edit, and disconnect from simulated network device interfaces via REST endpoints.

Features

Connect to the NETCONF device (/connect)

View interface configuration (/get-config)

Edit interface configuration (/edit-config)

Disconnect from the device (/disconnect)

Technologies Used

Java 17+

Spring Boot 3.x

Maven

Endpoints
1. Health Check

URL: /

Method: GET

Response:

Netconf Simulator is running!

2. Connect

URL: /connect

Method: POST

Response:

Connected to NETCONF device (simulated).

3. Get Configuration

URL: /get-config

Method: GET

Response Example:

<rpc-reply>
  <data>
    <interfaces>
      <interface>
        <name>eth0</name>
        <status>up</status>
      </interface>
      <interface>
        <name>eth1</name>
        <status>down</status>
      </interface>
    </interfaces>
  </data>
</rpc-reply>

4. Edit Configuration

URL: /edit-config

Method: POST

Request Example (JSON):

{
  "name": "eth1",
  "status": "up"
}


Response Example:

<rpc-reply>
  <ok/>
</rpc-reply>

5. Disconnect

URL: /disconnect

Method: POST

Response:

Disconnected from NETCONF device (simulated).

How to Run Locally

Clone the repository:

git clone <repo-url>
cd netconf-simulator


Build the project using Maven:

mvn clean install


Run the Spring Boot application:

mvn spring-boot:run


Test endpoints using Postman or curl.
