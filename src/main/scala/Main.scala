import org.vishal.sca.DocumentEditor

object Main {


  def main(args: Array[String]): Unit = {
    val d = DocumentEditor
      .empty
      .addText("I am vishal")
      .addText("Backend Developer")
      .addImage("https://gool.com")


    println(d.renderDocument())
    d.saveToFile("abc.txt")
  }

}
