<div>
<a href="https://www.spigotmc.org/resources/vampirex.131785/"><img alt="spigot" height="40" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/compact/supported/spigot_vector.svg"></a> 
<a href="https://hangar.papermc.io/lighscent/VampireX"><img alt="hangar" height="40" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/compact/available/hangar_vector.svg">
</a></div>


# VampireX

Become a Vampire and regenerate your health by killing other players and mobs.


## Features
- Regenerate health by killing other players and mobs
- Customizable heal amounts
- Configurable messages

## Permissions
- `vampirex.use` - Allows the player to use the vampire ability
- `vampirex.admin` - Allows reloading the plugin configuration

## Configuration
The plugin comes with a default configuration file (`config.yml`) that can be customized to fit your server's needs. You can modify the following settings:


```yaml
# Default amount of health to regenerate if entity not in custom list
heal-amount: 2.0

# Whether to use custom heal amounts per entity type else plugin will use default heal-amount for all
custom-heal-amounts: true

# Amount of health to regenerate per entity type (1.0 = 0.5 hearts
entity-heal-amounts:
  PLAYER: 4.0
  ZOMBIE: 2.0
  COW: 1.0
  SPIDER: 0.0

# Whether to send the heal message or not
send-message: true

# Message sent to the player when they heal
heal-message: "&cYou drank the blood of your victim and felt rejuvenated!"
```

## Statistics by bStats
<img src="https://bstats.org/signatures/bukkit/VampireX.svg" alt="VampireX"/>