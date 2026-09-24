package zofia.nea

import scalatags.Text.all.*

object BrowsePage {

  val content = body(
    div(
      id := "body",
      p("its where you will be able to browse a list of profiles"),
      br(),
      p("Menu sidebar thing (yes i know its not a sidebar. it will be eventually"),
      a(href := "/home", button("Home")),
      a(href := "/chat", button("Chat")),
      a(href := "/settings", button("Settings")),
      h3("Browse profiles"),
      form(
        p("Filter by:"),
        input(`type` := "radio", id := "mutual", name := "filterType", value := "mutual"),
        label(`for` := "mutual", "Mutual compatibility"),
        input(`type` := "radio", id := "self", name := "filterType", value := "self"),
        label(`for` := "self", "Compatibility to self"),
        input(`type` := "radio", id := "others", name := "filterType", value := "others"),
        label(`for` := "others", "Compatibility to others"),
        br(),
        label(`for` := "bounds", "Enter minimum compatibility score (min 50% max 100%):"),
        br(),
        input(`type` := "number", id := "bounds", name := "bounds", min := "50", max := "100"),
        br(),
        input(`type` := "submit", value := "Filter")
      ),
      iframe(src := "/profile", width := "1000", height := "300"),
      br(),
      p("Compatiblity score: [value]"),
      a(href := "/profile", button("View full profile ->")),
      br(),
    )
  )
}
