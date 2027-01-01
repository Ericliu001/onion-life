package com.onionloop.model

/** Typical unopened retail form. Package instructions take precedence. */
enum class StorageType { AMBIENT, REFRIGERATED, FROZEN }
enum class ProcessingType { FRESH, DRIED, CANNED, FERMENTED, SMOKED, PICKLED, PRECOOKED, BREADED, PREPARED }
enum class CookingState { RAW, PARTIALLY_COOKED, FULLY_COOKED, NOT_APPLICABLE, VARIABLE }
enum class PreparationRequirement { READY_TO_EAT, HEAT_AND_SERVE, COOK_BEFORE_EATING, RECONSTITUTE, FOLLOW_PACKAGE }
