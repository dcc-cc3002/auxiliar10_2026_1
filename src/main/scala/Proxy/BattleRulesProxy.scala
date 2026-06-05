package Proxy

import model.BattleActions

class BattleRulesProxy(
                        private val real: BattleActions
                      ) extends BattleActions{

  override def playCard(cardIndex: Int): Unit =
    if real.isFinished then
      throw new IllegalStateException("The battle is already finished")

    if cardIndex < 0 then
      throw new IllegalArgumentException("Card index cannot be negative")

    if cardIndex >= real.handSize then
      throw new IllegalArgumentException("Card index is too large")

    real.playCard(cardIndex)

  override def showHand(): Unit =
    real.showHand()

  override def handSize: Int =
    real.handSize

  override def isFinished: Boolean =
    real.isFinished
}