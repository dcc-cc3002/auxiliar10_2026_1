package Adapter

class LegacyCardApi {
  def getCards(): List[String] =
    List(
      "Slash;5",
      "Fireball;8",
      "Punch;3",
      "Mega Kick;10"
    )
}