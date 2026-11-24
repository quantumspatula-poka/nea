package zofia.nea

import scalatags.Text.all.*

object StatisticsPage {

  val content = body(
    div(
      id := "body",
      p("this page will house all the statistics that i record about my user"),
      p("its not really a mandatory feature but i think it would be pretty cool so ill implement it if it doesnt seem like itll be too hard")
    )
  )
}
