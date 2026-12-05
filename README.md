# Network Programming in Java: Sockets and an HTTP Web Server

Course project for **Computer Networks (ENCS3320)** at Birzeit University.

The project covers three parts: diagnosing a network with standard command-line tools, building client-server applications over **TCP** and **UDP** with Java sockets, and writing an **HTTP web server from scratch** on raw sockets that serves a bilingual (English/Arabic) website.

## Project Structure

```
├── part1-network-commands/
│   └── commands.txt          # Network diagnostic commands used
├── part2-socket-programming/
│   ├── TCPServer.java
│   ├── TCPClient.java
│   ├── UDPServer.java
│   └── UDPClient.java
├── part3-web-server/
│   ├── WebServer.java        # HTTP server built on raw Java sockets
│   └── web/                  # Bilingual website (English / Arabic)
└── report/
    └── Project-Report.pdf    # Full report with results and screenshots
```

## Part 1: Network Commands

Standard tools used to test connectivity, trace routes, and resolve DNS:

| Command    | Purpose |
|------------|---------|
| `ping`     | Test reachability and round-trip time to a local host and a remote server |
| `tracert`  | Trace the route packets take to a remote server |
| `nslookup` | Resolve a domain name to its IP address through DNS |
| `telnet`   | Open a raw TCP connection to a remote host |

## Part 2: TCP and UDP Socket Programming

Two client-server applications that show the difference between the two transport protocols:

- **TCP** (`TCPServer`, `TCPClient`): connection-oriented. The server listens with a `ServerSocket`, accepts each client connection, and exchanges data over a reliable stream.
- **UDP** (`UDPServer`, `UDPClient`): connectionless. The server receives independent `DatagramPacket`s on a `DatagramSocket`, with no connection setup.

Both servers listen on port **1039**.

## Part 3: HTTP Web Server

An HTTP server written from scratch on top of raw Java sockets, with no web framework. It listens on port **1039**, parses incoming browser requests, and serves the website in the `web/` folder: HTML pages in English and Arabic, CSS, and images.

## Improvements After the Course

I revisited the project later and fixed two real bugs:

- **Hardcoded Windows path:** the server looked for the website files at an absolute path on my old Windows machine, so on any other machine every page returned 404. It now uses a path relative to where the server runs, so it works on Linux and Windows.
- **Server blocked by a single idle client:** the server handled one client at a time and waited forever for each request. Browsers often open a connection without sending anything, so the server froze and every other request waited in the queue. Each client now runs in its own thread, with a 5-second read timeout.

I also redesigned the website with a cleaner, responsive layout and a proper right-to-left Arabic page.

## How to Run

Requirements: Java (JDK).

**TCP / UDP** (use two terminals):

```bash
javac -d out part2-socket-programming/*.java

java -cp out TCPServer     # terminal 1
java -cp out TCPClient     # terminal 2
```

Replace `TCPServer` / `TCPClient` with `UDPServer` / `UDPClient` for the UDP version.

**Web server:**

```bash
cd part3-web-server
javac -d ../out WebServer.java
java -cp ../out WebServer
```

Then open **http://localhost:1039** in a browser.

## Tech

Java, `java.net` (`ServerSocket`, `Socket`, `DatagramSocket`, `DatagramPacket`), HTTP, HTML, CSS
