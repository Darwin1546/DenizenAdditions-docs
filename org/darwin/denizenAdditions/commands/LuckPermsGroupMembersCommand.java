    // <--[command]
    // @Name luckpermsgroupmembers
    // @Syntax luckpermsgroupmembers [groups:<group>|...]
    // @Required 1
    // @Maximum 1
    // @Plugin DenizenAdditions
    // @Group external
    // @Short Reads direct global LuckPerms group assignments, including offline users.
    // @Description
    // Requires LuckPerms. Use ~ to wait for the storage queries before reading the saved entry.
    // Each active positive assignment produces one map with uuid, group and expires_at.
    // expires_at is Unix epoch milliseconds, or 0 for a permanent assignment.
    // Inherited memberships and assignments limited to a world, server or other context are excluded.
    // A successful lookup with no members returns an empty list. Any failed lookup omits the entire result.
    // @Tags
    // <entry[saveName].success> returns whether every requested group was queried successfully.
    // <entry[saveName].members> returns the list of assignment maps on success.
    // @Usage
    // Read sponsor group assignments before reconciling roles.
    // - ~luckpermsgroupmembers groups:sponsor_2|sponsor_3|sponsor_4|sponsor_5 save:lookup
    // - stop if:<entry[lookup].success.if_null[false].not>
    // - foreach <entry[lookup].members> as:member:
    //     - narrate "<[member.uuid]> <[member.group]> <[member.expires_at]>"
    // -->

