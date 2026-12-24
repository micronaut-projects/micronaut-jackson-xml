import { MediaType } from "java:io.micronaut.http";
import { Body, Consumes, Post, Produces } from "java:io.micronaut.http.annotation";
import { Client } from "java:io.micronaut.http.client.annotation";
import { Book, BookSaved } from "java:io.micronaut.xml.jackson.docs";
import { provided } from "micronaut";

@Client("/")
export abstract class BookClient {

    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_XML)
    @Post("/book")
    save(@Body book: Book): Promise<BookSaved> {
        return provided();
    }
}
