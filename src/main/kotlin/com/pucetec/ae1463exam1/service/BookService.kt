package com.pucetec.ae1463exam1.service

import com.pucetec.ae1463exam1.dto.BookRequest
import com.pucetec.ae1463exam1.dto.BookResponse
import com.pucetec.ae1463exam1.entity.Book
import com.pucetec.ae1463exam1.repository.BookRepository
import org.springframework.stereotype.Service

@Service
class BookService(private val bookRepository: BookRepository) {

    fun createBook(request: BookRequest): BookResponse {

        val normalizedTitle = capitalizeWords(request.title.trim())
        val normalizedAuthor = capitalizeWords(request.author.trim())


        val book = Book(
            title = normalizedTitle,
            author = normalizedAuthor,
            priceUsd = request.priceUsd
        )
        val savedBook = bookRepository.save(book)

        return mapToResponse(savedBook)
    }

    fun getAllBooks(): List<BookResponse> {

        val books = bookRepository.findAll()


        return books.map { mapToResponse(it) }
            .sortedBy { it.title }
    }


    private fun capitalizeWords(text: String): String {
        return text.split(" ")
            .filter { it.isNotEmpty() }
            .joinToString(" ") { word ->
                word.replaceFirstChar { it.uppercase() }
            }
    }

    private fun mapToResponse(book: Book): BookResponse {
        val slug = book.title.lowercase().replace(" ", "-")
        val finalPrice = book.priceUsd * 1.12

        return BookResponse(
            id = book.id!!,
            title = book.title,
            author = book.author,
            slug = slug,
            priceUsd = book.priceUsd,
            finalPrice = finalPrice
        )
    }
}