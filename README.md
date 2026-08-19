<h1><img height="30" src="/public/logo.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Discord Media Downloader</h1>

> [!WARNING]
> While I can't say that this is against Discord's Terms of Service, I also can't say that it isn't.
> So use at your own risk!

Discord Media Downloader is a simple Java-based Discord bot that allows you to download all attachments from a message
with a single click using context menus.

## <img height="30" src="/public/icons/stars.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Features

- **Context Menu Integration**: Adds a "Download all files" option to the message context menu.
- **User Installable**: Can be installed to your own user account to be used in any server or DM.
- **Simple Configuration**: Easy setup via environment variables.
- **Batch Download**: Downloads all attachments from the selected message at once.

## <img height="30" src="/public/icons/examples.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Examples

![Discord Message](public/examples/discord-message.png)
![Done Downloading](public/examples/done-downloading.png)
![Files saved](public/examples/files-saved.png)

## <img height="30" src="/public/icons/rocket.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Getting Started

### Prerequisites

- [Java 25](https://sapmachine.io/) or higher.
- An User-Install Discord Bot Token (from the [Discord Developer Portal](https://discord.com/developers/applications)).

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/TFJ5183/DiscordMediaDownloader
   cd DiscordMediaDownloader
   ```

2. Configure environment variables:
   Copy `.env.example` to `.env` and fill in your bot token:
   ```bash
   cp .env.example .env
   ```
   Edit `.env`:
   ```env
   BOT_TOKEN=your_bot_token_here
   OUTPUT_FOLDER=files
   ```

### <img height="30" src="/public/icons/hammer.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Building & Running

Build the shadow JAR:

```bash
./gradlew shadowJar
```

Run the bot:

```bash
java -jar build/libs/DiscordMediaDownloader-1.0-all.jar
```

## <img height="30" src="/public/icons/usage.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Usage

1. **Invite the Bot**: Ensure the bot is invited to your server or installed to your user account.
2. **Right-click a message**: In Discord, right-click (or long-press on mobile) any message with attachments.
3. **Apps > Download all files**: Select the command from the Apps submenu.
4. **Check your files**: The attachments will be saved in the folder specified in your `.env` file.

## <img height="30" src="/public/icons/permissions.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Discord Bot Permissions

To work correctly, the bot needs:

- `Message Content Intent` enabled in the Developer Portal.
- Permissions to read messages in the channels where you want to use it.
- To be configured as a **User Installable** app if you wish to use it everywhere.

## <img height="30" src="/public/icons/assets.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> Assets

There is a profile picture and a banner in the `public` folder that you can optionally use for the bot/app if you don't
want it to look so blank.

## <img height="30" src="/public/icons/license.svg" alt="Logo" style="height: 1em; vertical-align: middle;"> License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.