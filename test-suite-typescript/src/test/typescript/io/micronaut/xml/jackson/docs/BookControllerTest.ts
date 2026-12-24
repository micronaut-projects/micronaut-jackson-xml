import { HttpRequest, MediaType } from "java:io.micronaut.http";
import { HttpClient } from "java:io.micronaut.http.client";
import { Client } from "java:io.micronaut.http.client.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Book } from "java:io.micronaut.xml.jackson.docs";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { BookClient } from "./BookClient";

@MicronautTest
export class BookControllerTest {

    @Inject private readonly client!: BookClient;

    @Inject @Client("/") private readonly httpClient!: HttpClient;

    @Test
    async testSaveBook(): Promise<void> {
        const saved = await this.client.save(new Book("Huckleberry Finn"));

        Assertions.assertEquals("Huckleberry Finn", saved.getName());
        Assertions.assertTrue(saved.getIsbn().length > 0);
    }

    @Test
    async testSaveBookXmlDocument(): Promise<void> {
        const xml = (await this.httpClient.retrieve(
            HttpRequest.POST("/book", "<book><name>Huckleberry Finn</name></book>")
                .accept(MediaType.APPLICATION_XML)
                .contentType(MediaType.APPLICATION_XML)))!;

        Assertions.assertTrue(/^<book isbn="[^"]+"><name>Huckleberry Finn<\/name><\/book>$/.test(xml), xml);
    }
}
