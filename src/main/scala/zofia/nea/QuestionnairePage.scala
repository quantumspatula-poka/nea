package zofia.nea

import scalatags.Text.all.*

object QuestionnairePage {

  val content = body(
    div(
      id := "body",
      p("here is where you will be sent to do the questionnaire"),
      p("i only set up one question for now but its pretty much a template and ill duplicate it when i want more"),
      br(),
      h3("Official [dating service] questionnaire"),
      p("There are [however many] questions, please answer all 3 sections for each question"),
      form(
        h2("Q1: Are you employed?"),
        p("Your choice:"),
        input(`type` := "radio", id := "true", name := "q1s1", value := "true"),
        label(`for` := "true", "Yes"),
        input(`type` := "radio", id := "false", name := "q1s1", value := "false"),
        label(`for` := "false", "No"),
        p("Your ideal partner's choice:"),
        input(`type` := "radio", id := "true", name := "q1s2", value := "true"),
        label(`for` := "true", "Yes"),
        input(`type` := "radio", id := "false", name := "q1s2", value := "false"),
        label(`for` := "false", "No"),
        p("How important it is to you:"),
        input(`type` := "radio", id := "1", name := "q1s3", value := "1"),
        label(`for` := "1", "Not important"),
        input(`type` := "radio", id := "2", name := "q1s3", value := "2"),
        label(`for` := "2", "A little important"),
        input(`type` := "radio", id := "3", name := "q1s3", value := "3"),
        label(`for` := "3", "Somewhat important"),
        input(`type` := "radio", id := "4", name := "q1s3", value := "4"),
        label(`for` := "4", "Very important"),
        input(`type` := "radio", id := "5", name := "q1s3", value := "5"),
        label(`for` := "5", "Crucial"),
        br(),
        a(href := "/home", input(`type` := "submit", value := "Submit"))
      )
    )
  )
}
