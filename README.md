<h1 align="center">
    <a href="https://github.com/BoarBotDevs/BoarBotJE"><img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/ec7b2217-486c-44e5-b6a1-8814bcef9822" alt="BoarBot - Discord Bot"></a>
    <br><br>
    BoarBot - Discord Bot
    <br>
</h1>
<h4 align="center">Item Pulls, Powerups, Quests, and Economy</h4>

<p align="center">
    <a href="https://discord.gg/DXSwKHYrCa">
        <img src="https://discord.com/api/guilds/1123708960319475803/widget.png" alt="Discord Server">
    </a>
    <a href="https://github.com/discord-jda/JDA">
        <img src="https://img.shields.io/badge/discord-jda-purple.svg" alt="discord.js">
    </a>
    <a href="https://maven.apache.org/">
        <img src="https://img.shields.io/badge/apache-maven-orange.svg" alt="node.js">
    </a>
    <a href="https://github.com/BoarBotDevs/BoarBotJE">
        <img src="https://img.shields.io/github/last-commit/BoarBotDevs/BoarBotJE/main?logo=github&label=last%20release" alt="Last Release Date">
    </a>
</p>

<p align="center">
  <a href="https://boarbot.dev">Website</a>
  •
  <a href="https://boarbot.dev/legal">Legal</a>
  •
  <a href="https://wiki.boarbot.dev">Wiki</a>
  •
  <a href="#commands">Commands</a>
  •
  <a href="#features">Features</a>
</p>

# Commands

### /boar-manage setup
Configures details pertaining to your server.

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/44557f18-f86c-4bb5-ba62-5838f08af25b" alt="Setup command response with three select fields for choosing channels" width="600">
</div>

### /boar daily
Gives a player their boar for the day. Some boars are rarer than others!

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/ade9d255-f432-47f1-a8ad-690ba0966f88" alt="User getting a Normal Boar from using /boar daily" width="600">
</div>

### /boar collection
Shows players their entire collection of boars, powerups, and badges. Also shows neat statistics!

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/b05b8ff0-fea2-44f0-a5b7-f06d1a414bf6" alt="A user's main collection page showing the most recent 16 boars and other stats" width="600">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/1a0c1858-e8c4-4b53-80a6-bc98289e93f4" alt="A user's detailed collection page showing more information about a Beach Bum Boar" width="600">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/27efec5e-7053-4947-b715-bc147332de26" alt="A user's powerup collection page showing all their powerups and other stats" width="600">
</div>

### /boar market
Allows a user to purchase and sell boars in the marketplace.

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/ded5379f-dfe0-45cb-adf6-b97a1d081f86" alt="The overview of the market, showing the buy and sell price of 8 item at a time" width="600">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/702d48ed-1877-4533-ac2d-f0f680671f75" alt="The buy/sell view of the market, showing more information about the price of the item while also allowing you to buy or sell" width="600">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/152e625a-948a-4e33-8cbe-b4c4205ce6b2" alt="The orders view of the market, showing a user their order for an Explosionless Boar" width="600">
</div>

### /boar top
Lists all the top users for certain stats. Compete for #1!

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/f92599fa-edaf-480a-944c-61da9e6bb2a2" alt="A leaderboard showing the top 28 users for the amount of Boar Bucks they have" width="600">
</div>

### /boar quests
Shows a user their progress on the current week's quests.

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/80b4a38d-ccd6-48e5-8557-1218640e91f9" alt="The quests a user needs to complete along with the rewards you can get from them" width="600">
</div>

# Features

### Powerup Events
An event that occurs roughly every two hours that gives users powerups, but only if they successfully complete a challenge.

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/a045cbe6-b219-44cb-9478-91f1a991ba4a" alt="A powerup event in its active form" width="600">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/00c924e7-75c8-4392-946a-c50115ad1bf1" alt="A powerup event after it ends" width="600">
</div>

### Boar Blessings
The more you have of these, the more likely you'll be to get more and rarer boars. Here is the formula for calculating weight based on a player's blessings:

$$f(x) = w + (t - w) \cdot \frac{b}{b + h}, \quad b \ge 0$$

- $b$: original weight
- $t$: target weight
- $h$: halfway point (blessings needed to be halfway from $b$ to $T$)
- $b$: blessings

### Powerup - Transmutation Charges
Used to upgrade a boar to a random boar of the next highest rarity. You can see what rarity of boar you can upgrade in the Powerups view of your collection under "Transmutation Cell".

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/6fc45fe4-d3d1-458b-a16a-7a44ad41add6" alt="Transmutation Charge confirmation menu" width="600">
</div>

### Powerup - Miracle Charms
Increases the number of boar blessings you have by 5% per, compounding.

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/3531ff29-55f0-49b8-9ffc-4fecc3970ecb" alt="Miracle Charm confirmation message" width="600">
</div>

### Powerup - Boar Gifts
Sends a gift out into your current channel where both the opener and sender receive rewards.

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/d97b586e-c71d-48c1-a89b-bd39e1b6852f" alt="Boar Gift event image" width="600">
</div>

### Powerup - Cloning Serums
Allows a user to duplicate a boar they already have with higher rarities being less likely to successfully clone.

<div align="center">
    <img src="https://github.com/WeslayCodes/BoarBot/assets/60010287/410796a7-587d-42dd-9df3-efef3238a4d4" alt="Cloning Serum confirmation message" width="600">
</div>
