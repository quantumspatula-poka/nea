package zofia.nea

import scalatags.Text.all.*

object HomePage {

  val content = body(
    div(
      id := "body",
      p("when you login youll be brought here"),
      br(),
      p("Menu sidebar thing (yes i know its not a sidebar. it will be eventually"),
      a(href := "/browse", button("Browse")),
      a(href := "/chat", button("Chat")),
      a(href := "/settings", button("Settings")),
      br(),
      img(src := "assets/images/placeholderpfp.png", alt := "profile picture", width := "100"),
      h3("Welcome, [insert first name] [insert last name]"),
      p("What would you like to do today?"),
      iframe(src := "/profile", width := "1000", height := "300"),
      br(),
      a(href := "/profile", button("View full profile ->")),
      br(),
      iframe(src := "/statistics", width := "1000", height := "300"),
      br(),
      a(href := "/statistics", button("View profile statistics ->")),
      br(),
      iframe(src := "/questionnaire", width := "1000", height := "300"),
      br(),
      a(href := "/questionnaire", button("Edit questionnaire answers ->"))
    )
  )
}
