package io.micronaut.xml.jackson.docs

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Body, Consumes, Controller, Post, Produces}

import java.util.UUID

@Controller
class BookController:

  @Consumes(Array(MediaType.APPLICATION_XML))
  @Produces(Array(MediaType.APPLICATION_XML))
  @Post("/book")
  def save(@Body book: Book): BookSaved =
    BookSaved(book.name, UUID.randomUUID().toString)
