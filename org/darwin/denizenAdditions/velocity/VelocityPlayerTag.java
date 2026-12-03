    // <--[ObjectType]
    // @name VelocityPlayerTag
    // @prefix vplayer
    // @base PlayerTag
    // @format
    // The identity is a Minecraft player's UUID.
    // @description
    // Represents a player on the connected Velocity proxy, including players who have never joined this Paper server.
    // An object can also be constructed by UUID while the player is offline.
    // PlayerTag and EntityTag tags and mechanisms are available when the player is online on this Paper server.
    // Use .as[player] or .as[entity] when a command requires that exact object type.
    // @Plugin DenizenAdditions
    // -->

    // <--[tag]
    // @attribute <velocity_player[<uuid>]>
    // @returns VelocityPlayerTag
    // @description
    // Constructs a Velocity player reference from a UUID. The player can be offline.
    // @Plugin DenizenAdditions
    // -->

        // <--[tag]
        // @attribute <VelocityPlayerTag.uuid>
        // @returns ElementTag
        // @description
        // Returns the player's UUID.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <VelocityPlayerTag.name>
        // @returns ElementTag
        // @description
        // Returns the player's name from Velocity or from a locally connected player, if available.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <VelocityPlayerTag.server>
        // @returns ElementTag
        // @description
        // Returns the name of the player's current server in Velocity, such as pvp, pve, or lobby.
        // Returns null when there is no fresh snapshot or the player has no current server.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <VelocityPlayerTag.is_online>
        // @returns ElementTag(Boolean)
        // @description
        // Returns whether the player is connected to Velocity. Returns null when the snapshot is unavailable.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <VelocityPlayerTag.is_local>
        // @returns ElementTag(Boolean)
        // @description
        // Returns whether the player is online on this Paper server.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <velocity>
        // @returns VelocityNetworkTag
        // @description
        // Returns the Velocity integration object.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <velocity.available>
        // @returns ElementTag(Boolean)
        // @description
        // Returns whether a fresh snapshot of the Velocity network is available.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <velocity.players[(<server>)]>
        // @returns ListTag(VelocityPlayerTag)
        // @description
        // Returns players connected to Velocity. Specify a server name to filter the list.
        // Returns null if the snapshot is unavailable. An available snapshot with no matches returns an empty list.
        // @Plugin DenizenAdditions
        // -->

        // <--[tag]
        // @attribute <velocity.player[<uuid_or_name>]>
        // @returns VelocityPlayerTag
        // @description
        // Returns a Velocity player reference by UUID or by name.
        // A UUID can refer to an offline player. Names are matched against the current Velocity snapshot.
        // @Plugin DenizenAdditions
        // -->

    // <--[ObjectType]
    // @name VelocityNetworkTag
    // @prefix velocity
    // @base ElementTag
    // @format
    // The identity is velocity@network.
    // @description
    // Represents the configured Velocity network and its online player snapshot.
    // Obtain this object with <@link tag velocity>.
    // @Plugin DenizenAdditions
    // -->

