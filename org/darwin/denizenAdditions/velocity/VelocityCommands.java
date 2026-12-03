    // <--[command]
    // @Name velocity_query
    // @Syntax velocity_query [query:<tag_chain>] (for:<player_or_uuid>) (server:<name>) (def.<name>:<value>) (defmap:<map>)
    // @Required 2
    // @Maximum -1
    // @Short Evaluates a Denizen tag chain on a server connected to Velocity.
    // @Group queue
    // @Plugin DenizenAdditions
    // @Description
    // Use the ~ prefix to wait for the remote result. Provide at least one of for: and server:.
    // for: accepts a VelocityPlayerTag, PlayerTag, or UUID and sets the player as the tag root.
    // Without for:, the chain is evaluated on the remote <server> object.
    // Without server:, Velocity routes to the player's current server and requires the player to still be online there.
    // An explicit server can read local data for an offline player known to that server.
    // Supply query: without outer angle brackets. The remote server evaluates the whole chain, including nested tags.
    // Pass dynamic values as named definitions rather than inserting untrusted input into the expression.
    // The request times out after 10 seconds.
    //
    // @Tags
    // <entry[saveName].success> returns whether evaluation succeeded.
    // <entry[saveName].result> returns the resulting element, list, map, or serialized object identity.
    // <entry[saveName].server> returns the destination server if known.
    // <entry[saveName].error> returns the error code on failure.
    //
    // @Usage
    // Read an offset position on PvE.
    // - ~velocity_query for:<player> server:pve query:location.add[15,0,1].simple save:remote
    // @Usage
    // Read a local flag on PvE.
    // - ~velocity_query for:<player.uuid> server:pve query:flag[some_flag] save:remote
    // -->

    // <--[command]
    // @Name velocity_run
    // @Syntax velocity_run [<task>] (for:<player_or_uuid>) (server:<name>) (def:<value>|...) (def.<name>:<value>) (defmap:<map>)
    // @Required 2
    // @Maximum -1
    // @Short Runs a task on a server connected to Velocity.
    // @Group queue
    // @Plugin DenizenAdditions
    // @Description
    // Use the ~ prefix to wait for the remote queue. The target task must declare velocity_remote: true.
    // Provide at least one of for: and server:. for: accepts a VelocityPlayerTag, PlayerTag, or UUID and links the remote player.
    // Without server:, Velocity routes to the player's current server and requires the player to still be online there.
    // def: supplies positional definitions. def.<name>: and defmap: supply named definitions.
    // Elements, lists, and maps are passed as data. Other objects are passed as serialized identities.
    // The request times out after 10 seconds. A timeout does not undo actions a task has already taken.
    //
    // @Tags
    // <entry[saveName].success> returns whether the remote queue finished.
    // <entry[saveName].result> returns the first determination if the task supplied one.
    // <entry[saveName].server> returns the destination server if known.
    // <entry[saveName].error> returns the error code on failure.
    //
    // @Usage
    // Run a task where the player is currently online and pass positional and named definitions.
    // - ~velocity_run my_task for:<player> def:welcome|3 def.reason:maintenance save:remote
    // -->

