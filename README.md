# Road to BME

This is a fun little game I made for my programming class, and as the name suggests, it's about the road to getting to BME. It was inspired by people running across the roads right after getting off the tram instead of going through the underground passage.

## Gameplay

Get as far as you can without getting hit. Dodge the cars, trams and pedestrians, and pick up coins along the way for bonus points. The world keeps moving, so don't fall behind: if you drop off the bottom of the screen, the run is over.

Your score goes up the further you get, and every coin is worth an extra 500 points. The best scores are saved to a local leaderboard.

## Controls

| Key | Action |
| --- | --- |
| `W` | Jump forward |
| `A` / `D` | Step left / right |
| `S` | Step back |
| `Esc` | Pause and open the menu |

From the menu you can start a new game, open the leaderboard, or pick a difficulty (Easy, Medium, Hard). A higher difficulty makes the world scroll faster.

## Running the game

You need **Java 17** or newer, plus Maven. Nothing else is required, since the game only uses the standard library (Swing).

```bash
git clone https://github.com/fanosj/Road_to_BME.git
cd Road_to_BME
mvn compile
java -cp target/classes GameSystem.Main
```

Or open the project in IntelliJ IDEA and run `GameSystem.Main`.

The leaderboard is stored in a `leaderboard.json` file. The game creates it in the folder you run it from the first time you save a score.

## Project structure

The code follows a simple MVC layout:

- `GameSystem` – the game model, window, view and menu bar
- `Controlling` – the game loop and keyboard input
- `Objects` – everything on the screen: the player, cars, trams, pedestrians, coins and roads
- `leaderBoard` – saving, loading and displaying high scores
