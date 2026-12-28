import { MediaType } from "java:io.micronaut.http";
import { Body, Consumes, Controller, Post, Produces } from "java:io.micronaut.http.annotation";
import { Book, BookSaved } from "java:io.micronaut.xml.jackson.docs";
import { UUID } from "java:java.util";

@Controller
export class BookController {

    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_XML)
    @Post("/book")
    save(@Body book: Book): BookSaved {
        return new BookSaved(book.name(), UUID.randomUUID().toString());
    }
}
