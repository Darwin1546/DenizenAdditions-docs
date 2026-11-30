    // <--[command]
    // @Name findplayerflags
    // @Syntax findplayerflags [flags:<flag>|...] (truthy)
    // @Required 1
    // @Maximum 2
    // @Plugin DenizenAdditions
    // @Group player
    // @Short Finds UUIDs of players with any of the requested flags.
    // @Description
    // Use ~ to wait. Includes saved offline flags and unsaved flags in Denizen's player cache.
    // With truthy, each flag value must also pass Denizen's is_truthy check.
    // Uses Denizen's flag expiration rules and supports dotted flag paths.
    // Reads files in the background, without loading offline players into Denizen's cache.
    // Uses a bounded queue and a per-tick time budget to check current cached flags.
    // Each player is checked separately as the scan progresses.
    // @Tags
    // <entry[saveName].success> is false if the scan failed.
    // <entry[saveName].players> is a map from flag names to lists of matching UUIDs on success.
    // @Usage
    // - ~findplayerflags flags:clickables|discord.user save:scan
    // - stop if:<entry[scan].success.if_null[false].not>
    // - foreach <entry[scan].players.get[discord.user]> as:uuid:
    //     - narrate <[uuid]>
    // -->

