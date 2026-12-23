package io.micronaut.xml.jackson.docs

import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.http.{HttpRequest, MediaType}
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.{assertEquals, assertTrue}
import org.junit.jupiter.api.Test

@MicronautTest
class BookControllerTest(client: BookClient, @Client("/") httpClient: HttpClient):

  @Test
  def testSaveBook(): Unit =
    val result = client.save(Book("Huckleberry Finn"))

    assertEquals("Huckleberry Finn", result.name)
    assertTrue(result.isbn.nonEmpty)

    val xml = httpClient.toBlocking.retrieve(
      HttpRequest
        .POST("/book", "<book><name>Huckleberry Finn</name></book>")
        .accept(MediaType.APPLICATION_XML)
        .contentType(MediaType.APPLICATION_XML)
    )

    assertTrue(xml.startsWith("<book isbn=\""), xml)
    assertTrue(xml.endsWith("\"><name>Huckleberry Finn</name></book>"), xml)
