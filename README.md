# My Personal Project

## Genshin Roll Tracking System

**Background Information**

Genshin Impact is a popular gatcha game played by approximately 63 million people. In order to get a character or weapon
in this game, players must "roll" for it. The players can get these rolls by completing quests, events, commissions,
etc. The characters and weapons are ranked by their rarity - 3, 4 or 5 stars. In every roll, a player is guaranteed that
it is at least a 3 star. All 3 stars are weapons. A 4 star is guaranteed in every 10 rolls or less, and a 5 star is 
guaranteed in every 90 rolls or less. All 4 stars and 5 stars can be weapons or character.



**What will the application do?**

The application will record:
- A list of what the player has rolled so far (the type of objects they got, meaning the rarity of the object and 
whether it's a character/weapon)
- The number of rolls the player has rolled so far
- The number of rolls since the last 5 star
- The percentage chance of getting a 5 star on the next roll
- A player's history and be able to reload it

**Who will use it?**

Genshin players who want a 5 star

**Why is this project of interest to you?**

I play Genshin every day. Currently, there is a character that I am trying to obtain, but I have been unsuccessful.
I keep calculating the number of rolls I need in order to get the character, and how high my chances are of getting
them. This gave me the idea to make a program that calculates all of this for me. This will continue to be useful for me
after I get the character, because I will want another character in the next few months.

# User Stories

- As a user, I want to be able to add rolls (class X) to RollsHistory (class Y)
- As a user, I want to be able to view the list of rolls I have done so far
- As a user, I want to be able to check a roll as obtained or not by the player
- As a user, I want to be able to remove the latest roll from the list
- As a user, I want to be able to see the number of times a player has rolled, the number of rolls used since the last
5 star, and the statistics on how high my chances of getting the 5 star on my next pull is
- As a user, I want to be able to save my current roll history (if I so choose)
- As a user, I want to be able to be able to load my previous roll history from file (if I so choose)

In the first user story, class X is Roll, and will contain information the following information:
- Name (the name of the weapon or character)
- Rarity (3, 4 or 5 stars)
- Type (weapon or character)

Class Y is RollsHistory and it will be a class that stores multiple Roll objects. 

# Instructions for users:
- You can generate the first required action related to adding Xs to a Y by choosing the "Add Roll" option on the menu
of the UI
- You can generate the second required action related to adding Xs to a Y by choosing the "Remove Roll" option on the 
menu of the UI
- You can locate my visual component by saving or loading the data. The background should turn red and there should be
a character sticker if successful. The background should turn red if unsuccessful.
- You can save the state of my application by choosing the "Save Rolls" option on the menu.
- You can reload the state of my application by choosing the "Load Rolls" option on the menu.

# Phase 4: Task 2
/*************************

Thu Apr 13 21:04:05 PDT 2023
A new roll, with the name of may is added to the history

Thu Apr 13 21:04:05 PDT 2023
A new roll, with the name of lol is added to the history

Thu Apr 13 21:04:05 PDT 2023
A new roll, with the name of popopopo is added to the history

Thu Apr 13 21:04:05 PDT 2023
A new roll, with the name of popopopo is added to the history

Thu Apr 13 21:04:05 PDT 2023
A new roll, with the name of k is added to the history

Thu Apr 13 21:04:05 PDT 2023
A new roll, with the name of LL is added to the history

Thu Apr 13 21:04:15 PDT 2023
A new roll, with the name of GG is added to the history

Thu Apr 13 21:04:17 PDT 2023
A new roll, with the name of GG is added to the history

/***************************

# Phase 4: Task 3
One way I would refactor the project would be to improve the functionality of the "chanceOfFiveStar" method. This method
has a nested if and is a bit inefficient as it essentially does the same functions twice. As of right now, I do not have
the knowledge to better improve it, but I believe with time and research, a more effective way of doing the same 
function can be found

The advantages of the changing this method would be that:
1. It is not efficient, and so takes more time to run
2. If someone wanted to change function, or add another function onto the method, it would be difficult to make those
changes

The disadvantages of the changing this method would be that:
1. The current code is not very complex, and so is easy to be understood. Refactoring it might increase the complexity