    // <--[command]
    // @Name saveplayerflags
    // @Syntax saveplayerflags [players:<uuid>|...]
    // @Required 1
    // @Maximum 1
    // @Plugin DenizenAdditions
    // @Group player
    // @Short Saves cached player flags and releases offline player trackers.
    // @Description
    // Use ~ and check success before continuing. Saves through Denizen's journal writer
    // and verifies the resulting file before releasing either cache reference.
    // Processes players sequentially. Yields after 100 ms of maintenance work in a tick
    // so large migrations can service the server watchdog. Uncached players are skipped.
    // Online player trackers stay cached. A failed save keeps the tracker modified.
    // @Tags
    // <entry[saveName].success>
    // @Usage
    // - ~saveplayerflags players:<[uuid]> save:saved
    // - stop if:<entry[saved].success.if_null[false].not>
    // -->

