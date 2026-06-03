package com.pucetec.ae1463exam1.repository

import com.pucetec.ae1463exam1.entity.Book
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BookRepository : JpaRepository<Book, Long>