# Tic Tac Toe Web Service

Jakarta EE 8 web service implementing the *Tic Tac Toe Web Service
Specification*: save game moves to flat files and retrieve a player's game
history. Runs on **Payara Server 5** with **JDK 11** (the runtime this
project is assigned to).

## Deploy (Payara 5, domain1)

Prerequisites: JDK 11 (`JAVA_HOME` pointing to it) and a running Payara 5
`domain1` on port 8080.

```
set JAVA_HOME=C:\path\to\jdk-11
mvnw.cmd clean package
%PAYARA_HOME%\bin\asadmin.bat deploy --force --name tictactoe-ws --contextroot /tictactoe-ws target\tictactoe-ws.war
```

The API base URL is then `http://localhost:8080/tictactoe-ws/api/v1`
(the specification's `/rest` prefix is `/api/v1` here, with plural
`players` / `games` resources). The TicTacToeServer multiplayer WAR can
stay deployed on the same domain under its own context root.

## Endpoints

All request/response bodies are JSON and every response except
`/v1/configs` contains `msg`.
`gameid` / `playerid` path parameters are typed `UUID`s.

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/v1/health` | `{"msg":"UP"}` |
| `GET` | `/v1/configs` | Runtime config (`gameHistoryPath`, `startupTime`) |
| `POST` | `/v1/games/save` | Save one move → `200 {"msg":"Record saved."}` |
| `GET` | `/v1/games/{gameid}` | Moves of a game, ascending by `datesave` |
| `GET` | `/v1/games` | All games of all players → `{"list":[{"gameid":"..."}], "msg":"Records found."}` |
| `GET` | `/v1/players/{playerid}/games?page=1&size=10` | Games of a player (summaries, newest first). **Omitting `size` returns all of the player's games**; `metadata` reports page/size/total/totalPages |

| Code | Meaning | Body |
|---|---|---|
| `400` | Body missing or a field invalid | `{"msg":"Record could not be saved."}` |
| `404` | `<gameid>.txt` / `<playerid>.txt` does not exist | `{"msg":"Record not found."}` |
| `500` | Unexpected exception | `{"msg":"The server ran into an unexpected exception."}` |

Save example (`POST /v1/games/save`):

```json
{
  "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
  "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
  "playerName": "Jason",
  "symbol": "X",
  "location": 4,
  "datesave": "2021-11-11 01:00:00"
}
```

Validation (`@Valid` request DTO): UUIDs, `playerName` is required
(no commas/newlines, max 50 chars), `symbol` is `X`/`O`, `location`
is a cell number 0–8, and `datesave` must be a real date/time in
`yyyy-MM-dd HH:mm:ss` (e.g. `2026-02-30 25:00:00` is rejected).
The service also rejects a move onto an already occupied cell (400).

## Flat files

Records live in the folder set by `game.history.path` in
`WEB-INF/web.xml`, inside the Payara domain:

```
<payara5>\glassfish\domains\domain1\records\
```

- `<gameid>.txt` — one move per line, six fields:
  `gameid,playerid,playerName,symbol,location,datesave`
  (older five-field spec lines and seven-field lines with a trailing
  room code are still readable)
- `<playerid>.txt` — one `gameid` per line (each game once)

## Configuration (`WEB-INF/web.xml`)

| Param | Value | Meaning |
|---|---|---|
| `game.history.path` | `.../domains/domain1/records` | Flat-file folder |
| `cors.allowed.origins` | `http://localhost:5500,http://127.0.0.1:5500` | Browsers allowed by CORS (incl. preflight) |

At startup these values are loaded into `AppConfig`; `GET /v1/configs`
is served by `ConfigService` (the controller only delegates).

## Frontend

`tictactoe-js` calls this service after every move
(`POST /v1/games/save`) and shows match history by player and by room,
with the optional 2-second replay, from the **HISTORY** screen on the
landing page (spec §4 + optional replay).

## Postman

`postman/postman.json` — v2.1 collection, 11 requests covering all six
endpoints (including `GET /v1/games`, all games of all players). Run in
order; the first save generates fresh UUIDs/dates via a pre-request script.
