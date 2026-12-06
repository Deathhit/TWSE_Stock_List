package com.deathhit.core.singleton

import kotlin.reflect.KClass

object Singleton {
    private val map: MutableMap<KClass<out Any>, MutableMap<String?, Any>> = mutableMapOf()

    @Suppress("UNCHECKED_CAST")
    fun <T : Any> get(clazz: KClass<T>, key: String? = null) = map[clazz]?.get(key = key) as T

    fun <T : Any> provide(clazz: KClass<T>, instance: T, key: String? = null) {
        val keyMap = map.getOrPut(
            key = clazz,
            defaultValue = {
                mutableMapOf()
            }
        )

        if (keyMap[key] != null)
            throw RuntimeException("Instance is already provided!")
        else
            keyMap[key] = instance
    }
}