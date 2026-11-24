package zofia.nea.login

import cats.effect.IO

//this is the very start of the database feature
//for now it just compares it to some preset login details
//but next im going to add a proper database with entries for every user and stuff
//and make the register button actually work

object DBCheck {
  val check: Login => IO[Boolean] = {
    case Login("a", "b") => IO.pure(true)
    case _ => IO.pure(false)
  }
}


//sorry for having to talk in comments
//my mic doesnt work sadly so thisll have to do
//you might have to pause to read what they all say
//now ill demonstrate the actual website