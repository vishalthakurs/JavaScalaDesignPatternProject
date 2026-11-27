package org.vishal.sca

import java.nio.charset.StandardCharsets
import java.nio.file.{Files, Paths}

case class DocumentEditor private (private val documentElements: Vector[String]) {

  def addText(data: String): DocumentEditor = {
    copy(documentElements = documentElements :+data)
  }

  def addImage(path: String): DocumentEditor = {
    copy(documentElements = documentElements:+path)
  }

  def renderDocument(): String = {
    documentElements.map{ elem =>
      if (elem.endsWith(".jpg") || elem.endsWith(".jpeg") || elem.endsWith("png")) {
        s"[Image : ${elem}]"
      } else {
        s"$elem"
      }
    }.mkString("\n")
  }

  def saveToFile(fileName: String): Unit = {
    val content = renderDocument()
    Files.writeString(
      Paths.get(fileName),
      content,
      StandardCharsets.UTF_8
    )
  }
}

object DocumentEditor {
  def empty: DocumentEditor = {
    DocumentEditor(Vector.empty[String])
  }
}
