package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class StudioRepository(private val dao: StudioDao) {

    val clipProgressMap: Flow<Map<String, ClipProgressEntity>> =
        dao.observeClipProgress().map { list -> list.associateBy { it.clipKey } }

    val savedPrompts: Flow<List<SavedPromptItem>> =
        dao.observeSavedPrompts().map { list ->
            list.map {
                SavedPromptItem(
                    id = it.id,
                    title = it.title,
                    toolLabel = it.toolLabel,
                    aspectRatio = it.aspectRatio,
                    content = it.content,
                    createdAt = it.createdAt
                )
            }
        }

    val checklistMap: Flow<Map<String, Boolean>> =
        dao.observeChecklistState().map { list -> list.associate { it.itemId to it.isChecked } }

    suspend fun toggleClipDone(clipKey: String, currentlyDone: Boolean) {
        val existing = dao.getClipProgress(clipKey)
        dao.upsertClipProgress(
            ClipProgressEntity(
                clipKey = clipKey,
                isDone = !currentlyDone,
                note = existing?.note.orEmpty(),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun saveClipNote(clipKey: String, note: String) {
        val existing = dao.getClipProgress(clipKey)
        dao.upsertClipProgress(
            ClipProgressEntity(
                clipKey = clipKey,
                isDone = existing?.isDone ?: false,
                note = note.trim(),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun savePrompt(
        title: String,
        toolLabel: String,
        aspectRatio: String,
        content: String
    ): Long = dao.insertSavedPrompt(
        SavedPromptEntity(
            title = title.trim(),
            toolLabel = toolLabel,
            aspectRatio = aspectRatio,
            content = content.trim(),
            createdAt = System.currentTimeMillis()
        )
    )

    suspend fun deletePrompt(id: Long) {
        dao.deleteSavedPrompt(id)
    }

    suspend fun toggleChecklist(itemId: String, currentlyChecked: Boolean) {
        dao.upsertChecklistState(
            ChecklistStateEntity(
                itemId = itemId,
                isChecked = !currentlyChecked
            )
        )
    }
}
