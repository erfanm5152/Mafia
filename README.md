# Mafia

A multiplayer console implementation of Mafia, written in Java for the second-semester Advanced Programming course at Amirkabir University of Technology. One process hosts the game and each player runs their own client. The server assigns hidden roles and coordinates discussion, voting, and night actions.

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
