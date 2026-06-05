package model

trait BattleActions{
  def playCard(cardIndex: Int): Unit
  def showHand(): Unit
  def handSize: Int
  def isFinished: Boolean
}