package zofia.nea

import scalatags.Text.all.*

object ChatPage {

  val content = body(
    div(
      id := "body",
      p("place for chatting with other users (will be super hard to do cuz websockets? idk about this one)")
    )
  )
}
