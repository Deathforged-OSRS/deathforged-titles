# Deathforged Titles

Shows the title you earned and chose in your Deathforged dashboard above your head and in chat.

- Only you see it (and anyone watching your screen, such as a stream). Other players see nothing.
- It only contacts the dashboard on your own computer (`127.0.0.1`). It never contacts the internet.
- It sends one thing: your own display name. It sends nothing about the game.
- No menu changes, no input, nothing outgoing in chat. It changes how your own name looks in chat lines
  you receive, and draws text above your own character.

## What you need

The Deathforged dashboard running on the same computer. The dashboard is a local progress tracker for
Old School RuneScape: titles are earned from recorded progress (levels, kill counts, quests and so on),
and you pick which earned title to show. The plugin only displays it.

## Setup

1. Start the dashboard.
2. In the dashboard, open Settings, RuneLite integration, and copy the Integration token.
3. In RuneLite, open the Deathforged Titles settings and paste it into **Dashboard token**.
   Change **Dashboard port** only if your dashboard does not use the default 4310.

## Settings

| Setting | What it does |
| --- | --- |
| Dashboard port | The dashboard's port on 127.0.0.1 (default 4310). |
| Dashboard token | Proves to the dashboard that the request comes from you. Stored as a secret. |
| Above your head | Show the title above your character. |
| Height above head | How far above your character it sits. |
| Public chat | Add the title to your name in public chat. |
| Friends chat | The same in friends chat (chat-channel). |
| Clan chat | The same in your clan's chat. |
| Guest clan chat | The same in a clan chat you visit as a guest. |
| Group Ironman chat | The same in your Group Ironman group's chat. |

Every place has its own switch, so the title can show anywhere from all of them to none.

## Network use, exactly

When you are logged in: on login, when you change these settings, and then every 60 seconds.

```
GET http://127.0.0.1:<port>/api/v1/integration/titles?names=<your display name>
Authorization: Bearer <dashboard token>
```

Redirects are refused. The answer:

```json
{
  "schemaVersion": 1,
  "players": [
    {
      "name": "Deathforged",
      "title": {
        "id": "the-reaper", "text": "the Reaper", "prefix": "", "suffix": " the Reaper",
        "color": "#c4cad3", "banner": false
      }
    }
  ]
}
```

`players` is empty when you have no title to show; then nothing is drawn. Title text is plain words:
any `<` or `>` is removed before it reaches chat.

## License

BSD 2-Clause, see `LICENSE`.
