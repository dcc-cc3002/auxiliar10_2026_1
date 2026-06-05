package model

class Card(private val cardName: String, private val cardDamage: Int) {
  def name: String =
    cardName

  def damage: Int =
    cardDamage

  override def toString: String =
    s"$cardName ($cardDamage damage)"
}
