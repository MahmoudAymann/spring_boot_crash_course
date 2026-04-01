package com.example.spring_boot_crash_course.controllers

import com.example.spring_boot_crash_course.database.model.Note
import com.example.spring_boot_crash_course.database.repo.NoteRepo
import org.bson.types.ObjectId
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.Instant

//POST http://localhost:8085/notes
//GET http://localhost:8085/notes?ownerId=123
//DELETE http://localhost:8085/notes/123

@RestController
@RequestMapping("/notes")
class NoteController(private val noteRepo: NoteRepo) {

    data class NoteRequest(
        val id: String?,
        val title: String,
        val content: String,
        val color: Long,
    )

    data class NoteResponse(
        val id: String?,
        val title: String,
        val content: String,
        val color: Long,
        val createdAt: Instant,
    )

    @PostMapping
    fun save(body: NoteRequest): NoteResponse {
        val note = noteRepo.save(body.toNote())
        return note.toNoteResponse()
    }

    @GetMapping
    fun findByOwnerId(
        @RequestParam(required = true)
        ownerId: String
    ): List<NoteResponse> {
        return noteRepo.findByOwnerId(ObjectId(ownerId)).map {
            it.toNoteResponse()
        }
    }

    @DeleteMapping(path = ["/{id}"])
    fun deleteById(@PathVariable id: String): ResponseEntity<Map<String, String>> {
        if (!ObjectId.isValid(id)) {
            return ResponseEntity.badRequest()
                .body(mapOf("error" to "Invalid id format: $id"))
        }
        val objectId = ObjectId(id)
        if (!noteRepo.existsById(objectId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(mapOf("error" to "Note with id $id not found"))
        }
        noteRepo.deleteById(objectId)
        return ResponseEntity.ok(mapOf("message" to "Note with id $id deleted successfully"))
    }

}

private fun Note.toNoteResponse(): NoteController.NoteResponse = NoteController.NoteResponse(
    id = id.toHexString(),
    title = title,
    content = content,
    color = color,
    createdAt = createdAt,
)

private fun NoteController.NoteRequest.toNote(): Note = Note(
    id = id?.let { ObjectId(it) } ?: ObjectId.get(),
    title = title,
    content = content,
    color = color,
    createdAt = Instant.now(),
    ownerId = ObjectId()
)