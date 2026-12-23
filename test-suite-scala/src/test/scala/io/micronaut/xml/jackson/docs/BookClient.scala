package io.micronaut.xml.jackson.docs

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Body, Consumes, Post, Produces}
import io.micronaut.http.client.annotation.Client

@Client("/")
trait BookClient:

  @Consumes(Array(MediaType.APPLICATION_XML))
  @Produces(Array(MediaType.APPLICATION_XML))
  @Post("/book")
  def save(@Body book: Book): BookSaved
