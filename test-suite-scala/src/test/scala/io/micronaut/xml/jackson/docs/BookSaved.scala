package io.micronaut.xml.jackson.docs

import io.micronaut.core.annotation.Introspected
import tools.jackson.dataformat.xml.annotation.{JacksonXmlProperty, JacksonXmlRootElement}

@Introspected
@JacksonXmlRootElement(localName = "book")
case class BookSaved(name: String, @JacksonXmlProperty(isAttribute = true) isbn: String)
