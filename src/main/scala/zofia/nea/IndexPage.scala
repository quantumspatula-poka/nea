package zofia.nea

import scalatags.Text.all._

object IndexPage {

  val content = body(
    div(
      id := "body",
      h3("Main index page"),
      p("Thisll be where you start"),
      br(),
      a(href := "/login", button("Login or register!")),
      br(),
      p("Temporary links to all the pages:"),
      a(href := "/login", button("Login page")),
      br(),
      a(href := "/questionnaire", button("Questionnaire page")),
      br(),
      a(href := "/home", button("Home page")),
      br(),
      a(href := "/profile", button("Profile page")),
      br(),
      a(href := "/browse", button("Browse page")),
      br(),
      a(href := "/chat", button("Chat page")),
      br(),
      a(href := "/settings", button("Settings page")),
      br(),
    )
  )
}
