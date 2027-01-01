package com.onionloop.catalog.techniques.storage

import com.onionloop.model.Technique

internal val coolingAndPortioning = Technique(
    name = "Cooling and Portioning",
    category = "Storage",
    description = "Divide hot cooked food into small containers and chill it",
    principle = "Shallow portions lose heat faster than a full pot",
    purpose = "Prepare cooked food for the fridge or freezer",
    procedure = listOf("Divide into meal-size portions in shallow containers", "Let steam escape briefly", "Cover, label with the contents and date, and refrigerate or freeze within 2 hours"),
    heatLevel = "None",
    temperature = "Below 5°C in the fridge",
    duration = "Into the fridge or freezer within 2 hours of cooking",
    flavourEffect = "Keeps flavours close to freshly cooked",
    textureEffect = "Stops food overcooking in its own heat",
    nutritionalEffect = "No added ingredients",
    expectedResult = "Labelled single portions",
    completionIndicators = "Every container is covered, labelled and in the fridge or freezer",
    commonMistakes = listOf("Cooling a full pot on the bench", "Stacking warm containers tightly"),
    precautions = "Keep cooked food away from raw food and leave space around warm containers",
)
