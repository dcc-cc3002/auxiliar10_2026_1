package model
import Observer.{Subject, BattleEvent}
class TrainingBattle(
                      private var hand: List[Card],
                      private val dummy: TrainingDummy,
                      private val events: Subject
                    ) extends BattleActions{

  override def playCard(cardIndex: Int): Unit =
    val card = hand(cardIndex)

    hand = hand.patch(cardIndex, Nil, 1)
    dummy.receiveDamage(card.damage)

    events.notifyObservers(
      new BattleEvent(
        s"Player played $card",
        0
      )
    )

    events.notifyObservers(
      new BattleEvent(
        s"Player dealt ${card.damage} damage",
        card.damage
      )
    )

    events.notifyObservers(
      new BattleEvent(
        s"${dummy.name} has ${dummy.hp} HP",
        0
      )
    )

    if dummy.isDefeated then
      events.notifyObservers(
        new BattleEvent(
          s"${dummy.name} was defeated",
          0
        )
      )

  override def showHand(): Unit =
    println("=== Hand ===")

    var index = 0

    hand.foreach(card =>
      println(s"$index: $card")
      index = index + 1
    )

  override def handSize: Int =
    hand.length

  override def isFinished: Boolean = dummy.isDefeated
}