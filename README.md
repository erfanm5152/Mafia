# Mafia

A multiplayer console implementation of Mafia, written in Java for the second-semester Advanced Programming course at Amirkabir University of Technology. One process hosts the game and each player runs their own client. The server assigns hidden roles and coordinates discussion, voting, and night actions.

## Problem

Run a game of Mafia across separate terminals while keeping roles and night choices visible only to the relevant players. The session needs a common lobby, public discussion, voting, and a way to advance all connected clients together.

## Solution

One server maintains the session and a handler for each client. The client has separate threads for typed input and incoming messages, so public chat and role prompts can arrive while a player is deciding what to enter. The server broadcasts lobby and day messages, sends role-specific prompts to selected clients, and coordinates when voting and night actions begin. Role classes encapsulate the actions exposed during those phases.

```mermaid
flowchart LR
    lobby["Lobby and ready checks"] --> roles["Assign hidden roles"]
    roles --> day["Daytime discussion"]
    day --> vote["Voting and result"]
    vote --> night["Role-specific night actions"]
    night --> result{"Winning side?"}
    result -->|Continue| day
    result -->|Complete| end_game["Announce result"]
```

[Server loop](src/GameServer.java) · [Client](src/Client.java) · [Night actions](src/Night.java)

## Who receives each message

| Message | Recipients |
| --- | --- |
| Day and night announcements, the voting roster and vote totals | All connected clients |
| A public chat line from an eligible sender | The other connected clients. The server also appends the line to the session transcript. |
| Your role assignment | Your client |
| First-night Mafia introductions | Clients with a Mafia role |
| The doctor's name during the introduction | The Mayor, when that role is in the match |
| A response to `history` | The client that requested it |

The [connection handler](src/Handler.java) writes public chat and returns the transcript. [The server](src/GameServer.java) routes role assignments and introductions, while [the night coordinator](src/Night.java) moves the session through the role actions.

## Play locally

Use JDK 16 or later. From the repository root in PowerShell:

```powershell
$sources = (Get-ChildItem -LiteralPath .\src -Filter '*.java').FullName
javac -encoding UTF-8 -d build @sources
java -cp build GameServer
```

Keep the server running and note the port it prints. Start a client in a separate terminal for each player:

```powershell
java -cp build Client
```

1. Enter the server port in each client. The first client also enters the player count. The minimum is five.
2. Choose a different name in each client, then type `start` in each terminal.
3. Follow the prompts for your role and for voting. During daytime discussion, enter a line to chat. Enter `history` to see the transcript, or `exit` to leave after the game starts.

Clients connect to the server on the same computer. The server saves the chat transcript in `saves/<port>.txt`.

## Match screenshots

These terminal captures come from one local six-player match. Each capture shows the messages visible to the selected client.

| Lobby | Daytime discussion |
| --- | --- |
| ![First player connects and sets the player count](docs/lobby.png) | ![Role assignment and public chat during the first day](docs/day-discussion.png) |

| Voting | Night actions |
| --- | --- |
| ![Player list, vote totals, and the result](docs/voting.png) | ![Private night prompt shown to the Godfather](docs/night-actions.png) |
