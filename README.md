# KilaFlow SNES
This is currently a framework which I will, in the future, expand into an entire game.
It is completely playable by a user in its current state. 
However, the levels are a bit rough and there a few known bugs (listed at bottom).
### Controls
Use arrow keys to move left/right/up/down.  
Press Z to select an option on the menu or jump during gameplay.  
Press X to move to Return on a menu or Flow during gameplay.  
Press C to attack in during gameplay.  
Press Escape to pause during gameplay.  
Controls can be remapped in the Controls menu, found in the Options menu. 
## Gameplay
During gameplay, you control Kila, an antivirus trying to rid cyberspace of infections.  
Kila's basic moveset consists of a jump, an attack, and Flow.
She can jump midair once, or twice if she walks off a platform without jumping.  
Her attack is a short slide if she is on the ground, and a swift downwards dive when midair.  
When sliding, she jumps a little bit higher, and when she hits the ground from a dive, she does a big bounce.  
Flow is a special move; when Kila flows, she is unaffected by gravity for a few moments.
You can use this antigrav to gain massive height, for example flowing during a bounce or when touching a spring.  
The flow key can also be held to begin charging, during which Kila will be unable to move while grounded.  
You accelerate **instantly** and move at a constant speed determined by your **Gear**.  
Your Gear has 3 states: 
-  Bit: Slow (You start in Bit Gear). Enter it by stopping.
-  Byte: Medium. Enter it by attacking or pressing Flow.
-  Kilo: **FAST!!!** Enter it by charging your Flow for 2/3rds of a second.  

In every level, you'll find a handful of infected **datytes** which need to be cleaned up.  
A datyte can be cleaned by attacking it, touching it during Flow, or while in Kilo Gear.  
Be careful though! If Kila touches one while not in those actions, Kila will take damage, and she only has so much health!  
Each level has a goal, which ends the level upon touching.  
If you clear every datyte, you'll get an **Antivirus** rating for the level.  
And if you choose to leave them all corrupted, you will get a **Provirus** rating for the level.  
You also get a **Key** depending on how quick you were, with the best key for each level being locked behind 
getting a good time while also achieving an Antivirus rank.  
There is also the **Efficient** badge, which is gotten by not taking damage during a level. 

### Datytes
Mousor - Most basic datyte, grounded and stationary.  
Batrie - Like a mouse, but in the air.  
Crab - Moves back and forth on the ground.  
Whale - Dives and rises in the air.  
Repairrot - When cleared, each Repairrot will spawn one after it unless it is the last one in its set.  

## Project Requirements
List - Used many times, one example is an ArrayList used to store GameObjects in Scene.  
Map - Used many times, one example is a HashMap used to cache all textures in GameHandler.  
Queue - Used once, for queuing up birds during level creation to prevent them all appearing instantly.  
Stack - Used once, for storing the String reference for each Scene, to allow scenes to be easily navigated by the program.    
(for example, moving forward a scene is done by pushing it onto the stack, while moving back a scene is as easy as just popping the stack).  
Custom objects - Plenty of examples, such as Player or Camera or Crab.  
Custom Sort - Generic Merge Sort implemented in GameHandler to sort various statistics while in the Stats menu.  
User Interface - Program displays a window which reacts to user input.  

## Extra notes
You can toggle Godmode in the options menu. While active, Kila can jump midair infinitely, and doesn't lose health from taking damage.  
This game was inspired by the 2026 3D platformer KilaFlow.  
Some sections of the code, such as the SceneBuilder, have improvements that are only partially implemented and will 
be fully implemented later.  
### Known bugs
- Occasionally, sprites and textures will flicker or be stolen from other objects.
- Kila can clip through walls if she steps between two moving platforms.
- The cursor's movement isn't always intuitive; i.e. it can't access a box despite being directly above it or next to it.
- Random short artifacts appearing on the edge of a mesh.
