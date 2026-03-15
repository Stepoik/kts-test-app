package ru.stepan.reddit.profile.main

import ru.stepan.reddit.profile.api.models.Profile

fun Profile.toScreenState(): ProfileScreenState.Loaded {
    return ProfileScreenState.Loaded(
        fullName = fullName,
        followersCount = followersCount,
        avatar = avatar,
        knowledge = knowledge,
        reputation = reputation,
        joinDate = joinDate.toString()
    )
}