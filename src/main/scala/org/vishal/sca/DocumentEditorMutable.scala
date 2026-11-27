package org.vishal.sca

import java.nio.charset.StandardCharsets
import java.nio.file.{Files, Paths}
import scala.collection.mutable.ListBuffer
import scala.io.Source
import scala.util.Using

/****
 * MUTABLE WAY OF DECLARING
 */
class DocumentEditorMutable {

  private val documentElements: ListBuffer[String] = ListBuffer.empty[String]

  def addText(data: String): Unit = {
    documentElements.addOne(data)
  }

  def addImage(path: String): Unit = {
    documentElements.addOne(path)
  }

  def renderDocument(): String = {
    val result =documentElements.foldLeft("") {
      case (acc, elem) =>
        if (elem.length > 4 && (elem.substring(elem.length-4).equalsIgnoreCase(".jpg"))) {
          acc+s"[Image: ${elem} ]\n"
        } else {
          acc+s"${elem}\n"
        }
    }
    result
  }

  def saveToFile(fileName: String): Unit = {
    val content = renderDocument()
    Files.writeString(
      Paths.get(fileName),
      content,
      StandardCharsets.UTF_8
    )
    println(s"File Saved Succesfully")
  }

}
