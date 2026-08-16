package com.grove.chatsep.config

import com.grove.chatsep.chat.CrownColor
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption

internal class ChatSepConfigStore(
    private val path: Path,
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()
) {
    fun load(): ChatSepConfig {
        if (!Files.isRegularFile(path)) return ChatSepConfig()

        return runCatching {
            Files.newBufferedReader(path).use { reader ->
                gson.fromJson(reader, ChatSepConfig::class.java) ?: ChatSepConfig()
            }.also { config ->
                requireNotNull(config.tabVisibility)
                config.mutedCrownColors = config.mutedCrownColors
                    .asSequence()
                    .map(CrownColor::canonical)
                    .toMutableSet()
            }
        }.getOrElse { ChatSepConfig() }
    }

    fun save(config: ChatSepConfig) {
        path.parent?.let(Files::createDirectories)
        val temporaryPath = path.resolveSibling("${path.fileName}.tmp")

        Files.newBufferedWriter(temporaryPath).use { writer ->
            gson.toJson(config, writer)
        }

        try {
            Files.move(
                temporaryPath,
                path,
                StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.ATOMIC_MOVE
            )
        } catch (_: AtomicMoveNotSupportedException) {
            Files.move(temporaryPath, path, StandardCopyOption.REPLACE_EXISTING)
        }
    }
}
